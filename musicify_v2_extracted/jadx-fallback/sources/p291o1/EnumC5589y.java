package p291o1;

/* JADX INFO: renamed from: o1.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum EnumC5589y extends java.lang.Enum<p291o1.EnumC5589y> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p291o1.EnumC5589y[] $VALUES = null;
    public static final p291o1.EnumC5589y LookaheadMeasurement = null;
    public static final p291o1.EnumC5589y LookaheadPlacement = null;
    public static final p291o1.EnumC5589y Measurement = null;
    public static final p291o1.EnumC5589y Placement = null;

    static {
            o1.y r0 = new o1.y
            java.lang.String r1 = "LookaheadMeasurement"
            r2 = 0
            r0.<init>(r1, r2)
            p291o1.EnumC5589y.LookaheadMeasurement = r0
            o1.y r1 = new o1.y
            java.lang.String r2 = "LookaheadPlacement"
            r3 = 1
            r1.<init>(r2, r3)
            p291o1.EnumC5589y.LookaheadPlacement = r1
            o1.y r2 = new o1.y
            java.lang.String r3 = "Measurement"
            r4 = 2
            r2.<init>(r3, r4)
            p291o1.EnumC5589y.Measurement = r2
            o1.y r3 = new o1.y
            java.lang.String r4 = "Placement"
            r5 = 3
            r3.<init>(r4, r5)
            p291o1.EnumC5589y.Placement = r3
            o1.y[] r0 = new p291o1.EnumC5589y[]{r0, r1, r2, r3}
            p291o1.EnumC5589y.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p291o1.EnumC5589y.$ENTRIES = r0
            return
    }

    public EnumC5589y() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p291o1.EnumC5589y valueOf(java.lang.String r1) {
            java.lang.Class<o1.y> r0 = p291o1.EnumC5589y.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            o1.y r1 = (p291o1.EnumC5589y) r1
            return r1
    }

    public static p291o1.EnumC5589y[] values() {
            o1.y[] r0 = p291o1.EnumC5589y.$VALUES
            java.lang.Object r0 = r0.clone()
            o1.y[] r0 = (p291o1.EnumC5589y[]) r0
            return r0
    }
}
