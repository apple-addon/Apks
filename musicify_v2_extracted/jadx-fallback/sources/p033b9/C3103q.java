package p033b9;

/* JADX INFO: renamed from: b9.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3103q implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f35552b;

    public /* synthetic */ C3103q(p506z0.InterfaceC7000t0 r1, int r2) {
            r0 = this;
            r0.f35551a = r2
            r0.f35552b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            z0.t0 r0 = r1.f35552b
            int r1 = r1.f35551a
            switch(r1) {
                case 0: goto L12;
                default: goto L7;
            }
        L7:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            r2.booleanValue()
            r0.setValue(r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L12:
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r1 = "it"
            kotlin.jvm.internal.l.g(r2, r1)
            int r1 = com.apple.android.music.icloud2.fragment.ChildAccountCreationPasswordFragment.f43342f
            r0.setValue(r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
