package com.apple.android.music.common.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.fragment.NavHostContainerFragment$collectPlayActivityFeatureName$1", f = "NavHostContainerFragment.kt", l = {228}, m = "invokeSuspend")
public final class y extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f41611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f41612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Qj.l0 f41613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.fragment.NavHostContainerFragment f41614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f41615e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.fragment.NavHostContainerFragment f41616a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f41617b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Nj.G f41618c;

        public a(com.apple.android.music.common.fragment.NavHostContainerFragment r1, boolean r2, Nj.G r3) {
                r0 = this;
                r0.<init>()
                r0.f41616a = r1
                r0.f41617b = r2
                r0.f41618c = r3
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
                r8 = this;
                java.util.List r9 = (java.util.List) r9
                java.lang.Iterable r9 = (java.lang.Iterable) r9
                java.util.ArrayList r10 = new java.util.ArrayList
                r0 = 10
                int r0 = p042bi.p.A(r9, r0)
                r10.<init>(r0)
                java.util.Iterator r9 = r9.iterator()
            L13:
                boolean r0 = r9.hasNext()
                r1 = 0
                if (r0 == 0) goto L9d
                java.lang.Object r0 = r9.next()
                O4.s r0 = (O4.C1808s) r0
                O4.G r2 = r0.f14721b
                R4.o r2 = r2.f14633b
                int r2 = r2.f16919e
                R4.c r0 = r0.f14727h
                android.os.Bundle r0 = r0.a()
                int r3 = p078da.a.f56684a
                java.lang.String r3 = "new"
                java.lang.String r4 = ""
                switch(r2) {
                    case 2131361880: goto L96;
                    case 2131361881: goto L96;
                    case 2131361892: goto L93;
                    case 2131361900: goto L4a;
                    case 2131361901: goto L93;
                    case 2131361907: goto L93;
                    case 2131361918: goto L90;
                    case 2131361923: goto L93;
                    case 2131361924: goto L93;
                    case 2131361925: goto L8d;
                    case 2131361929: goto L93;
                    case 2131361942: goto L8a;
                    case 2131361943: goto L7c;
                    case 2131361947: goto L87;
                    case 2131361948: goto L93;
                    case 2131362056: goto L84;
                    case 2131362457: goto L81;
                    case 2131362458: goto L7c;
                    case 2131362508: goto L7e;
                    case 2131363430: goto L7c;
                    case 2131363436: goto L7c;
                    case 2131363528: goto L58;
                    case 2131363542: goto L7c;
                    case 2131363898: goto L7c;
                    case 2131364134: goto L7c;
                    case 2131364144: goto L7c;
                    case 2131364160: goto L55;
                    case 2131364162: goto L55;
                    case 2131364167: goto L7c;
                    case 2131364226: goto L7c;
                    case 2131364359: goto L7c;
                    case 2131364360: goto L7c;
                    case 2131364363: goto L7c;
                    case 2131364365: goto L7c;
                    case 2131364366: goto L7c;
                    case 2131364367: goto L7c;
                    case 2131364368: goto L7c;
                    case 2131364369: goto L7c;
                    case 2131364370: goto L7c;
                    case 2131364372: goto L52;
                    case 2131364610: goto L4f;
                    case 2131364611: goto L4c;
                    case 2131364612: goto L4a;
                    case 2131364613: goto L47;
                    case 2131364614: goto L44;
                    default: goto L35;
                }
            L35:
                com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
                android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
                android.content.res.Resources r0 = r0.getResources()
                r0.getResourceName(r2)
                goto L98
            L44:
                java.lang.String r1 = "search"
                goto L98
            L47:
                java.lang.String r1 = "radio"
                goto L98
            L4a:
                r1 = r3
                goto L98
            L4c:
                java.lang.String r1 = "library"
                goto L98
            L4f:
                java.lang.String r1 = "home"
                goto L98
            L52:
                java.lang.String r1 = "credits_detail"
                goto L98
            L55:
                java.lang.String r1 = "Replay"
                goto L98
            L58:
                r2 = -1
                if (r0 == 0) goto L66
                java.lang.String r3 = "intent_key_library_detail_pagetype_position"
                int r0 = r0.getInt(r3, r2)
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                goto L67
            L66:
                r0 = r1
            L67:
                if (r0 == 0) goto L98
                int r3 = r0.intValue()
                if (r3 == r2) goto L98
                int r0 = r0.intValue()
                com.apple.android.music.library.model.LibrarySections r0 = com.apple.android.music.library.model.LibrarySections.getItemAtPosition(r0)
                java.lang.String r1 = r0.getPlayActivityFeatureName()
                goto L98
            L7c:
                r1 = r4
                goto L98
            L7e:
                java.lang.String r1 = "apple_curator"
                goto L98
            L81:
                java.lang.String r1 = "concert_detail"
                goto L98
            L84:
                java.lang.String r1 = "artist_detail"
                goto L98
            L87:
                java.lang.String r1 = "top_charts"
                goto L98
            L8a:
                java.lang.String r1 = "profile"
                goto L98
            L8d:
                java.lang.String r1 = "playlist_detail"
                goto L98
            L90:
                java.lang.String r1 = "multi_room"
                goto L98
            L93:
                java.lang.String r1 = "room"
                goto L98
            L96:
                java.lang.String r1 = "album_detail"
            L98:
                r10.add(r1)
                goto L13
            L9d:
                int r9 = p078da.a.f56684a
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                java.util.Iterator r9 = r10.iterator()
            La8:
                boolean r10 = r9.hasNext()
                if (r10 == 0) goto Lc1
                java.lang.Object r10 = r9.next()
                java.lang.String r10 = (java.lang.String) r10
                if (r10 == 0) goto La8
                boolean r0 = Gj.A.Q(r10)
                if (r0 == 0) goto Lbd
                goto La8
            Lbd:
                r2.add(r10)
                goto La8
            Lc1:
                r5 = 0
                r6 = 0
                java.lang.String r3 = " / "
                r4 = 0
                r7 = 62
                java.lang.String r9 = p042bi.v.j0(r2, r3, r4, r5, r6, r7)
                com.apple.android.music.common.fragment.NavHostContainerFragment r10 = r8.f41616a
                androidx.fragment.app.t r10 = r10.getActivity()
                boolean r0 = r10 instanceof com.apple.android.music.common.activity.TopNavigationActivity
                if (r0 == 0) goto Ld9
                com.apple.android.music.common.activity.TopNavigationActivity r10 = (com.apple.android.music.common.activity.TopNavigationActivity) r10
                goto Lda
            Ld9:
                r10 = r1
            Lda:
                if (r10 == 0) goto Lde
                r10.f41297W0 = r9
            Lde:
                boolean r9 = r8.f41617b
                if (r9 == 0) goto Le9
                Nj.G r8 = r8.f41618c
                java.lang.String r9 = "cancelling after receiving first value"
                Nj.H.c(r8, r9, r1)
            Le9:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    public y(Qj.l0 r1, com.apple.android.music.common.fragment.NavHostContainerFragment r2, boolean r3, kotlin.coroutines.Continuation r4) {
            r0 = this;
            r0.f41613c = r1
            r0.f41614d = r2
            r0.f41615e = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            com.apple.android.music.common.fragment.y r0 = new com.apple.android.music.common.fragment.y
            boolean r1 = r3.f41615e
            Qj.l0 r2 = r3.f41613c
            com.apple.android.music.common.fragment.NavHostContainerFragment r3 = r3.f41614d
            r0.<init>(r2, r3, r1, r5)
            r0.f41612b = r4
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.common.fragment.y r0 = (com.apple.android.music.common.fragment.y) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f41611a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 == r2) goto L11
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L11:
            p020ai.r.b(r6)
            goto L32
        L15:
            p020ai.r.b(r6)
            java.lang.Object r6 = r5.f41612b
            Nj.G r6 = (Nj.G) r6
            com.apple.android.music.common.fragment.y$a r1 = new com.apple.android.music.common.fragment.y$a
            com.apple.android.music.common.fragment.NavHostContainerFragment r3 = r5.f41614d
            boolean r4 = r5.f41615e
            r1.<init>(r3, r4, r6)
            r5.f41611a = r2
            Qj.l0 r6 = r5.f41613c
            Qj.j0 r6 = r6.f16135a
            java.lang.Object r5 = r6.collect(r1, r5)
            if (r5 != r0) goto L32
            return r0
        L32:
            ai.h r5 = new ai.h
            r5.<init>()
            throw r5
    }
}
