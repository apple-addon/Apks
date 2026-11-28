package Gb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e {
    public static final java.lang.Object a(p150gi.c r5) throws java.lang.Exception {
            boolean r0 = r5 instanceof Gb.a
            if (r0 == 0) goto L13
            r0 = r5
            Gb.a r0 = (Gb.a) r0
            int r1 = r0.f5247b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f5247b = r1
            goto L18
        L13:
            Gb.a r0 = new Gb.a
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f5246a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f5247b
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r5)
            goto L57
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L2f:
            tb.c$a r5 = G4.C1138f.b(r5)
            java.lang.String r2 = "musicFriends/getPushNotificationSettings"
            r5.f76189a = r2
            com.apple.android.music.storeapi.modelprivate.Request$Method r2 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET
            r5.e(r2)
            java.lang.String r2 = "v"
            java.lang.String r4 = "2"
            r5.g(r2, r4)
            java.lang.String r2 = "serviceId"
            java.lang.String r4 = "com.apple.Music"
            r5.g(r2, r4)
            tb.b r5 = r5.a()
            r0.f5247b = r3
            java.lang.Object r5 = p400tb.c.a(r5, r0)
            if (r5 != r1) goto L57
            return r1
        L57:
            tb.f r5 = (p400tb.f) r5
            H1.n.i(r5)
            B extends com.apple.android.music.storeapi.modelprivate.Response r5 = r5.f76211b
            java.lang.String r5 = r5.bodyAsString()
            return r5
    }

    public static final java.lang.Object b(java.lang.String r5, p150gi.c r6) throws java.lang.Exception {
            boolean r0 = r6 instanceof Gb.b
            if (r0 == 0) goto L13
            r0 = r6
            Gb.b r0 = (Gb.b) r0
            int r1 = r0.f5249b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f5249b = r1
            goto L18
        L13:
            Gb.b r0 = new Gb.b
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f5248a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f5249b
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r6)
            goto L5c
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            tb.c$a r6 = G4.C1138f.b(r6)
            java.lang.String r2 = "musicFriends/getRestoreInAppCommand"
            r6.f76189a = r2
            com.apple.android.music.storeapi.modelprivate.Request$Method r2 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET
            r6.e(r2)
            java.lang.String r2 = "bwc"
            java.lang.String r4 = "true"
            r6.g(r2, r4)
            java.lang.String r2 = "v"
            java.lang.String r4 = "1"
            r6.g(r2, r4)
            java.lang.String r2 = "guid"
            r6.g(r2, r5)
            tb.b r5 = r6.a()
            r0.f5249b = r3
            java.lang.Object r6 = p400tb.c.a(r5, r0)
            if (r6 != r1) goto L5c
            return r1
        L5c:
            tb.f r6 = (p400tb.f) r6
            H1.n.i(r6)
            B extends com.apple.android.music.storeapi.modelprivate.Response r5 = r6.f76211b
            java.lang.String r5 = r5.bodyAsString()
            return r5
    }

    public static final java.lang.Object c(java.lang.String r4, p150gi.c r5) throws java.lang.Exception {
            boolean r0 = r5 instanceof Gb.c
            if (r0 == 0) goto L13
            r0 = r5
            Gb.c r0 = (Gb.c) r0
            int r1 = r0.f5251b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f5251b = r1
            goto L18
        L13:
            Gb.c r0 = new Gb.c
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f5250a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f5251b
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r5)
            goto L5e
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            tb.c$a r5 = G4.C1138f.b(r5)
            java.lang.String r2 = "musicFriends/setPushNotificationSettings"
            r5.f76189a = r2
            com.apple.android.music.storeapi.modelprivate.Request$Method r2 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r5.e(r2)
            java.nio.charset.Charset r2 = Gj.C1150b.f5517b
            byte[] r4 = r4.getBytes(r2)
            java.lang.String r2 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r4, r2)
            r5.b(r4)
            java.lang.String r4 = "Content-Type"
            java.lang.String r2 = "application/json; charset=UTF-8"
            r5.c(r4, r2)
            tb.b r4 = r5.a()
            r0.f5251b = r3
            java.lang.Object r5 = p400tb.c.a(r4, r0)
            if (r5 != r1) goto L5e
            return r1
        L5e:
            tb.f r5 = (p400tb.f) r5
            H1.n.i(r5)
            B extends com.apple.android.music.storeapi.modelprivate.Response r4 = r5.f76211b
            java.lang.String r4 = r4.bodyAsString()
            return r4
    }

    public static final java.lang.Object d(long r4, p150gi.c r6, java.lang.String r7) throws java.lang.Exception {
            boolean r0 = r6 instanceof Gb.d
            if (r0 == 0) goto L13
            r0 = r6
            Gb.d r0 = (Gb.d) r0
            int r1 = r0.f5253b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f5253b = r1
            goto L18
        L13:
            Gb.d r0 = new Gb.d
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f5252a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f5253b
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r6)
            goto L65
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            tb.c$a r6 = G4.C1138f.b(r6)
            java.lang.String r2 = "musicFriends/getSyncInAppCommand"
            r6.f76189a = r2
            com.apple.android.music.storeapi.modelprivate.Request$Method r2 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET
            r6.e(r2)
            java.lang.String r2 = "serialNumber"
            java.lang.String r4 = java.lang.String.valueOf(r4)
            r6.g(r2, r4)
            java.lang.String r4 = "bwc"
            java.lang.String r5 = "true"
            r6.g(r4, r5)
            java.lang.String r4 = "v"
            java.lang.String r5 = "1"
            r6.g(r4, r5)
            java.lang.String r4 = "guid"
            r6.g(r4, r7)
            tb.b r4 = r6.a()
            r0.f5253b = r3
            java.lang.Object r6 = p400tb.c.a(r4, r0)
            if (r6 != r1) goto L65
            return r1
        L65:
            tb.f r6 = (p400tb.f) r6
            H1.n.i(r6)
            B extends com.apple.android.music.storeapi.modelprivate.Response r4 = r6.f76211b
            java.lang.String r4 = r4.bodyAsString()
            return r4
    }
}
