package O9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f14860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f14861c;

    public /* synthetic */ l(int r1, int r2, java.lang.Object r3, java.lang.Object r4) {
            r0 = this;
            r0.f14859a = r2
            r0.f14860b = r3
            r0.f14861c = r4
            r0.<init>()
            return
    }

    public /* synthetic */ l(p308oi.q r2, kotlin.jvm.internal.F r3) {
            r1 = this;
            r0 = 0
            r1.f14859a = r0
            r1.<init>()
            r1.f14860b = r2
            r1.f14861c = r3
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r4, java.lang.Object r5) {
            r3 = this;
            int r0 = r3.f14859a
            switch(r0) {
                case 0: goto L3a;
                case 1: goto L20;
                default: goto L5;
            }
        L5:
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Integer r5 = (java.lang.Integer) r5
            r5.getClass()
            r5 = 385(0x181, float:5.4E-43)
            int r5 = com.apple.android.music.library3.librarypin.o.m(r5)
            java.lang.Object r0 = r3.f14860b
            O0.i$a r0 = (O0.i.a) r0
            java.lang.Object r3 = r3.f14861c
            java.util.List r3 = (java.util.List) r3
            p456wa.y0.b(r0, r3, r4, r5)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L20:
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Integer r5 = (java.lang.Integer) r5
            r5.getClass()
            r5 = 1
            int r5 = com.apple.android.music.library3.librarypin.o.m(r5)
            java.lang.Object r0 = r3.f14860b
            com.apple.android.music.mediaapi.models.Concert r0 = (com.apple.android.music.mediaapi.models.Concert) r0
            java.lang.Object r3 = r3.f14861c
            O0.i r3 = (O0.i) r3
            p242la.f2.a(r0, r3, r4, r5)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L3a:
            java.lang.Integer r4 = (java.lang.Integer) r4
            r4.intValue()
            java.util.List r5 = (java.util.List) r5
            java.lang.String r0 = "entitiesInShelf"
            kotlin.jvm.internal.l.g(r5, r0)
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.Object r1 = r3.f14861c
            kotlin.jvm.internal.F r1 = (kotlin.jvm.internal.F) r1
            T r1 = r1.f62969a
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r2 = "KEY_RECOMMENDATION_ID"
            r0.putString(r2, r1)
            java.lang.Object r3 = r3.f14860b
            oi.q r3 = (p308oi.q) r3
            r3.invoke(r4, r5, r0)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
