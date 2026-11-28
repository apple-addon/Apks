package p446w0;

/* JADX INFO: renamed from: w0.j5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum EnumC6434j5 extends java.lang.Enum<p446w0.EnumC6434j5> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p446w0.EnumC6434j5[] $VALUES = null;
    public static final p446w0.EnumC6434j5 ActionPerformed = null;
    public static final p446w0.EnumC6434j5 Dismissed = null;

    static {
            w0.j5 r0 = new w0.j5
            java.lang.String r1 = "Dismissed"
            r2 = 0
            r0.<init>(r1, r2)
            p446w0.EnumC6434j5.Dismissed = r0
            w0.j5 r1 = new w0.j5
            java.lang.String r2 = "ActionPerformed"
            r3 = 1
            r1.<init>(r2, r3)
            p446w0.EnumC6434j5.ActionPerformed = r1
            w0.j5[] r0 = new p446w0.EnumC6434j5[]{r0, r1}
            p446w0.EnumC6434j5.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p446w0.EnumC6434j5.$ENTRIES = r0
            return
    }

    public EnumC6434j5() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p446w0.EnumC6434j5 valueOf(java.lang.String r1) {
            java.lang.Class<w0.j5> r0 = p446w0.EnumC6434j5.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            w0.j5 r1 = (p446w0.EnumC6434j5) r1
            return r1
    }

    public static p446w0.EnumC6434j5[] values() {
            w0.j5[] r0 = p446w0.EnumC6434j5.$VALUES
            java.lang.Object r0 = r0.clone()
            w0.j5[] r0 = (p446w0.EnumC6434j5[]) r0
            return r0
    }
}
