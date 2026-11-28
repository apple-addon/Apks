package com.apple.android.music.navigation.deeplink;

/* JADX INFO: renamed from: com.apple.android.music.navigation.deeplink.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.navigation.deeplink.DeepLinkHandler$handleUri$1", f = "DeepLinkHandler.kt", l = {57, 69}, m = "invokeSuspend")
public final class C3838g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f45614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f45615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ android.net.Uri f45616c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.ActivityC2871t f45617d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f45618e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ android.os.Bundle f45619f;

    public C3838g(android.net.Uri r1, androidx.fragment.app.ActivityC2871t r2, boolean r3, android.os.Bundle r4, kotlin.coroutines.Continuation<? super com.apple.android.music.navigation.deeplink.C3838g> r5) {
            r0 = this;
            r0.f45616c = r1
            r0.f45617d = r2
            r0.f45618e = r3
            r0.f45619f = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            com.apple.android.music.navigation.deeplink.g r0 = new com.apple.android.music.navigation.deeplink.g
            boolean r3 = r6.f45618e
            android.os.Bundle r4 = r6.f45619f
            android.net.Uri r1 = r6.f45616c
            androidx.fragment.app.t r2 = r6.f45617d
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.navigation.deeplink.g r0 = (com.apple.android.music.navigation.deeplink.C3838g) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r30) {
            r29 = this;
            r0 = r29
            r1 = 1
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            int r3 = r0.f45615b
            androidx.fragment.app.t r4 = r0.f45617d
            r5 = 2
            java.lang.String r8 = "adamId"
            java.lang.String r9 = "url"
            java.lang.String r10 = "true"
            java.lang.String r12 = "p"
            if (r3 == 0) goto L33
            if (r3 == r1) goto L29
            if (r3 != r5) goto L21
            boolean r2 = r0.f45614a
            p020ai.r.b(r30)
            r1 = r30
            goto L242
        L21:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L29:
            boolean r3 = r0.f45614a
            p020ai.r.b(r30)
            r1 = r30
            r14 = r3
            goto Lad
        L33:
            p020ai.r.b(r30)
            com.apple.android.music.navigation.deeplink.e r3 = com.apple.android.music.navigation.deeplink.C3836e.f45607a
            r3.getClass()
            android.net.Uri r13 = r0.f45616c
            java.lang.String r14 = r13.getScheme()
            java.lang.String r15 = "apple-music"
            boolean r14 = kotlin.jvm.internal.l.c(r14, r15)
            java.lang.String r5 = "apple-musics"
            if (r14 != 0) goto L58
            java.lang.String r14 = r13.getScheme()
            boolean r14 = kotlin.jvm.internal.l.c(r14, r5)
            if (r14 == 0) goto L56
            goto L58
        L56:
            r14 = 0
            goto L59
        L58:
            r14 = r1
        L59:
            java.lang.String r6 = r13.getScheme()
            if (r6 == 0) goto La0
            int r11 = r6.hashCode()
            r7 = -2074860351(0xffffffff845424c1, float:-2.4937357E-36)
            java.lang.String r1 = "build(...)"
            if (r11 == r7) goto L88
            r5 = 764353010(0x2d8f19f2, float:1.626874E-11)
            if (r11 == r5) goto L70
            goto La0
        L70:
            boolean r5 = r6.equals(r15)
            if (r5 == 0) goto La0
            android.net.Uri$Builder r5 = r13.buildUpon()
            java.lang.String r6 = "http"
            android.net.Uri$Builder r5 = r5.scheme(r6)
            android.net.Uri r13 = r5.build()
            kotlin.jvm.internal.l.f(r13, r1)
            goto La0
        L88:
            boolean r5 = r6.equals(r5)
            if (r5 != 0) goto L8f
            goto La0
        L8f:
            android.net.Uri$Builder r5 = r13.buildUpon()
            java.lang.String r6 = "https"
            android.net.Uri$Builder r5 = r5.scheme(r6)
            android.net.Uri r13 = r5.build()
            kotlin.jvm.internal.l.f(r13, r1)
        La0:
            r0.f45614a = r14
            r1 = 1
            r0.f45615b = r1
            java.lang.Comparable r1 = com.apple.android.music.navigation.deeplink.C3836e.b(r3, r13, r4, r0)
            if (r1 != r2) goto Lad
            goto L240
        Lad:
            android.net.Uri r1 = (android.net.Uri) r1
            if (r1 != 0) goto Lb4
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        Lb4:
            com.apple.android.music.navigation.deeplink.e r3 = com.apple.android.music.navigation.deeplink.C3836e.f45607a
            r3.getClass()
            boolean r5 = com.apple.android.music.utils.C4153i.v(r4)
            if (r5 == 0) goto Ld1
            java.lang.String r5 = r1.getQueryParameter(r12)
            java.lang.String r6 = "redeem"
            boolean r5 = r6.equalsIgnoreCase(r5)
            if (r5 == 0) goto Ld1
            com.apple.android.music.navigation.deeplink.C3836e.d(r1, r4)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        Ld1:
            java.lang.String r5 = r1.getScheme()
            java.lang.String r6 = "musicsdk"
            boolean r5 = kotlin.jvm.internal.l.c(r5, r6)
            if (r5 == 0) goto L235
            com.apple.android.music.navigation.deeplink.A r2 = com.apple.android.music.navigation.deeplink.A.f45557a
            r2.getClass()
            com.apple.android.music.navigation.deeplink.A$a r2 = com.apple.android.music.navigation.deeplink.A.f45558b
            if (r2 == 0) goto Leb
            r1.toString()
            goto L232
        Leb:
            com.apple.android.music.navigation.deeplink.A$a r11 = new com.apple.android.music.navigation.deeplink.A$a
            java.util.Objects.toString(r1)
            java.util.List r2 = r1.getPathSegments()
            java.lang.String r3 = "getPathSegments(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        Lff:
            boolean r3 = r2.hasNext()
            java.lang.String r5 = "authenticate-v"
            if (r3 == 0) goto L119
            java.lang.Object r3 = r2.next()
            r7 = r3
            java.lang.String r7 = (java.lang.String) r7
            kotlin.jvm.internal.l.d(r7)
            r12 = 0
            boolean r7 = Gj.A.F(r7, r5, r12)
            if (r7 == 0) goto Lff
            goto L11a
        L119:
            r3 = 0
        L11a:
            java.lang.String r3 = (java.lang.String) r3
            if (r3 == 0) goto L123
            java.lang.String r2 = Gj.A.e0(r3, r5)
            goto L124
        L123:
            r2 = 0
        L124:
            if (r2 == 0) goto L12b
            java.lang.Integer r2 = Gj.v.q(r2)
            goto L12c
        L12b:
            r2 = 0
        L12c:
            if (r2 == 0) goto L134
            int r2 = r2.intValue()
            r12 = r2
            goto L135
        L134:
            r12 = 0
        L135:
            java.lang.String r2 = "appPackage"
            java.lang.String r13 = r1.getQueryParameter(r2)
            java.lang.String r2 = "devToken"
            java.lang.String r14 = r1.getQueryParameter(r2)
            java.lang.String r2 = "appName"
            java.lang.String r15 = r1.getQueryParameter(r2)
            boolean r0 = r0.f45618e
            r16 = r0
            r11.<init>(r12, r13, r14, r15, r16)
            com.apple.android.music.navigation.deeplink.A.f45558b = r11
            r1.toString()
            r0 = 3
            if (r12 < r0) goto L188
            java.lang.String r0 = "install"
            java.lang.String r0 = r1.getQueryParameter(r0)
            if (r0 == 0) goto L188
            android.net.Uri$Builder r0 = new android.net.Uri$Builder
            r0.<init>()
            android.net.Uri$Builder r0 = r0.scheme(r6)
            android.net.Uri$Builder r0 = r0.authority(r13)
            java.lang.String r1 = "authenticateresult"
            android.net.Uri$Builder r0 = r0.appendPath(r1)
            java.lang.String r1 = "aminstalled"
            android.net.Uri$Builder r0 = r0.appendQueryParameter(r1, r10)
            android.net.Uri r0 = r0.build()
            kotlin.jvm.internal.l.d(r0)
            com.apple.android.music.navigation.deeplink.A.d(r4, r13, r0)
            r0 = 0
            r12 = 0
            com.apple.android.music.navigation.deeplink.A.b(r12, r0)
            goto L232
        L188:
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            boolean r0 = Qb.a.h()
            if (r0 == 0) goto L198
            com.apple.android.music.navigation.deeplink.A.f(r14, r15, r13, r4)
            goto L232
        L198:
            boolean r0 = com.apple.android.music.utils.C4153i.v(r4)
            java.lang.String r2 = "sdk_app_name"
            java.lang.String r3 = "sdk_app_package"
            java.lang.String r5 = "developer_token"
            if (r0 == 0) goto L1dc
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            if (r14 == 0) goto L1b1
            java.lang.Object r1 = r0.put(r5, r14)
            java.lang.String r1 = (java.lang.String) r1
        L1b1:
            if (r13 == 0) goto L1b9
            java.lang.Object r1 = r0.put(r3, r13)
            java.lang.String r1 = (java.lang.String) r1
        L1b9:
            if (r15 == 0) goto L1be
            r0.put(r2, r15)
        L1be:
            boolean r1 = r4 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r1 == 0) goto L1c6
            r1 = r4
            com.apple.android.music.common.activity.BaseActivity r1 = (com.apple.android.music.common.activity.BaseActivity) r1
            goto L1c7
        L1c6:
            r1 = 0
        L1c7:
            if (r1 == 0) goto L1d6
            com.apple.android.music.utils.K0 r2 = new com.apple.android.music.utils.K0
            java.lang.String r3 = "sdk_upsell"
            r2.<init>(r3)
            r2.f51144d = r0
            r1.q0(r2)
            goto L232
        L1d6:
            r0 = 0
            r12 = 0
            com.apple.android.music.navigation.deeplink.A.b(r12, r0)
            goto L232
        L1dc:
            com.apple.android.music.commerce.fragments.C r0 = new com.apple.android.music.commerce.fragments.C
            r0.<init>()
            java.lang.String r6 = "https://finance-app.itunes.apple.com/sdkSubscribe"
            android.os.Bundle r6 = F9.g.d(r9, r6)
            java.lang.String r7 = "contextualId"
            java.lang.String r1 = r1.getQueryParameter(r7)
            if (r1 == 0) goto L204
            int r7 = r1.length()
            if (r7 <= 0) goto L1f6
            goto L1f7
        L1f6:
            r1 = 0
        L1f7:
            if (r1 == 0) goto L204
            java.util.HashMap r1 = J3.B.b(r8, r1)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            java.lang.String r7 = "request_params"
            r6.putSerializable(r7, r1)
        L204:
            java.lang.String r1 = "fragment_requestcode"
            r7 = 3457(0xd81, float:4.844E-42)
            r6.putInt(r1, r7)
            r6.putString(r5, r14)
            r6.putString(r3, r13)
            r6.putString(r2, r15)
            r0.setArguments(r6)
            androidx.fragment.app.H r1 = r4.M()     // Catch: java.lang.IllegalStateException -> L22d
            r1.getClass()     // Catch: java.lang.IllegalStateException -> L22d
            androidx.fragment.app.a r2 = new androidx.fragment.app.a     // Catch: java.lang.IllegalStateException -> L22d
            r2.<init>(r1)     // Catch: java.lang.IllegalStateException -> L22d
            java.lang.Class<com.apple.android.music.commerce.fragments.C> r1 = com.apple.android.music.commerce.fragments.C.class
            java.lang.String r1 = r1.getSimpleName()     // Catch: java.lang.IllegalStateException -> L22d
            r0.show(r2, r1)     // Catch: java.lang.IllegalStateException -> L22d
            goto L232
        L22d:
            r0 = 0
            r12 = 0
            com.apple.android.music.navigation.deeplink.A.b(r12, r0)
        L232:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L235:
            r0.f45614a = r14
            r5 = 2
            r0.f45615b = r5
            java.lang.Comparable r1 = com.apple.android.music.navigation.deeplink.C3836e.a(r3, r1, r0)
            if (r1 != r2) goto L241
        L240:
            return r2
        L241:
            r2 = r14
        L242:
            android.net.Uri r1 = (android.net.Uri) r1
            com.apple.android.music.navigation.deeplink.e r3 = com.apple.android.music.navigation.deeplink.C3836e.f45607a
            r3.getClass()
            androidx.lifecycle.D r3 = r4.f61764a
            androidx.lifecycle.u$b r3 = r3.f31431d
            androidx.lifecycle.u$b r5 = androidx.lifecycle.AbstractC2922u.b.STARTED
            boolean r3 = r3.a(r5)
            if (r3 != 0) goto L25b
            java.util.Objects.toString(r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L25b:
            com.apple.android.music.navigation.deeplink.I r3 = com.apple.android.music.navigation.deeplink.I.f45586a
            r3.getClass()
            boolean r3 = com.apple.android.music.navigation.deeplink.I.a(r1)
            if (r3 != 0) goto L268
            goto L2e5
        L268:
            java.lang.String r3 = r1.getQueryParameter(r12)
            if (r3 == 0) goto L2e5
            boolean r5 = Gj.A.Q(r3)
            if (r5 != 0) goto L275
            goto L276
        L275:
            r3 = 0
        L276:
            if (r3 != 0) goto L279
            goto L2e5
        L279:
            java.lang.String r5 = "/"
            java.lang.String r3 = Gj.A.V(r3, r5)
            java.lang.String r3 = r5.concat(r3)
            android.net.Uri r3 = android.net.Uri.parse(r3)
            java.util.Set r5 = r3.getQueryParameterNames()
            android.net.Uri$Builder r6 = r1.buildUpon()
            java.lang.String r7 = r3.getPath()
            android.net.Uri$Builder r6 = r6.path(r7)
            android.net.Uri$Builder r6 = r6.clearQuery()
            java.util.Iterator r7 = r5.iterator()
        L29f:
            boolean r11 = r7.hasNext()
            if (r11 == 0) goto L2b3
            java.lang.Object r11 = r7.next()
            java.lang.String r11 = (java.lang.String) r11
            java.lang.String r12 = r3.getQueryParameter(r11)
            r6.appendQueryParameter(r11, r12)
            goto L29f
        L2b3:
            java.util.Set r3 = r1.getQueryParameterNames()
            java.util.Iterator r3 = r3.iterator()
        L2bb:
            boolean r7 = r3.hasNext()
            if (r7 == 0) goto L2d5
            java.lang.Object r7 = r3.next()
            java.lang.String r7 = (java.lang.String) r7
            boolean r11 = r5.contains(r7)
            if (r11 != 0) goto L2bb
            java.lang.String r11 = r1.getQueryParameter(r7)
            r6.appendQueryParameter(r7, r11)
            goto L2bb
        L2d5:
            android.net.Uri r3 = r6.build()
            r1.toString()
            java.util.Objects.toString(r3)
            java.lang.String r1 = "also(...)"
            kotlin.jvm.internal.l.f(r3, r1)
            r1 = r3
        L2e5:
            com.apple.android.music.navigation.deeplink.I r3 = com.apple.android.music.navigation.deeplink.I.f45586a
            r3.getClass()
            kotlin.Pair r3 = com.apple.android.music.navigation.deeplink.I.b(r1)
            if (r3 == 0) goto L31e
            java.lang.Object r3 = r3.component1()
            com.apple.android.music.navigation.deeplink.j r3 = (com.apple.android.music.navigation.deeplink.j) r3
            com.apple.android.music.navigation.deeplink.I$a r20 = new com.apple.android.music.navigation.deeplink.I$a
            com.apple.android.music.navigation.deeplink.y r5 = r3.f45627b
            java.util.Set<com.apple.android.music.navigation.deeplink.c> r6 = r3.f45631f
            N9.a r7 = r3.f45632g
            int r11 = r3.f45628c
            com.apple.android.music.common.z r12 = r3.f45629d
            java.lang.String r13 = r3.f45630e
            com.apple.android.music.navigation.deeplink.a r14 = r3.f45634i
            java.lang.Class<?> r3 = r3.f45635j
            r28 = r3
            r21 = r5
            r25 = r6
            r26 = r7
            r22 = r11
            r23 = r12
            r24 = r13
            r27 = r14
            r20.<init>(r21, r22, r23, r24, r25, r26, r27, r28)
            r3 = r20
            goto L31f
        L31e:
            r3 = 0
        L31f:
            if (r3 != 0) goto L330
            if (r2 == 0) goto L328
            r1.toString()
            goto L5ff
        L328:
            r1.toString()
            com.apple.android.music.navigation.deeplink.C3836e.d(r1, r4)
            goto L5ff
        L330:
            java.lang.Class<?> r2 = r3.f45597h
            if (r2 == 0) goto L348
            java.util.Objects.toString(r2)
            android.content.Intent r0 = new android.content.Intent
            r0.<init>(r4, r2)
            java.lang.String r1 = r1.toString()
            r0.putExtra(r9, r1)
            r4.startActivity(r0)
            goto L5ff
        L348:
            r2 = 6
            r5 = 2131361927(0x7f0a0087, float:1.834362E38)
            r6 = 0
            M9.p.d(r4, r5, r6, r2)
            int[] r2 = com.apple.android.music.navigation.deeplink.C3836e.a.f45608a
            com.apple.android.music.navigation.deeplink.y r5 = r3.f45590a
            int r7 = r5.ordinal()
            r2 = r2[r7]
            r7 = 1
            if (r2 == r7) goto L559
            r7 = 2
            if (r2 == r7) goto L556
            r7 = 3
            if (r2 == r7) goto L36b
            java.util.Objects.toString(r5)
            r1.toString()
            goto L5ff
        L36b:
            java.util.Objects.toString(r1)
            com.apple.android.music.navigation.deeplink.a r0 = r3.f45596g
            java.util.Objects.toString(r0)
            if (r0 != 0) goto L377
            r0 = -1
            goto L37f
        L377:
            int[] r2 = com.apple.android.music.navigation.deeplink.C3836e.a.f45609b
            int r0 = r0.ordinal()
            r0 = r2[r0]
        L37f:
            r2 = 4
            java.lang.String r3 = "deepLink"
            java.lang.String r5 = ""
            java.lang.String r7 = "student"
            switch(r0) {
                case 1: goto L4e0;
                case 2: goto L414;
                case 3: goto L3ca;
                case 4: goto L3b6;
                case 5: goto L3a2;
                case 6: goto L38e;
                case 7: goto L38e;
                default: goto L389;
            }
        L389:
            com.apple.android.music.navigation.deeplink.C3836e.d(r1, r4)
            goto L5ff
        L38e:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = r1.toString()
            r0.putString(r9, r1)
            r1 = 2131364443(0x7f0a0a5b, float:1.8348723E38)
            M9.p.d(r4, r1, r0, r2)
            goto L5ff
        L3a2:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = r1.toString()
            r0.putString(r9, r1)
            r1 = 2131364381(0x7f0a0a1d, float:1.8348597E38)
            M9.p.d(r4, r1, r0, r2)
            goto L5ff
        L3b6:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = r1.toString()
            r0.putString(r9, r1)
            r1 = 2131362765(0x7f0a03cd, float:1.834532E38)
            M9.p.d(r4, r1, r0, r2)
            goto L5ff
        L3ca:
            java.lang.String r0 = "code"
            java.lang.String r3 = r1.getQueryParameter(r0)
            if (r3 != 0) goto L3e7
            java.lang.String r3 = "returnPath"
            java.lang.String r1 = r1.getQueryParameter(r3)
            if (r1 == 0) goto L3e5
            android.net.Uri r1 = android.net.Uri.parse(r1)
            if (r1 == 0) goto L3e5
            java.lang.String r0 = r1.getQueryParameter(r0)
            goto L3e8
        L3e5:
            r0 = r6
            goto L3e8
        L3e7:
            r0 = r3
        L3e8:
            boolean r1 = com.apple.android.music.utils.C4153i.v(r4)
            if (r1 == 0) goto L408
            boolean r1 = com.apple.android.music.utils.C4153i.u()
            if (r1 == 0) goto L408
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            if (r0 == 0) goto L400
            java.lang.String r3 = "intent_fragment_redeem_code"
            r1.putString(r3, r0)
        L400:
            r0 = 2131361993(0x7f0a00c9, float:1.8343754E38)
            M9.p.d(r4, r0, r1, r2)
            goto L5ff
        L408:
            boolean r1 = r4 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r1 == 0) goto L40f
            r6 = r4
            com.apple.android.music.common.activity.BaseActivity r6 = (com.apple.android.music.common.activity.BaseActivity) r6
        L40f:
            Nj.K.k(r6, r0)
            goto L5ff
        L414:
            boolean r0 = r4 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r0 == 0) goto L41b
            r6 = r4
            com.apple.android.music.common.activity.BaseActivity r6 = (com.apple.android.music.common.activity.BaseActivity) r6
        L41b:
            r11 = r6
            if (r11 != 0) goto L420
            goto L5ff
        L420:
            java.lang.String r0 = com.apple.android.music.navigation.deeplink.I.d(r1)
            java.lang.String r2 = "/student"
            r6 = 1
            boolean r0 = Gj.w.y(r0, r2, r6)
            if (r0 == 0) goto L43d
            java.lang.String r0 = "ud_h"
            java.lang.String r0 = r1.getQueryParameter(r0)
            if (r0 == 0) goto L43b
            int r0 = r0.length()
            if (r0 != 0) goto L43d
        L43b:
            r12 = r7
            goto L440
        L43d:
            java.lang.String r7 = "studentsubscriptionoffers"
            goto L43b
        L440:
            r1.toString()
            java.util.Set r0 = r1.getQueryParameterNames()
            java.lang.String r2 = "getQueryParameterNames(...)"
            kotlin.jvm.internal.l.f(r0, r2)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r6 = 10
            int r6 = p042bi.p.A(r0, r6)
            int r6 = p042bi.G.n(r6)
            r7 = 16
            if (r6 >= r7) goto L45f
            r6 = r7
        L45f:
            r2.<init>(r6)
            java.util.Iterator r0 = r0.iterator()
        L466:
            boolean r6 = r0.hasNext()
            if (r6 == 0) goto L47e
            java.lang.Object r6 = r0.next()
            r7 = r6
            java.lang.String r7 = (java.lang.String) r7
            java.lang.String r7 = r1.getQueryParameter(r7)
            if (r7 != 0) goto L47a
            r7 = r5
        L47a:
            r2.put(r6, r7)
            goto L466
        L47e:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>(r2)
            boolean r2 = com.apple.android.music.utils.J0.h(r4, r12)
            if (r2 == 0) goto L495
            com.apple.android.music.utils.K0 r1 = new com.apple.android.music.utils.K0
            r1.<init>(r12)
            r1.f51144d = r0
            r11.q0(r1)
            goto L5ff
        L495:
            com.apple.android.music.utils.J0 r2 = new com.apple.android.music.utils.J0
            r2.<init>()
            java.util.Objects.toString(r1)
            java.util.Objects.toString(r0)
            java.lang.String r2 = r1.getQueryParameter(r8)
            if (r2 == 0) goto L4ad
            java.lang.String r2 = r1.getQueryParameter(r8)
            r0.put(r8, r2)
        L4ad:
            r0.put(r3, r10)
            java.lang.String r15 = "entry"
            java.lang.String r13 = "upsell"
            r14 = 0
            r16 = r0
            android.content.Intent r0 = com.apple.android.music.utils.J0.e(r11, r12, r13, r14, r15, r16)
            java.lang.String r2 = "startEnterTransition"
            r12 = 0
            r0.putExtra(r2, r12)
            java.lang.String r2 = "startExitTransition"
            r0.putExtra(r2, r12)
            java.lang.String r2 = "finishEnterTransition"
            r0.putExtra(r2, r12)
            java.lang.String r2 = "finishExitTransition"
            r0.putExtra(r2, r12)
            java.lang.String r2 = "original_url"
            java.lang.String r1 = r1.toString()
            r0.putExtra(r2, r1)
            r1 = 1001(0x3e9, float:1.403E-42)
            r11.s0(r0, r1)
            goto L5ff
        L4e0:
            java.lang.String r0 = com.apple.android.music.navigation.deeplink.I.d(r1)
            if (r0 != 0) goto L4e7
            goto L4e8
        L4e7:
            r5 = r0
        L4e8:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.String r1 = r1.getQueryParameter(r8)
            if (r1 == 0) goto L4f6
            r0.put(r8, r1)
        L4f6:
            r0.put(r3, r10)
            r1 = 45
            r2 = 2
            r12 = 0
            int r1 = Gj.A.N(r5, r1, r12, r2)
            r2 = 1
            if (r1 >= 0) goto L505
            goto L515
        L505:
            int r3 = r1 + 1
            r8 = 47
            java.lang.String r8 = java.lang.String.valueOf(r8)
            java.lang.StringBuilder r1 = Gj.A.X(r5, r1, r3, r8)
            java.lang.String r5 = r1.toString()
        L515:
            java.lang.String r1 = "/subscribe/family"
            boolean r1 = Gj.w.y(r5, r1, r2)
            if (r1 != 0) goto L53d
            java.lang.String r3 = "/upsell"
            boolean r3 = Gj.w.E(r5, r3, r2)
            if (r3 == 0) goto L526
            goto L53d
        L526:
            java.lang.String r3 = "/subscribe/student"
            boolean r3 = Gj.w.E(r5, r3, r2)
            if (r3 == 0) goto L52f
            goto L53f
        L52f:
            java.lang.String r3 = "/carrier"
            boolean r2 = Gj.w.E(r5, r3, r2)
            if (r2 == 0) goto L53a
            java.lang.String r7 = "carrier"
            goto L53f
        L53a:
            java.lang.String r7 = "subscribe"
            goto L53f
        L53d:
            java.lang.String r7 = "subscriptionoffers"
        L53f:
            com.apple.android.music.utils.K0 r2 = new com.apple.android.music.utils.K0
            r2.<init>(r7)
            r2.f51146f = r1
            r2.f51144d = r0
            boolean r0 = r4 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r0 == 0) goto L54f
            r6 = r4
            com.apple.android.music.common.activity.BaseActivity r6 = (com.apple.android.music.common.activity.BaseActivity) r6
        L54f:
            if (r6 == 0) goto L5ff
            r6.q0(r2)
            goto L5ff
        L556:
            r2 = 1
        L557:
            r12 = 0
            goto L55b
        L559:
            r2 = r7
            goto L557
        L55b:
            N9.a r7 = r3.f45595f
            if (r7 == 0) goto L577
            oi.l<android.net.Uri, java.lang.Boolean> r8 = r7.f13315b
            java.lang.Object r8 = r8.invoke(r1)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L56e
            r6 = r7
        L56e:
            if (r6 == 0) goto L577
            kotlin.jvm.internal.k r0 = r6.f13314a
            r0.invoke(r1, r4)
            goto L5ff
        L577:
            int r6 = r3.f45591b
            r7 = 2131362547(0x7f0a02f3, float:1.8344878E38)
            java.lang.String r8 = r3.f45593d
            if (r6 != r7) goto L58d
            java.lang.String r6 = "intent_key_play_content_url"
            boolean r6 = kotlin.jvm.internal.l.c(r8, r6)
            if (r6 != 0) goto L58d
            java.util.Objects.toString(r1)
            goto L5ff
        L58d:
            java.util.Set<com.apple.android.music.navigation.deeplink.c> r6 = r3.f45594e
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            boolean r7 = r6 instanceof java.util.Collection
            if (r7 == 0) goto L59f
            r7 = r6
            java.util.Collection r7 = (java.util.Collection) r7
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L59f
            goto L5b6
        L59f:
            java.util.Iterator r6 = r6.iterator()
        L5a3:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L5b6
            java.lang.Object r7 = r6.next()
            com.apple.android.music.navigation.deeplink.c r7 = (com.apple.android.music.navigation.deeplink.EnumC3834c) r7
            boolean r7 = r7.a(r1, r4)
            if (r7 != 0) goto L5a3
            goto L5ff
        L5b6:
            android.os.Bundle r15 = new android.os.Bundle
            r15.<init>()
            android.os.Bundle r0 = r0.f45619f
            if (r0 == 0) goto L5c2
            r15.putAll(r0)
        L5c2:
            com.apple.android.music.navigation.deeplink.I r0 = com.apple.android.music.navigation.deeplink.I.f45586a
            r0.getClass()
            com.apple.android.music.navigation.deeplink.I.c(r1, r15)
            if (r8 == 0) goto L5d7
            java.lang.String r0 = "content_uri"
            java.lang.String r0 = r15.getString(r0)
            if (r0 == 0) goto L5d7
            r15.putString(r8, r0)
        L5d7:
            java.lang.String r0 = "intent_key_auto_play_station_id"
            java.lang.String r0 = r15.getString(r0)
            if (r0 == 0) goto L5e2
            com.apple.android.music.player.L0.J(r4, r0)
        L5e2:
            com.apple.android.music.navigation.deeplink.b r13 = new com.apple.android.music.navigation.deeplink.b
            com.apple.android.music.navigation.deeplink.y r0 = com.apple.android.music.navigation.deeplink.y.APP_ACTIVITY_LEVEL
            if (r5 != r0) goto L5eb
            r18 = r2
            goto L5ed
        L5eb:
            r18 = r12
        L5ed:
            int r14 = r3.f45591b
            r19 = 8
            com.apple.android.music.common.z r0 = r3.f45592c
            r17 = 0
            r16 = r0
            r13.<init>(r14, r15, r16, r17, r18, r19)
            Pj.c r0 = M9.p.f12363f
            r0.e(r13)
        L5ff:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
