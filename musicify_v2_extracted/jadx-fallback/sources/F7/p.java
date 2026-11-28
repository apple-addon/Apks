package F7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f4014b;

    public /* synthetic */ p(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f4013a = r2
            r0.f4014b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r15 = this;
            r0 = 1
            r1 = 0
            java.lang.Object r2 = r15.f4014b
            int r15 = r15.f4013a
            switch(r15) {
                case 0: goto L202;
                case 1: goto L115;
                case 2: goto L106;
                case 3: goto L64;
                case 4: goto L59;
                case 5: goto L4d;
                case 6: goto L13;
                default: goto L9;
            }
        L9:
            int r15 = com.apple.android.music.replayinapp.MilestoneFullScreenFragment.f48385c
            com.apple.android.music.replayinapp.MilestoneFullScreenFragment r2 = (com.apple.android.music.replayinapp.MilestoneFullScreenFragment) r2
            r2.dismissAlertDialog()
            kotlin.Unit r15 = kotlin.Unit.f62964a
            return r15
        L13:
            z0.T r15 = p446w0.C3.f78021a
            w0.x1 r2 = (p446w0.C6527x1) r2
            java.lang.Object r15 = p291o1.C5567i.a(r2, r15)
            w0.A3 r15 = (p446w0.A3) r15
            if (r15 != 0) goto L29
            v0.a r15 = r2.f79961W
            if (r15 == 0) goto L26
            r2.s2(r15)
        L26:
            r2.f79961W = r1
            goto L4a
        L29:
            v0.a r15 = r2.f79961W
            if (r15 != 0) goto L4a
            w0.w1 r7 = new w0.w1
            r7.<init>(r2)
            O4.z r8 = new O4.z
            r15 = 7
            r8.<init>(r2, r15)
            I.R0<java.lang.Float> r15 = p428v0.g.f77116a
            v0.a r3 = new v0.a
            Q.k r4 = r2.f79957Q
            boolean r5 = r2.f79958T
            float r6 = r2.f79959U
            r3.<init>(r4, r5, r6, r7, r8)
            r2.r2(r3)
            r2.f79961W = r3
        L4a:
            kotlin.Unit r15 = kotlin.Unit.f62964a
            return r15
        L4d:
            la.v0 r2 = (p242la.C5382v0) r2
            oi.a<kotlin.Unit> r15 = r2.f64201j
            if (r15 == 0) goto L56
            r15.invoke()
        L56:
            kotlin.Unit r15 = kotlin.Unit.f62964a
            return r15
        L59:
            db.g r2 = (p079db.g) r2
            java.lang.String r15 = r2.f56715a
            java.lang.String r0 = "Error toggling follow for "
            java.lang.String r15 = A.b.e(r0, r15)
            return r15
        L64:
            com.apple.android.music.common.fragment.MusicContentFragment r2 = (com.apple.android.music.common.fragment.MusicContentFragment) r2
            androidx.fragment.app.G r15 = r2.getChildFragmentManager()
            androidx.fragment.app.o r15 = r15.f30903y
            if (r15 == 0) goto L7c
            androidx.fragment.app.G r15 = r15.getChildFragmentManager()
            if (r15 == 0) goto L7c
            r2 = 2131363892(0x7f0a0834, float:1.8347606E38)
            androidx.fragment.app.o r15 = r15.D(r2)
            goto L7d
        L7c:
            r15 = r1
        L7d:
            boolean r2 = r15 instanceof androidx.navigation.fragment.NavHostFragment
            if (r2 == 0) goto L85
            r2 = r15
            androidx.navigation.fragment.NavHostFragment r2 = (androidx.navigation.fragment.NavHostFragment) r2
            goto L86
        L85:
            r2 = r1
        L86:
            if (r2 == 0) goto L8d
            O4.J r2 = r2.d1()
            goto L8e
        L8d:
            r2 = r1
        L8e:
            M9.p r3 = M9.p.f12358a
            r3.getClass()
            java.util.Set<java.lang.Integer> r3 = M9.p.f12359b
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            if (r2 == 0) goto Laa
            R4.m r4 = r2.f14735b
            O4.G r4 = r4.f()
            if (r4 == 0) goto Laa
            R4.o r4 = r4.f14633b
            int r4 = r4.f16919e
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            goto Lab
        Laa:
            r4 = r1
        Lab:
            boolean r3 = p042bi.v.T(r3, r4)
            if (r3 != 0) goto Lba
            if (r2 == 0) goto L103
            r15 = 2131361928(0x7f0a0088, float:1.8343622E38)
            r2.e(r15, r1, r1, r1)
            goto L103
        Lba:
            if (r15 == 0) goto Lc5
            androidx.fragment.app.G r15 = r15.getChildFragmentManager()
            if (r15 == 0) goto Lc5
            androidx.fragment.app.o r15 = r15.f30903y
            goto Lc6
        Lc5:
            r15 = r1
        Lc6:
            boolean r2 = r15 instanceof com.apple.android.music.common.BaseActivityFragment
            if (r2 == 0) goto Lcd
            r1 = r15
            com.apple.android.music.common.BaseActivityFragment r1 = (com.apple.android.music.common.BaseActivityFragment) r1
        Lcd:
            if (r1 == 0) goto L103
            com.apple.android.music.common.fragment.MusicContentFragment$j r15 = new com.apple.android.music.common.fragment.MusicContentFragment$j
            r15.<init>(r1)
            ai.m r2 = p020ai.m.NONE
            com.apple.android.music.common.fragment.MusicContentFragment$k r3 = new com.apple.android.music.common.fragment.MusicContentFragment$k
            r3.<init>(r15)
            ai.k r15 = p020ai.l.a(r2, r3)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.common.BaseActivityFragmentViewModel> r3 = com.apple.android.music.common.BaseActivityFragmentViewModel.class
            vi.d r2 = r2.b(r3)
            com.apple.android.music.common.fragment.MusicContentFragment$l r3 = new com.apple.android.music.common.fragment.MusicContentFragment$l
            r3.<init>(r15)
            com.apple.android.music.common.fragment.MusicContentFragment$m r4 = new com.apple.android.music.common.fragment.MusicContentFragment$m
            r4.<init>(r15)
            com.apple.android.music.common.fragment.MusicContentFragment$n r5 = new com.apple.android.music.common.fragment.MusicContentFragment$n
            r5.<init>(r1, r15)
            androidx.lifecycle.d0 r15 = androidx.fragment.app.a0.a(r1, r2, r3, r4, r5)
            java.lang.Object r15 = r15.getValue()
            com.apple.android.music.common.BaseActivityFragmentViewModel r15 = (com.apple.android.music.common.BaseActivityFragmentViewModel) r15
            r15.notifyEvent(r0)
        L103:
            kotlin.Unit r15 = kotlin.Unit.f62964a
            return r15
        L106:
            Pj.c r15 = com.apple.android.music.utils.W.f51194a
            com.apple.android.music.utils.O r15 = com.apple.android.music.utils.O.f51156a
            com.apple.android.music.utils.W.a(r15)
            com.apple.android.music.account.DialogConnectorViewModel r2 = (com.apple.android.music.account.DialogConnectorViewModel) r2
            r2.cancelAction()
            kotlin.Unit r15 = kotlin.Unit.f62964a
            return r15
        L115:
            O4.E r2 = (O4.E) r2
            r2.getClass()
            java.util.LinkedHashMap r15 = new java.util.LinkedHashMap
            r15.<init>()
            ai.t r1 = r2.f14613g
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L12f
            goto L201
        L12f:
            java.lang.String r1 = r2.f14607a
            kotlin.jvm.internal.l.d(r1)
            android.net.Uri r3 = android.net.Uri.parse(r1)
            java.lang.String r4 = "parse(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            java.util.Set r4 = r3.getQueryParameterNames()
            java.util.Iterator r4 = r4.iterator()
        L145:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L201
            java.lang.Object r5 = r4.next()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.util.List r7 = r3.getQueryParameters(r5)
            int r8 = r7.size()
            if (r8 > r0) goto L1ed
            java.lang.Object r7 = p042bi.v.d0(r7)
            java.lang.String r7 = (java.lang.String) r7
            if (r7 != 0) goto L16b
            r2.f14615i = r0
            r7 = r5
        L16b:
            Gj.n r8 = O4.E.f14602r
            Gj.k r8 = r8.b(r7)
            O4.E$a r9 = new O4.E$a
            r9.<init>()
            r10 = 0
        L177:
            java.lang.String r11 = "quote(...)"
            java.lang.String r12 = "substring(...)"
            if (r8 == 0) goto L1bd
            Gj.k$b r13 = r8.f5557c
            Gj.h r13 = r13.e(r0)
            kotlin.jvm.internal.l.d(r13)
            java.lang.String r13 = r13.f5553a
            java.util.ArrayList r14 = r9.f14623b
            r14.add(r13)
            ui.f r13 = r8.a()
            int r13 = r13.f76976a
            if (r13 <= r10) goto L1ac
            ui.f r13 = r8.a()
            int r13 = r13.f76976a
            java.lang.String r10 = r7.substring(r10, r13)
            kotlin.jvm.internal.l.f(r10, r12)
            java.lang.String r10 = java.util.regex.Pattern.quote(r10)
            kotlin.jvm.internal.l.f(r10, r11)
            r6.append(r10)
        L1ac:
            java.lang.String r10 = "([\\s\\S]+?)?"
            r6.append(r10)
            ui.f r10 = r8.a()
            int r10 = r10.f76977b
            int r10 = r10 + r0
            Gj.k r8 = r8.next()
            goto L177
        L1bd:
            int r8 = r7.length()
            if (r10 >= r8) goto L1d4
            java.lang.String r7 = r7.substring(r10)
            kotlin.jvm.internal.l.f(r7, r12)
            java.lang.String r7 = java.util.regex.Pattern.quote(r7)
            kotlin.jvm.internal.l.f(r7, r11)
            r6.append(r7)
        L1d4:
            java.lang.String r7 = "$"
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            java.lang.String r7 = "toString(...)"
            kotlin.jvm.internal.l.f(r6, r7)
            java.lang.String r6 = O4.E.f(r6)
            r9.f14622a = r6
            r15.put(r5, r9)
            goto L145
        L1ed:
            java.lang.String r15 = "Query parameter "
            java.lang.String r0 = " must only be present once in "
            java.lang.String r2 = ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance."
            java.lang.String r15 = J3.C1344j.e(r15, r5, r0, r1, r2)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r15 = r15.toString()
            r0.<init>(r15)
            throw r0
        L201:
            return r15
        L202:
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r2 = (com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel) r2
            Qj.g r15 = com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.h(r2)
            return r15
    }
}
