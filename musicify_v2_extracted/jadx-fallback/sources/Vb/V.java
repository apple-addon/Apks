package Vb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class V implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f23832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f23833c;

    public /* synthetic */ V(N8.d r2, java.lang.String r3) {
            r1 = this;
            r0 = 1
            r1.f23831a = r0
            r1.<init>()
            r1.f23833c = r2
            r1.f23832b = r3
            return
    }

    public /* synthetic */ V(p506z0.InterfaceC7000t0 r2, java.lang.String r3) {
            r1 = this;
            r0 = 0
            r1.f23831a = r0
            r1.<init>()
            r1.f23832b = r3
            r1.f23833c = r2
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            int r0 = r1.f23831a
            switch(r0) {
                case 0: goto L13;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r1.f23833c
            N8.d r0 = (N8.d) r0
            if (r0 == 0) goto L10
            java.lang.String r1 = r1.f23832b
            r0.j(r1)
        L10:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L13:
            java.lang.Object r0 = r1.f23833c
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            java.lang.String r1 = r1.f23832b
            r0.setValue(r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
