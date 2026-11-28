package M5;

/* JADX INFO: renamed from: M5.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum EnumC1648h extends java.lang.Enum<M5.EnumC1648h> implements java.util.concurrent.Executor {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ M5.EnumC1648h[] $VALUES = null;
    public static final M5.EnumC1648h INSTANCE = null;

    static {
            M5.h r0 = new M5.h
            java.lang.String r1 = "INSTANCE"
            r2 = 0
            r0.<init>(r1, r2)
            M5.EnumC1648h.INSTANCE = r0
            M5.h[] r0 = new M5.EnumC1648h[]{r0}
            M5.EnumC1648h.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            M5.EnumC1648h.$ENTRIES = r0
            return
    }

    public EnumC1648h() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static M5.EnumC1648h valueOf(java.lang.String r1) {
            java.lang.Class<M5.h> r0 = M5.EnumC1648h.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            M5.h r1 = (M5.EnumC1648h) r1
            return r1
    }

    public static M5.EnumC1648h[] values() {
            M5.h[] r0 = M5.EnumC1648h.$VALUES
            java.lang.Object r0 = r0.clone()
            M5.h[] r0 = (M5.EnumC1648h[]) r0
            return r0
    }

    @Override // java.util.concurrent.Executor
    public final void execute(java.lang.Runnable r1) {
            r0 = this;
            java.lang.String r0 = "command"
            kotlin.jvm.internal.l.g(r1, r0)
            r1.run()
            return
    }

    @Override // java.lang.Enum
    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = "DirectExecutor"
            return r0
    }
}
