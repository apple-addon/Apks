package Yj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum h extends java.lang.Enum<Yj.h> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Yj.h[] $VALUES = null;
    public static final Yj.h ALREADY_SELECTED = null;
    public static final Yj.h CANCELLED = null;
    public static final Yj.h REREGISTER = null;
    public static final Yj.h SUCCESSFUL = null;

    static {
            Yj.h r0 = new Yj.h
            java.lang.String r1 = "SUCCESSFUL"
            r2 = 0
            r0.<init>(r1, r2)
            Yj.h.SUCCESSFUL = r0
            Yj.h r1 = new Yj.h
            java.lang.String r2 = "REREGISTER"
            r3 = 1
            r1.<init>(r2, r3)
            Yj.h.REREGISTER = r1
            Yj.h r2 = new Yj.h
            java.lang.String r3 = "CANCELLED"
            r4 = 2
            r2.<init>(r3, r4)
            Yj.h.CANCELLED = r2
            Yj.h r3 = new Yj.h
            java.lang.String r4 = "ALREADY_SELECTED"
            r5 = 3
            r3.<init>(r4, r5)
            Yj.h.ALREADY_SELECTED = r3
            Yj.h[] r0 = new Yj.h[]{r0, r1, r2, r3}
            Yj.h.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Yj.h.$ENTRIES = r0
            return
    }

    public h() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Yj.h valueOf(java.lang.String r1) {
            java.lang.Class<Yj.h> r0 = Yj.h.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Yj.h r1 = (Yj.h) r1
            return r1
    }

    public static Yj.h[] values() {
            Yj.h[] r0 = Yj.h.$VALUES
            java.lang.Object r0 = r0.clone()
            Yj.h[] r0 = (Yj.h[]) r0
            return r0
    }
}
