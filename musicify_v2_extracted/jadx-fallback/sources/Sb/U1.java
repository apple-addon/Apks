package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class U1 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f19845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f19846c;

    public /* synthetic */ U1(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f19844a = r2
            r0.f19845b = r1
            r0.f19846c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r2 = this;
            int r0 = r2.f19844a
            switch(r0) {
                case 0: goto L2a;
                case 1: goto L1a;
                default: goto L5;
            }
        L5:
            y7.H$d r0 = new y7.H$d
            java.lang.Object r1 = r2.f19846c
            D7.h r1 = (D7.h) r1
            D7.s r1 = r1.f2691a
            r0.<init>(r1)
            java.lang.Object r2 = r2.f19845b
            oi.l r2 = (p308oi.l) r2
            r2.invoke(r0)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L1a:
            java.lang.Object r0 = r2.f19845b
            la.d r0 = (p242la.C5328d) r0
            Ba.X r0 = r0.f63895d
            java.lang.Object r2 = r2.f19846c
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            r0.invoke(r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L2a:
            java.lang.Object r0 = r2.f19845b
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            java.lang.Object r0 = r0.getValue()
            Rb.q r0 = (Rb.q) r0
            java.lang.Object r2 = r2.f19846c
            z0.D1 r2 = (p506z0.D1) r2
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            r2.getClass()
            kotlin.Pair r1 = new kotlin.Pair
            r1.<init>(r0, r2)
            return r1
    }
}
