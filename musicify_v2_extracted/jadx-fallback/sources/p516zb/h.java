package p516zb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class h {
    public static final java.io.Serializable a(p243lb.b r10, java.lang.String r11, byte[] r12, java.util.Map r13, p150gi.c r14) throws p400tb.g, java.io.IOException {
            boolean r0 = r14 instanceof p516zb.g
            if (r0 == 0) goto L13
            r0 = r14
            zb.g r0 = (p516zb.g) r0
            int r1 = r0.f87324b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f87324b = r1
            goto L18
        L13:
            zb.g r0 = new zb.g
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.f87323a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f87324b
            r3 = 1
            if (r2 == 0) goto L30
            if (r2 != r3) goto L28
            p020ai.r.b(r14)
            goto La5
        L28:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L30:
            tb.c$a r14 = G4.C1138f.b(r14)
            com.apple.android.music.storeapi.modelprivate.Request$Method r2 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r14.e(r2)
            r14.f(r11)
            P8.a r11 = p242la.C5335f0.z()
            com.apple.android.music.foothill.impl.d r11 = r11.a()
            java.lang.String r11 = r11.a()
            java.lang.String r2 = "X-Guid"
            r14.c(r2, r11)
            java.lang.String r11 = "Content-Type"
            java.lang.String r2 = "application/json"
            r14.c(r11, r2)
            java.lang.String r11 = "<this>"
            kotlin.jvm.internal.l.g(r10, r11)
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r11 = r10.a()
            long r4 = r11.dsid()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r10 = r10.a()
            java.lang.Long r10 = r10.signedOutDsid()
            r6 = 0
            if (r10 == 0) goto L72
            long r10 = r10.longValue()
            goto L73
        L72:
            r10 = r6
        L73:
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 <= 0) goto L78
            goto L79
        L78:
            r4 = r10
        L79:
            java.lang.String r10 = java.lang.String.valueOf(r4)
            java.lang.String r11 = "X-Secure-Invalidation-Dsid"
            r14.c(r11, r10)
            r14.d(r13)
            r14.b(r12)
            r14.f76193e = r3
            tb.g r4 = new tb.g
            r7 = 0
            r8 = 0
            r5 = 403(0x193, float:5.65E-43)
            r6 = 0
            r9 = 14
            r4.<init>(r5, r6, r7, r8, r9)
            r14.f76195g = r4
            tb.b r10 = r14.a()
            r0.f87324b = r3
            java.lang.Object r14 = p400tb.c.a(r10, r0)
            if (r14 != r1) goto La5
            return r1
        La5:
            tb.f r14 = (p400tb.f) r14
            H1.n.i(r14)
            B extends com.apple.android.music.storeapi.modelprivate.Response r10 = r14.f76211b
            byte[] r10 = r10.getBody()
            return r10
    }
}
