package p487y1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum a extends java.lang.Enum<p487y1.a> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p487y1.a[] $VALUES = null;
    public static final p487y1.a Indeterminate = null;
    public static final p487y1.a Off = null;
    public static final p487y1.a On = null;

    static {
            y1.a r0 = new y1.a
            java.lang.String r1 = "On"
            r2 = 0
            r0.<init>(r1, r2)
            p487y1.a.On = r0
            y1.a r1 = new y1.a
            java.lang.String r2 = "Off"
            r3 = 1
            r1.<init>(r2, r3)
            p487y1.a.Off = r1
            y1.a r2 = new y1.a
            java.lang.String r3 = "Indeterminate"
            r4 = 2
            r2.<init>(r3, r4)
            p487y1.a.Indeterminate = r2
            y1.a[] r0 = new p487y1.a[]{r0, r1, r2}
            p487y1.a.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p487y1.a.$ENTRIES = r0
            return
    }

    public a() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p487y1.a valueOf(java.lang.String r1) {
            java.lang.Class<y1.a> r0 = p487y1.a.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            y1.a r1 = (p487y1.a) r1
            return r1
    }

    public static p487y1.a[] values() {
            y1.a[] r0 = p487y1.a.$VALUES
            java.lang.Object r0 = r0.clone()
            y1.a[] r0 = (p487y1.a[]) r0
            return r0
    }
}
