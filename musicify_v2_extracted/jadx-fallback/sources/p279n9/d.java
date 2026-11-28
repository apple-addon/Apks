package p279n9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static p279n9.d f65794d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f65795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.MutableLiveData<p279n9.a> f65796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Uj.C2505d f65797c;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.mediaapi.audioanalysis.AudioAnalysisHolder$fetchAudioAnalysisNoScope$1", f = "AudioAnalysisHolder.kt", l = {94}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f65798a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p279n9.d f65799b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.util.List<java.lang.String> f65800c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p299o9.g f65801d;

        public a(p279n9.d r1, java.util.List<java.lang.String> r2, p299o9.g r3, kotlin.coroutines.Continuation<? super n9.d.a> r4) {
                r0 = this;
                r0.f65799b = r1
                r0.f65800c = r2
                r0.f65801d = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                n9.d$a r3 = new n9.d$a
                java.util.List<java.lang.String> r0 = r2.f65800c
                o9.g r1 = r2.f65801d
                n9.d r2 = r2.f65799b
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                n9.d$a r0 = (n9.d.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f65798a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L28
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                r4.f65798a = r2
                r5 = 0
                n9.d r1 = r4.f65799b
                java.util.List<java.lang.String> r2 = r4.f65800c
                o9.g r3 = r4.f65801d
                java.lang.Object r4 = r1.b(r2, r3, r5, r4)
                if (r4 != r0) goto L28
                return r0
            L28:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    public d() {
            r1 = this;
            r1.<init>()
            java.lang.Class<n9.d> r0 = p279n9.d.class
            java.lang.String r0 = r0.getSimpleName()
            r1.f65795a = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r1.f65796b = r0
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Uj.d r0 = Nj.H.a(r0)
            r1.f65797c = r0
            return
    }

    public static void a(com.apple.android.music.model.CollectionItemView r3) {
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.music.mediaapi.audioanalysis.cache.AudioAnalysisCache r0 = p299o9.d.a()
            o9.a r0 = r0.b()
            java.lang.String r1 = r3.getId()
            if (r1 == 0) goto L18
            o9.f r1 = r0.d(r1)
            goto L19
        L18:
            r1 = 0
        L19:
            if (r1 == 0) goto L28
            java.lang.String r2 = r1.f67107b
            boolean r2 = Gj.A.Q(r2)
            if (r2 == 0) goto L24
            goto L28
        L24:
            r0.c(r1)
            return
        L28:
            r3.getTitle()
            return
    }

    public static com.apple.android.music.mediaapi.models.AudioAnalysis e(java.lang.String r2) {
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.mediaapi.audioanalysis.cache.AudioAnalysisCache r0 = p299o9.d.a()
            o9.a r0 = r0.b()
            o9.f r2 = r0.d(r2)
            if (r2 == 0) goto L27
            gk.r r0 = p474x9.a2.f83369a
            r0.getClass()
            com.apple.android.music.mediaapi.models.AudioAnalysis$Companion r1 = com.apple.android.music.mediaapi.models.AudioAnalysis.Companion
            bk.c r1 = r1.serializer()
            java.lang.String r2 = r2.f67107b
            java.lang.Object r2 = r0.b(r1, r2)
            com.apple.android.music.mediaapi.models.AudioAnalysis r2 = (com.apple.android.music.mediaapi.models.AudioAnalysis) r2
            return r2
        L27:
            r2 = 0
            return r2
    }

    public final java.lang.Object b(java.util.List r6, p299o9.g r7, boolean r8, p150gi.c r9) {
            r5 = this;
            boolean r0 = r9 instanceof p279n9.b
            if (r0 == 0) goto L13
            r0 = r9
            n9.b r0 = (p279n9.b) r0
            int r1 = r0.f65784g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f65784g = r1
            goto L18
        L13:
            n9.b r0 = new n9.b
            r0.<init>(r5, r9)
        L18:
            java.lang.Object r9 = r0.f65782e
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f65784g
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            boolean r5 = r0.f65781d
            java.util.Iterator r6 = r0.f65780c
            o9.g r7 = r0.f65779b
            n9.d r8 = r0.f65778a
            p020ai.r.b(r9)
            r4 = r8
            r8 = r5
            r5 = r4
            goto L52
        L32:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3a:
            p020ai.r.b(r9)
            r9 = r6
            java.util.Collection r9 = (java.util.Collection) r9
            boolean r9 = r9.isEmpty()
            if (r9 != 0) goto L6f
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            r9 = 50
            java.util.ArrayList r6 = p042bi.v.S(r6, r9)
            java.util.Iterator r6 = r6.iterator()
        L52:
            boolean r9 = r6.hasNext()
            if (r9 == 0) goto L6f
            java.lang.Object r9 = r6.next()
            java.util.List r9 = (java.util.List) r9
            r0.f65778a = r5
            r0.f65779b = r7
            r0.f65780c = r6
            r0.f65781d = r8
            r0.f65784g = r3
            java.lang.Object r9 = r5.c(r9, r7, r8, r0)
            if (r9 != r1) goto L52
            return r1
        L6f:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }

    public final java.lang.Object c(java.util.List r23, p299o9.g r24, boolean r25, p150gi.c r26) {
            r22 = this;
            r0 = r22
            r1 = r24
            r2 = r25
            r3 = r26
            boolean r4 = r3 instanceof p279n9.c
            if (r4 == 0) goto L1c
            r4 = r3
            n9.c r4 = (p279n9.c) r4
            int r5 = r4.f65793j
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f65793j = r5
        L1a:
            r10 = r4
            goto L22
        L1c:
            n9.c r4 = new n9.c
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r10.f65791g
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r10.f65793j
            r11 = 1
            r6 = 2
            java.lang.String r12 = "audio-analysis"
            if (r5 == 0) goto L66
            if (r5 == r11) goto L50
            if (r5 != r6) goto L48
            boolean r0 = r10.f65790f
            java.util.ArrayList r1 = r10.f65789e
            java.util.ArrayList r2 = r10.f65788d
            o9.a r4 = r10.f65787c
            o9.g r5 = r10.f65786b
            n9.d r6 = r10.f65785a
            p020ai.r.b(r3)
            r14 = r1
            r13 = r2
            r1 = r5
            r2 = r0
            r0 = r6
            goto L165
        L48:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L50:
            boolean r0 = r10.f65790f
            java.util.ArrayList r1 = r10.f65789e
            java.util.ArrayList r2 = r10.f65788d
            o9.a r4 = r10.f65787c
            o9.g r5 = r10.f65786b
            n9.d r6 = r10.f65785a
            p020ai.r.b(r3)
            r14 = r1
            r13 = r2
            r1 = r5
            r2 = r0
            r0 = r6
            goto L137
        L66:
            p020ai.r.b(r3)
            java.util.Objects.toString(r23)
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r3 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            w9.a r5 = r3.getMediaApi()
            com.apple.android.music.mediaapi.audioanalysis.cache.AudioAnalysisCache r3 = p299o9.d.a()
            o9.a r3 = r3.b()
            java.lang.Thread r7 = java.lang.Thread.currentThread()
            android.os.Looper r8 = android.os.Looper.getMainLooper()
            java.lang.Thread r8 = r8.getThread()
            if (r7 == r8) goto L254
            java.lang.Thread r7 = java.lang.Thread.currentThread()
            java.util.Objects.toString(r7)
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            r7 = r23
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.ArrayList r14 = p042bi.v.Z(r7)
            if (r2 != 0) goto Lc0
            java.util.Iterator r7 = r14.iterator()
        La2:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto Lc3
            java.lang.Object r8 = r7.next()
            java.lang.String r8 = (java.lang.String) r8
            java.lang.String r9 = "0"
            boolean r9 = kotlin.jvm.internal.l.c(r8, r9)
            if (r9 != 0) goto La2
            com.apple.android.music.mediaapi.models.AudioAnalysis r9 = e(r8)
            if (r9 != 0) goto La2
            r13.add(r8)
            goto La2
        Lc0:
            r13.addAll(r14)
        Lc3:
            boolean r7 = r14.isEmpty()
            androidx.lifecycle.MutableLiveData<n9.a> r8 = r0.f65796b
            if (r7 == 0) goto Ld8
            n9.a r0 = new n9.a
            n9.a$a r1 = p279n9.a.EnumC0777a.ERROR
            r0.<init>(r1)
            r8.postValue(r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        Ld8:
            boolean r7 = r13.isEmpty()
            if (r7 == 0) goto Lf1
            n9.a r0 = new n9.a
            java.lang.Object r1 = p042bi.v.b0(r14)
            java.lang.String r1 = (java.lang.String) r1
            n9.a$a r1 = p279n9.a.EnumC0777a.COMPLETE
            r0.<init>(r1)
            r8.postValue(r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        Lf1:
            int r7 = r14.size()
            java.lang.String r8 = "loudnessCurve,fades"
            java.lang.String r9 = "extend"
            java.lang.String r15 = "include"
            if (r7 != r11) goto L13a
            int r7 = r13.size()
            if (r7 != r11) goto L13a
            java.lang.Object r6 = p042bi.v.b0(r13)
            r7 = r6
            java.lang.String r7 = (java.lang.String) r7
            kotlin.Pair r6 = new kotlin.Pair
            r6.<init>(r15, r12)
            kotlin.Pair r15 = new kotlin.Pair
            r15.<init>(r9, r8)
            kotlin.Pair[] r6 = new kotlin.Pair[]{r6, r15}
            java.util.Map r9 = p042bi.H.s(r6)
            r10.f65785a = r0
            r10.f65786b = r1
            r10.f65787c = r3
            r10.f65788d = r13
            r10.f65789e = r14
            r10.f65790f = r2
            r10.f65793j = r11
            java.lang.String r6 = "songs"
            java.lang.String r8 = "audio-analysis"
            java.lang.Object r5 = r5.f(r6, r7, r8, r9, r10)
            if (r5 != r4) goto L135
            goto L162
        L135:
            r4 = r3
            r3 = r5
        L137:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r3 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r3
            goto L167
        L13a:
            kotlin.Pair r7 = new kotlin.Pair
            r7.<init>(r15, r12)
            kotlin.Pair r15 = new kotlin.Pair
            r15.<init>(r9, r8)
            kotlin.Pair[] r7 = new kotlin.Pair[]{r7, r15}
            java.util.Map r7 = p042bi.H.s(r7)
            r10.f65785a = r0
            r10.f65786b = r1
            r10.f65787c = r3
            r10.f65788d = r13
            r10.f65789e = r14
            r10.f65790f = r2
            r10.f65793j = r6
            java.lang.String r6 = "songs"
            java.lang.Object r5 = r5.H(r6, r13, r7, r10)
            if (r5 != r4) goto L163
        L162:
            return r4
        L163:
            r4 = r3
            r3 = r5
        L165:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r3 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r3
        L167:
            if (r3 == 0) goto L16e
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r3.getData()
            goto L16f
        L16e:
            r3 = 0
        L16f:
            java.lang.String r6 = r0.f65795a
            r13.size()
            if (r3 == 0) goto L17c
            int r6 = r3.length
            java.lang.Integer r7 = new java.lang.Integer
            r7.<init>(r6)
        L17c:
            java.lang.Thread r6 = java.lang.Thread.currentThread()
            r6.getName()
            if (r3 == 0) goto L251
            int r6 = r3.length
            r7 = 0
            r8 = r7
        L188:
            if (r8 >= r6) goto L251
            r9 = r3[r8]
            int r10 = r14.size()
            if (r10 <= r11) goto L1bf
            java.util.Map r9 = r9.getRelationships()
            if (r9 == 0) goto L19f
            java.lang.Object r9 = r9.get(r12)
            com.apple.android.music.mediaapi.models.internals.Relationship r9 = (com.apple.android.music.mediaapi.models.internals.Relationship) r9
            goto L1a0
        L19f:
            r9 = 0
        L1a0:
            if (r9 == 0) goto L1a7
            com.apple.android.music.mediaapi.models.MediaEntity[] r10 = r9.getEntities()
            goto L1a8
        L1a7:
            r10 = 0
        L1a8:
            if (r10 == 0) goto L1bd
            int r10 = r10.length
            if (r10 != 0) goto L1ae
            goto L1bd
        L1ae:
            if (r9 == 0) goto L1b9
            com.apple.android.music.mediaapi.models.MediaEntity[] r9 = r9.getEntities()
            if (r9 == 0) goto L1b9
            r9 = r9[r7]
            goto L1ba
        L1b9:
            r9 = 0
        L1ba:
            com.apple.android.music.mediaapi.models.AudioAnalysis r9 = (com.apple.android.music.mediaapi.models.AudioAnalysis) r9
            goto L1c1
        L1bd:
            r9 = 0
            goto L1c1
        L1bf:
            com.apple.android.music.mediaapi.models.AudioAnalysis r9 = (com.apple.android.music.mediaapi.models.AudioAnalysis) r9
        L1c1:
            if (r9 == 0) goto L24a
            gk.r r10 = p474x9.a2.f83369a
            r10.getClass()
            com.apple.android.music.mediaapi.models.AudioAnalysis$Companion r13 = com.apple.android.music.mediaapi.models.AudioAnalysis.Companion
            bk.c r13 = r13.serializer()
            java.lang.String r17 = r10.d(r13, r9)
            java.lang.String r10 = r9.getId()
            if (r10 == 0) goto L24d
            boolean r10 = Gj.A.Q(r10)
            if (r10 == 0) goto L1e0
            goto L24d
        L1e0:
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fades r10 = r9.getFades()
            if (r10 == 0) goto L1eb
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fade r13 = r10.getFadeIn()
            goto L1ec
        L1eb:
            r13 = 0
        L1ec:
            if (r13 == 0) goto L1f8
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fade r10 = r10.getFadeOut()
            if (r10 != 0) goto L1f5
            goto L1f8
        L1f5:
            r21 = r11
            goto L1fa
        L1f8:
            r21 = r7
        L1fa:
            int r10 = r1.ordinal()
            if (r2 == 0) goto L21a
            java.lang.String r13 = r9.getId()
            kotlin.jvm.internal.l.d(r13)
            o9.f r13 = r4.d(r13)
            if (r13 == 0) goto L215
            java.lang.Integer r15 = new java.lang.Integer
            int r5 = r13.f67108c
            r15.<init>(r5)
            goto L216
        L215:
            r15 = 0
        L216:
            if (r15 == 0) goto L21a
            int r10 = r13.f67108c
        L21a:
            r18 = r10
            o9.f r15 = new o9.f
            java.lang.String r16 = r9.getId()
            kotlin.jvm.internal.l.d(r16)
            long r19 = java.lang.System.currentTimeMillis()
            r15.<init>(r16, r17, r18, r19, r21)
            o9.f[] r5 = new p299o9.f[]{r15}
            r4.a(r5)
            androidx.lifecycle.MutableLiveData<n9.a> r5 = r0.f65796b
            n9.a r10 = new n9.a
            java.lang.String r13 = r9.getId()
            kotlin.jvm.internal.l.d(r13)
            n9.a$a r13 = p279n9.a.EnumC0777a.COMPLETE
            r10.<init>(r13)
            r5.postValue(r10)
            r9.getId()
            goto L24d
        L24a:
            java.util.Objects.toString(r9)
        L24d:
            int r8 = r8 + 1
            goto L188
        L251:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L254:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "This cannot run in the UI Thread"
            r0.<init>(r1)
            throw r0
    }

    public final void d(java.util.List<java.lang.String> r4, p299o9.g r5) {
            r3 = this;
            java.lang.String r0 = "idsList"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "source"
            kotlin.jvm.internal.l.g(r5, r0)
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            n9.d$a r1 = new n9.d$a
            r2 = 0
            r1.<init>(r3, r4, r5, r2)
            r4 = 2
            Uj.d r3 = r3.f65797c
            Nj.C1699g.c(r3, r0, r2, r1, r4)
            return
    }
}
