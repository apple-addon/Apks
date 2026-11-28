package p011a9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f28888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f28889c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f28890d;

    public /* synthetic */ j(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f28887a = r4
            r0.f28888b = r1
            r0.f28889c = r2
            r0.f28890d = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r7) {
            r6 = this;
            int r0 = r6.f28887a
            switch(r0) {
                case 0: goto L53;
                case 1: goto L18;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r6.f28890d
            Nj.G r0 = (Nj.G) r0
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            java.lang.Object r1 = r6.f28888b
            com.apple.android.music.storeapi.stores.ConfigurationStore r1 = (com.apple.android.music.storeapi.stores.ConfigurationStore) r1
            java.lang.Object r6 = r6.f28889c
            oi.p r6 = (p308oi.p) r6
            kotlin.Unit r6 = com.apple.android.music.storeapi.stores.ConfigurationStore.a(r1, r6, r0, r7)
            return r6
        L18:
            U.E r7 = (U.E) r7
            java.lang.String r0 = "$this$LazyColumn"
            kotlin.jvm.internal.l.g(r7, r0)
            S.Z r0 = new S.Z
            r1 = 2
            r0.<init>(r1)
            java.lang.Object r1 = r6.f28888b
            java.util.List r1 = (java.util.List) r1
            int r2 = r1.size()
            cb.d1$c r3 = new cb.d1$c
            r3.<init>(r0, r1)
            cb.d1$d r0 = new cb.d1$d
            r0.<init>(r1)
            cb.d1$e r4 = new cb.d1$e
            java.lang.Object r5 = r6.f28889c
            java.util.Set r5 = (java.util.Set) r5
            java.lang.Object r6 = r6.f28890d
            oi.l r6 = (p308oi.l) r6
            r4.<init>(r1, r5, r6)
            H0.h r6 = new H0.h
            r1 = 802480018(0x2fd4df92, float:3.8721432E-10)
            r5 = 1
            r6.<init>(r1, r4, r5)
            r7.b(r2, r3, r0, r6)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L53:
            U.E r7 = (U.E) r7
            java.lang.String r0 = "$this$LazyColumn"
            kotlin.jvm.internal.l.g(r7, r0)
            a9.l r0 = new a9.l
            java.lang.Object r1 = r6.f28889c
            H0.h r1 = (H0.h) r1
            java.lang.Object r2 = r6.f28890d
            a9.i r2 = (p011a9.i) r2
            java.lang.Object r6 = r6.f28888b
            java.lang.String r6 = (java.lang.String) r6
            r0.<init>(r6, r1, r2)
            H0.h r6 = new H0.h
            r1 = 444138789(0x1a790525, float:5.149615E-23)
            r2 = 1
            r6.<init>(r1, r0, r2)
            r0 = 3
            r1 = 0
            U.E.f(r7, r1, r6, r0)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
