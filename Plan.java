package com.nivora.smartroutine;

public class Plan {
    public static final String[] TIMES = {
        "09:00","10:15","11:15","12:00","13:45","15:00","17:00","18:00","20:30","21:15"
    };
    public static final String[] TASKS = {
        "Electrical Engineering पढ़ें — आज का मुख्य विषय",
        "Numerical Practice करें — 10 से 15 सवाल",
        "Electrical Theory और diagrams दोहराएँ",
        "आज का Technical Skill सीखें",
        "Government Job तैयारी — Maths / Reasoning / GK",
        "Computer / Digital Skill का अभ्यास",
        "Project, drawing या सुरक्षित simulation करें",
        "English Speaking की 30 मिनट practice",
        "Private Job Skill — Excel / CAD / PLC concepts",
        "आज का revision और कल की तैयारी"
    };
    public static final String[] TOPICS = {
        "Voltage, Current, Resistance और Ohm's Law",
        "AC और DC तथा waveform",
        "Series और Parallel Circuits",
        "Power, Energy और Power Factor",
        "Single Phase और Three Phase",
        "Capacitor, Inductor और Basic Electronics",
        "Weekly Revision और Test",
        "Transformer — principle, parts और losses",
        "DC Motor — types और working",
        "Three Phase Induction Motor",
        "Synchronous Motor",
        "Alternator और Generator",
        "Measuring Instruments और Multimeter theory",
        "Weekly Revision और Test",
        "Relay और Contactor",
        "MCB, MCCB और RCCB",
        "Electrical Wiring diagrams",
        "Earthing और Electrical Safety",
        "Motor Starter — theory/simulation",
        "PLC Fundamentals और Ladder Logic",
        "SCADA और HMI introduction",
        "VFD — motor speed control theory",
        "Solar PV System",
        "Solar Inverter और Battery",
        "Power Generation",
        "Transmission और Distribution",
        "AutoCAD Electrical concepts और SLD",
        "EV Technology और charging basics",
        "Mini Project और Technical Viva",
        "Full Revision, Mock Test और Portfolio"
    };
    public static String taskFor(int slot, int day) {
        if (slot == 0) return TASKS[0] + "\nआज का 30-day topic: " + TOPICS[day];
        return TASKS[slot];
    }
}
