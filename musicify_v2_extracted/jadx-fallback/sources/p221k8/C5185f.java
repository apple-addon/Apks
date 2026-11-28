package p221k8;

/* JADX INFO: renamed from: k8.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5185f implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.q f62353b;

    public /* synthetic */ C5185f(p308oi.q r1, int r2) {
            r0 = this;
            r0.f62352a = r2
            r0.f62353b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f62352a
            java.lang.Integer r2 = (java.lang.Integer) r2
            r2.intValue()
            java.util.List r3 = (java.util.List) r3
            switch(r0) {
                case 0: goto L1a;
                default: goto Lc;
            }
        Lc:
            java.lang.String r0 = "entities"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 0
            oi.q r1 = r1.f62353b
            r1.invoke(r2, r3, r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L1a:
            java.lang.String r0 = "entitiesInShelf"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 0
            oi.q r1 = r1.f62353b
            r1.invoke(r2, r3, r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
