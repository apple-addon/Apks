package Xa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.viewmodel.SocialBadgingViewModel f26104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.LinkedHashSet f26105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.LinkedHashMap f26106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p020ai.t f26107d;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends kotlin.jvm.internal.C5267k implements p308oi.a<kotlin.Unit> {
        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r5 = this;
                java.lang.Object r5 = r5.receiver
                Xa.b r5 = (Xa.b) r5
                r5.getClass()
                java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
                r0.<init>()
                java.util.LinkedHashSet r1 = r5.f26105b
                java.util.Iterator r2 = r1.iterator()
            L12:
                boolean r3 = r2.hasNext()
                if (r3 == 0) goto L2e
                java.lang.Object r3 = r2.next()
                java.lang.String r3 = (java.lang.String) r3
                java.util.LinkedHashMap r4 = r5.f26106c
                java.lang.Object r3 = r4.remove(r3)
                java.util.Set r3 = (java.util.Set) r3
                if (r3 == 0) goto L12
                java.util.Collection r3 = (java.util.Collection) r3
                r0.addAll(r3)
                goto L12
            L2e:
                r1.clear()
            L31:
                boolean r1 = r0.isEmpty()
                if (r1 != 0) goto L48
                r1 = 10
                java.util.List r1 = p042bi.v.G0(r0, r1)
                java.util.Collection r1 = (java.util.Collection) r1
                r0.removeAll(r1)
                com.apple.android.music.viewmodel.SocialBadgingViewModel r2 = r5.f26104a
                r2.lookupSocialProfiles(r1)
                goto L31
            L48:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    public b(androidx.lifecycle.C r2, com.apple.android.music.viewmodel.SocialBadgingViewModel r3) {
            r1 = this;
            java.lang.String r0 = "mSocialBadgingViewModel"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f26104a = r3
            java.util.LinkedHashSet r3 = new java.util.LinkedHashSet
            r3.<init>()
            r1.f26105b = r3
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            r1.f26106c = r3
            Xa.a r3 = new Xa.a
            r0 = 0
            r3.<init>(r2, r0, r1)
            ai.t r2 = p020ai.l.b(r3)
            r1.f26107d = r2
            return
    }

    public final void a(com.apple.android.music.mediaapi.models.MediaEntity r3) {
            r2 = this;
            java.lang.String r0 = "entity"
            kotlin.jvm.internal.l.g(r3, r0)
            r3.getTitle()
            java.util.LinkedHashMap r0 = r2.f26106c
            java.lang.String r1 = r3.getId()
            boolean r0 = r0.containsKey(r1)
            if (r0 == 0) goto L2e
            java.util.LinkedHashSet r0 = r2.f26105b
            java.lang.String r1 = r3.getId()
            boolean r0 = r0.add(r1)
            if (r0 == 0) goto L2e
            r3.getTitle()
            ai.t r2 = r2.f26107d
            java.lang.Object r2 = r2.getValue()
            oi.a r2 = (p308oi.a) r2
            r2.invoke()
        L2e:
            return
    }

    public final java.util.List<p020ai.u<java.lang.String, java.lang.String, java.lang.String>> b(com.apple.android.music.mediaapi.models.MediaEntity r11, java.util.Map<java.lang.String, ? extends java.util.List<com.apple.android.music.utils.C4175t0<java.lang.String, com.apple.android.music.mediaapi.models.SocialProfile>>> r12) {
            r10 = this;
            java.lang.String r0 = "entity"
            kotlin.jvm.internal.l.g(r11, r0)
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            java.lang.String r1 = r11.getId()
            Sa.l r2 = new Sa.l
            r3 = 3
            r2.<init>(r3)
            ai.t r2 = p020ai.l.b(r2)
            r3 = 3
            r4 = 0
            r5 = 0
            if (r12 == 0) goto L85
            java.lang.Object r12 = r12.get(r1)
            java.util.List r12 = (java.util.List) r12
            if (r12 == 0) goto L85
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.Iterator r12 = r12.iterator()
            r1 = r4
        L2c:
            boolean r6 = r12.hasNext()
            if (r6 == 0) goto L86
            java.lang.Object r6 = r12.next()
            com.apple.android.music.utils.t0 r6 = (com.apple.android.music.utils.C4175t0) r6
            java.io.Serializable r7 = r6.f51436b
            com.apple.android.music.mediaapi.models.SocialProfile r7 = (com.apple.android.music.mediaapi.models.SocialProfile) r7
            r8 = 1
            if (r7 == 0) goto L78
            java.lang.String r6 = r7.getImageUrl()
            if (r6 == 0) goto L76
            boolean r6 = Gj.A.Q(r6)
            r6 = r6 ^ r8
            if (r6 != r8) goto L76
            java.lang.Object r6 = r2.getValue()
            java.util.List r6 = (java.util.List) r6
            ai.u r8 = new ai.u
            java.lang.String r9 = r7.getImageUrl()
            java.lang.String r7 = r7.getArtworkBGColor()
            r8.<init>(r4, r9, r7)
            r6.add(r8)
            java.lang.Object r6 = r2.getValue()
            java.util.List r6 = (java.util.List) r6
            int r6 = r6.size()
            if (r6 != r3) goto L2c
            java.lang.Object r12 = r2.getValue()
            r4 = r12
            java.util.List r4 = (java.util.List) r4
            goto Lbd
        L76:
            r1 = r7
            goto L2c
        L78:
            F r5 = r6.f51435a
            boolean r6 = r0.add(r5)
            if (r6 == 0) goto L83
            java.util.Objects.toString(r5)
        L83:
            r5 = r8
            goto L2c
        L85:
            r1 = r4
        L86:
            if (r1 == 0) goto Lae
            java.lang.Object r12 = r2.getValue()
            java.util.List r12 = (java.util.List) r12
            int r12 = r12.size()
            if (r12 >= r3) goto Lae
            java.lang.Object r12 = r2.getValue()
            java.util.List r12 = (java.util.List) r12
            ai.u r3 = new ai.u
            java.lang.String r6 = r1.getTitle()
            java.lang.String r7 = r1.getImageUrl()
            java.lang.String r1 = r1.getArtworkBGColor()
            r3.<init>(r6, r7, r1)
            r12.add(r3)
        Lae:
            boolean r12 = r2.isInitialized()
            if (r12 != 0) goto Lb6
            if (r5 == 0) goto Lbd
        Lb6:
            java.lang.Object r12 = r2.getValue()
            r4 = r12
            java.util.List r4 = (java.util.List) r4
        Lbd:
            boolean r12 = r0.isEmpty()
            if (r12 != 0) goto Lcc
            java.util.LinkedHashMap r10 = r10.f26106c
            java.lang.String r12 = r11.getId()
            r10.put(r12, r0)
        Lcc:
            r0.size()
            r11.getTitle()
            return r4
    }
}
