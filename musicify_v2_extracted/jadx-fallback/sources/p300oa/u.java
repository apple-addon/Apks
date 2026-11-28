package p300oa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class u implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p020ai.InterfaceC2826f f67227b;

    public /* synthetic */ u(p020ai.InterfaceC2826f r1, int r2) {
            r0 = this;
            r0.f67226a = r2
            r0.f67227b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f67226a
            switch(r0) {
                case 0: goto L11;
                default: goto L5;
            }
        L5:
            kotlin.Unit r3 = (kotlin.Unit) r3
            ai.f r1 = r1.f67227b
            m1.H r1 = (p252m1.H) r1
            r1.invoke(r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L11:
            java.lang.Integer r2 = (java.lang.Integer) r2
            r2.intValue()
            java.util.List r3 = (java.util.List) r3
            java.lang.String r0 = "entitiesInShelf"
            kotlin.jvm.internal.l.g(r3, r0)
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            ai.f r1 = r1.f67227b
            oi.q r1 = (p308oi.q) r1
            r1.invoke(r2, r3, r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
