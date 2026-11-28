package p503yi;

/* JADX INFO: renamed from: yi.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6938k implements p308oi.l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p503yi.C6938k f85752b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p503yi.C6938k f85753c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f85754a;

    static {
            yi.k r0 = new yi.k
            r1 = 0
            r0.<init>(r1)
            p503yi.C6938k.f85752b = r0
            yi.k r0 = new yi.k
            r1 = 1
            r0.<init>(r1)
            p503yi.C6938k.f85753c = r0
            return
    }

    public /* synthetic */ C6938k(int r1) {
            r0 = this;
            r0.f85754a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r1) {
            r0 = this;
            int r0 = r0.f85754a
            switch(r0) {
                case 0: goto L17;
                default: goto L5;
            }
        L5:
            Ei.n0 r1 = (Ei.n0) r1
            fj.q r0 = p503yi.m0.f85768a
            uj.z r0 = r1.getType()
            java.lang.String r1 = "getType(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.String r0 = p503yi.m0.d(r0)
            return r0
        L17:
            java.lang.Class r1 = (java.lang.Class) r1
            kotlin.jvm.internal.l.d(r1)
            java.lang.String r0 = Ki.C1633f.b(r1)
            return r0
    }
}
