package p516zb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public static final java.io.Serializable a(java.lang.String r5, p150gi.c r6) {
            boolean r0 = r6 instanceof p516zb.a
            if (r0 == 0) goto L13
            r0 = r6
            zb.a r0 = (p516zb.a) r0
            int r1 = r0.f87317b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f87317b = r1
            goto L18
        L13:
            zb.a r0 = new zb.a
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f87316a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f87317b
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r6)
            goto L71
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            tb.c$a r6 = G4.C1138f.b(r6)
            com.apple.android.music.storeapi.modelprivate.Request$Method r2 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r6.e(r2)
            java.lang.String r2 = "cast-auth-url"
            r6.f76189a = r2
            P8.a r2 = p242la.C5335f0.z()
            com.apple.android.music.foothill.impl.d r2 = r2.a()
            java.lang.String r2 = r2.a()
            java.lang.String r4 = "X-Guid"
            r6.c(r4, r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "Bearer "
            r2.<init>(r4)
            r2.append(r5)
            java.lang.String r5 = r2.toString()
            if (r5 != 0) goto L5f
            java.lang.String r5 = "todo: we don't have one"
        L5f:
            java.lang.String r2 = "Authorization"
            r6.c(r2, r5)
            tb.b r5 = r6.a()
            r0.f87317b = r3
            java.lang.Object r6 = p400tb.c.a(r5, r0)
            if (r6 != r1) goto L71
            return r1
        L71:
            tb.f r6 = (p400tb.f) r6
            H1.n.i(r6)
            B extends com.apple.android.music.storeapi.modelprivate.Response r5 = r6.f76211b
            byte[] r5 = r5.getBody()
            int r6 = r5.length
            return r5
    }
}
