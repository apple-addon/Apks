package p447w1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F extends kotlin.jvm.internal.n implements p308oi.p<p447w1.C6546a<p020ai.InterfaceC2826f<? extends java.lang.Boolean>>, p447w1.C6546a<p020ai.InterfaceC2826f<? extends java.lang.Boolean>>, p447w1.C6546a<p020ai.InterfaceC2826f<? extends java.lang.Boolean>>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p447w1.F f80109a = null;

    static {
            w1.F r0 = new w1.F
            r1 = 2
            r0.<init>(r1)
            p447w1.F.f80109a = r0
            return
    }

    @Override // p308oi.p
    public final p447w1.C6546a<p020ai.InterfaceC2826f<? extends java.lang.Boolean>> invoke(p447w1.C6546a<p020ai.InterfaceC2826f<? extends java.lang.Boolean>> r2, p447w1.C6546a<p020ai.InterfaceC2826f<? extends java.lang.Boolean>> r3) {
            r1 = this;
            w1.a r2 = (p447w1.C6546a) r2
            w1.a r3 = (p447w1.C6546a) r3
            w1.a r1 = new w1.a
            if (r2 == 0) goto Lc
            java.lang.String r0 = r2.f80127a
            if (r0 != 0) goto Le
        Lc:
            java.lang.String r0 = r3.f80127a
        Le:
            if (r2 == 0) goto L14
            T extends ai.f<? extends java.lang.Boolean> r2 = r2.f80128b
            if (r2 != 0) goto L16
        L14:
            T extends ai.f<? extends java.lang.Boolean> r2 = r3.f80128b
        L16:
            r1.<init>(r0, r2)
            return r1
    }
}
