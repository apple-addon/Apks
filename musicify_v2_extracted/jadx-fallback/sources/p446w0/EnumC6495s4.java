package p446w0;

/* JADX INFO: renamed from: w0.s4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum EnumC6495s4 extends java.lang.Enum<p446w0.EnumC6495s4> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p446w0.EnumC6495s4[] $VALUES = null;
    public static final p446w0.EnumC6495s4 THUMB = null;
    public static final p446w0.EnumC6495s4 TRACK = null;

    static {
            w0.s4 r0 = new w0.s4
            java.lang.String r1 = "THUMB"
            r2 = 0
            r0.<init>(r1, r2)
            p446w0.EnumC6495s4.THUMB = r0
            w0.s4 r1 = new w0.s4
            java.lang.String r2 = "TRACK"
            r3 = 1
            r1.<init>(r2, r3)
            p446w0.EnumC6495s4.TRACK = r1
            w0.s4[] r0 = new p446w0.EnumC6495s4[]{r0, r1}
            p446w0.EnumC6495s4.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p446w0.EnumC6495s4.$ENTRIES = r0
            return
    }

    public EnumC6495s4() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p446w0.EnumC6495s4 valueOf(java.lang.String r1) {
            java.lang.Class<w0.s4> r0 = p446w0.EnumC6495s4.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            w0.s4 r1 = (p446w0.EnumC6495s4) r1
            return r1
    }

    public static p446w0.EnumC6495s4[] values() {
            w0.s4[] r0 = p446w0.EnumC6495s4.$VALUES
            java.lang.Object r0 = r0.clone()
            w0.s4[] r0 = (p446w0.EnumC6495s4[]) r0
            return r0
    }
}
