package Ib;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public static final java.lang.Object a(byte[] r7, kotlin.coroutines.Continuation r8) throws java.lang.Exception {
            boolean r0 = r8 instanceof Ib.a
            if (r0 == 0) goto L13
            r0 = r8
            Ib.a r0 = (Ib.a) r0
            int r1 = r0.f7579c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f7579c = r1
            goto L18
        L13:
            Ib.a r0 = new Ib.a
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f7578b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f7579c
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            com.apple.android.music.storeapi.model.responses.radio.RadioFetchMetadataResponse$Companion r7 = r0.f7577a
            p020ai.r.b(r8)
            goto Lbc
        L2a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L32:
            p020ai.r.b(r8)
            kotlin.Pair r8 = new kotlin.Pair
            java.lang.String r2 = "timed-metadata"
            r8.<init>(r2, r7)
            java.util.Map r7 = p042bi.G.o(r8)
            kotlin.Pair r8 = new kotlin.Pair
            java.lang.String r2 = "content"
            r8.<init>(r2, r7)
            r7 = 3
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r4 = "version"
            r2.<init>(r4, r7)
            kotlin.Pair[] r7 = new kotlin.Pair[]{r8, r2}
            java.util.Map r7 = p042bi.H.s(r7)
            com.apple.android.music.storeapi.bplist.a r8 = new com.apple.android.music.storeapi.bplist.a
            r8.<init>()
            r8.a(r7)
            byte[] r7 = com.apple.android.music.storeapi.bplist.c.h(r8)
            java.lang.String r8 = "serialize(...)"
            kotlin.jvm.internal.l.f(r7, r8)
            lb.b r8 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r8 = r8.a()
            long r4 = r8.dsid()
            java.lang.String r8 = java.lang.String.valueOf(r4)
            com.apple.android.music.storeapi.model.responses.radio.RadioFetchMetadataResponse$Companion r2 = com.apple.android.music.storeapi.model.responses.radio.RadioFetchMetadataResponse.Companion
            tb.c$a r4 = new tb.c$a
            r4.<init>()
            com.apple.android.music.storeapi.modelprivate.Request$Method r5 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r4.e(r5)
            java.lang.String r5 = "radio/fetchMetadata-url"
            r4.f76189a = r5
            java.lang.String r5 = "Content-Type"
            java.lang.String r6 = "application/x-apple-plist"
            r4.c(r5, r6)
            java.lang.String r5 = "X-Dsid"
            r4.c(r5, r8)
            P8.a r8 = p242la.C5335f0.z()
            com.apple.android.music.foothill.impl.d r8 = r8.a()
            java.lang.String r8 = r8.a()
            java.lang.String r5 = "X-Guid"
            r4.c(r5, r8)
            r4.b(r7)
            tb.b r7 = r4.a()
            r0.f7577a = r2
            r0.f7579c = r3
            java.lang.Object r8 = p400tb.c.a(r7, r0)
            if (r8 != r1) goto Lbb
            return r1
        Lbb:
            r7 = r2
        Lbc:
            tb.f r8 = (p400tb.f) r8
            H1.n.i(r8)
            com.apple.android.music.storeapi.model.responses.radio.RadioFetchMetadataResponse r7 = r7.toRadioFetchMetadataResponse(r8)
            return r7
    }
}
