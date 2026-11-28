package K3;

/* JADX INFO: renamed from: K3.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1612o implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f10414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f10415c;

    public /* synthetic */ RunnableC1612o(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f10413a = r2
            r0.f10414b = r1
            r0.f10415c = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            java.lang.Object r0 = r2.f10415c
            java.lang.Object r1 = r2.f10414b
            int r2 = r2.f10413a
            switch(r2) {
                case 0: goto L17;
                default: goto L9;
            }
        L9:
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            Mg.b r2 = (Mg.b) r2
            Mg.a r0 = (Mg.a) r0
            r2.a(r0)
            return
        L17:
            K3.q r1 = (K3.C1614q) r1
            r1.getClass()
            int r2 = C3.d0.f1720a
            androidx.media3.exoplayer.c$b r2 = r1.f10419b
            java.lang.Exception r0 = (java.lang.Exception) r0
            androidx.media3.exoplayer.c r2 = r2.f31752a
            J3.a r2 = r2.f31743s
            r2.n(r0)
            return
    }
}
