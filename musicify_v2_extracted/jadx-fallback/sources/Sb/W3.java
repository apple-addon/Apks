package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class W3 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f19922b;

    public /* synthetic */ W3(int r1, p308oi.a r2) {
            r0 = this;
            r0.f19921a = r1
            r0.f19922b = r2
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            int r0 = r1.f19921a
            switch(r0) {
                case 0: goto Ld;
                default: goto L5;
            }
        L5:
            oi.a r1 = r1.f19922b
            r1.invoke()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        Ld:
            oi.a r1 = r1.f19922b
            if (r1 == 0) goto L14
            r1.invoke()
        L14:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
