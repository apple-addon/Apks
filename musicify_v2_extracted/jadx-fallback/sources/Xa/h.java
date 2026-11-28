package Xa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class h extends Xa.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Xa.h.a f26124a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Uj.C2505d f26125b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Nj.J0 f26126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Nj.J0 f26127d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Hh.f f26128e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: Xa.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0271a extends p108ei.a implements Nj.D {
            @Override // Nj.D
            public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                    r0 = this;
                    Xa.h$a r0 = Xa.h.f26124a
                    return
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.social.SocialHelperExt$Companion$updateProfile$2", f = "SocialHelperExt.kt", l = {47, 53}, m = "invokeSuspend")
        public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f26129a;

            /* JADX INFO: renamed from: Xa.h$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0272a<T> implements Dh.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final Xa.h.a.b.C0272a<T> f26130a = null;

                static {
                        Xa.h$a$b$a r0 = new Xa.h$a$b$a
                        r0.<init>()
                        Xa.h.a.b.C0272a.f26130a = r0
                        return
                }

                @Override // Dh.e
                public final void accept(java.lang.Object r1) {
                        r0 = this;
                        com.apple.android.music.model.social.SocialBadgeResponse r1 = (com.apple.android.music.model.social.SocialBadgeResponse) r1
                        java.lang.String r0 = "it"
                        kotlin.jvm.internal.l.g(r1, r0)
                        return
                }
            }

            /* JADX INFO: renamed from: Xa.h$a$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0273b<T> implements Dh.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final Xa.h.a.b.C0273b<T> f26131a = null;

                static {
                        Xa.h$a$b$b r0 = new Xa.h$a$b$b
                        r0.<init>()
                        Xa.h.a.b.C0273b.f26131a = r0
                        return
                }

                @Override // Dh.e
                public final void accept(java.lang.Object r1) {
                        r0 = this;
                        java.lang.Throwable r1 = (java.lang.Throwable) r1
                        java.lang.String r0 = "e"
                        kotlin.jvm.internal.l.g(r1, r0)
                        Xa.h$a r0 = Xa.h.f26124a
                        return
                }
            }

            public b() {
                    r0 = this;
                    r0 = 0
                    throw r0
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    Xa.h$a$b r0 = new Xa.h$a$b
                    r1 = 2
                    r0.<init>(r1, r2)
                    return r0
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    Xa.h$a$b r0 = (Xa.h.a.b) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                    r6 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r6.f26129a
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1c
                    if (r1 == r3) goto L18
                    if (r1 != r2) goto L10
                    p020ai.r.b(r7)
                    goto L5e
                L10:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L18:
                    p020ai.r.b(r7)
                    goto L37
                L1c:
                    p020ai.r.b(r7)
                    D1.v.e()
                    lb.b r7 = D1.v.e()
                    com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r7 = r7.a()
                    long r4 = r7.dsid()
                    r6.f26129a = r3
                    java.lang.Object r7 = p516zb.q.a(r4, r6)
                    if (r7 != r0) goto L37
                    goto L5d
                L37:
                    com.apple.android.music.storeapi.model.UserProfile r7 = (com.apple.android.music.storeapi.model.UserProfile) r7
                    Xa.q.a(r7)
                    if (r7 == 0) goto L78
                    boolean r7 = r7.isOnBoarded()
                    if (r7 != r3) goto L78
                    Hh.f r7 = Xa.h.f26128e
                    if (r7 == 0) goto L4b
                    Eh.b.a(r7)
                L4b:
                    ja.T0 r7 = p202ja.T0.f60558a
                    r6.f26129a = r2
                    ja.E0 r7 = p202ja.T0.e()
                    java.lang.Boolean r1 = java.lang.Boolean.TRUE
                    O2.e$a<java.lang.Boolean> r2 = p202ja.T0.f60569m
                    java.lang.Object r7 = r7.e(r2, r1, r6)
                    if (r7 != r0) goto L5e
                L5d:
                    return r0
                L5e:
                    java.lang.Boolean r7 = (java.lang.Boolean) r7
                    boolean r6 = r7.booleanValue()
                    kb.v r7 = new kb.v
                    r7.<init>(r6)
                    Mh.a r6 = new Mh.a
                    r6.<init>(r7)
                    Xa.h$a$b$a<T> r7 = Xa.h.a.b.C0272a.f26130a
                    Xa.h$a$b$b<T> r0 = Xa.h.a.b.C0273b.f26131a
                    Hh.f r6 = r6.j(r7, r0)
                    Xa.h.f26128e = r6
                L78:
                    r6 = 0
                    Xa.h.f26126c = r6
                    kotlin.Unit r6 = kotlin.Unit.f62964a
                    return r6
            }
        }

        public static void c() {
                Nj.J0 r0 = Xa.h.f26126c
                r1 = 0
                if (r0 == 0) goto L8
                r0.a(r1)
            L8:
                Uj.d r0 = Xa.h.f26125b
                Nj.D$a r2 = Nj.D.a.f13561a
                Xa.h$a$a r3 = new Xa.h$a$a
                r3.<init>(r2)
                Xa.h$a$b r2 = new Xa.h$a$b
                r4 = 2
                r2.<init>(r4, r1)
                Nj.J0 r0 = Nj.C1699g.c(r0, r3, r1, r2, r4)
                Xa.h.f26126c = r0
                return
        }

        public final java.io.Serializable a(java.util.List r6, p150gi.c r7) {
                r5 = this;
                r0 = 1
                boolean r1 = r7 instanceof Xa.d
                if (r1 == 0) goto L14
                r1 = r7
                Xa.d r1 = (Xa.d) r1
                int r2 = r1.f26110c
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L14
                int r2 = r2 - r3
                r1.f26110c = r2
                goto L19
            L14:
                Xa.d r1 = new Xa.d
                r1.<init>(r5, r7)
            L19:
                java.lang.Object r5 = r1.f26108a
                fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r1.f26110c
                if (r2 == 0) goto L2f
                if (r2 != r0) goto L27
                p020ai.r.b(r5)
                goto L5b
            L27:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L2f:
                p020ai.r.b(r5)
                Xa.h$a r5 = Xa.h.f26124a
                r6.size()
                r1.f26110c = r0
                r6.size()
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r5 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
                w9.a r5 = r5.getMediaApi()
                lb.b r2 = D1.v.e()
                com.apple.android.music.storeapi.stores.ConfigurationStore r2 = r2.d()
                java.lang.String r2 = r2.storeFrontLanguageOrDefault()
                java.lang.Iterable r6 = (java.lang.Iterable) r6
                java.util.Set r6 = p042bi.v.R0(r6)
                java.lang.Object r5 = r5.i(r6, r2, r1)
                if (r5 != r7) goto L5b
                return r7
            L5b:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r5
                if (r5 == 0) goto Lb8
                com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r5.getData()
                if (r5 == 0) goto Lb8
                java.util.ArrayList r6 = new java.util.ArrayList
                r6.<init>()
                int r7 = r5.length
                r1 = 0
            L6c:
                if (r1 >= r7) goto L7b
                r2 = r5[r1]
                java.lang.String r3 = r2.getId()
                if (r3 == 0) goto L79
                r6.add(r2)
            L79:
                int r1 = r1 + r0
                goto L6c
            L7b:
                r5 = 10
                int r5 = p042bi.p.A(r6, r5)
                int r5 = p042bi.G.n(r5)
                r7 = 16
                if (r5 >= r7) goto L8a
                r5 = r7
            L8a:
                java.util.LinkedHashMap r7 = new java.util.LinkedHashMap
                r7.<init>(r5)
                java.util.Iterator r5 = r6.iterator()
            L93:
                boolean r6 = r5.hasNext()
                if (r6 == 0) goto Lb7
                java.lang.Object r6 = r5.next()
                com.apple.android.music.mediaapi.models.MediaEntity r6 = (com.apple.android.music.mediaapi.models.MediaEntity) r6
                java.lang.String r0 = r6.getId()
                kotlin.jvm.internal.l.d(r0)
                kotlin.Pair r1 = new kotlin.Pair
                r1.<init>(r0, r6)
                java.lang.Object r6 = r1.getFirst()
                java.lang.Object r0 = r1.getSecond()
                r7.put(r6, r0)
                goto L93
            Lb7:
                return r7
            Lb8:
                bi.y r5 = p042bi.y.f36259a
                return r5
        }

        public final java.io.Serializable b(java.util.ArrayList r6, p150gi.c r7) {
                r5 = this;
                r0 = 1
                boolean r1 = r7 instanceof Xa.e
                if (r1 == 0) goto L14
                r1 = r7
                Xa.e r1 = (Xa.e) r1
                int r2 = r1.f26113c
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L14
                int r2 = r2 - r3
                r1.f26113c = r2
                goto L19
            L14:
                Xa.e r1 = new Xa.e
                r1.<init>(r5, r7)
            L19:
                java.lang.Object r5 = r1.f26111a
                fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r1.f26113c
                if (r2 == 0) goto L2f
                if (r2 != r0) goto L27
                p020ai.r.b(r5)
                goto L59
            L27:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L2f:
                p020ai.r.b(r5)
                Xa.h$a r5 = Xa.h.f26124a
                r6.size()
                r1.f26113c = r0
                r6.size()
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r5 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
                w9.a r5 = r5.getMediaApi()
                lb.b r2 = D1.v.e()
                com.apple.android.music.storeapi.stores.ConfigurationStore r2 = r2.d()
                java.lang.String r2 = r2.storeFrontLanguageOrDefault()
                java.util.Set r6 = p042bi.v.R0(r6)
                java.lang.Object r5 = r5.i(r6, r2, r1)
                if (r5 != r7) goto L59
                return r7
            L59:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r5
                if (r5 == 0) goto Ld2
                com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r5.getData()
                if (r5 == 0) goto Ld2
                java.util.ArrayList r6 = new java.util.ArrayList
                r6.<init>()
                int r7 = r5.length
                r1 = 0
            L6a:
                r2 = 0
                if (r1 >= r7) goto L86
                r3 = r5[r1]
                java.lang.String r4 = r3.getId()
                if (r4 == 0) goto L84
                com.apple.android.music.mediaapi.models.internals.Attributes r4 = r3.getAttributes()
                if (r4 == 0) goto L7f
                com.apple.android.music.mediaapi.models.internals.Artwork r2 = r4.getArtwork()
            L7f:
                if (r2 == 0) goto L84
                r6.add(r3)
            L84:
                int r1 = r1 + r0
                goto L6a
            L86:
                r5 = 10
                int r5 = p042bi.p.A(r6, r5)
                int r5 = p042bi.G.n(r5)
                r7 = 16
                if (r5 >= r7) goto L95
                r5 = r7
            L95:
                java.util.LinkedHashMap r7 = new java.util.LinkedHashMap
                r7.<init>(r5)
                java.util.Iterator r5 = r6.iterator()
            L9e:
                boolean r6 = r5.hasNext()
                if (r6 == 0) goto Ld1
                java.lang.Object r6 = r5.next()
                com.apple.android.music.mediaapi.models.MediaEntity r6 = (com.apple.android.music.mediaapi.models.MediaEntity) r6
                java.lang.String r0 = r6.getId()
                kotlin.jvm.internal.l.d(r0)
                com.apple.android.music.mediaapi.models.internals.Attributes r6 = r6.getAttributes()
                if (r6 == 0) goto Lbc
                com.apple.android.music.mediaapi.models.internals.Artwork r6 = r6.getArtwork()
                goto Lbd
            Lbc:
                r6 = r2
            Lbd:
                kotlin.jvm.internal.l.d(r6)
                kotlin.Pair r1 = new kotlin.Pair
                r1.<init>(r0, r6)
                java.lang.Object r6 = r1.getFirst()
                java.lang.Object r0 = r1.getSecond()
                r7.put(r6, r0)
                goto L9e
            Ld1:
                return r7
            Ld2:
                bi.y r5 = p042bi.y.f36259a
                return r5
        }
    }

    static {
            Xa.h$a r0 = new Xa.h$a
            r0.<init>()
            Xa.h.f26124a = r0
            Nj.L0 r0 = Gj.p.c()
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            ei.e r0 = ei.e.a.C0675a.c(r0, r1)
            Uj.d r0 = Nj.H.a(r0)
            Xa.h.f26125b = r0
            return
    }
}
