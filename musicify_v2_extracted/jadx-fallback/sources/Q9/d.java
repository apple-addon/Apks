package Q9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15744a;

    public /* synthetic */ d(int r1) {
            r0 = this;
            r0.f15744a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            int r1 = r1.f15744a
            switch(r1) {
                case 0: goto L1b;
                case 1: goto L17;
                case 2: goto Lf;
                case 3: goto La;
                default: goto L5;
            }
        L5:
            bk.c r1 = com.apple.android.music.mediaapi.models.anthem.OperationType.a()
            return r1
        La:
            int r1 = p033b9.d0.f35500d
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        Lf:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "No default context"
            r1.<init>(r0)
            throw r1
        L17:
            z0.E1 r1 = Rb.n.f17006a
            r1 = 0
            return r1
        L1b:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            z0.C0 r1 = C4.f.h(r1)
            return r1
    }
}
