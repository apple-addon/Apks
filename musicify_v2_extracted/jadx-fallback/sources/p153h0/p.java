package p153h0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum p extends java.lang.Enum<p153h0.p> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p153h0.p[] $VALUES = null;
    public static final p153h0.p Attached = null;
    public static final p153h0.p Detached = null;
    public static final p153h0.p Uninitialized = null;

    static {
            h0.p r0 = new h0.p
            java.lang.String r1 = "Uninitialized"
            r2 = 0
            r0.<init>(r1, r2)
            p153h0.p.Uninitialized = r0
            h0.p r1 = new h0.p
            java.lang.String r2 = "Detached"
            r3 = 1
            r1.<init>(r2, r3)
            p153h0.p.Detached = r1
            h0.p r2 = new h0.p
            java.lang.String r3 = "Attached"
            r4 = 2
            r2.<init>(r3, r4)
            p153h0.p.Attached = r2
            h0.p[] r0 = new p153h0.p[]{r0, r1, r2}
            p153h0.p.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p153h0.p.$ENTRIES = r0
            return
    }

    public p() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p153h0.p valueOf(java.lang.String r1) {
            java.lang.Class<h0.p> r0 = p153h0.p.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            h0.p r1 = (p153h0.p) r1
            return r1
    }

    public static p153h0.p[] values() {
            h0.p[] r0 = p153h0.p.$VALUES
            java.lang.Object r0 = r0.clone()
            h0.p[] r0 = (p153h0.p[]) r0
            return r0
    }
}
