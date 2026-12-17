daten <- subset(
		read.csv(
			 "self_reports.csv", 
			 header = FALSE, 
			 col.names = c("pseudonym", "bedingung", "wert", "test")
		), 
		test == 0
)

daten <- subset(daten, ave(wert, pseudonym, FUN = length) == 20)

write.csv(daten, "self_reports_complete.csv", row.names = FALSE)

