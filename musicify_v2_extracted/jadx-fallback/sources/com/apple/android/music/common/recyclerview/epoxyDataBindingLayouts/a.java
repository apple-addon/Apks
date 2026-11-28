package com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0505a extends androidx.recyclerview.widget.RecyclerView.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.lifecycle.MediatorLiveData f41725a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.lifecycle.H<java.lang.Integer> f41726b;

        public C0505a(androidx.lifecycle.MediatorLiveData r1, androidx.lifecycle.H r2) {
                r0 = this;
                r0.f41725a = r1
                r0.f41726b = r2
                r0.<init>()
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.m
        public final void f(android.graphics.Rect r6, android.view.View r7, androidx.recyclerview.widget.RecyclerView r8, androidx.recyclerview.widget.RecyclerView.z r9) {
                r5 = this;
                java.lang.String r0 = "outRect"
                kotlin.jvm.internal.l.g(r6, r0)
                java.lang.String r0 = "view"
                kotlin.jvm.internal.l.g(r7, r0)
                java.lang.String r0 = "parent"
                kotlin.jvm.internal.l.g(r8, r0)
                java.lang.String r0 = "state"
                kotlin.jvm.internal.l.g(r9, r0)
                androidx.recyclerview.widget.RecyclerView$n r9 = r8.getLayoutManager()
                boolean r0 = r9 instanceof androidx.recyclerview.widget.GridLayoutManager
                r1 = 0
                if (r0 == 0) goto L20
                androidx.recyclerview.widget.GridLayoutManager r9 = (androidx.recyclerview.widget.GridLayoutManager) r9
                goto L21
            L20:
                r9 = r1
            L21:
                r0 = 1
                if (r9 == 0) goto L27
                int r2 = r9.f33058i0
                goto L28
            L27:
                r2 = r0
            L28:
                if (r9 == 0) goto L3b
                androidx.recyclerview.widget.GridLayoutManager$c r1 = r9.f33063n0
                int r3 = r9.T()
                int r3 = r3 - r0
                int r4 = r9.f33058i0
                int r1 = r1.d(r3, r4)
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            L3b:
                int r7 = androidx.recyclerview.widget.RecyclerView.M(r7)
                androidx.recyclerview.widget.RecyclerView$f r8 = r8.getAdapter()
                if (r8 == 0) goto L6e
                if (r2 != r0) goto L4e
                int r8 = r8.d()
                int r8 = r8 - r0
                if (r7 == r8) goto L5c
            L4e:
                if (r1 == 0) goto L6e
                androidx.recyclerview.widget.GridLayoutManager$c r8 = r9.f33063n0
                int r7 = r8.d(r7, r2)
                int r8 = r1.intValue()
                if (r7 != r8) goto L6e
            L5c:
                androidx.lifecycle.MediatorLiveData r5 = r5.f41725a
                java.lang.Object r5 = r5.getValue()
                java.lang.Integer r5 = (java.lang.Integer) r5
                if (r5 == 0) goto L6b
                int r5 = r5.intValue()
                goto L6c
            L6b:
                r5 = 0
            L6c:
                r6.bottom = r5
            L6e:
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.m
        public final void g(android.graphics.Canvas r4, androidx.recyclerview.widget.RecyclerView r5, androidx.recyclerview.widget.RecyclerView.z r6) {
                r3 = this;
                java.lang.String r0 = "c"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.String r0 = "state"
                kotlin.jvm.internal.l.g(r6, r0)
                androidx.lifecycle.H<java.lang.Integer> r6 = r3.f41726b
                if (r6 == 0) goto L65
                java.lang.Object r6 = r6.getValue()
                java.lang.Integer r6 = (java.lang.Integer) r6
                if (r6 == 0) goto L65
                int r6 = r6.intValue()
                androidx.recyclerview.widget.RecyclerView$f r0 = r5.getAdapter()
                if (r0 == 0) goto L65
                int r0 = r0.d()
                int r0 = r0 + (-1)
                int r1 = r5.getChildCount()
                int r1 = r1 + (-1)
                android.view.View r1 = r5.getChildAt(r1)
                if (r1 == 0) goto L65
                int r2 = androidx.recyclerview.widget.RecyclerView.M(r1)
                if (r2 != r0) goto L65
                int r0 = r1.getBottom()
                int r5 = r5.getWidth()
                androidx.lifecycle.MediatorLiveData r3 = r3.f41725a
                java.lang.Object r3 = r3.getValue()
                java.lang.Integer r3 = (java.lang.Integer) r3
                r1 = 0
                if (r3 == 0) goto L50
                int r3 = r3.intValue()
                goto L51
            L50:
                r3 = r1
            L51:
                int r3 = r3 + r0
                int r2 = r4.save()
                r4.clipRect(r1, r0, r5, r3)
                r4.drawColor(r6)     // Catch: java.lang.Throwable -> L60
                r4.restoreToCount(r2)
                return
            L60:
                r3 = move-exception
                r4.restoreToCount(r2)
                throw r3
            L65:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends androidx.recyclerview.widget.RecyclerView.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.lifecycle.MediatorLiveData f41727a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.lifecycle.MediatorLiveData f41728b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ androidx.lifecycle.H<java.lang.Integer> f41729c;

        public b(androidx.lifecycle.MediatorLiveData r1, androidx.lifecycle.MediatorLiveData r2, androidx.lifecycle.H r3) {
                r0 = this;
                r0.f41727a = r1
                r0.f41728b = r2
                r0.f41729c = r3
                r0.<init>()
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.m
        public final void f(android.graphics.Rect r6, android.view.View r7, androidx.recyclerview.widget.RecyclerView r8, androidx.recyclerview.widget.RecyclerView.z r9) {
                r5 = this;
                java.lang.String r0 = "outRect"
                kotlin.jvm.internal.l.g(r6, r0)
                java.lang.String r0 = "view"
                kotlin.jvm.internal.l.g(r7, r0)
                java.lang.String r0 = "parent"
                kotlin.jvm.internal.l.g(r8, r0)
                java.lang.String r0 = "state"
                kotlin.jvm.internal.l.g(r9, r0)
                androidx.recyclerview.widget.RecyclerView$n r9 = r8.getLayoutManager()
                boolean r0 = r9 instanceof androidx.recyclerview.widget.GridLayoutManager
                r1 = 0
                if (r0 == 0) goto L20
                androidx.recyclerview.widget.GridLayoutManager r9 = (androidx.recyclerview.widget.GridLayoutManager) r9
                goto L21
            L20:
                r9 = r1
            L21:
                r0 = 1
                if (r9 == 0) goto L27
                int r2 = r9.f33058i0
                goto L28
            L27:
                r2 = r0
            L28:
                if (r9 == 0) goto L3b
                androidx.recyclerview.widget.GridLayoutManager$c r1 = r9.f33063n0
                int r3 = r9.T()
                int r3 = r3 - r0
                int r4 = r9.f33058i0
                int r1 = r1.d(r3, r4)
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            L3b:
                int r7 = androidx.recyclerview.widget.RecyclerView.M(r7)
                r3 = 0
                if (r2 != r0) goto L44
                if (r7 == 0) goto L4e
            L44:
                if (r9 == 0) goto L60
                androidx.recyclerview.widget.GridLayoutManager$c r4 = r9.f33063n0
                int r4 = r4.d(r7, r2)
                if (r4 != 0) goto L60
            L4e:
                androidx.lifecycle.MediatorLiveData r4 = r5.f41727a
                java.lang.Object r4 = r4.getValue()
                java.lang.Integer r4 = (java.lang.Integer) r4
                if (r4 == 0) goto L5d
                int r4 = r4.intValue()
                goto L5e
            L5d:
                r4 = r3
            L5e:
                r6.top = r4
            L60:
                androidx.recyclerview.widget.RecyclerView$f r8 = r8.getAdapter()
                if (r8 == 0) goto L8d
                if (r2 != r0) goto L6f
                int r8 = r8.d()
                int r8 = r8 - r0
                if (r7 == r8) goto L7d
            L6f:
                if (r1 == 0) goto L8d
                androidx.recyclerview.widget.GridLayoutManager$c r8 = r9.f33063n0
                int r7 = r8.d(r7, r2)
                int r8 = r1.intValue()
                if (r7 != r8) goto L8d
            L7d:
                androidx.lifecycle.MediatorLiveData r5 = r5.f41728b
                java.lang.Object r5 = r5.getValue()
                java.lang.Integer r5 = (java.lang.Integer) r5
                if (r5 == 0) goto L8b
                int r3 = r5.intValue()
            L8b:
                r6.bottom = r3
            L8d:
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.m
        public final void g(android.graphics.Canvas r4, androidx.recyclerview.widget.RecyclerView r5, androidx.recyclerview.widget.RecyclerView.z r6) {
                r3 = this;
                java.lang.String r0 = "c"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.String r0 = "state"
                kotlin.jvm.internal.l.g(r6, r0)
                androidx.lifecycle.H<java.lang.Integer> r6 = r3.f41729c
                if (r6 == 0) goto L65
                java.lang.Object r6 = r6.getValue()
                java.lang.Integer r6 = (java.lang.Integer) r6
                if (r6 == 0) goto L65
                int r6 = r6.intValue()
                androidx.recyclerview.widget.RecyclerView$f r0 = r5.getAdapter()
                if (r0 == 0) goto L65
                int r0 = r0.d()
                int r0 = r0 + (-1)
                int r1 = r5.getChildCount()
                int r1 = r1 + (-1)
                android.view.View r1 = r5.getChildAt(r1)
                if (r1 == 0) goto L65
                int r2 = androidx.recyclerview.widget.RecyclerView.M(r1)
                if (r2 != r0) goto L65
                int r0 = r1.getBottom()
                int r5 = r5.getWidth()
                androidx.lifecycle.MediatorLiveData r3 = r3.f41728b
                java.lang.Object r3 = r3.getValue()
                java.lang.Integer r3 = (java.lang.Integer) r3
                r1 = 0
                if (r3 == 0) goto L50
                int r3 = r3.intValue()
                goto L51
            L50:
                r3 = r1
            L51:
                int r3 = r3 + r0
                int r2 = r4.save()
                r4.clipRect(r1, r0, r5, r3)
                r4.drawColor(r6)     // Catch: java.lang.Throwable -> L60
                r4.restoreToCount(r2)
                return
            L60:
                r3 = move-exception
                r4.restoreToCount(r2)
                throw r3
            L65:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.EpoxyAppInsets$invalidateItemDecorationsOnAdapterChange$2", f = "EpoxyAppInsets.kt", l = {434}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41730a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.recyclerview.widget.RecyclerView f41731b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.d f41732c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ androidx.lifecycle.C f41733d;

        /* JADX INFO: renamed from: com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a$c$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0506a implements p054c8.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Sa.C2143q f41734a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ androidx.recyclerview.widget.RecyclerView f41735b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ androidx.lifecycle.C f41736c;

            public C0506a(Sa.C2143q r1, androidx.recyclerview.widget.RecyclerView r2, androidx.lifecycle.C r3) {
                    r0 = this;
                    r0.<init>()
                    r0.f41734a = r1
                    r0.f41735b = r2
                    r0.f41736c = r3
                    return
            }

            @Override // p054c8.d
            public final void a() {
                    r5 = this;
                    Sa.q r0 = r5.f41734a
                    r0.invoke()
                    androidx.recyclerview.widget.RecyclerView r0 = r5.f41735b
                    r1 = 2131364502(0x7f0a0a96, float:1.8348843E38)
                    java.lang.Object r1 = r0.getTag(r1)
                    r2 = 0
                    boolean r2 = kotlin.jvm.internal.J.e(r2, r1)
                    r3 = 0
                    if (r2 == 0) goto L19
                    oi.a r1 = (p308oi.a) r1
                    goto L1a
                L19:
                    r1 = r3
                L1a:
                    if (r1 == 0) goto L1f
                    r1.invoke()
                L1f:
                    com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a$d r1 = new com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a$d
                    r1.<init>(r0)
                    androidx.lifecycle.C r5 = r5.f41736c
                    androidx.lifecycle.x r2 = E.a.g(r5)
                    com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a$c r4 = new com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a$c
                    r4.<init>(r0, r1, r5, r3)
                    r5 = 3
                    Nj.C1699g.c(r2, r3, r3, r4, r5)
                    return
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements androidx.lifecycle.InterfaceC2910h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ androidx.recyclerview.widget.RecyclerView.f f41737a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.d f41738b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ androidx.recyclerview.widget.RecyclerView f41739c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ androidx.recyclerview.widget.RecyclerView f41740d;

            public b(androidx.recyclerview.widget.RecyclerView.f r1, com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.d r2, androidx.recyclerview.widget.RecyclerView r3, androidx.recyclerview.widget.RecyclerView r4) {
                    r0 = this;
                    r0.<init>()
                    r0.f41737a = r1
                    r0.f41738b = r2
                    r0.f41739c = r3
                    r0.f41740d = r4
                    return
            }

            @Override // androidx.lifecycle.InterfaceC2910h
            public final void onDestroy(androidx.lifecycle.C r3) {
                    r2 = this;
                    java.lang.String r0 = "owner"
                    kotlin.jvm.internal.l.g(r3, r0)
                    androidx.lifecycle.u r3 = r3.getLifecycle()
                    r3.d(r2)
                    androidx.recyclerview.widget.RecyclerView$f r3 = r2.f41737a
                    com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a$d r0 = r2.f41738b
                    r3.v(r0)
                    androidx.recyclerview.widget.RecyclerView r3 = r2.f41739c
                    r0 = 2131364502(0x7f0a0a96, float:1.8348843E38)
                    r1 = 0
                    r3.setTag(r0, r1)
                    androidx.recyclerview.widget.RecyclerView r2 = r2.f41740d
                    boolean r3 = r2 instanceof p054c8.i
                    if (r3 == 0) goto L27
                    c8.i r2 = (p054c8.i) r2
                    r2.setAdapterChangedListener(r1)
                L27:
                    return
            }
        }

        public c(androidx.recyclerview.widget.RecyclerView r1, com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.d r2, androidx.lifecycle.C r3, kotlin.coroutines.Continuation<? super com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.c> r4) {
                r0 = this;
                r0.f41731b = r1
                r0.f41732c = r2
                r0.f41733d = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a$c r3 = new com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a$c
                com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a$d r0 = r2.f41732c
                androidx.lifecycle.C r1 = r2.f41733d
                androidx.recyclerview.widget.RecyclerView r2 = r2.f41731b
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a$c r0 = (com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f41730a
                r2 = 1
                androidx.recyclerview.widget.RecyclerView r3 = r4.f41731b
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                p020ai.r.b(r5)
                goto L4d
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                p020ai.r.b(r5)
                r4.f41730a = r2
                androidx.recyclerview.widget.RecyclerView$f r5 = r3.getAdapter()
                if (r5 == 0) goto L25
                kotlin.Unit r5 = kotlin.Unit.f62964a
                goto L4a
            L25:
                Nj.l r5 = new Nj.l
                kotlin.coroutines.Continuation r1 = com.apple.android.music.library3.W.c(r4)
                r5.<init>(r2, r1)
                r5.s()
                com.apple.android.music.common.views.e r1 = new com.apple.android.music.common.views.e
                r1.<init>(r3, r5)
                com.apple.android.music.common.views.d r2 = new com.apple.android.music.common.views.d
                r2.<init>(r3, r1)
                r5.u(r2)
                r3.h(r1)
                java.lang.Object r5 = r5.r()
                if (r5 != r0) goto L48
                goto L4a
            L48:
                kotlin.Unit r5 = kotlin.Unit.f62964a
            L4a:
                if (r5 != r0) goto L4d
                return r0
            L4d:
                androidx.recyclerview.widget.RecyclerView$f r5 = r3.getAdapter()
                if (r5 == 0) goto L81
                com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a$d r0 = r4.f41732c
                r5.t(r0)
                com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a$c$b r1 = new com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a$c$b
                r1.<init>(r5, r0, r3, r3)
                androidx.lifecycle.C r4 = r4.f41733d
                androidx.lifecycle.u r5 = r4.getLifecycle()
                r5.a(r1)
                Sa.q r5 = new Sa.q
                r0 = 2
                r5.<init>(r1, r0, r4)
                r0 = 2131364502(0x7f0a0a96, float:1.8348843E38)
                r3.setTag(r0, r5)
                boolean r0 = r3 instanceof p054c8.i
                if (r0 == 0) goto L81
                r0 = r3
                c8.i r0 = (p054c8.i) r0
                com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a$c$a r1 = new com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a$c$a
                r1.<init>(r5, r3, r4)
                r0.setAdapterChangedListener(r1)
            L81:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends androidx.recyclerview.widget.RecyclerView.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.recyclerview.widget.RecyclerView f41741a;

        public d(androidx.recyclerview.widget.RecyclerView r1) {
                r0 = this;
                r0.f41741a = r1
                r0.<init>()
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void a() {
                r0 = this;
                androidx.recyclerview.widget.RecyclerView r0 = r0.f41741a
                r0.S()
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void b(int r1, int r2) {
                r0 = this;
                androidx.recyclerview.widget.RecyclerView r0 = r0.f41741a
                r0.S()
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void d(int r1, int r2) {
                r0 = this;
                androidx.recyclerview.widget.RecyclerView r0 = r0.f41741a
                r0.S()
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void f(int r1, int r2) {
                r0 = this;
                androidx.recyclerview.widget.RecyclerView r0 = r0.f41741a
                r0.S()
                return
        }
    }

    public static final void a(androidx.recyclerview.widget.RecyclerView r2, androidx.lifecycle.C r3, androidx.lifecycle.H<java.lang.Integer> r4) {
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "lifecycleOwner"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 24
            r1 = 0
            c(r2, r3, r4, r1, r0)
            return
    }

    public static final void b(androidx.recyclerview.widget.RecyclerView r5, androidx.lifecycle.C r6, androidx.lifecycle.H<java.lang.Integer> r7, boolean r8, boolean r9) {
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "lifecycleOwner"
            kotlin.jvm.internal.l.g(r6, r0)
            android.content.Context r0 = r5.getContext()
            boolean r1 = r0 instanceof androidx.fragment.app.ActivityC2871t
            r2 = 0
            if (r1 == 0) goto L18
            android.content.Context r0 = r5.getContext()
            goto L30
        L18:
            boolean r0 = r0 instanceof android.view.ContextThemeWrapper
            if (r0 == 0) goto L2f
            android.content.Context r0 = r5.getContext()
            boolean r1 = r0 instanceof android.view.ContextThemeWrapper
            if (r1 == 0) goto L27
            android.view.ContextThemeWrapper r0 = (android.view.ContextThemeWrapper) r0
            goto L28
        L27:
            r0 = r2
        L28:
            if (r0 == 0) goto L2f
            android.content.Context r0 = r0.getBaseContext()
            goto L30
        L2f:
            r0 = r2
        L30:
            boolean r1 = r0 instanceof com.apple.android.music.common.MainActivity
            if (r1 == 0) goto L85
            r1 = 2131364503(0x7f0a0a97, float:1.8348845E38)
            java.lang.Object r3 = r5.getTag(r1)
            boolean r4 = r3 instanceof androidx.recyclerview.widget.RecyclerView.m
            if (r4 == 0) goto L42
            r2 = r3
            androidx.recyclerview.widget.RecyclerView$m r2 = (androidx.recyclerview.widget.RecyclerView.m) r2
        L42:
            if (r2 == 0) goto L47
            r5.i0(r2)
        L47:
            com.apple.android.music.common.MainActivity r0 = (com.apple.android.music.common.MainActivity) r0
            androidx.lifecycle.MediatorLiveData r8 = com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.EpoxyAppInsetsKt.a(r0, r6, r8, r9)
            Ba.c0 r9 = new Ba.c0
            r0 = 6
            r9.<init>(r5, r0)
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.EpoxyAppInsetsKt$sam$androidx_lifecycle_Observer$0 r0 = new com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.EpoxyAppInsetsKt$sam$androidx_lifecycle_Observer$0
            r0.<init>(r9)
            r8.observe(r6, r0)
            if (r7 == 0) goto L6b
            Sb.J4 r9 = new Sb.J4
            r0 = 3
            r9.<init>(r5, r0)
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.EpoxyAppInsetsKt$sam$androidx_lifecycle_Observer$0 r0 = new com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.EpoxyAppInsetsKt$sam$androidx_lifecycle_Observer$0
            r0.<init>(r9)
            r7.observe(r6, r0)
        L6b:
            e(r5, r6)
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a$a r9 = new com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a$a
            r9.<init>(r8, r7)
            r5.g(r9)
            r5.setTag(r1, r9)
            androidx.lifecycle.u r6 = r6.getLifecycle()
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.b r7 = new com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.b
            r7.<init>(r5, r9)
            r6.a(r7)
        L85:
            return
    }

    public static /* synthetic */ void c(androidx.recyclerview.widget.RecyclerView r2, androidx.lifecycle.C r3, androidx.lifecycle.H r4, boolean r5, int r6) {
            r0 = r6 & 4
            if (r0 == 0) goto L5
            r4 = 0
        L5:
            r0 = r6 & 8
            r1 = 1
            if (r0 == 0) goto Lb
            r5 = r1
        Lb:
            r6 = r6 & 16
            if (r6 == 0) goto L10
            goto L11
        L10:
            r1 = 0
        L11:
            b(r2, r3, r4, r5, r1)
            return
    }

    public static final void d(androidx.recyclerview.widget.RecyclerView r7, androidx.lifecycle.C r8, androidx.lifecycle.H<java.lang.Integer> r9, boolean r10) {
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "lifecycleOwner"
            kotlin.jvm.internal.l.g(r8, r0)
            android.content.Context r0 = r7.getContext()
            boolean r1 = r0 instanceof androidx.fragment.app.ActivityC2871t
            r2 = 0
            if (r1 == 0) goto L18
            android.content.Context r0 = r7.getContext()
            goto L30
        L18:
            boolean r0 = r0 instanceof android.view.ContextThemeWrapper
            if (r0 == 0) goto L2f
            android.content.Context r0 = r7.getContext()
            boolean r1 = r0 instanceof android.view.ContextThemeWrapper
            if (r1 == 0) goto L27
            android.view.ContextThemeWrapper r0 = (android.view.ContextThemeWrapper) r0
            goto L28
        L27:
            r0 = r2
        L28:
            if (r0 == 0) goto L2f
            android.content.Context r0 = r0.getBaseContext()
            goto L30
        L2f:
            r0 = r2
        L30:
            boolean r1 = r0 instanceof com.apple.android.music.common.MainActivity
            if (r1 == 0) goto Le9
            r1 = 2131364503(0x7f0a0a97, float:1.8348845E38)
            java.lang.Object r3 = r7.getTag(r1)
            boolean r4 = r3 instanceof androidx.recyclerview.widget.RecyclerView.m
            if (r4 == 0) goto L42
            r2 = r3
            androidx.recyclerview.widget.RecyclerView$m r2 = (androidx.recyclerview.widget.RecyclerView.m) r2
        L42:
            if (r2 == 0) goto L47
            r7.i0(r2)
        L47:
            com.apple.android.music.common.MainActivity r0 = (com.apple.android.music.common.MainActivity) r0
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.j r2 = new com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.j
            r2.<init>(r0)
            androidx.lifecycle.d0 r3 = new androidx.lifecycle.d0
            kotlin.jvm.internal.H r4 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.common.MainActivityViewModel> r5 = com.apple.android.music.common.MainActivityViewModel.class
            vi.d r4 = r4.b(r5)
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.k r5 = new com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.k
            r5.<init>(r0)
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.l r6 = new com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.l
            r6.<init>(r0)
            r3.<init>(r4, r5, r2, r6)
            if (r10 == 0) goto L75
            O1.e r10 = Nj.C1727u0.b(r0)
            float r2 = p446w0.k6.f79333a
            float r10 = r10.f14394a
            float r10 = r10 * r2
            int r10 = p347qi.a.b(r10)
            goto L76
        L75:
            r10 = 0
        L76:
            androidx.lifecycle.MediatorLiveData r2 = new androidx.lifecycle.MediatorLiveData
            r2.<init>()
            java.lang.Object r4 = r3.getValue()
            com.apple.android.music.common.MainActivityViewModel r4 = (com.apple.android.music.common.MainActivityViewModel) r4
            androidx.lifecycle.MutableLiveData r4 = r4.getLiveStatusBarHeight()
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.e r5 = new com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.e
            r5.<init>(r2, r10)
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.EpoxyAppInsetsKt$sam$androidx_lifecycle_Observer$0 r10 = new com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.EpoxyAppInsetsKt$sam$androidx_lifecycle_Observer$0
            r10.<init>(r5)
            r2.addSource(r4, r10)
            androidx.lifecycle.u r10 = r8.getLifecycle()
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.m r4 = new com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.m
            r4.<init>(r2, r3)
            r10.a(r4)
            U5.V r10 = new U5.V
            r3 = 5
            r10.<init>(r7, r3)
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.EpoxyAppInsetsKt$sam$androidx_lifecycle_Observer$0 r3 = new com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.EpoxyAppInsetsKt$sam$androidx_lifecycle_Observer$0
            r3.<init>(r10)
            r2.observe(r8, r3)
            e(r7, r8)
            r10 = 1
            androidx.lifecycle.MediatorLiveData r10 = com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.EpoxyAppInsetsKt.a(r0, r8, r10, r10)
            Ba.a0 r0 = new Ba.a0
            r3 = 7
            r0.<init>(r7, r3)
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.EpoxyAppInsetsKt$sam$androidx_lifecycle_Observer$0 r3 = new com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.EpoxyAppInsetsKt$sam$androidx_lifecycle_Observer$0
            r3.<init>(r0)
            r10.observe(r8, r3)
            if (r9 == 0) goto Ld2
            Ck.H r0 = new Ck.H
            r3 = 5
            r0.<init>(r7, r3)
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.EpoxyAppInsetsKt$sam$androidx_lifecycle_Observer$0 r3 = new com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.EpoxyAppInsetsKt$sam$androidx_lifecycle_Observer$0
            r3.<init>(r0)
            r9.observe(r8, r3)
        Ld2:
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a$b r0 = new com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a$b
            r0.<init>(r2, r10, r9)
            r7.g(r0)
            r7.setTag(r1, r0)
            androidx.lifecycle.u r8 = r8.getLifecycle()
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.b r9 = new com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.b
            r9.<init>(r7, r0)
            r8.a(r9)
        Le9:
            return
    }

    public static void e(androidx.recyclerview.widget.RecyclerView r4, androidx.lifecycle.C r5) {
            r0 = 2131364502(0x7f0a0a96, float:1.8348843E38)
            java.lang.Object r0 = r4.getTag(r0)
            r1 = 0
            boolean r1 = kotlin.jvm.internal.J.e(r1, r0)
            r2 = 0
            if (r1 == 0) goto L12
            oi.a r0 = (p308oi.a) r0
            goto L13
        L12:
            r0 = r2
        L13:
            if (r0 == 0) goto L18
            r0.invoke()
        L18:
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a$d r0 = new com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a$d
            r0.<init>(r4)
            androidx.lifecycle.x r1 = E.a.g(r5)
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a$c r3 = new com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a$c
            r3.<init>(r4, r0, r5, r2)
            r4 = 3
            Nj.C1699g.c(r1, r2, r2, r3, r4)
            return
    }
}
