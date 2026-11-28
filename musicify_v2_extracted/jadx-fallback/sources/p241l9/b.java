package p241l9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {
    public b() {
            r0 = this;
            r0.<init>()
            return
    }

    public final java.lang.Object a(p150gi.c r19) {
            r18 = this;
            r0 = r19
            boolean r1 = r0 instanceof p241l9.a
            if (r1 == 0) goto L15
            r1 = r0
            l9.a r1 = (p241l9.a) r1
            int r2 = r1.f63455c
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f63455c = r2
            goto L1c
        L15:
            l9.a r1 = new l9.a
            r2 = r18
            r1.<init>(r2, r0)
        L1c:
            java.lang.Object r0 = r1.f63453a
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            int r3 = r1.f63455c
            java.lang.String r4 = "JWT_MAP_ACCESS_TOKEN_TIME_STAMP"
            java.lang.String r5 = "JWT_MAP_ACCESS_TOKEN"
            r6 = 1
            if (r3 == 0) goto L3a
            if (r3 != r6) goto L32
            p020ai.r.b(r0)
            r18 = 0
            goto L1f9
        L32:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3a:
            p020ai.r.b(r0)
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r0 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            s9.c r3 = r0.getMediaApiSharedPreferences$SV_MediaApi_release()
            if (r3 == 0) goto L4a
            java.lang.String r3 = r3.i(r5)
            goto L4b
        L4a:
            r3 = 0
        L4b:
            s9.c r8 = r0.getMediaApiSharedPreferences$SV_MediaApi_release()
            if (r8 == 0) goto L5b
            long r8 = r8.f(r4)
            java.lang.Long r10 = new java.lang.Long
            r10.<init>(r8)
            goto L5c
        L5b:
            r10 = 0
        L5c:
            java.util.concurrent.TimeUnit r8 = java.util.concurrent.TimeUnit.MINUTES
            r11 = 30
            long r13 = r8.toSeconds(r11)
            if (r3 == 0) goto L88
            boolean r9 = Gj.A.Q(r3)
            if (r9 == 0) goto L6d
            goto L88
        L6d:
            if (r10 == 0) goto L88
            long r9 = r10.longValue()
            java.time.Instant r15 = java.time.Instant.now()
            long r15 = r15.toEpochMilli()
            long r15 = r15 - r9
            java.util.concurrent.TimeUnit r9 = java.util.concurrent.TimeUnit.SECONDS
            long r9 = r9.toMillis(r13)
            int r9 = (r15 > r9 ? 1 : (r15 == r9 ? 0 : -1))
            if (r9 < 0) goto L87
            goto L88
        L87:
            return r3
        L88:
            s9.c r3 = r0.getMediaApiSharedPreferences$SV_MediaApi_release()
            java.lang.String r9 = "JWT_MAP_AUTH_TOKEN"
            if (r3 == 0) goto L95
            java.lang.String r3 = r3.i(r9)
            goto L96
        L95:
            r3 = 0
        L96:
            s9.c r10 = r0.getMediaApiSharedPreferences$SV_MediaApi_release()
            java.lang.String r13 = "JWT_MAP_AUTH_TOKEN_TIME_STAMP"
            if (r10 == 0) goto La7
            long r14 = r10.f(r13)
            java.lang.Long r10 = java.lang.Long.valueOf(r14)
            goto La8
        La7:
            r10 = 0
        La8:
            long r11 = r8.toSeconds(r11)
            if (r3 == 0) goto Ld4
            boolean r8 = Gj.A.Q(r3)
            if (r8 == 0) goto Lb5
            goto Ld4
        Lb5:
            if (r10 == 0) goto Ld4
            long r14 = r10.longValue()
            java.time.Instant r8 = java.time.Instant.now()
            long r16 = r8.toEpochMilli()
            long r16 = r16 - r14
            java.util.concurrent.TimeUnit r8 = java.util.concurrent.TimeUnit.SECONDS
            long r14 = r8.toMillis(r11)
            int r8 = (r16 > r14 ? 1 : (r16 == r14 ? 0 : -1))
            if (r8 < 0) goto Ld0
            goto Ld4
        Ld0:
            r18 = 0
            goto L1e6
        Ld4:
            lb.a r3 = Oc.c.h()
            Ck.b0 r3 = r3.a()
            java.lang.Object r3 = r3.f2301a
            android.content.Context r3 = (android.content.Context) r3
            r8 = 2132018868(0x7f1406b4, float:1.9676055E38)
            java.lang.String r3 = r3.getString(r8)
            java.lang.String r8 = "getString(...)"
            kotlin.jvm.internal.l.f(r3, r8)
            lb.a r10 = Oc.c.h()
            Ck.b0 r10 = r10.a()
            java.lang.Object r10 = r10.f2301a
            android.content.Context r10 = (android.content.Context) r10
            r14 = 2132018867(0x7f1406b3, float:1.9676053E38)
            java.lang.String r10 = r10.getString(r14)
            kotlin.jvm.internal.l.f(r10, r8)
            lb.a r14 = Oc.c.h()
            Ck.b0 r14 = r14.a()
            java.lang.Object r14 = r14.f2301a
            android.content.Context r14 = (android.content.Context) r14
            r15 = 2132019099(0x7f14079b, float:1.9676523E38)
            java.lang.String r14 = r14.getString(r15)
            kotlin.jvm.internal.l.f(r14, r8)
            lb.a r15 = Oc.c.h()
            Ck.b0 r15 = r15.a()
            java.lang.Object r15 = r15.f2301a
            android.content.Context r15 = (android.content.Context) r15
            r18 = 0
            r7 = 2132019100(0x7f14079c, float:1.9676525E38)
            java.lang.String r7 = r15.getString(r7)
            kotlin.jvm.internal.l.f(r7, r8)
            lb.a r15 = Oc.c.h()
            Ck.b0 r15 = r15.a()
            java.lang.Object r15 = r15.f2301a
            android.content.Context r15 = (android.content.Context) r15
            r6 = 2132019101(0x7f14079d, float:1.9676527E38)
            java.lang.String r6 = r15.getString(r6)
            kotlin.jvm.internal.l.f(r6, r8)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r14)
            java.lang.String r14 = "BAQQg2Lf9bOAiGyvsy0j+OGCPHFZp8ojjzzkK7UIvdoW/"
            r8.append(r14)
            r8.append(r7)
            r8.append(r6)
            java.lang.String r6 = r8.toString()
            java.lang.String r7 = "EC"
            java.security.KeyFactory r7 = java.security.KeyFactory.getInstance(r7)
            java.security.spec.PKCS8EncodedKeySpec r8 = new java.security.spec.PKCS8EncodedKeySpec
            java.util.Base64$Decoder r14 = java.util.Base64.getDecoder()
            byte[] r6 = r14.decode(r6)
            r8.<init>(r6)
            java.security.PrivateKey r6 = r7.generatePrivate(r8)
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.String r8 = "kid"
            r7.<init>(r8, r10)
            kotlin.Pair r8 = new kotlin.Pair
            java.lang.String r10 = "typ"
            java.lang.String r14 = "JWT"
            r8.<init>(r10, r14)
            kotlin.Pair[] r7 = new kotlin.Pair[]{r7, r8}
            java.util.Map r7 = p042bi.H.s(r7)
            java.time.Instant r8 = java.time.Instant.now()
            java.time.Instant r8 = r8.plusSeconds(r11)
            java.util.Date r8 = java.util.Date.from(r8)
            java.lang.String r10 = "io.jsonwebtoken.impl.DefaultJwtBuilder"
            java.lang.Class r10 = p444vh.a.a(r10)
            java.lang.Object r10 = p444vh.a.b(r10)
            io.jsonwebtoken.JwtBuilder r10 = (io.jsonwebtoken.JwtBuilder) r10
            io.jsonwebtoken.JwtBuilder r7 = r10.setHeader(r7)
            io.jsonwebtoken.JwtBuilder r3 = r7.setIssuer(r3)
            java.util.Date r7 = new java.util.Date
            r7.<init>()
            io.jsonwebtoken.JwtBuilder r3 = r3.setIssuedAt(r7)
            io.jsonwebtoken.JwtBuilder r3 = r3.setExpiration(r8)
            oh.h r7 = p307oh.h.ES256
            io.jsonwebtoken.JwtBuilder r3 = r3.signWith(r6, r7)
            java.lang.String r3 = r3.compact()
            if (r3 == 0) goto L1e6
            boolean r6 = Gj.A.Q(r3)
            if (r6 == 0) goto L1cc
            goto L1e6
        L1cc:
            s9.c r6 = r0.getMediaApiSharedPreferences$SV_MediaApi_release()
            if (r6 == 0) goto L1d5
            r6.b(r9, r3)
        L1d5:
            s9.c r6 = r0.getMediaApiSharedPreferences$SV_MediaApi_release()
            if (r6 == 0) goto L1e6
            java.time.Instant r7 = java.time.Instant.now()
            long r7 = r7.toEpochMilli()
            r6.j(r7, r13)
        L1e6:
            if (r3 != 0) goto L1e9
            return r18
        L1e9:
            w9.a r0 = r0.getMediaApiWithHTTPCache()
            r6 = 1
            r1.f63455c = r6
            bi.y r6 = p042bi.y.f36259a
            java.lang.Object r0 = r0.o(r1, r3, r6)
            if (r0 != r2) goto L1f9
            return r2
        L1f9:
            k9.a r0 = (p222k9.a) r0
            if (r0 == 0) goto L200
            com.apple.android.music.mediaapi.models.Error[] r1 = r0.f62586d
            goto L202
        L200:
            r1 = r18
        L202:
            if (r1 == 0) goto L217
            int r1 = r1.length
            if (r1 != 0) goto L208
            goto L217
        L208:
            com.apple.android.music.mediaapi.models.Error[] r1 = r0.f62586d
            if (r1 == 0) goto L217
            java.lang.Object r1 = p042bi.n.S(r1)
            com.apple.android.music.mediaapi.models.Error r1 = (com.apple.android.music.mediaapi.models.Error) r1
            if (r1 == 0) goto L217
            r1.getTitle()
        L217:
            if (r0 == 0) goto L21c
            java.lang.String r7 = r0.f62583a
            goto L21e
        L21c:
            r7 = r18
        L21e:
            if (r7 == 0) goto L23c
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r0 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            s9.c r1 = r0.getMediaApiSharedPreferences$SV_MediaApi_release()
            if (r1 == 0) goto L22b
            r1.b(r5, r7)
        L22b:
            s9.c r0 = r0.getMediaApiSharedPreferences$SV_MediaApi_release()
            if (r0 == 0) goto L23c
            java.time.Instant r1 = java.time.Instant.now()
            long r1 = r1.toEpochMilli()
            r0.j(r1, r4)
        L23c:
            return r7
    }
}
