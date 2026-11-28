package p200j8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.concerts.ConcertRemoteDataSource$fetchBulkReverseGeocode$2", f = "ConcertRemoteDataSource.kt", l = {141, 148}, m = "invokeSuspend")
public final class o extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super p222k9.b>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f60326b;

    public o(java.lang.String r1, kotlin.coroutines.Continuation<? super p200j8.o> r2) {
            r0 = this;
            r0.f60326b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            j8.o r1 = new j8.o
            java.lang.String r0 = r0.f60326b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super p222k9.b> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            j8.o r0 = (p200j8.o) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f60325a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            p020ai.r.b(r8)
            goto L67
        L10:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L18:
            p020ai.r.b(r8)
            goto L2d
        L1c:
            p020ai.r.b(r8)
            l9.b r8 = new l9.b
            r8.<init>()
            r7.f60325a = r3
            java.lang.Object r8 = r8.a(r7)
            if (r8 != r0) goto L2d
            goto L66
        L2d:
            java.lang.String r8 = (java.lang.String) r8
            if (r8 != 0) goto L33
            r7 = 0
            return r7
        L33:
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r3 = "searchRegionPriority"
            java.lang.String r4 = "Default"
            r1.<init>(r3, r4)
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r4 = "resultTypeFilter"
            java.lang.String r5 = "address"
            r3.<init>(r4, r5)
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.String r5 = "includeAddressCategories"
            java.lang.String r6 = "Locality,AdministrativeArea"
            r4.<init>(r5, r6)
            kotlin.Pair[] r1 = new kotlin.Pair[]{r1, r3, r4}
            java.util.Map r1 = p042bi.H.s(r1)
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r3 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            w9.a r3 = r3.getMediaApiWithHTTPCache()
            r7.f60325a = r2
            java.lang.String r2 = r7.f60326b
            java.lang.Object r8 = r3.D(r7, r8, r2, r1)
            if (r8 != r0) goto L67
        L66:
            return r0
        L67:
            k9.b r8 = (p222k9.b) r8
            return r8
    }
}
