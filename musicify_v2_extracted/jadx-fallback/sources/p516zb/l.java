package p516zb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class l {
    public static final java.lang.Comparable a(android.net.Uri r4, p150gi.c r5) {
            boolean r0 = r5 instanceof p516zb.k
            if (r0 == 0) goto L13
            r0 = r5
            zb.k r0 = (p516zb.k) r0
            int r1 = r0.f87331b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f87331b = r1
            goto L18
        L13:
            zb.k r0 = new zb.k
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f87330a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f87331b
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r5)
            goto L59
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r5)
            com.apple.android.music.storeapi.modelprivate.Request$Builder r5 = new com.apple.android.music.storeapi.modelprivate.Request$Builder
            r5.<init>()
            com.apple.android.music.storeapi.modelprivate.Request$Builder r4 = r5.setUri(r4)
            com.apple.android.music.storeapi.modelprivate.Request$Method r5 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET
            com.apple.android.music.storeapi.modelprivate.Request$Builder r4 = r4.setMethod(r5)
            r5 = 0
            com.apple.android.music.storeapi.modelprivate.Request$Builder r4 = r4.followRedirects(r5)
            com.apple.android.music.storeapi.modelprivate.Request r4 = r4.build()
            sb.d$b r5 = p382sb.d.f75574a
            sb.c r5 = sb.d.a.a()
            r0.f87331b = r3
            java.lang.Object r5 = r5.a(r4, r0)
            if (r5 != r1) goto L59
            return r1
        L59:
            com.apple.android.music.storeapi.modelprivate.Response r5 = (com.apple.android.music.storeapi.modelprivate.Response) r5
            com.apple.android.music.storeapi.modelprivate.Headers r4 = r5.getHeaders()
            java.lang.String r5 = "location"
            java.lang.String r4 = r4.get(r5)
            if (r4 != 0) goto L68
            goto L7b
        L68:
            int r5 = r4.length()
            if (r5 <= 0) goto L7b
            java.lang.CharSequence r4 = Gj.A.k0(r4)
            java.lang.String r4 = r4.toString()
            android.net.Uri r4 = android.net.Uri.parse(r4)
            return r4
        L7b:
            r4 = 0
            return r4
    }
}
