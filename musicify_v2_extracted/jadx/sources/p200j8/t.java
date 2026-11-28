package p200j8;

import Nj.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p222k9.l;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.concerts.ConcertRemoteDataSource$fetchReverseGeocode$2", f = "ConcertRemoteDataSource.kt", l = {125, 132}, m = "invokeSuspend")
public final class t extends i implements p<G, Continuation<? super l>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f60343b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(String str, Continuation<? super t> continuation) {
        super(2, continuation);
        this.f60343b = str;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new t(this.f60343b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super l> continuation) {
        return ((t) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0064, code lost:
    
        if (r8 == r0) goto L19;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f60342a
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
            r7.f60342a = r3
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
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r3 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.INSTANCE
            w9.a r3 = r3.getMediaApiWithHTTPCache()
            r7.f60342a = r2
            java.lang.String r2 = r7.f60343b
            java.lang.Object r8 = r3.t(r7, r8, r2, r1)
            if (r8 != r0) goto L67
        L66:
            return r0
        L67:
            k9.l r8 = (p222k9.l) r8
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p200j8.t.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
