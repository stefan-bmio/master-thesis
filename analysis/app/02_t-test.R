daten <- read.csv("self_reports_complete.csv")

mittelwerte <- with(daten,
  tapply(wert, list(pseudonym, bedingung), mean)
)

t.test(
  mittelwerte[, "CUE_LABELING"],
  mittelwerte[, "CUE_MATCHING"],
  paired = TRUE, alternative = "less"
)

