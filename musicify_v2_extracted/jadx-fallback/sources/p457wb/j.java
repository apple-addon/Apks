package p457wb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class j implements p476xb.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f82262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f82263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f82264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f82265d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f82266e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends xb.d.b {
        @Override // xb.d.b
        public final java.util.List<p457wb.j> a(com.apple.android.music.storeapi.modelprivate.Response r10) {
                r9 = this;
                bi.x r9 = p042bi.x.f36258a
                com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse$Companion r0 = com.apple.android.music.storeapi.model.responses.p000private.DeviceLinkResultResponse.Companion     // Catch: java.lang.Exception -> Ld1
                com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse r0 = r0.fromResponse(r10)     // Catch: java.lang.Exception -> Ld1
                if (r0 != 0) goto Lc
                goto Ld1
            Lc:
                com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse$Results r0 = r0.getResults()
                if (r0 == 0) goto Ld1
                com.apple.android.music.storeapi.model.responses.private.DeviceLinkResultResponse$User r0 = r0.getUser()
                if (r0 != 0) goto L1a
                goto Ld1
            L1a:
                java.lang.String r1 = r0.getDsId()
                if (r1 == 0) goto Ld1
                java.lang.Long r1 = Gj.v.r(r1)
                if (r1 == 0) goto Ld1
                long r3 = r1.longValue()
                java.lang.String r5 = r0.getAppleId()
                if (r5 != 0) goto L32
                goto Ld1
            L32:
                r1 = 0
                int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                if (r1 == 0) goto Ld1
                int r1 = r5.length()
                if (r1 != 0) goto L40
                goto Ld1
            L40:
                com.apple.android.music.storeapi.modelprivate.Headers r9 = r10.getHeaders()
                java.util.Iterator r9 = r9.iterator()
            L48:
                boolean r1 = r9.hasNext()
                r2 = 1
                r6 = 0
                if (r1 == 0) goto L66
                java.lang.Object r1 = r9.next()
                r7 = r1
                kotlin.Pair r7 = (kotlin.Pair) r7
                java.lang.Object r7 = r7.getFirst()
                java.lang.String r7 = (java.lang.String) r7
                java.lang.String r8 = "X-Set-Apple-Store-Front"
                boolean r7 = Gj.w.y(r7, r8, r2)
                if (r7 == 0) goto L48
                goto L67
            L66:
                r1 = r6
            L67:
                kotlin.Pair r1 = (kotlin.Pair) r1
                if (r1 == 0) goto L70
                java.lang.Object r9 = r1.getSecond()
                goto L71
            L70:
                r9 = r6
            L71:
                boolean r1 = r9 instanceof java.lang.String
                if (r1 == 0) goto L78
                java.lang.String r9 = (java.lang.String) r9
                goto L79
            L78:
                r9 = r6
            L79:
                if (r9 != 0) goto Lb3
                com.apple.android.music.storeapi.modelprivate.Headers r9 = r10.getHeaders()
                java.util.Iterator r9 = r9.iterator()
            L83:
                boolean r10 = r9.hasNext()
                if (r10 == 0) goto L9f
                java.lang.Object r10 = r9.next()
                r1 = r10
                kotlin.Pair r1 = (kotlin.Pair) r1
                java.lang.Object r1 = r1.getFirst()
                java.lang.String r1 = (java.lang.String) r1
                java.lang.String r7 = "X-Apple-Request-Store-Front"
                boolean r1 = Gj.w.y(r1, r7, r2)
                if (r1 == 0) goto L83
                goto La0
            L9f:
                r10 = r6
            La0:
                kotlin.Pair r10 = (kotlin.Pair) r10
                if (r10 == 0) goto La9
                java.lang.Object r9 = r10.getSecond()
                goto Laa
            La9:
                r9 = r6
            Laa:
                boolean r10 = r9 instanceof java.lang.String
                if (r10 == 0) goto Lb1
                r6 = r9
                java.lang.String r6 = (java.lang.String) r6
            Lb1:
                r8 = r6
                goto Lb4
            Lb3:
                r8 = r9
            Lb4:
                wb.j r2 = new wb.j
                java.lang.String r9 = r0.getFirstName()
                java.lang.String r10 = ""
                if (r9 != 0) goto Lc0
                r6 = r10
                goto Lc1
            Lc0:
                r6 = r9
            Lc1:
                java.lang.String r9 = r0.getLastName()
                if (r9 != 0) goto Lc9
                r7 = r10
                goto Lca
            Lc9:
                r7 = r9
            Lca:
                r2.<init>(r3, r5, r6, r7, r8)
                java.util.List r9 = Bd.c.l(r2)
            Ld1:
                return r9
        }
    }

    public j(long r1, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6) {
            r0 = this;
            r0.<init>()
            r0.f82262a = r1
            r0.f82263b = r3
            r0.f82264c = r4
            r0.f82265d = r5
            r0.f82266e = r6
            return
    }

    @Override // p476xb.d
    public final java.lang.Object a(p476xb.a r3, p150gi.c r4) {
            r2 = this;
            com.apple.android.music.storeapi.model.Account r3 = new com.apple.android.music.storeapi.model.Account
            r3.<init>()
            long r0 = r2.f82262a
            r3.setDsid(r0)
            java.lang.String r4 = r2.f82263b
            r3.setId(r4)
            java.lang.String r4 = r2.f82264c
            r3.setFirstName(r4)
            java.lang.String r4 = r2.f82265d
            r3.setLastName(r4)
            java.lang.String r2 = r2.f82266e
            if (r2 != 0) goto L1f
            java.lang.String r2 = ""
        L1f:
            r3.setStoreFront(r2)
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.Long r2 = new java.lang.Long
            r2.<init>(r0)
            r3.setLastSigninTimestamp(r2)
            lb.b r2 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r2 = r2.a()
            r2.addAccount(r3)
            xb.d$a r2 = xb.d.a.Success
            return r2
    }

    @Override // p476xb.d
    public final xb.d.c type() {
            r0 = this;
            xb.d$c r0 = xb.d.c.DeviceLinkCreateAccount
            return r0
    }
}
