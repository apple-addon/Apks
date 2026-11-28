package com.apple.android.music.common.actionsheet.lyrics;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\n²\u0006\f\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002²\u0006\f\u0010\u0007\u001a\u00020\u00058\nX\u008a\u0084\u0002²\u0006\f\u0010\t\u001a\u00020\b8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;", "Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;", "<init>", "()V", "e", "Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;", "fragmentLyricsViewModel", "activityLyricsViewModel", "Lcom/apple/android/music/common/MainActivityViewModel;", "mainViewModel", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShareLyricsActionSheetFragment extends com.apple.android.music.common.actionsheet.ActionSheetDialogFragment {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final java.lang.String f40971b0 = null;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.C3421a f40972c0 = null;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.d f40973d0 = null;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.c f40974e0 = null;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.b f40975f0 = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final java.lang.String f40976H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public com.apple.android.music.model.CollectionItemView f40977L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public p338q8.AbstractC6176w5 f40978M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public com.apple.android.music.player.viewmodel.PlayerLyricsViewModel f40979Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final androidx.lifecycle.d0 f40980T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final androidx.lifecycle.d0 f40981U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public com.apple.android.music.common.actionsheet.lyrics.ShareLyricsEpoxyController f40982V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int f40983W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public boolean f40984X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public java.lang.Boolean f40985Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public com.apple.android.music.ttml.g f40986Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final androidx.lifecycle.MutableLiveData<com.apple.android.music.common.actionsheet.DialogC3430v> f40987a0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class A extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment f40988a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f40989b;

        public A(com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f40988a = r1
                r0.f40989b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f40989b
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                boolean r1 = r0 instanceof androidx.lifecycle.InterfaceC2919q
                if (r1 == 0) goto Lf
                androidx.lifecycle.q r0 = (androidx.lifecycle.InterfaceC2919q) r0
                goto L10
            Lf:
                r0 = 0
            L10:
                if (r0 == 0) goto L1a
                androidx.lifecycle.e0$c r0 = r0.getDefaultViewModelProviderFactory()
                if (r0 != 0) goto L19
                goto L1a
            L19:
                return r0
            L1a:
                com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r2 = r2.f40988a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3421a extends android.util.Property<android.view.View, android.graphics.PointF> {
        @Override // android.util.Property
        public final android.graphics.PointF get(android.view.View r1) {
                r0 = this;
                android.view.View r1 = (android.view.View) r1
                java.lang.String r0 = "view"
                kotlin.jvm.internal.l.g(r1, r0)
                r0 = 0
                return r0
        }

        @Override // android.util.Property
        public final void set(android.view.View r1, android.graphics.PointF r2) {
                r0 = this;
                android.view.View r1 = (android.view.View) r1
                android.graphics.PointF r2 = (android.graphics.PointF) r2
                java.lang.String r0 = "view"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "topLeft"
                kotlin.jvm.internal.l.g(r2, r0)
                float r0 = r2.x
                int r0 = p347qi.a.b(r0)
                float r2 = r2.y
                int r2 = p347qi.a.b(r2)
                r1.setTop(r2)
                r1.setLeft(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends android.util.Property<android.view.View, java.lang.Float> {
        @Override // android.util.Property
        public final java.lang.Float get(android.view.View r1) {
                r0 = this;
                android.view.View r1 = (android.view.View) r1
                java.lang.String r0 = "view"
                kotlin.jvm.internal.l.g(r1, r0)
                r0 = 0
                return r0
        }

        @Override // android.util.Property
        public final void set(android.view.View r1, java.lang.Float r2) {
                r0 = this;
                android.view.View r1 = (android.view.View) r1
                java.lang.Number r2 = (java.lang.Number) r2
                float r0 = r2.floatValue()
                java.lang.String r2 = "view"
                kotlin.jvm.internal.l.g(r1, r2)
                r1.setScaleX(r0)
                r1.setScaleY(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements android.animation.TypeEvaluator<android.util.Size> {
        @Override // android.animation.TypeEvaluator
        public final android.util.Size evaluate(float r3, android.util.Size r4, android.util.Size r5) {
                r2 = this;
                android.util.Size r4 = (android.util.Size) r4
                android.util.Size r5 = (android.util.Size) r5
                java.lang.String r2 = "startValue"
                kotlin.jvm.internal.l.g(r4, r2)
                java.lang.String r2 = "endValue"
                kotlin.jvm.internal.l.g(r5, r2)
                int r2 = r4.getWidth()
                float r2 = (float) r2
                int r0 = r5.getWidth()
                int r1 = r4.getWidth()
                int r0 = r0 - r1
                float r0 = (float) r0
                float r0 = r0 * r3
                float r0 = r0 + r2
                int r2 = r4.getHeight()
                float r2 = (float) r2
                int r5 = r5.getHeight()
                int r4 = r4.getHeight()
                int r5 = r5 - r4
                float r4 = (float) r5
                float r3 = r3 * r4
                float r3 = r3 + r2
                android.util.Size r2 = new android.util.Size
                int r4 = p347qi.a.b(r0)
                int r3 = p347qi.a.b(r3)
                r2.<init>(r4, r3)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends android.util.Property<android.view.View, android.util.Size> {
        @Override // android.util.Property
        public final android.util.Size get(android.view.View r1) {
                r0 = this;
                android.view.View r1 = (android.view.View) r1
                java.lang.String r0 = "view"
                kotlin.jvm.internal.l.g(r1, r0)
                r0 = 0
                return r0
        }

        @Override // android.util.Property
        public final void set(android.view.View r4, android.util.Size r5) {
                r3 = this;
                android.view.View r4 = (android.view.View) r4
                android.util.Size r5 = (android.util.Size) r5
                java.lang.String r3 = "view"
                kotlin.jvm.internal.l.g(r4, r3)
                java.lang.String r3 = "dimen"
                kotlin.jvm.internal.l.g(r5, r3)
                int r3 = r5.getWidth()
                r0 = 1073741824(0x40000000, float:2.0)
                int r3 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r0)
                int r1 = r5.getHeight()
                int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r0)
                r4.measure(r3, r0)
                int r3 = r4.getLeft()
                int r0 = r4.getTop()
                int r1 = r4.getLeft()
                int r2 = r5.getWidth()
                int r2 = r2 + r1
                int r1 = r4.getTop()
                int r5 = r5.getHeight()
                int r5 = r5 + r1
                r4.layout(r3, r0, r2, r5)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class e extends com.apple.android.music.common.r {

        /* JADX INFO: renamed from: W, reason: collision with root package name */
        public static final /* synthetic */ int f40990W = 0;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public final com.apple.android.music.model.CollectionItemView f40991T;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public final java.lang.String f40992U;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment f40993V;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Dh.e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.e f40994a;

            public a(com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.e r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f40994a = r1
                    return
            }

            @Override // Dh.e
            public final void accept(java.lang.Object r3) {
                    r2 = this;
                    android.content.Intent r3 = (android.content.Intent) r3
                    java.lang.String r0 = "shareIntent"
                    kotlin.jvm.internal.l.g(r3, r0)
                    com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$e r2 = r2.f40994a
                    java.lang.String r0 = r2.f40992U
                    android.content.Intent r0 = android.content.Intent.createChooser(r3, r0)
                    r1 = 268435456(0x10000000, float:2.524355E-29)
                    r0.addFlags(r1)
                    com.apple.android.music.common.activity.BaseActivity r1 = r2.K()
                    android.content.pm.PackageManager r1 = r1.getPackageManager()
                    android.content.ComponentName r3 = r3.resolveActivity(r1)
                    if (r3 == 0) goto L30
                    com.apple.android.music.common.activity.BaseActivity r3 = r2.K()
                    com.apple.android.music.metrics.b.M(r3)
                    com.apple.android.music.common.activity.BaseActivity r2 = r2.K()
                    r2.startActivity(r0)
                L30:
                    return
            }
        }

        public e(com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r2, com.apple.android.music.model.CollectionItemView r3, java.lang.String r4) {
                r1 = this;
                java.lang.String r0 = "itemToShare"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.f40993V = r2
                android.content.Context r2 = r2.requireContext()
                r0 = 0
                r1.<init>(r2, r0)
                r1.f40991T = r3
                r1.f40992U = r4
                return
        }

        @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
        public final void z(int r23, android.view.View r24, com.apple.android.music.model.CollectionItemView r25) {
                r22 = this;
                r2 = r22
                r0 = r24
                r8 = 3
                java.lang.String r1 = "shareOptionItem"
                r4 = r25
                kotlin.jvm.internal.l.g(r4, r1)
                java.lang.String r1 = "view"
                kotlin.jvm.internal.l.g(r0, r1)
                java.lang.String r1 = com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.f40971b0
                com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r5 = r2.f40993V
                com.apple.android.music.common.actionsheet.lyrics.ShareLyricsLineStateViewModel r1 = r5.h1()
                java.util.SortedSet r3 = r1.getSelectedLyricLines()
                boolean r1 = r3.isEmpty()
                r15 = 0
                r6 = 2132019111(0x7f1407a7, float:1.9676548E38)
                if (r1 != 0) goto L104
                com.apple.android.music.common.actionsheet.lyrics.ShareLyricsLineStateViewModel r1 = r5.h1()
                androidx.lifecycle.H r1 = r1.getSongInfoLiveResult()
                java.lang.Object r1 = r1.getValue()
                com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r1 = (com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoPtr) r1
                if (r1 == 0) goto Le5
                r7 = r6
                r6 = r1
                com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r1 = r6.get()
                if (r1 == 0) goto Le3
                java.lang.String r9 = r4.getId()
                java.lang.String r10 = "moreOptions"
                boolean r10 = kotlin.jvm.internal.l.c(r9, r10)
                com.apple.android.music.model.CollectionItemView r11 = r2.f40991T
                if (r10 == 0) goto L5f
                Kh.n r0 = com.apple.android.music.common.r.J(r11)
                com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$e$a r1 = new com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$e$a
                r1.<init>(r2)
                Fh.a$j r3 = Fh.a.f4432e
                Hh.i r0 = r0.j(r1, r3)
            L5c:
                r10 = r7
                goto Ldf
            L5f:
                java.lang.String r10 = "reportConcern"
                boolean r9 = kotlin.jvm.internal.l.c(r9, r10)
                if (r9 == 0) goto Lbd
                android.os.Bundle r4 = new android.os.Bundle
                r4.<init>()
                com.apple.android.music.collection.fragment.DialogHostFragmentKt.b(r4)
                l8.a r5 = p240l8.a.CONCERN_TYPE_LYRICS
                java.lang.String r5 = r5.toString()
                java.lang.String r6 = "concern_type"
                r4.putString(r6, r5)
                java.lang.String r5 = "connect_post_id"
                java.lang.String r6 = r11.getId()
                r4.putString(r5, r6)
                java.lang.String r5 = "lyricsVersion"
                java.lang.String r1 = r1.getLyricsId()
                r4.putString(r5, r1)
                r12 = 0
                r13 = 0
                java.lang.String r10 = ","
                r11 = 0
                r14 = 62
                r9 = r3
                java.lang.String r1 = p042bi.v.j0(r9, r10, r11, r12, r13, r14)
                java.lang.String r3 = "lyricsLineId"
                r4.putString(r3, r1)
                M9.p r1 = M9.p.f12358a
                r1.getClass()
                r1 = 1
                O4.w r16 = M9.p.f(r0, r1)
                if (r16 == 0) goto Lba
                r19 = 0
                r20 = 0
                r17 = 2131364164(0x7f0a0944, float:1.8348157E38)
                r21 = 12
                r18 = r4
                M9.p.p(r16, r17, r18, r19, r20, r21)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                goto L5c
            Lba:
                r10 = r7
                r0 = r15
                goto Ldf
            Lbd:
                androidx.lifecycle.C r0 = r5.getViewLifecycleOwner()
                java.lang.String r9 = "getViewLifecycleOwner(...)"
                kotlin.jvm.internal.l.f(r0, r9)
                androidx.lifecycle.x r9 = E.a.g(r0)
                com.apple.android.music.common.actionsheet.lyrics.e r0 = new com.apple.android.music.common.actionsheet.lyrics.e
                r10 = r7
                r7 = 0
                r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                Nj.J0 r0 = Nj.C1699g.c(r9, r15, r15, r0, r8)
                Sb.j0 r1 = new Sb.j0
                r1.<init>(r2, r8)
                r0.G(r1)
                kotlin.Unit r0 = kotlin.Unit.f62964a
            Ldf:
                if (r0 != 0) goto Le2
                goto Le6
            Le2:
                return
            Le3:
                r10 = r7
                goto Le6
            Le5:
                r10 = r6
            Le6:
                java.lang.String r0 = "SongInfo is null in ShareLyricsLineStateViewModel."
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                r1.<init>(r0)
                androidx.appcompat.app.d$a r0 = new androidx.appcompat.app.d$a
                com.apple.android.music.common.activity.BaseActivity r1 = r2.K()
                r0.<init>(r1)
                r1 = 2132019629(0x7f1409ad, float:1.9677598E38)
                r0.a(r1)
                androidx.appcompat.app.d$a r0 = r0.setPositiveButton(r10, r15)
                r0.d()
                return
            L104:
                r10 = r6
                androidx.appcompat.app.d$a r0 = new androidx.appcompat.app.d$a
                com.apple.android.music.common.activity.BaseActivity r1 = r2.K()
                r0.<init>(r1)
                r1 = 2132019087(0x7f14078f, float:1.9676499E38)
                r0.a(r1)
                androidx.appcompat.app.d$a r0 = r0.setPositiveButton(r10, r15)
                r0.d()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f40995a = null;

        static {
                Dk.a[] r0 = Dk.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Dk.a r1 = Dk.a.Line     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                Dk.a r1 = Dk.a.Word     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.f.f40995a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment f40996a;

        public g(com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r1) {
                r0 = this;
                r0.f40996a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r0 = r0.f40996a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment f40997a;

        public h(com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r1) {
                r0 = this;
                r0.f40997a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r0 = r0.f40997a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment f40998a;

        public i(com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r1) {
                r0 = this;
                r0.f40998a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r1 = r1.f40998a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment f40999a;

        public j(com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r1) {
                r0 = this;
                r0.f40999a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r0 = r0.f40999a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.j f41000a;

        public k(com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.j r1) {
                r0 = this;
                r0.f41000a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$j r0 = r0.f41000a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f41001a;

        public l(p020ai.k r1) {
                r0 = this;
                r0.f41001a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f41001a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f41002a;

        public m(p020ai.k r1) {
                r0 = this;
                r0.f41002a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f41002a
                java.lang.Object r1 = r1.getValue()
                androidx.lifecycle.g0 r1 = (androidx.lifecycle.g0) r1
                boolean r0 = r1 instanceof androidx.lifecycle.InterfaceC2919q
                if (r0 == 0) goto Lf
                androidx.lifecycle.q r1 = (androidx.lifecycle.InterfaceC2919q) r1
                goto L10
            Lf:
                r1 = 0
            L10:
                if (r1 == 0) goto L17
                s3.a r1 = r1.getDefaultViewModelCreationExtras()
                return r1
            L17:
                s3.a$a r1 = p374s3.a.C0822a.f75177b
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment f41003a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f41004b;

        public n(com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f41003a = r1
                r0.f41004b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f41004b
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                boolean r1 = r0 instanceof androidx.lifecycle.InterfaceC2919q
                if (r1 == 0) goto Lf
                androidx.lifecycle.q r0 = (androidx.lifecycle.InterfaceC2919q) r0
                goto L10
            Lf:
                r0 = 0
            L10:
                if (r0 == 0) goto L1a
                androidx.lifecycle.e0$c r0 = r0.getDefaultViewModelProviderFactory()
                if (r0 != 0) goto L19
                goto L1a
            L19:
                return r0
            L1a:
                com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r2 = r2.f41003a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$onViewCreated$1$1$1", f = "ShareLyricsActionSheetFragment.kt", l = {412, 456, 470, 492, 1399, 595, 595, 617}, m = "invokeSuspend")
    public static final class o extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public int f41005H;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public int f41006L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f41007M;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment f41008Q;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<com.apple.android.music.common.actionsheet.DialogC3430v> f41009T;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<com.google.android.material.bottomsheet.BottomSheetBehavior.c> f41010U;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public final /* synthetic */ int f41011V;

        /* JADX INFO: renamed from: W, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<android.view.View> f41012W;

        /* JADX INFO: renamed from: X, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<android.view.View> f41013X;

        /* JADX INFO: renamed from: Y, reason: collision with root package name */
        public final /* synthetic */ android.view.View f41014Y;

        /* JADX INFO: renamed from: Z, reason: collision with root package name */
        public final /* synthetic */ Pj.c f41015Z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.Object f41016a;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.B f41017a0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.Object f41018b;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.q f41019b0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.lang.Object f41020c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public java.lang.Object f41021d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public java.lang.Object f41022e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public java.lang.Object f41023f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public kotlin.jvm.internal.F f41024g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public android.animation.ObjectAnimator f41025h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Pj.v f41026j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public Pj.j f41027k;
        public int l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f41028x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f41029y;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends androidx.recyclerview.widget.RecyclerView.s {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Nj.G f41030a;

            public a(Nj.G r1) {
                    r0 = this;
                    r0.f41030a = r1
                    r0.<init>()
                    return
            }

            @Override // androidx.recyclerview.widget.RecyclerView.s
            public final void a(androidx.recyclerview.widget.RecyclerView r2, int r3) {
                    r1 = this;
                    r0 = 1
                    if (r3 != r0) goto L1a
                    r2.l0(r1)
                    Nj.G r1 = r1.f41030a
                    boolean r2 = Nj.H.g(r1)
                    if (r2 == 0) goto L1a
                    java.lang.String r2 = com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.f40971b0
                    java.util.concurrent.CancellationException r2 = new java.util.concurrent.CancellationException
                    java.lang.String r3 = "User is scrolling the RecyclerView. Cancel transition animations if not already complete."
                    r2.<init>(r3)
                    Nj.H.d(r1, r2)
                L1a:
                    return
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends com.google.android.material.bottomsheet.BottomSheetBehavior.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment f41031a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Pj.c f41032b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ kotlin.jvm.internal.B f41033c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ kotlin.jvm.internal.F<com.apple.android.music.common.actionsheet.DialogC3430v> f41034d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ Nj.G f41035e;

            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$onViewCreated$1$1$1$2$onSlide$1", f = "ShareLyricsActionSheetFragment.kt", l = {418}, m = "invokeSuspend")
            public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f41036a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ Pj.c f41037b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ float f41038c;

                public a(Pj.c r1, float r2, kotlin.coroutines.Continuation r3) {
                        r0 = this;
                        r0.f41037b = r1
                        r0.f41038c = r2
                        r1 = 2
                        r0.<init>(r1, r3)
                        return
                }

                @Override // p150gi.a
                public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                        r1 = this;
                        com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$o$b$a r2 = new com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$o$b$a
                        Pj.c r0 = r1.f41037b
                        float r1 = r1.f41038c
                        r2.<init>(r0, r1, r3)
                        return r2
                }

                @Override // p308oi.p
                public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                        r0 = this;
                        Nj.G r1 = (Nj.G) r1
                        kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                        kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                        com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$o$b$a r0 = (com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.o.b.a) r0
                        kotlin.Unit r1 = kotlin.Unit.f62964a
                        java.lang.Object r0 = r0.invokeSuspend(r1)
                        return r0
                }

                @Override // p150gi.a
                public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                        r4 = this;
                        fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                        int r1 = r4.f41036a
                        r2 = 1
                        if (r1 == 0) goto L15
                        if (r1 != r2) goto Ld
                        p020ai.r.b(r5)
                        goto L30
                    Ld:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L15:
                        p020ai.r.b(r5)
                        Pj.c r5 = r4.f41037b
                        boolean r1 = r5.J()
                        if (r1 != 0) goto L30
                        java.lang.Float r1 = new java.lang.Float
                        float r3 = r4.f41038c
                        r1.<init>(r3)
                        r4.f41036a = r2
                        java.lang.Object r4 = r5.I(r1, r4)
                        if (r4 != r0) goto L30
                        return r0
                    L30:
                        kotlin.Unit r4 = kotlin.Unit.f62964a
                        return r4
                }
            }

            public b(com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r1, Pj.c r2, kotlin.jvm.internal.B r3, kotlin.jvm.internal.F r4, Nj.G r5) {
                    r0 = this;
                    r0.f41031a = r1
                    r0.f41032b = r2
                    r0.f41033c = r3
                    r0.f41034d = r4
                    r0.f41035e = r5
                    r0.<init>()
                    return
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.c
            public final void b(android.view.View r3, float r4) {
                    r2 = this;
                    com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r3 = r2.f41031a
                    androidx.lifecycle.C r3 = r3.getViewLifecycleOwner()
                    java.lang.String r0 = "getViewLifecycleOwner(...)"
                    kotlin.jvm.internal.l.f(r3, r0)
                    androidx.lifecycle.x r3 = E.a.g(r3)
                    com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$o$b$a r0 = new com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$o$b$a
                    Pj.c r2 = r2.f41032b
                    r1 = 0
                    r0.<init>(r2, r4, r1)
                    r2 = 3
                    Nj.C1699g.c(r3, r1, r1, r0, r2)
                    return
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.c
            public final void c(android.view.View r2, int r3) {
                    r1 = this;
                    r2 = 1
                    if (r3 == r2) goto L25
                    r0 = 3
                    if (r3 == r0) goto L7
                    goto L48
                L7:
                    Pj.c r3 = r1.f41032b
                    r0 = 0
                    r3.H(r0)
                    java.lang.String r3 = com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.f40971b0
                    com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r3 = r1.f41031a
                    com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r3 = r3.f40979Q
                    if (r3 == 0) goto L1f
                    com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$d r0 = com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.d.VISIBLE
                    r3.notifyShareLyricsLifetime(r0)
                    kotlin.jvm.internal.B r1 = r1.f41033c
                    r1.f62965a = r2
                    return
                L1f:
                    java.lang.String r1 = "mLyricsViewModel"
                    kotlin.jvm.internal.l.m(r1)
                    throw r0
                L25:
                    kotlin.jvm.internal.F<com.apple.android.music.common.actionsheet.v> r2 = r1.f41034d
                    T r2 = r2.f62969a
                    com.apple.android.music.common.actionsheet.v r2 = (com.apple.android.music.common.actionsheet.DialogC3430v) r2
                    if (r2 == 0) goto L34
                    com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r2 = r2.f41127U
                    if (r2 == 0) goto L34
                    r2.I(r1)
                L34:
                    Nj.G r1 = r1.f41035e
                    boolean r2 = Nj.H.g(r1)
                    if (r2 == 0) goto L48
                    java.lang.String r2 = com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.f40971b0
                    java.util.concurrent.CancellationException r2 = new java.util.concurrent.CancellationException
                    java.lang.String r3 = "User is dragging the bottomsheet. Cancel transition animations if not already complete."
                    r2.<init>(r3)
                    Nj.H.d(r1, r2)
                L48:
                    return
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends android.animation.AnimatorListenerAdapter {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ android.widget.ImageView f41039a;

            public c(android.widget.ImageView r1) {
                    r0 = this;
                    r0.f41039a = r1
                    r0.<init>()
                    return
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(android.animation.Animator r2) {
                    r1 = this;
                    java.lang.String r0 = "animation"
                    kotlin.jvm.internal.l.g(r2, r0)
                    android.widget.ImageView r1 = r1.f41039a
                    r2 = 1
                    android.view.View[] r2 = new android.view.View[r2]
                    r0 = 0
                    r2[r0] = r1
                    com.apple.android.music.player.f1.e(r2)
                    return
            }
        }

        public o(com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r1, kotlin.jvm.internal.F r2, kotlin.jvm.internal.F r3, int r4, kotlin.jvm.internal.F r5, kotlin.jvm.internal.F r6, android.view.View r7, Pj.c r8, kotlin.jvm.internal.B r9, com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.q r10, kotlin.coroutines.Continuation r11) {
                r0 = this;
                r0.f41008Q = r1
                r0.f41009T = r2
                r0.f41010U = r3
                r0.f41011V = r4
                r0.f41012W = r5
                r0.f41013X = r6
                r0.f41014Y = r7
                r0.f41015Z = r8
                r0.f41017a0 = r9
                r0.f41019b0 = r10
                r1 = 2
                r0.<init>(r1, r11)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r13, kotlin.coroutines.Continuation<?> r14) {
                r12 = this;
                com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$o r0 = new com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$o
                kotlin.jvm.internal.B r9 = r12.f41017a0
                com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$q r10 = r12.f41019b0
                com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r1 = r12.f41008Q
                kotlin.jvm.internal.F<com.apple.android.music.common.actionsheet.v> r2 = r12.f41009T
                kotlin.jvm.internal.F<com.google.android.material.bottomsheet.BottomSheetBehavior$c> r3 = r12.f41010U
                kotlin.jvm.internal.F<android.view.View> r5 = r12.f41012W
                kotlin.jvm.internal.F<android.view.View> r6 = r12.f41013X
                android.view.View r7 = r12.f41014Y
                Pj.c r8 = r12.f41015Z
                int r4 = r12.f41011V
                r11 = r14
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
                r0.f41007M = r13
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$o r0 = (com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.o) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r34) {
                r33 = this;
                r1 = r33
                r0 = 0
                fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
                int r6 = r1.f41006L
                android.view.View r7 = r1.f41014Y
                kotlin.jvm.internal.F<com.apple.android.music.common.actionsheet.v> r12 = r1.f41009T
                kotlin.jvm.internal.F<android.view.View> r14 = r1.f41013X
                kotlin.jvm.internal.F<android.view.View> r15 = r1.f41012W
                com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r9 = r1.f41008Q
                Pj.c r10 = r1.f41015Z
                r16 = r5
                int r11 = r1.f41011V
                java.lang.String r17 = "mBinding"
                switch(r6) {
                    case 0: goto Lf6;
                    case 1: goto Le4;
                    case 2: goto Ld2;
                    case 3: goto Lc1;
                    case 4: goto L95;
                    case 5: goto L45;
                    case 6: goto L32;
                    case 7: goto L29;
                    case 8: goto L24;
                    default: goto L1c;
                }
            L1c:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L24:
                p020ai.r.b(r34)
                goto L61b
            L29:
                java.lang.Object r0 = r1.f41007M
                java.lang.Throwable r0 = (java.lang.Throwable) r0
                p020ai.r.b(r34)
                goto L669
            L32:
                java.lang.Object r0 = r1.f41018b
                q8.xc r0 = (p338q8.AbstractC6200xc) r0
                java.lang.Object r6 = r1.f41016a
                android.view.View r6 = (android.view.View) r6
                java.lang.Object r7 = r1.f41007M
                com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r7 = (com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment) r7
                p020ai.r.b(r34)
                r2 = r16
                goto L59a
            L45:
                int r0 = r1.f41005H
                int r6 = r1.f41029y
                int r7 = r1.f41028x
                int r9 = r1.l
                Pj.j r10 = r1.f41027k
                Pj.v r11 = r1.f41026j
                android.animation.ObjectAnimator r12 = r1.f41025h
                kotlin.jvm.internal.F r14 = r1.f41024g
                java.lang.Object r15 = r1.f41023f
                kotlin.jvm.internal.B r15 = (kotlin.jvm.internal.B) r15
                java.lang.Object r8 = r1.f41022e
                android.animation.ObjectAnimator r8 = (android.animation.ObjectAnimator) r8
                java.lang.Object r13 = r1.f41021d
                android.animation.ObjectAnimator r13 = (android.animation.ObjectAnimator) r13
                java.lang.Object r4 = r1.f41020c
                android.graphics.Rect r4 = (android.graphics.Rect) r4
                java.lang.Object r5 = r1.f41018b
                q8.xc r5 = (p338q8.AbstractC6200xc) r5
                java.lang.Object r2 = r1.f41016a
                android.view.View r2 = (android.view.View) r2
                java.lang.Object r3 = r1.f41007M
                com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r3 = (com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment) r3
                p020ai.r.b(r34)     // Catch: java.lang.Throwable -> L8f
                r32 = r0
                r0 = r34
                r34 = r6
                r6 = r2
                r2 = r16
                r16 = r32
                r32 = r10
                r10 = r3
                r3 = r4
                r4 = r15
                r15 = r13
                r13 = r11
                r11 = r9
                r9 = r8
                r8 = r7
                r7 = r14
                r14 = r12
                r12 = r32
                goto L502
            L8f:
                r0 = move-exception
                r3 = r0
                r2 = r16
                goto L635
            L95:
                int r11 = r1.l
                java.lang.Object r2 = r1.f41023f
                q8.xc r2 = (p338q8.AbstractC6200xc) r2
                java.lang.Object r3 = r1.f41022e
                q8.zc r3 = (p338q8.AbstractC6234zc) r3
                java.lang.Object r4 = r1.f41021d
                android.view.View r4 = (android.view.View) r4
                java.lang.Object r5 = r1.f41020c
                r10 = r5
                Pj.h r10 = (Pj.h) r10
                java.lang.Object r5 = r1.f41018b
                oi.a r5 = (p308oi.a) r5
                java.lang.Object r6 = r1.f41016a
                r9 = r6
                com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r9 = (com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment) r9
                java.lang.Object r6 = r1.f41007M
                Nj.G r6 = (Nj.G) r6
                p020ai.r.b(r34)
                r7 = r11
                r18 = 0
                r11 = r5
                r5 = r4
                r4 = r16
                goto L2c1
            Lc1:
                java.lang.Object r2 = r1.f41007M
                Nj.G r2 = (Nj.G) r2
                p020ai.r.b(r34)
                r13 = r2
                r3 = r11
                r4 = r16
                r18 = 0
                r2 = r34
                goto L201
            Ld2:
                java.lang.Object r2 = r1.f41007M
                Nj.G r2 = (Nj.G) r2
                p020ai.r.b(r34)
                r6 = r34
                r13 = r2
                r3 = r11
                r4 = r16
                r2 = 0
                r5 = 1065353216(0x3f800000, float:1.0)
                goto L178
            Le4:
                java.lang.Object r2 = r1.f41016a
                kotlin.jvm.internal.F r2 = (kotlin.jvm.internal.F) r2
                java.lang.Object r3 = r1.f41007M
                Nj.G r3 = (Nj.G) r3
                p020ai.r.b(r34)
                r13 = r3
                r4 = r16
                r3 = r2
                r2 = r34
                goto L128
            Lf6:
                p020ai.r.b(r34)
                java.lang.Object r2 = r1.f41007M
                r3 = r2
                Nj.G r3 = (Nj.G) r3
                q8.w5 r2 = r9.f40978M
                if (r2 == 0) goto L6a2
                com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$o$a r4 = new com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$o$a
                r4.<init>(r3)
                com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r2 = r2.f73751g0
                r2.j(r4)
                java.lang.String r2 = com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.f40971b0
                androidx.lifecycle.MutableLiveData<com.apple.android.music.common.actionsheet.v> r2 = r9.f40987a0
                androidx.lifecycle.C r4 = r9.getViewLifecycleOwner()
                r1.f41007M = r3
                r1.f41016a = r12
                r5 = 1
                r1.f41006L = r5
                java.lang.Object r2 = com.apple.android.music.common.views.G.g(r2, r4, r1)
                r4 = r16
                if (r2 != r4) goto L126
            L123:
                r2 = r4
                goto L668
            L126:
                r13 = r3
                r3 = r12
            L128:
                r3.f62969a = r2
                com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$o$b r8 = new com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$o$b
                r2 = r11
                kotlin.jvm.internal.B r11 = r1.f41017a0
                r3 = r2
                r2 = 0
                r5 = 1065353216(0x3f800000, float:1.0)
                r8.<init>(r9, r10, r11, r12, r13)
                T r6 = r12.f62969a
                com.apple.android.music.common.actionsheet.v r6 = (com.apple.android.music.common.actionsheet.DialogC3430v) r6
                if (r6 == 0) goto L145
                com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r6 = r6.f41127U
                if (r6 == 0) goto L145
                r6.x(r8)
                kotlin.Unit r6 = kotlin.Unit.f62964a
            L145:
                kotlin.jvm.internal.F<com.google.android.material.bottomsheet.BottomSheetBehavior$c> r6 = r1.f41010U
                r6.f62969a = r8
                com.apple.android.music.b1 r6 = new com.apple.android.music.b1
                r6.<init>()
                com.apple.android.music.model.CollectionItemView r8 = r9.f40977L
                if (r8 == 0) goto L69a
                java.lang.String r8 = r8.getId()
                long r11 = (long) r3
                r6.O(r11, r8)
                long r11 = r6.f37592a
                java.lang.String r6 = com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.f40971b0
                q8.w5 r6 = r9.f40978M
                if (r6 == 0) goto L694
                com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r6 = r6.f73751g0
                androidx.recyclerview.widget.RecyclerView$f r6 = r6.getAdapter()
                if (r6 == 0) goto L17c
                r1.f41007M = r13
                r1.f41016a = r2
                r8 = 2
                r1.f41006L = r8
                java.lang.Object r6 = com.apple.android.music.common.views.G.c(r6, r11, r1)
                if (r6 != r4) goto L178
                goto L123
            L178:
                r8 = r6
                java.lang.Integer r8 = (java.lang.Integer) r8
                goto L17d
            L17c:
                r8 = r2
            L17d:
                if (r8 == 0) goto L691
                java.lang.String r6 = com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.f40971b0
                q8.w5 r6 = r9.f40978M
                if (r6 == 0) goto L68b
                com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r6 = r6.f73751g0
                androidx.recyclerview.widget.RecyclerView$n r6 = r6.getLayoutManager()
                if (r6 == 0) goto L196
                int r8 = r8.intValue()
                android.view.View r8 = r6.E(r8)
                goto L197
            L196:
                r8 = r2
            L197:
                r15.f62969a = r8
                android.os.Bundle r6 = r9.getArguments()
                if (r6 == 0) goto L1c1
                java.lang.String r8 = com.apple.android.music.utils.G.f51118p
                boolean r6 = r6.containsKey(r8)
                r11 = 1
                if (r6 != r11) goto L1c1
                android.os.Bundle r6 = r9.getArguments()
                if (r6 == 0) goto L1bd
                T r12 = r15.f62969a
                android.view.View r12 = (android.view.View) r12
                androidx.cardview.widget.CardView r7 = com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.e1(r9, r6, r7, r12)
                r14.f62969a = r7
                r6.putBoolean(r8, r11)
                kotlin.Unit r6 = kotlin.Unit.f62964a
            L1bd:
                r18 = r2
            L1bf:
                r6 = r13
                goto L218
            L1c1:
                com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r6 = r9.f40979Q
                if (r6 == 0) goto L683
                androidx.lifecycle.H r6 = r6.getLiveHighlightedLineVisualProperties()
                androidx.lifecycle.C r8 = r9.getViewLifecycleOwner()
                r1.f41007M = r13
                r1.f41016a = r2
                r11 = 3
                r1.f41006L = r11
                Nj.l r11 = new Nj.l
                kotlin.coroutines.Continuation r12 = com.apple.android.music.library3.W.c(r1)
                r18 = r2
                r2 = 1
                r11.<init>(r2, r12)
                r11.s()
                com.apple.android.music.common.views.AwaitViewSuspendablesKt$awaitUnhandledEvent$2$observer$1 r12 = new com.apple.android.music.common.views.AwaitViewSuspendablesKt$awaitUnhandledEvent$2$observer$1
                r12.<init>(r6, r11)
                Vi.b r5 = new Vi.b
                r5.<init>(r6, r2, r12)
                r11.u(r5)
                if (r8 == 0) goto L1f6
                r6.observe(r8, r12)
                goto L1f9
            L1f6:
                r6.observeForever(r12)
            L1f9:
                java.lang.Object r2 = r11.r()
                if (r2 != r4) goto L201
                goto L123
            L201:
                android.os.Bundle r2 = (android.os.Bundle) r2
                java.lang.String r5 = com.apple.android.music.utils.G.f51118p
                boolean r5 = r2.containsKey(r5)
                if (r5 == 0) goto L215
                T r5 = r15.f62969a
                android.view.View r5 = (android.view.View) r5
                androidx.cardview.widget.CardView r2 = com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.e1(r9, r2, r7, r5)
                r14.f62969a = r2
            L215:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                goto L1bf
            L218:
                T r2 = r14.f62969a
                android.view.View r2 = (android.view.View) r2
                if (r2 == 0) goto L691
                T r5 = r15.f62969a
                android.view.View r5 = (android.view.View) r5
                if (r5 == 0) goto L680
                java.lang.String r7 = com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.f40971b0
                androidx.databinding.ViewDataBinding r7 = androidx.databinding.g.c(r2)
                q8.zc r7 = (p338q8.AbstractC6234zc) r7
                androidx.databinding.ViewDataBinding r5 = androidx.databinding.g.c(r5)
                q8.xc r5 = (p338q8.AbstractC6200xc) r5
                if (r7 == 0) goto L67e
                if (r5 == 0) goto L67e
                q8.w5 r8 = r9.f40978M
                if (r8 == 0) goto L67a
                com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r8 = r8.f73751g0
                androidx.recyclerview.widget.RecyclerView$n r8 = r8.getLayoutManager()
                boolean r11 = r8 instanceof androidx.recyclerview.widget.LinearLayoutManager
                if (r11 == 0) goto L247
                androidx.recyclerview.widget.LinearLayoutManager r8 = (androidx.recyclerview.widget.LinearLayoutManager) r8
                goto L249
            L247:
                r8 = r18
            L249:
                if (r8 == 0) goto L27d
                q8.w5 r11 = r9.f40978M
                if (r11 == 0) goto L279
                android.view.View r11 = r11.f73757m0
                r12 = 0
                r11.setVisibility(r12)
                int r11 = r8.e1()
                int r12 = r8.f1()
                if (r11 > r12) goto L27d
            L25f:
                android.view.View r13 = r8.E(r11)
                if (r13 == 0) goto L272
                androidx.databinding.ViewDataBinding r13 = androidx.databinding.g.c(r13)
                q8.xc r13 = (p338q8.AbstractC6200xc) r13
                if (r13 == 0) goto L272
                android.widget.FrameLayout r13 = r13.f73857Y
                r13.setAlpha(r0)
            L272:
                if (r11 == r12) goto L27d
                r20 = 1
                int r11 = r11 + 1
                goto L25f
            L279:
                kotlin.jvm.internal.l.m(r17)
                throw r18
            L27d:
                com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$b r8 = com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.f40975f0
                r11 = 2
                float[] r12 = new float[r11]
                r12 = {x06be: FILL_ARRAY_DATA , data: [1065353216, 1065772646} // fill-array
                android.animation.ObjectAnimator r8 = android.animation.ObjectAnimator.ofFloat(r2, r8, r12)
                r11 = 400(0x190, double:1.976E-321)
                r8.setDuration(r11)
                android.view.animation.DecelerateInterpolator r11 = new android.view.animation.DecelerateInterpolator
                r11.<init>()
                r8.setInterpolator(r11)
                r8.start()
                r1.f41007M = r6
                r1.f41016a = r9
                com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$q r11 = r1.f41019b0
                r1.f41018b = r11
                r1.f41020c = r10
                r1.f41021d = r2
                r1.f41022e = r7
                r1.f41023f = r5
                r1.l = r3
                r12 = 4
                r1.f41006L = r12
                r12 = 1
                java.lang.Object r8 = com.apple.android.music.common.views.G.b(r8, r12, r1)
                if (r8 != r4) goto L2b7
                goto L123
            L2b7:
                r32 = r5
                r5 = r2
                r2 = r32
                r32 = r7
                r7 = r3
                r3 = r32
            L2c1:
                q8.w5 r8 = r9.f40978M
                if (r8 == 0) goto L676
                com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r8 = r8.f73751g0
                boolean r8 = r8.f33159V
                if (r8 != 0) goto L2da
                java.lang.String r0 = com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.f40971b0
                java.util.concurrent.CancellationException r0 = new java.util.concurrent.CancellationException
                java.lang.String r1 = "Fragment has been dismissed while waiting for the scale-up animation above to complete. Cancel the coroutine and all further transition animations."
                r0.<init>(r1)
                Nj.H.d(r6, r0)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
            L2da:
                java.lang.String r6 = com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.f40971b0
                r11.invoke()
                android.widget.ImageView r6 = r3.f74087a0
                java.lang.String r8 = "srcSongLyricsLineImage"
                kotlin.jvm.internal.l.f(r6, r8)
                android.view.ViewPropertyAnimator r8 = r6.animate()
                android.view.ViewPropertyAnimator r8 = r8.alpha(r0)
                r11 = 200(0xc8, double:9.9E-322)
                android.view.ViewPropertyAnimator r8 = r8.setDuration(r11)
                android.view.animation.DecelerateInterpolator r11 = new android.view.animation.DecelerateInterpolator
                r11.<init>()
                android.view.ViewPropertyAnimator r8 = r8.setInterpolator(r11)
                com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$o$c r11 = new com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$o$c
                r11.<init>(r6)
                android.view.ViewPropertyAnimator r6 = r8.setListener(r11)
                r6.start()
                com.apple.android.music.common.views.CustomTextView r3 = r3.f74085Y
                java.lang.String r6 = "dstSongLyricsLine"
                kotlin.jvm.internal.l.f(r3, r6)
                android.view.ViewPropertyAnimator r3 = r3.animate()
                r6 = 1065353216(0x3f800000, float:1.0)
                android.view.ViewPropertyAnimator r3 = r3.alpha(r6)
                r11 = 250(0xfa, double:1.235E-321)
                android.view.ViewPropertyAnimator r3 = r3.setDuration(r11)
                r11 = 50
                android.view.ViewPropertyAnimator r3 = r3.setStartDelay(r11)
                android.view.animation.AccelerateInterpolator r6 = new android.view.animation.AccelerateInterpolator
                r6.<init>()
                android.view.ViewPropertyAnimator r3 = r3.setInterpolator(r6)
                r3.start()
                com.google.android.material.card.MaterialCardView r3 = r2.f73858Z
                java.lang.String r6 = "outline"
                kotlin.jvm.internal.l.f(r3, r6)
                int r6 = r3.getWidth()
                int r8 = r3.getHeight()
                android.graphics.Rect r11 = new android.graphics.Rect
                r11.<init>()
                r3.getDrawingRect(r11)
                q8.w5 r12 = r9.f40978M
                if (r12 == 0) goto L672
                android.widget.FrameLayout r12 = r12.f73743Y
                r12.offsetDescendantRectToMyCoords(r3, r11)
                r3 = 2
                int[] r12 = new int[r3]
                q8.w5 r3 = r9.f40978M
                if (r3 == 0) goto L66c
                android.widget.FrameLayout r3 = r3.f73743Y
                r3.getLocationOnScreen(r12)
                r19 = 0
                r3 = r12[r19]
                int r12 = r11.left
                int r12 = r12 + r3
                r5.getLeft()
                r5.getTop()
                r5.getWidth()
                r5.getHeight()
                v5.a r3 = new v5.a
                r3.<init>()
                float r13 = p433v5.C6334a.f77253b
                r3.f77254a = r13
                int r13 = r5.getLeft()
                float r13 = (float) r13
                int r14 = r5.getTop()
                float r14 = (float) r14
                float r15 = (float) r12
                r16 = r0
                int r0 = r11.top
                float r0 = (float) r0
                r27 = r0
                android.graphics.Path r0 = new android.graphics.Path
                r0.<init>()
                r0.moveTo(r13, r14)
                float r21 = r15 - r13
                float r22 = r27 - r14
                float r23 = r21 * r21
                float r24 = r22 * r22
                float r24 = r24 + r23
                float r23 = r13 + r15
                r25 = 1073741824(0x40000000, float:2.0)
                r34 = r0
                float r0 = r23 / r25
                float r23 = r14 + r27
                r28 = r2
                float r2 = r23 / r25
                r23 = 1048576000(0x3e800000, float:0.25)
                float r23 = r23 * r24
                int r26 = (r14 > r27 ? 1 : (r14 == r27 ? 0 : -1))
                if (r26 <= 0) goto L3b7
                r26 = 1
                goto L3b9
            L3b7:
                r26 = 0
            L3b9:
                float r29 = java.lang.Math.abs(r21)
                float r30 = java.lang.Math.abs(r22)
                int r29 = (r29 > r30 ? 1 : (r29 == r30 ? 0 : -1))
                if (r29 >= 0) goto L3e5
                float r22 = r22 * r25
                float r24 = r24 / r22
                float r21 = java.lang.Math.abs(r24)
                if (r26 == 0) goto L3d4
                float r21 = r27 + r21
                r22 = r15
                goto L3d8
            L3d4:
                float r21 = r14 + r21
                r22 = r13
            L3d8:
                float r24 = r23 * r16
                float r24 = r24 * r16
                r29 = r7
                r30 = r9
                r7 = r21
                r9 = r22
                goto L3f9
            L3e5:
                float r21 = r21 * r25
                float r24 = r24 / r21
                if (r26 == 0) goto L3f2
                float r24 = r13 + r24
                r21 = r14
                r22 = r24
                goto L3d8
            L3f2:
                float r21 = r15 - r24
                r22 = r21
                r21 = r27
                goto L3d8
            L3f9:
                float r21 = r0 - r9
                float r22 = r2 - r7
                float r21 = r21 * r21
                float r22 = r22 * r22
                float r22 = r22 + r21
                float r3 = r3.f77254a
                float r23 = r23 * r3
                float r23 = r23 * r3
                int r3 = (r22 > r24 ? 1 : (r22 == r24 ? 0 : -1))
                if (r3 >= 0) goto L40e
                goto L417
            L40e:
                int r3 = (r22 > r23 ? 1 : (r22 == r23 ? 0 : -1))
                if (r3 <= 0) goto L415
                r24 = r23
                goto L417
            L415:
                r24 = r16
            L417:
                int r3 = (r24 > r16 ? 1 : (r24 == r16 ? 0 : -1))
                if (r3 == 0) goto L430
                float r3 = r24 / r22
                r16 = r10
                r31 = r11
                double r10 = (double) r3
                double r10 = java.lang.Math.sqrt(r10)
                float r3 = (float) r10
                float r9 = I6.P.a(r9, r0, r3, r0)
                float r7 = I6.P.a(r7, r2, r3, r2)
                goto L434
            L430:
                r16 = r10
                r31 = r11
            L434:
                float r13 = r13 + r9
                float r22 = r13 / r25
                float r14 = r14 + r7
                float r23 = r14 / r25
                float r9 = r9 + r15
                float r24 = r9 / r25
                float r7 = r7 + r27
                float r25 = r7 / r25
                r21 = r34
                r26 = r15
                r21.cubicTo(r22, r23, r24, r25, r26, r27)
                r0 = r21
                com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$a r2 = com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.f40972c0
                r3 = r18
                android.animation.ObjectAnimator r0 = android.animation.ObjectAnimator.ofObject(r5, r2, r3, r0)
                r2 = 1000(0x3e8, double:4.94E-321)
                r0.setDuration(r2)
                android.view.animation.AccelerateInterpolator r7 = new android.view.animation.AccelerateInterpolator
                r7.<init>()
                r0.setInterpolator(r7)
                com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$d r7 = com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.f40973d0
                com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$c r9 = com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.f40974e0
                android.util.Size r10 = new android.util.Size
                int r11 = r5.getWidth()
                int r13 = r5.getHeight()
                r10.<init>(r11, r13)
                android.util.Size r11 = new android.util.Size
                r11.<init>(r6, r8)
                android.util.Size[] r10 = new android.util.Size[]{r10, r11}
                android.animation.ObjectAnimator r7 = android.animation.ObjectAnimator.ofObject(r5, r7, r9, r10)
                r7.setDuration(r2)
                android.view.animation.AccelerateInterpolator r9 = new android.view.animation.AccelerateInterpolator
                r9.<init>()
                r7.setInterpolator(r9)
                com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$b r9 = com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.f40975f0
                r11 = 2
                float[] r10 = new float[r11]
                r10 = {x06c6: FILL_ARRAY_DATA , data: [1065772646, 1065353216} // fill-array
                android.animation.ObjectAnimator r9 = android.animation.ObjectAnimator.ofFloat(r5, r9, r10)
                r9.setDuration(r2)
                android.view.animation.AccelerateInterpolator r2 = new android.view.animation.AccelerateInterpolator
                r2.<init>()
                r9.setInterpolator(r2)
                kotlin.jvm.internal.B r2 = new kotlin.jvm.internal.B
                r2.<init>()
                kotlin.jvm.internal.F r14 = new kotlin.jvm.internal.F
                r14.<init>()
                Pj.j r3 = r16.iterator()     // Catch: java.lang.Throwable -> L62e
                r11 = r3
                r21 = r4
                r13 = r7
                r15 = r14
                r10 = r29
                r3 = r31
                r14 = r0
                r4 = r2
                r7 = r6
                r6 = r8
                r8 = r9
                r0 = r12
                r12 = r16
                r2 = r28
                r9 = r30
            L4c2:
                r1.f41007M = r9     // Catch: java.lang.Throwable -> L62a
                r1.f41016a = r5     // Catch: java.lang.Throwable -> L62a
                r1.f41018b = r2     // Catch: java.lang.Throwable -> L62a
                r1.f41020c = r3     // Catch: java.lang.Throwable -> L62a
                r1.f41021d = r14     // Catch: java.lang.Throwable -> L62a
                r1.f41022e = r8     // Catch: java.lang.Throwable -> L62a
                r1.f41023f = r4     // Catch: java.lang.Throwable -> L62a
                r1.f41024g = r15     // Catch: java.lang.Throwable -> L62a
                r1.f41025h = r13     // Catch: java.lang.Throwable -> L62a
                r1.f41026j = r12     // Catch: java.lang.Throwable -> L62a
                r1.f41027k = r11     // Catch: java.lang.Throwable -> L62a
                r1.l = r10     // Catch: java.lang.Throwable -> L62a
                r1.f41028x = r7     // Catch: java.lang.Throwable -> L62a
                r1.f41029y = r6     // Catch: java.lang.Throwable -> L62a
                r1.f41005H = r0     // Catch: java.lang.Throwable -> L62a
                r16 = r0
                r0 = 5
                r1.f41006L = r0     // Catch: java.lang.Throwable -> L62a
                java.lang.Object r0 = r11.a(r1)     // Catch: java.lang.Throwable -> L62a
                r22 = r2
                r2 = r21
                if (r0 != r2) goto L4f1
                goto L668
            L4f1:
                r34 = r8
                r8 = r7
                r7 = r15
                r15 = r14
                r14 = r13
                r13 = r12
                r12 = r11
                r11 = r10
                r10 = r9
                r9 = r34
                r34 = r6
                r6 = r5
                r5 = r22
            L502:
                java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> L541
                boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> L541
                if (r0 == 0) goto L55e
                java.lang.Object r0 = r12.next()     // Catch: java.lang.Throwable -> L541
                java.lang.Number r0 = (java.lang.Number) r0     // Catch: java.lang.Throwable -> L541
                float r0 = r0.floatValue()     // Catch: java.lang.Throwable -> L541
                r21 = r0
                r0 = 1000(0x3e8, float:1.401E-42)
                float r0 = (float) r0     // Catch: java.lang.Throwable -> L541
                float r0 = r0 * r21
                r22 = r5
                r23 = r6
                double r5 = (double) r0     // Catch: java.lang.Throwable -> L541
                long r5 = p347qi.a.c(r5)     // Catch: java.lang.Throwable -> L541
                r15.setCurrentPlayTime(r5)     // Catch: java.lang.Throwable -> L541
                r14.setCurrentPlayTime(r5)     // Catch: java.lang.Throwable -> L541
                r9.setCurrentPlayTime(r5)     // Catch: java.lang.Throwable -> L541
                boolean r0 = r4.f62965a     // Catch: java.lang.Throwable -> L541
                if (r0 != 0) goto L548
                r0 = 1056964608(0x3f000000, float:0.5)
                int r0 = (r21 > r0 ? 1 : (r21 == r0 ? 0 : -1))
                if (r0 <= 0) goto L548
                r5 = 1
                r4.f62965a = r5     // Catch: java.lang.Throwable -> L541
                com.apple.android.music.common.actionsheet.lyrics.l r0 = com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.f1(r10, r11)     // Catch: java.lang.Throwable -> L541
                r7.f62969a = r0     // Catch: java.lang.Throwable -> L541
                goto L548
            L541:
                r0 = move-exception
                r4 = r3
                r14 = r7
                r11 = r13
            L545:
                r3 = r0
                goto L635
            L548:
                r0 = r15
                r15 = r7
                r7 = r8
                r8 = r9
                r9 = r10
                r10 = r11
                r11 = r12
                r12 = r13
                r13 = r14
                r14 = r0
                r6 = r34
                r21 = r2
                r0 = r16
                r2 = r22
                r5 = r23
                goto L4c2
            L55e:
                r22 = r5
                r23 = r6
                kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L541
                r4 = 0
                r13.a(r4)     // Catch: java.lang.Throwable -> L623
                java.lang.String r0 = com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.f40971b0
                int r0 = r3.top
                T r0 = r7.f62969a
                oi.l r0 = (p308oi.l) r0
                if (r0 == 0) goto L59f
                r1.f41007M = r10
                r5 = r23
                r1.f41016a = r5
                r3 = r22
                r1.f41018b = r3
                r1.f41020c = r4
                r1.f41021d = r4
                r1.f41022e = r4
                r1.f41023f = r4
                r1.f41024g = r4
                r1.f41025h = r4
                r1.f41026j = r4
                r1.f41027k = r4
                r4 = 6
                r1.f41006L = r4
                java.lang.Object r0 = r0.invoke(r1)
                if (r0 != r2) goto L597
                goto L668
            L597:
                r0 = r3
                r6 = r5
                r7 = r10
            L59a:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                r5 = r0
                r10 = r7
                goto L5a5
            L59f:
                r3 = r22
                r5 = r23
                r6 = r5
                r5 = r3
            L5a5:
                java.lang.String r0 = com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.f40971b0
                q8.w5 r0 = r10.f40978M
                if (r0 == 0) goto L61e
                android.view.View r0 = r0.f73757m0
                r3 = 8
                r0.setVisibility(r3)
                android.widget.FrameLayout r0 = r5.f73857Y
                r4 = 1065353216(0x3f800000, float:1.0)
                r0.setAlpha(r4)
                android.util.Property r0 = android.view.View.ALPHA
                r11 = 2
                float[] r4 = new float[r11]
                r4 = {x06ce: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
                com.google.android.material.card.MaterialCardView r5 = r5.f73858Z
                android.animation.ObjectAnimator r4 = android.animation.ObjectAnimator.ofFloat(r5, r0, r4)
                android.view.animation.AccelerateInterpolator r5 = new android.view.animation.AccelerateInterpolator
                r5.<init>()
                r4.setInterpolator(r5)
                float[] r5 = new float[r11]
                r5 = {x06d6: FILL_ARRAY_DATA , data: [1065353216, 0} // fill-array
                android.animation.ObjectAnimator r0 = android.animation.ObjectAnimator.ofFloat(r6, r0, r5)
                android.view.animation.DecelerateInterpolator r5 = new android.view.animation.DecelerateInterpolator
                r5.<init>()
                r0.setInterpolator(r5)
                android.animation.AnimatorSet r5 = new android.animation.AnimatorSet
                r5.<init>()
                android.animation.Animator[] r6 = new android.animation.Animator[r11]
                r19 = 0
                r6[r19] = r4
                r20 = 1
                r6[r20] = r0
                r5.playTogether(r6)
                r11 = 400(0x190, double:1.976E-321)
                r5.setDuration(r11)
                r5.start()
                r4 = 0
                r1.f41007M = r4
                r1.f41016a = r4
                r1.f41018b = r4
                r1.f41020c = r4
                r1.f41021d = r4
                r1.f41022e = r4
                r1.f41023f = r4
                r1.f41024g = r4
                r1.f41025h = r4
                r1.f41026j = r4
                r1.f41027k = r4
                r1.f41006L = r3
                r11 = 1
                java.lang.Object r0 = com.apple.android.music.common.views.G.b(r5, r11, r1)
                if (r0 != r2) goto L61b
                goto L668
            L61b:
                java.lang.String r0 = com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.f40971b0
                goto L67e
            L61e:
                r4 = 0
                kotlin.jvm.internal.l.m(r17)
                throw r4
            L623:
                r0 = move-exception
                goto L63e
            L625:
                r4 = r3
                r11 = r12
                r14 = r15
                goto L545
            L62a:
                r0 = move-exception
                r2 = r21
                goto L625
            L62e:
                r0 = move-exception
                r2 = r4
                r3 = r0
                r11 = r16
                r4 = r31
            L635:
                throw r3     // Catch: java.lang.Throwable -> L636
            L636:
                r0 = move-exception
                Ij.b.c(r11, r3)     // Catch: java.lang.Throwable -> L63b
                throw r0     // Catch: java.lang.Throwable -> L63b
            L63b:
                r0 = move-exception
                r3 = r4
                r7 = r14
            L63e:
                java.lang.String r4 = com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.f40971b0
                int r3 = r3.top
                T r3 = r7.f62969a
                oi.l r3 = (p308oi.l) r3
                if (r3 == 0) goto L66b
                r1.f41007M = r0
                r4 = 0
                r1.f41016a = r4
                r1.f41018b = r4
                r1.f41020c = r4
                r1.f41021d = r4
                r1.f41022e = r4
                r1.f41023f = r4
                r1.f41024g = r4
                r1.f41025h = r4
                r1.f41026j = r4
                r1.f41027k = r4
                r4 = 7
                r1.f41006L = r4
                java.lang.Object r1 = r3.invoke(r1)
                if (r1 != r2) goto L669
            L668:
                return r2
            L669:
                kotlin.Unit r1 = kotlin.Unit.f62964a
            L66b:
                throw r0
            L66c:
                kotlin.jvm.internal.l.m(r17)
                r18 = 0
                throw r18
            L672:
                kotlin.jvm.internal.l.m(r17)
                throw r18
            L676:
                kotlin.jvm.internal.l.m(r17)
                throw r18
            L67a:
                kotlin.jvm.internal.l.m(r17)
                throw r18
            L67e:
                kotlin.Unit r0 = kotlin.Unit.f62964a
            L680:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                goto L691
            L683:
                java.lang.String r0 = "mLyricsViewModel"
                kotlin.jvm.internal.l.m(r0)
                r18 = 0
                throw r18
            L68b:
                r18 = r2
                kotlin.jvm.internal.l.m(r17)
                throw r18
            L691:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
            L694:
                r18 = r2
                kotlin.jvm.internal.l.m(r17)
                throw r18
            L69a:
                r18 = r2
                java.lang.String r0 = "mItemToShare"
                kotlin.jvm.internal.l.m(r0)
                throw r18
            L6a2:
                r18 = 0
                kotlin.jvm.internal.l.m(r17)
                throw r18
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class p implements p308oi.l<java.lang.Throwable, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment f41040a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<android.view.View> f41041b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<com.apple.android.music.common.actionsheet.DialogC3430v> f41042c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.q f41043d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<com.google.android.material.bottomsheet.BottomSheetBehavior.c> f41044e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<android.view.View> f41045f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.B f41046g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ android.view.View f41047h;

        public p(com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r1, kotlin.jvm.internal.F r2, kotlin.jvm.internal.F r3, com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.q r4, kotlin.jvm.internal.F r5, kotlin.jvm.internal.F r6, kotlin.jvm.internal.B r7, android.view.View r8) {
                r0 = this;
                r0.<init>()
                r0.f41040a = r1
                r0.f41041b = r2
                r0.f41042c = r3
                r0.f41043d = r4
                r0.f41044e = r5
                r0.f41045f = r6
                r0.f41046g = r7
                r0.f41047h = r8
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(java.lang.Throwable r5) {
                r4 = this;
                java.lang.Throwable r5 = (java.lang.Throwable) r5
                java.lang.String r0 = com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.f40971b0
                java.util.Objects.toString(r5)
                kotlin.jvm.internal.F<com.apple.android.music.common.actionsheet.v> r0 = r4.f41042c
                com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r1 = r4.f41040a
                r2 = 0
                if (r5 == 0) goto L41
                q8.w5 r5 = r1.f40978M
                if (r5 == 0) goto L3b
                android.view.View r5 = r5.f73757m0
                r3 = 8
                r5.setVisibility(r3)
                kotlin.jvm.internal.F<android.view.View> r5 = r4.f41041b
                T r5 = r5.f62969a
                android.view.View r5 = (android.view.View) r5
                if (r5 == 0) goto L26
                r3 = 1065353216(0x3f800000, float:1.0)
                r5.setAlpha(r3)
            L26:
                T r5 = r0.f62969a
                com.apple.android.music.common.actionsheet.v r5 = (com.apple.android.music.common.actionsheet.DialogC3430v) r5
                if (r5 == 0) goto L41
                com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r5 = r5.f41127U
                if (r5 == 0) goto L41
                int r5 = r5.f54409n0
                r3 = 4
                if (r5 != r3) goto L41
                com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$q r5 = r4.f41043d
                r5.invoke()
                goto L41
            L3b:
                java.lang.String r4 = "mBinding"
                kotlin.jvm.internal.l.m(r4)
                throw r2
            L41:
                kotlin.jvm.internal.F<com.google.android.material.bottomsheet.BottomSheetBehavior$c> r5 = r4.f41044e
                T r5 = r5.f62969a
                com.google.android.material.bottomsheet.BottomSheetBehavior$c r5 = (com.google.android.material.bottomsheet.BottomSheetBehavior.c) r5
                if (r5 == 0) goto L59
                r5.toString()
                T r0 = r0.f62969a
                com.apple.android.music.common.actionsheet.v r0 = (com.apple.android.music.common.actionsheet.DialogC3430v) r0
                if (r0 == 0) goto L59
                com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r0 = r0.f41127U
                if (r0 == 0) goto L59
                r0.I(r5)
            L59:
                kotlin.jvm.internal.F<android.view.View> r5 = r4.f41045f
                T r5 = r5.f62969a
                android.view.View r5 = (android.view.View) r5
                if (r5 == 0) goto L76
                android.view.View r0 = r4.f41047h
                boolean r3 = r0 instanceof android.view.ViewGroup
                if (r3 == 0) goto L6a
                android.view.ViewGroup r0 = (android.view.ViewGroup) r0
                goto L6b
            L6a:
                r0 = r2
            L6b:
                if (r0 == 0) goto L76
                android.view.ViewGroupOverlay r0 = r0.getOverlay()
                if (r0 == 0) goto L76
                r0.remove(r5)
            L76:
                kotlin.jvm.internal.B r4 = r4.f41046g
                boolean r4 = r4.f62965a
                if (r4 != 0) goto L8c
                com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r4 = r1.f40979Q
                if (r4 == 0) goto L86
                com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$d r5 = com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.d.VISIBLE
                r4.notifyShareLyricsLifetime(r5)
                goto L8c
            L86:
                java.lang.String r4 = "mLyricsViewModel"
                kotlin.jvm.internal.l.m(r4)
                throw r2
            L8c:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class q implements p308oi.a<kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<com.apple.android.music.common.actionsheet.DialogC3430v> f41048a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment f41049b;

        public q(kotlin.jvm.internal.F<com.apple.android.music.common.actionsheet.DialogC3430v> r1, com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r2) {
                r0 = this;
                r0.<init>()
                r0.f41048a = r1
                r0.f41049b = r2
                return
        }

        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r3 = this;
                kotlin.jvm.internal.F<com.apple.android.music.common.actionsheet.v> r0 = r3.f41048a
                T r1 = r0.f62969a
                com.apple.android.music.common.actionsheet.v r1 = (com.apple.android.music.common.actionsheet.DialogC3430v) r1
                if (r1 == 0) goto L1e
                android.view.Window r1 = r1.getWindow()
                if (r1 == 0) goto L1e
                com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r3 = r3.f41049b
                android.content.Context r3 = r3.requireContext()
                r2 = 2131099698(0x7f060032, float:1.7811757E38)
                int r3 = r3.getColor(r2)
                r1.setNavigationBarColor(r3)
            L1e:
                T r3 = r0.f62969a
                com.apple.android.music.common.actionsheet.v r3 = (com.apple.android.music.common.actionsheet.DialogC3430v) r3
                if (r3 == 0) goto L2c
                com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r3 = r3.f41127U
                if (r3 == 0) goto L2c
                r0 = 3
                r3.M(r0)
            L2c:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class r implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.view.View f41050a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment f41051b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f41052c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ android.view.View f41053d;

        public r(android.view.View r1, com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r2, int r3, android.view.View r4) {
                r0 = this;
                r0.<init>()
                r0.f41050a = r1
                r0.f41051b = r2
                r0.f41052c = r3
                r0.f41053d = r4
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r14 = this;
                kotlin.jvm.internal.B r7 = new kotlin.jvm.internal.B
                r7.<init>()
                r0 = 7
                r1 = 0
                r12 = 0
                Pj.c r8 = Pj.k.a(r1, r0, r12)
                kotlin.jvm.internal.F r6 = new kotlin.jvm.internal.F
                r6.<init>()
                kotlin.jvm.internal.F r2 = new kotlin.jvm.internal.F
                r2.<init>()
                kotlin.jvm.internal.F r3 = new kotlin.jvm.internal.F
                r3.<init>()
                kotlin.jvm.internal.F r5 = new kotlin.jvm.internal.F
                r5.<init>()
                com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$q r4 = new com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$q
                com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r1 = r14.f41051b
                r4.<init>(r3, r1)
                androidx.lifecycle.C r0 = r1.getViewLifecycleOwner()
                java.lang.String r9 = "getViewLifecycleOwner(...)"
                kotlin.jvm.internal.l.f(r0, r9)
                androidx.lifecycle.x r13 = E.a.g(r0)
                com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$o r0 = new com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$o
                r9 = r7
                android.view.View r7 = r14.f41053d
                int r14 = r14.f41052c
                r11 = 0
                r10 = r5
                r5 = r2
                r2 = r3
                r3 = r10
                r10 = r4
                r4 = r14
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
                r4 = r3
                r3 = r2
                r2 = r5
                r5 = r4
                r4 = r10
                r14 = 3
                Nj.J0 r14 = Nj.C1699g.c(r13, r12, r12, r0, r14)
                com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$p r0 = new com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$p
                r8 = r7
                r7 = r9
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
                r14.G(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class s implements android.content.DialogInterface.OnShowListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment f41054a;

        public s(com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f41054a = r1
                return
        }

        @Override // android.content.DialogInterface.OnShowListener
        public final void onShow(android.content.DialogInterface r1) {
                r0 = this;
                com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r0 = r0.f41054a
                com.apple.android.music.utils.ExtensionsKt.w(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class t extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment f41055a;

        public t(com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r1) {
                r0 = this;
                r0.f41055a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r0 = r0.f41055a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class u extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment f41056a;

        public u(com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r1) {
                r0 = this;
                r0.f41056a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r0 = r0.f41056a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class v extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment f41057a;

        public v(com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r1) {
                r0 = this;
                r0.f41057a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r1 = r1.f41057a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class w extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment f41058a;

        public w(com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r1) {
                r0 = this;
                r0.f41058a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r0 = r0.f41058a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class x extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.w f41059a;

        public x(com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.w r1) {
                r0 = this;
                r0.f41059a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$w r0 = r0.f41059a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class y extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f41060a;

        public y(p020ai.k r1) {
                r0 = this;
                r0.f41060a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f41060a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class z extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f41061a;

        public z(p020ai.k r1) {
                r0 = this;
                r0.f41061a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f41061a
                java.lang.Object r1 = r1.getValue()
                androidx.lifecycle.g0 r1 = (androidx.lifecycle.g0) r1
                boolean r0 = r1 instanceof androidx.lifecycle.InterfaceC2919q
                if (r0 == 0) goto Lf
                androidx.lifecycle.q r1 = (androidx.lifecycle.InterfaceC2919q) r1
                goto L10
            Lf:
                r1 = 0
            L10:
                if (r1 == 0) goto L17
                s3.a r1 = r1.getDefaultViewModelCreationExtras()
                return r1
            L17:
                s3.a$a r1 = p374s3.a.C0822a.f75177b
                return r1
        }
    }

    static {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class<com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment> r1 = com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.class
            r0.append(r1)
            java.lang.String r1 = ".BUNDLE_IS_ORIENTATION_CHANGE"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.f40971b0 = r0
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$a r0 = new com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$a
            java.lang.String r1 = "position"
            java.lang.Class<android.graphics.PointF> r2 = android.graphics.PointF.class
            r0.<init>(r2, r1)
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.f40972c0 = r0
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$d r0 = new com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$d
            java.lang.String r1 = "size"
            java.lang.Class<android.util.Size> r2 = android.util.Size.class
            r0.<init>(r2, r1)
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.f40973d0 = r0
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$c r0 = new com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$c
            r0.<init>()
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.f40974e0 = r0
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$b r0 = new com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$b
            java.lang.String r1 = "scaleXY"
            java.lang.Class r2 = java.lang.Float.TYPE
            r0.<init>(r2, r1)
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.f40975f0 = r0
            return
    }

    public ShareLyricsActionSheetFragment() {
            r5 = this;
            r5.<init>()
            java.lang.String r0 = com.apple.android.music.playback.util.LocaleUtil.getSystemLyricsLanguage()
            r5.f40976H = r0
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel> r1 = com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$t r2 = new com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$t
            r2.<init>(r5)
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$u r3 = new com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$u
            r3.<init>(r5)
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$v r4 = new com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$v
            r4.<init>(r5)
            androidx.lifecycle.d0 r1 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f40980T = r1
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$w r1 = new com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$w
            r1.<init>(r5)
            ai.m r2 = p020ai.m.NONE
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$x r3 = new com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$x
            r3.<init>(r1)
            ai.k r1 = p020ai.l.a(r2, r3)
            java.lang.Class<com.apple.android.music.common.actionsheet.lyrics.ShareLyricsLineStateViewModel> r2 = com.apple.android.music.common.actionsheet.lyrics.ShareLyricsLineStateViewModel.class
            vi.d r0 = r0.b(r2)
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$y r2 = new com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$y
            r2.<init>(r1)
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$z r3 = new com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$z
            r3.<init>(r1)
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$A r4 = new com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$A
            r4.<init>(r5, r1)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r0, r2, r3, r4)
            r5.f40981U = r0
            r0 = -1
            r5.f40983W = r0
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r5.f40985Y = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r5.f40987a0 = r0
            return
    }

    public static final androidx.cardview.widget.CardView e1(com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r12, android.os.Bundle r13, android.view.View r14, android.view.View r15) {
            r0 = 1
            r1 = 0
            java.lang.String r2 = com.apple.android.music.utils.G.f51118p
            boolean r2 = r13.getBoolean(r2)
            r3 = 0
            if (r2 != 0) goto L113
            boolean r2 = r14 instanceof android.view.ViewGroup
            if (r2 == 0) goto L12
            android.view.ViewGroup r14 = (android.view.ViewGroup) r14
            goto L13
        L12:
            r14 = r3
        L13:
            if (r14 == 0) goto L113
            android.view.LayoutInflater r2 = r12.getLayoutInflater()
            q8.W2 r4 = androidx.databinding.g.f30585b
            r5 = 2131560229(0x7f0d0725, float:1.8745824E38)
            androidx.databinding.ViewDataBinding r2 = androidx.databinding.g.d(r2, r5, r14, r1, r4)
            q8.zc r2 = (p338q8.AbstractC6234zc) r2
            java.lang.String r4 = com.apple.android.music.utils.G.f51119q
            int r4 = r13.getInt(r4)
            java.lang.String r5 = com.apple.android.music.utils.G.f51120r
            int r5 = r13.getInt(r5)
            java.lang.String r6 = com.apple.android.music.utils.G.f51121s
            int r6 = r13.getInt(r6)
            java.lang.String r7 = com.apple.android.music.utils.G.f51122t
            int r7 = r13.getInt(r7)
            java.lang.String r8 = com.apple.android.music.utils.G.f51124v
            byte[] r8 = r13.getByteArray(r8)
            if (r8 == 0) goto L4a
            int r9 = r8.length
            android.graphics.Bitmap r8 = android.graphics.BitmapFactory.decodeByteArray(r8, r1, r9)
            goto L4b
        L4a:
            r8 = r3
        L4b:
            java.lang.String r9 = com.apple.android.music.utils.G.f51123u
            byte[] r13 = r13.getByteArray(r9)
            if (r13 == 0) goto L58
            int r3 = r13.length
            android.graphics.Bitmap r3 = android.graphics.BitmapFactory.decodeByteArray(r13, r1, r3)
        L58:
            int r13 = android.os.Build.VERSION.SDK_INT
            r9 = 35
            if (r13 >= r9) goto L92
            kotlin.jvm.internal.H r13 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.common.MainActivityViewModel> r9 = com.apple.android.music.common.MainActivityViewModel.class
            vi.d r13 = r13.b(r9)
            com.apple.android.music.common.actionsheet.lyrics.i r9 = new com.apple.android.music.common.actionsheet.lyrics.i
            r9.<init>(r12, r1)
            com.apple.android.music.common.actionsheet.lyrics.j r10 = new com.apple.android.music.common.actionsheet.lyrics.j
            r10.<init>(r12, r1)
            com.apple.android.music.common.actionsheet.lyrics.k r11 = new com.apple.android.music.common.actionsheet.lyrics.k
            r11.<init>(r12)
            androidx.lifecycle.d0 r12 = androidx.fragment.app.a0.a(r12, r13, r9, r10, r11)
            java.lang.Object r12 = r12.getValue()
            com.apple.android.music.common.MainActivityViewModel r12 = (com.apple.android.music.common.MainActivityViewModel) r12
            androidx.lifecycle.MutableLiveData r12 = r12.getLiveStatusBarHeight()
            java.lang.Object r12 = r12.getValue()
            java.lang.Integer r12 = (java.lang.Integer) r12
            if (r12 == 0) goto L90
            int r12 = r12.intValue()
            goto L91
        L90:
            r12 = r1
        L91:
            int r5 = r5 - r12
        L92:
            androidx.cardview.widget.CardView r12 = r2.f74086Z
            r12.setLeft(r4)
            androidx.cardview.widget.CardView r12 = r2.f74086Z
            r12.setTop(r5)
            com.apple.android.music.common.views.CustomTextView r13 = r2.f74085Y
            if (r15 == 0) goto Lbc
            androidx.databinding.ViewDataBinding r15 = androidx.databinding.g.c(r15)
            q8.xc r15 = (p338q8.AbstractC6200xc) r15
            if (r15 == 0) goto Lbc
            com.apple.android.music.common.views.CustomTextView r9 = r15.f73860b0
            int r9 = r9.getWidth()
            android.view.ViewGroup$LayoutParams r10 = r13.getLayoutParams()
            r10.width = r9
            r13.setLayoutParams(r10)
            java.lang.String r15 = r15.f73864f0
            r2.o0(r15)
        Lbc:
            r13.setSelected(r0)
            java.lang.String r13 = "getResources(...)"
            if (r8 == 0) goto Ld4
            android.content.res.Resources r15 = r14.getResources()
            kotlin.jvm.internal.l.f(r15, r13)
            android.graphics.drawable.BitmapDrawable r9 = new android.graphics.drawable.BitmapDrawable
            r9.<init>(r15, r8)
            android.widget.ImageView r15 = r2.f74084X
            r15.setImageDrawable(r9)
        Ld4:
            android.widget.ImageView r15 = r2.f74087a0
            if (r3 == 0) goto Le7
            android.content.res.Resources r8 = r14.getResources()
            kotlin.jvm.internal.l.f(r8, r13)
            android.graphics.drawable.BitmapDrawable r13 = new android.graphics.drawable.BitmapDrawable
            r13.<init>(r8, r3)
            r15.setImageDrawable(r13)
        Le7:
            android.graphics.PorterDuff$Mode r13 = android.graphics.PorterDuff.Mode.ADD
            android.view.View[] r13 = new android.view.View[r0]
            r13[r1] = r15
            com.apple.android.music.player.f1.k(r13)
            boolean r13 = r2.v()
            if (r13 == 0) goto Lf9
            r2.n()
        Lf9:
            r13 = 1073741824(0x40000000, float:2.0)
            int r15 = android.view.View.MeasureSpec.makeMeasureSpec(r6, r13)
            int r13 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r13)
            r12.measure(r15, r13)
            int r6 = r6 + r4
            int r7 = r7 + r5
            r12.layout(r4, r5, r6, r7)
            android.view.ViewGroupOverlay r13 = r14.getOverlay()
            r13.add(r12)
            return r12
        L113:
            return r3
    }

    public static final com.apple.android.music.common.actionsheet.lyrics.l f1(com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r13, int r14) {
            r0 = 0
            r1 = 1
            q8.w5 r13 = r13.f40978M
            r2 = 0
            if (r13 == 0) goto Lb1
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r13 = r13.f73751g0
            androidx.recyclerview.widget.RecyclerView$n r13 = r13.getLayoutManager()
            boolean r3 = r13 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r3 == 0) goto L14
            androidx.recyclerview.widget.LinearLayoutManager r13 = (androidx.recyclerview.widget.LinearLayoutManager) r13
            goto L15
        L14:
            r13 = r2
        L15:
            if (r13 == 0) goto Lb0
            int r3 = r13.e1()
            int r4 = r13.f1()
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            if (r3 > r4) goto L99
        L26:
            if (r3 == r14) goto L95
            android.view.View r6 = r13.E(r3)
            if (r6 == 0) goto L95
            androidx.databinding.ViewDataBinding r6 = androidx.databinding.g.c(r6)
            q8.xc r6 = (p338q8.AbstractC6200xc) r6
            if (r6 == 0) goto L95
            r7 = 0
            if (r3 >= r14) goto L3c
            r8 = -1021968384(0xffffffffc3160000, float:-150.0)
            goto L42
        L3c:
            if (r3 <= r14) goto L41
            r8 = 1125515264(0x43160000, float:150.0)
            goto L42
        L41:
            r8 = r7
        L42:
            int r9 = r3 - r14
            int r9 = java.lang.Math.abs(r9)
            long r9 = (long) r9
            r11 = 40
            long r9 = r9 * r11
            android.util.Property r11 = android.view.View.TRANSLATION_Y
            r12 = 2
            float[] r12 = new float[r12]
            r12[r0] = r8
            r12[r1] = r7
            android.widget.FrameLayout r6 = r6.f73857Y
            android.animation.ObjectAnimator r7 = android.animation.ObjectAnimator.ofFloat(r6, r11, r12)
            r7.setStartDelay(r9)
            r11 = 500(0x1f4, double:2.47E-321)
            r7.setDuration(r11)
            if (r3 >= r14) goto L6b
            android.view.animation.DecelerateInterpolator r8 = new android.view.animation.DecelerateInterpolator
            r8.<init>()
            goto L70
        L6b:
            android.view.animation.OvershootInterpolator r8 = new android.view.animation.OvershootInterpolator
            r8.<init>()
        L70:
            r7.setInterpolator(r8)
            android.util.Property r8 = android.view.View.ALPHA
            float[] r11 = new float[r1]
            r12 = 1065353216(0x3f800000, float:1.0)
            r11[r0] = r12
            android.animation.ObjectAnimator r6 = android.animation.ObjectAnimator.ofFloat(r6, r8, r11)
            r6.setStartDelay(r9)
            r8 = 250(0xfa, double:1.235E-321)
            r6.setDuration(r8)
            android.view.animation.AccelerateInterpolator r8 = new android.view.animation.AccelerateInterpolator
            r8.<init>()
            r6.setInterpolator(r8)
            r5.add(r7)
            r5.add(r6)
        L95:
            if (r3 == r4) goto L99
            int r3 = r3 + r1
            goto L26
        L99:
            boolean r13 = r5.isEmpty()
            if (r13 != 0) goto Lb0
            android.animation.AnimatorSet r13 = new android.animation.AnimatorSet
            r13.<init>()
            r13.playTogether(r5)
            r13.start()
            com.apple.android.music.common.actionsheet.lyrics.l r14 = new com.apple.android.music.common.actionsheet.lyrics.l
            r14.<init>(r13, r2)
            return r14
        Lb0:
            return r2
        Lb1:
            java.lang.String r13 = "mBinding"
            kotlin.jvm.internal.l.m(r13)
            throw r2
    }

    @Override // com.apple.android.music.common.actionsheet.ActionSheetDialogFragment, com.google.android.material.bottomsheet.c, androidx.fragment.app.DialogFragment
    public final void dismiss() {
            r3 = this;
            super.dismiss()
            java.lang.Boolean r0 = r3.f40985Y
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L17
            com.apple.android.music.ttml.g r3 = r3.f40986Z
            if (r3 == 0) goto L17
            r0 = 0
            r2 = 1
            r3.a(r0, r2)
        L17:
            return
    }

    public final java.lang.Integer g1() {
            r4 = this;
            int r0 = r4.f40983W
            r1 = -1
            if (r0 == r1) goto La
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            return r4
        La:
            java.lang.Boolean r0 = r4.f40985Y
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            r2 = 0
            if (r0 != 0) goto L36
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r0 = r4.f40979Q
            java.lang.String r3 = "mLyricsViewModel"
            if (r0 == 0) goto L32
            int r0 = r0.getCurrentHighlightedLine()
            if (r0 == r1) goto L36
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r4 = r4.f40979Q
            if (r4 == 0) goto L2e
            int r4 = r4.getCurrentHighlightedLine()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            return r4
        L2e:
            kotlin.jvm.internal.l.m(r3)
            throw r2
        L32:
            kotlin.jvm.internal.l.m(r3)
            throw r2
        L36:
            return r2
    }

    @Override // com.apple.android.music.common.actionsheet.ActionSheetDialogFragment, androidx.fragment.app.DialogFragment
    public final int getTheme() {
            r1 = this;
            android.content.res.Resources r1 = r1.getResources()
            r0 = 2131034119(0x7f050007, float:1.7678747E38)
            boolean r1 = r1.getBoolean(r0)
            if (r1 != 0) goto L11
            r1 = 2132083400(0x7f1502c8, float:1.9806941E38)
            return r1
        L11:
            r1 = 2132083399(0x7f1502c7, float:1.980694E38)
            return r1
    }

    public final com.apple.android.music.common.actionsheet.lyrics.ShareLyricsLineStateViewModel h1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f40981U
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsLineStateViewModel r0 = (com.apple.android.music.common.actionsheet.lyrics.ShareLyricsLineStateViewModel) r0
            return r0
    }

    public final void i1() {
            r3 = this;
            androidx.appcompat.app.d$a r0 = new androidx.appcompat.app.d$a
            android.content.Context r1 = r3.getContext()
            if (r1 != 0) goto Le
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
        Le:
            r0.<init>(r1)
            r1 = 2132020074(0x7f140b6a, float:1.96785E38)
            r0.a(r1)
            r1 = 2132019111(0x7f1407a7, float:1.9676548E38)
            r2 = 0
            androidx.appcompat.app.d$a r0 = r0.setPositiveButton(r1, r2)
            androidx.appcompat.app.d r0 = r0.create()
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$s r1 = new com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$s
            r1.<init>(r3)
            r0.setOnShowListener(r1)
            r0.show()
            return
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(android.content.DialogInterface r3) {
            r2 = this;
            java.lang.String r0 = "dialog"
            kotlin.jvm.internal.l.g(r3, r0)
            super.onCancel(r3)
            java.lang.Boolean r3 = r2.f40985Y
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r3 = kotlin.jvm.internal.l.c(r3, r0)
            if (r3 == 0) goto L1c
            com.apple.android.music.ttml.g r2 = r2.f40986Z
            if (r2 == 0) goto L1c
            r0 = 0
            r3 = 1
            r2.a(r0, r3)
        L1c:
            return
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r7) {
            r6 = this;
            super.onCreate(r7)
            android.os.Bundle r0 = r6.getArguments()
            r1 = 0
            if (r0 == 0) goto L11
            java.lang.String r2 = "BUNDLE_KEY_ITEM"
            java.io.Serializable r0 = r0.getSerializable(r2)
            goto L12
        L11:
            r0 = r1
        L12:
            boolean r2 = r0 instanceof com.apple.android.music.model.CollectionItemView
            if (r2 == 0) goto L19
            com.apple.android.music.model.CollectionItemView r0 = (com.apple.android.music.model.CollectionItemView) r0
            goto L1a
        L19:
            r0 = r1
        L1a:
            if (r0 == 0) goto Le0
            r6.f40977L = r0
            android.os.Bundle r0 = r6.getArguments()
            r2 = -1
            if (r0 == 0) goto L2b
            java.lang.String r3 = "BUNDLE_INITIAL_SELECTED_LINE"
            int r2 = r0.getInt(r3, r2)
        L2b:
            r6.f40983W = r2
            r0 = 0
            if (r7 == 0) goto L37
            java.lang.String r2 = com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.f40971b0
            boolean r7 = r7.getBoolean(r2, r0)
            goto L38
        L37:
            r7 = r0
        L38:
            r6.f40984X = r7
            android.os.Bundle r7 = r6.getArguments()
            if (r7 == 0) goto Ldf
            java.lang.String r2 = "BUNDLE_LYRICS_LOAD_REQUESTED"
            boolean r7 = r7.getBoolean(r2, r0)
            java.lang.Class<com.apple.android.music.player.viewmodel.PlayerLyricsViewModel> r0 = com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.class
            if (r7 == 0) goto L7c
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$j r2 = new com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$j
            r2.<init>(r6)
            ai.m r3 = p020ai.m.NONE
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$k r4 = new com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$k
            r4.<init>(r2)
            ai.k r2 = p020ai.l.a(r3, r4)
            kotlin.jvm.internal.H r3 = kotlin.jvm.internal.G.f62970a
            vi.d r0 = r3.b(r0)
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$l r3 = new com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$l
            r3.<init>(r2)
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$m r4 = new com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$m
            r4.<init>(r2)
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$n r5 = new com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$n
            r5.<init>(r6, r2)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r6, r0, r3, r4, r5)
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r0 = (com.apple.android.music.player.viewmodel.PlayerLyricsViewModel) r0
            r6.f40979Q = r0
            goto L9d
        L7c:
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            vi.d r0 = r2.b(r0)
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$g r2 = new com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$g
            r2.<init>(r6)
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$h r3 = new com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$h
            r3.<init>(r6)
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$i r4 = new com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$i
            r4.<init>(r6)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r6, r0, r2, r3, r4)
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r0 = (com.apple.android.music.player.viewmodel.PlayerLyricsViewModel) r0
            r6.f40979Q = r0
        L9d:
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r0 = r6.f40979Q
            java.lang.String r2 = "mLyricsViewModel"
            if (r0 == 0) goto Ldb
            java.lang.String r0 = r0.getCurrentLyricsAdamId()
            com.apple.android.music.model.CollectionItemView r3 = r6.f40977L
            java.lang.String r4 = "mItemToShare"
            if (r3 == 0) goto Ld7
            java.lang.String r3 = r3.getId()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r3)
            if (r7 == 0) goto Ldf
            boolean r7 = r6.f40984X
            if (r7 != 0) goto Ldf
            if (r0 != 0) goto Ldf
            com.apple.android.music.model.CollectionItemView r7 = r6.f40977L
            if (r7 == 0) goto Ld3
            boolean r0 = r7 instanceof com.apple.android.music.model.PlaybackItem
            if (r0 == 0) goto Ldf
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r6 = r6.f40979Q
            if (r6 == 0) goto Lcf
            com.apple.android.music.model.PlaybackItem r7 = (com.apple.android.music.model.PlaybackItem) r7
            r6.loadLyrics(r7)
            return
        Lcf:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        Ld3:
            kotlin.jvm.internal.l.m(r4)
            throw r1
        Ld7:
            kotlin.jvm.internal.l.m(r4)
            throw r1
        Ldb:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        Ldf:
            return
        Le0:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "You must pass in a CollectionItemView to share through the arguments Bundle of this fragment!"
            r6.<init>(r7)
            throw r6
    }

    @Override // com.apple.android.music.common.actionsheet.ActionSheetDialogFragment, com.google.android.material.bottomsheet.c, p212k.s, androidx.fragment.app.DialogFragment
    public final android.app.Dialog onCreateDialog(android.os.Bundle r3) {
            r2 = this;
            com.apple.android.music.common.actionsheet.v r3 = new com.apple.android.music.common.actionsheet.v
            android.content.Context r0 = r2.requireContext()
            int r1 = r2.getTheme()
            r3.<init>(r0, r1)
            r0 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r3.f41125Q = r0
            r0 = 5
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r3.f41126T = r0
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.actionsheet.v> r2 = r2.f40987a0
            r2.setValue(r3)
            return r3
    }

    @Override // com.apple.android.music.common.actionsheet.ActionSheetDialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r17, android.view.ViewGroup r18, android.os.Bundle r19) {
            r16 = this;
            r0 = r16
            r1 = r17
            java.lang.String r2 = "inflater"
            kotlin.jvm.internal.l.g(r1, r2)
            android.os.Bundle r2 = r0.getArguments()
            r3 = 0
            r4 = 0
            if (r2 == 0) goto L1c
            java.lang.String r5 = "BUNDLE_LYRICS_LOAD_REQUESTED"
            boolean r2 = r2.getBoolean(r5, r3)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            goto L1d
        L1c:
            r2 = r4
        L1d:
            r0.f40985Y = r2
            java.lang.String r2 = com.apple.android.music.utils.G.f51104a
            java.lang.String r5 = "com.google.android.apps.messaging"
            java.lang.String r6 = "com.whatsapp"
            java.lang.String r7 = "com.facebook.katana"
            java.lang.String r8 = "com.instagram.android"
            java.lang.String[] r2 = new java.lang.String[]{r2, r5, r6, r7, r8}
            java.util.HashSet r2 = p042bi.L.p(r2)
            java.lang.String r5 = "com.apple.android.music.report.concern"
            java.lang.String[] r5 = new java.lang.String[]{r5}
            java.util.HashSet r5 = p042bi.L.p(r5)
            com.apple.android.music.common.actionsheet.V r6 = new com.apple.android.music.common.actionsheet.V
            android.content.Context r7 = r0.getContext()
            r6.<init>(r7, r4, r2)
            java.util.ArrayList r2 = r6.f40897a
            int r7 = r2.size()
            float r7 = (float) r7
            r8 = 1083179008(0x40900000, float:4.5)
            double r9 = (double) r8
            double r9 = java.lang.Math.floor(r9)
            float r9 = (float) r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 >= 0) goto L71
            android.content.res.Resources r7 = r0.getResources()
            r8 = 2131165279(0x7f07005f, float:1.794477E38)
            int r10 = r7.getDimensionPixelSize(r8)
            com.airbnb.epoxy.Carousel$b r9 = new com.airbnb.epoxy.Carousel$b
            r11 = 0
            r13 = 0
            r12 = r10
            r14 = r10
            r9.<init>(r10, r11, r12, r13, r14)
            int r7 = r2.size()
            float r8 = (float) r7
            goto L98
        L71:
            android.content.res.Resources r7 = r0.getResources()
            r9 = 2131165277(0x7f07005d, float:1.7944767E38)
            int r11 = r7.getDimensionPixelSize(r9)
            android.content.res.Resources r7 = r0.getResources()
            r9 = 2131166635(0x7f0705ab, float:1.794752E38)
            int r12 = r7.getDimensionPixelSize(r9)
            boolean r7 = r5.isEmpty()
            if (r7 != 0) goto L8f
            r14 = r3
            goto L90
        L8f:
            r14 = r12
        L90:
            com.airbnb.epoxy.Carousel$b r10 = new com.airbnb.epoxy.Carousel$b
            r13 = r11
            r15 = r12
            r10.<init>(r11, r12, r13, r14, r15)
            r9 = r10
        L98:
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$e r7 = new com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$e
            com.apple.android.music.model.CollectionItemView r10 = r0.f40977L
            java.lang.String r11 = "mItemToShare"
            if (r10 == 0) goto L296
            r12 = 2132019627(0x7f1409ab, float:1.9677594E38)
            java.lang.String r12 = r0.getString(r12)
            java.lang.String r13 = "getString(...)"
            kotlin.jvm.internal.l.f(r12, r13)
            r7.<init>(r0, r10, r12)
            com.apple.android.music.common.actionsheet.SimpleShareDestinationEpoxyController r10 = new com.apple.android.music.common.actionsheet.SimpleShareDestinationEpoxyController
            androidx.fragment.app.t r12 = r0.requireActivity()
            java.lang.String r13 = "requireActivity(...)"
            kotlin.jvm.internal.l.f(r12, r13)
            r10.<init>(r12, r7, r3)
            r10.setData(r6)
            q8.W2 r6 = androidx.databinding.g.f30585b
            r12 = 2131559006(0x7f0d025e, float:1.8743344E38)
            r14 = r18
            androidx.databinding.ViewDataBinding r1 = androidx.databinding.g.d(r1, r12, r14, r3, r6)
            q8.w5 r1 = (p338q8.AbstractC6176w5) r1
            r0.f40978M = r1
            java.lang.String r6 = "mBinding"
            if (r1 == 0) goto L292
            com.airbnb.epoxy.Carousel r1 = r1.f73754j0
            r1.setNumViewsToShowOnScreen(r8)
            q8.w5 r1 = r0.f40978M
            if (r1 == 0) goto L28e
            com.airbnb.epoxy.Carousel r1 = r1.f73754j0
            r1.setPadding(r9)
            q8.w5 r1 = r0.f40978M
            if (r1 == 0) goto L28a
            androidx.recyclerview.widget.LinearLayoutManager r8 = new androidx.recyclerview.widget.LinearLayoutManager
            r0.getActivity()
            r8.<init>(r3)
            com.airbnb.epoxy.Carousel r1 = r1.f73754j0
            r1.setLayoutManager(r8)
            q8.w5 r1 = r0.f40978M
            if (r1 == 0) goto L286
            com.airbnb.epoxy.Carousel r1 = r1.f73754j0
            r1.setController(r10)
            q8.w5 r1 = r0.f40978M
            if (r1 == 0) goto L282
            int r2 = r2.size()
            if (r2 != 0) goto L106
            goto L108
        L106:
            r3 = 8
        L108:
            com.apple.android.music.common.views.CustomTextView r1 = r1.f73749e0
            r1.setVisibility(r3)
            com.apple.android.music.common.actionsheet.V r1 = new com.apple.android.music.common.actionsheet.V
            android.content.Context r2 = r0.getContext()
            r1.<init>(r2, r4, r5)
            com.apple.android.music.common.actionsheet.SharePlatformEpoxyController r2 = new com.apple.android.music.common.actionsheet.SharePlatformEpoxyController
            androidx.fragment.app.t r3 = r0.requireActivity()
            kotlin.jvm.internal.l.f(r3, r13)
            r2.<init>(r3, r7)
            r2.setData(r1)
            q8.w5 r1 = r0.f40978M
            if (r1 == 0) goto L27e
            androidx.recyclerview.widget.LinearLayoutManager r3 = new androidx.recyclerview.widget.LinearLayoutManager
            r0.getActivity()
            r5 = 1
            r3.<init>(r5)
            com.airbnb.epoxy.EpoxyRecyclerView r1 = r1.f73755k0
            r1.setLayoutManager(r3)
            q8.w5 r1 = r0.f40978M
            if (r1 == 0) goto L27a
            com.airbnb.epoxy.EpoxyRecyclerView r1 = r1.f73755k0
            r1.setController(r2)
            q8.w5 r1 = r0.f40978M
            if (r1 == 0) goto L276
            com.apple.android.music.model.CollectionItemView r2 = r0.f40977L
            if (r2 == 0) goto L272
            r1.p0(r2)
            q8.w5 r1 = r0.f40978M
            if (r1 == 0) goto L26e
            com.apple.android.music.storeapi.model.BagConfig r2 = H.C1151a.b()
            if (r2 == 0) goto L15a
            int r2 = r2.getLyricsShareCharLimit()
            goto L15c
        L15a:
            r2 = 149(0x95, float:2.09E-43)
        L15c:
            r1.r0(r2)
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsEpoxyController r1 = new com.apple.android.music.common.actionsheet.lyrics.ShareLyricsEpoxyController
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsLineStateViewModel r2 = r0.h1()
            androidx.fragment.app.t r3 = r0.requireActivity()
            kotlin.jvm.internal.l.f(r3, r13)
            r1.<init>(r2, r3, r7)
            q8.w5 r2 = r0.f40978M
            if (r2 == 0) goto L26a
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r2 = r2.f73751g0
            r2.setController(r1)
            r0.f40982V = r1
            boolean r1 = r0.f40984X
            if (r1 != 0) goto L1ac
            int r1 = r0.f40983W
            r2 = -1
            java.lang.String r3 = "mLyricsViewModel"
            if (r1 != r2) goto L193
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r1 = r0.f40979Q
            if (r1 == 0) goto L18f
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$d r2 = com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.d.REQUEST_TRANSITION_PROPERTIES
            r1.notifyShareLyricsLifetime(r2)
            goto L193
        L18f:
            kotlin.jvm.internal.l.m(r3)
            throw r4
        L193:
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r1 = r0.f40979Q
            if (r1 == 0) goto L1a8
            androidx.lifecycle.H r1 = r1.getLyricsResult()
            androidx.lifecycle.C r2 = r0.getViewLifecycleOwner()
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$setupListeners$1 r3 = new com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$setupListeners$1
            r3.<init>(r0)
            r1.observe(r2, r3)
            goto L1ac
        L1a8:
            kotlin.jvm.internal.l.m(r3)
            throw r4
        L1ac:
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsLineStateViewModel r1 = r0.h1()
            androidx.lifecycle.H r1 = r1.getSongInfoLiveResult()
            androidx.lifecycle.C r2 = r0.getViewLifecycleOwner()
            com.apple.android.music.common.actionsheet.lyrics.b r3 = new com.apple.android.music.common.actionsheet.lyrics.b
            r3.<init>(r0)
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$sam$androidx_lifecycle_Observer$0 r7 = new com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$sam$androidx_lifecycle_Observer$0
            r7.<init>(r3)
            r1.observe(r2, r7)
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsLineStateViewModel r1 = r0.h1()
            androidx.lifecycle.H r1 = r1.getLiveSelectedLines()
            androidx.lifecycle.C r2 = r0.getViewLifecycleOwner()
            Aa.a r3 = new Aa.a
            r7 = 8
            r3.<init>(r0, r7)
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$sam$androidx_lifecycle_Observer$0 r7 = new com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$sam$androidx_lifecycle_Observer$0
            r7.<init>(r3)
            r1.observe(r2, r7)
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsLineStateViewModel r1 = r0.h1()
            androidx.lifecycle.H r1 = r1.getInteractionLiveResult()
            androidx.lifecycle.C r2 = r0.getViewLifecycleOwner()
            com.apple.android.music.player.viewmodel.ConsumableEventObserver r3 = new com.apple.android.music.player.viewmodel.ConsumableEventObserver
            S.M0 r7 = new S.M0
            r8 = 8
            r7.<init>(r0, r8)
            r3.<init>(r4, r7, r5, r4)
            r1.observe(r2, r3)
            java.lang.Boolean r1 = r0.f40985Y
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 != 0) goto L231
            androidx.lifecycle.d0 r1 = r0.f40980T
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel r1 = (com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel) r1
            androidx.lifecycle.H r1 = r1.getCoverArtLiveResult()
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel$b r1 = (com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel.b) r1
            if (r1 == 0) goto L231
            android.graphics.Bitmap r1 = r1.f47116b
            if (r1 == 0) goto L231
            boolean r2 = r1.isRecycled()
            if (r2 != 0) goto L231
            q8.w5 r2 = r0.f40978M
            if (r2 == 0) goto L22d
            com.apple.android.music.player.LyricsBackgroundLayerView r2 = r2.f73745a0
            r2.setArtwork(r1)
            goto L240
        L22d:
            kotlin.jvm.internal.l.m(r6)
            throw r4
        L231:
            q8.w5 r1 = r0.f40978M
            if (r1 == 0) goto L266
            G4.M r2 = new G4.M
            r3 = 3
            r2.<init>(r0, r3)
            com.apple.android.music.player.PlayerTransitionImageView r1 = r1.f73756l0
            r1.setOnResourceAction(r2)
        L240:
            q8.w5 r1 = r0.f40978M
            if (r1 == 0) goto L262
            android.view.View r1 = r1.f30564d
            android.view.ViewTreeObserver r1 = r1.getViewTreeObserver()
            com.apple.android.music.common.actionsheet.lyrics.c r2 = new com.apple.android.music.common.actionsheet.lyrics.c
            r2.<init>(r0)
            r1.addOnWindowFocusChangeListener(r2)
            q8.w5 r0 = r0.f40978M
            if (r0 == 0) goto L25e
            android.view.View r0 = r0.f30564d
            java.lang.String r1 = "getRoot(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            return r0
        L25e:
            kotlin.jvm.internal.l.m(r6)
            throw r4
        L262:
            kotlin.jvm.internal.l.m(r6)
            throw r4
        L266:
            kotlin.jvm.internal.l.m(r6)
            throw r4
        L26a:
            kotlin.jvm.internal.l.m(r6)
            throw r4
        L26e:
            kotlin.jvm.internal.l.m(r6)
            throw r4
        L272:
            kotlin.jvm.internal.l.m(r11)
            throw r4
        L276:
            kotlin.jvm.internal.l.m(r6)
            throw r4
        L27a:
            kotlin.jvm.internal.l.m(r6)
            throw r4
        L27e:
            kotlin.jvm.internal.l.m(r6)
            throw r4
        L282:
            kotlin.jvm.internal.l.m(r6)
            throw r4
        L286:
            kotlin.jvm.internal.l.m(r6)
            throw r4
        L28a:
            kotlin.jvm.internal.l.m(r6)
            throw r4
        L28e:
            kotlin.jvm.internal.l.m(r6)
            throw r4
        L292:
            kotlin.jvm.internal.l.m(r6)
            throw r4
        L296:
            kotlin.jvm.internal.l.m(r11)
            throw r4
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroy() {
            r2 = this;
            super.onDestroy()
            java.lang.Boolean r0 = r2.f40985Y
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L16
            androidx.fragment.app.t r2 = r2.getActivity()
            com.apple.android.music.player.fragment.PlayerMainFragment$l r0 = com.apple.android.music.player.fragment.PlayerMainFragment.l.LYRICS
            com.apple.android.music.player.f1.g(r2, r0)
        L16:
            return
    }

    @Override // com.apple.android.music.common.actionsheet.ActionSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
            r3 = this;
            super.onDestroyView()
            q8.w5 r0 = r3.f40978M
            r1 = 0
            java.lang.String r2 = "mBinding"
            if (r0 == 0) goto L2a
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r0 = r0.f73751g0
            r0.z0()
            q8.w5 r0 = r3.f40978M
            if (r0 == 0) goto L26
            com.airbnb.epoxy.Carousel r0 = r0.f73754j0
            r0.z0()
            q8.w5 r3 = r3.f40978M
            if (r3 == 0) goto L22
            com.airbnb.epoxy.EpoxyRecyclerView r3 = r3.f73755k0
            r3.z0()
            return
        L22:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L26:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L2a:
            kotlin.jvm.internal.l.m(r2)
            throw r1
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(android.os.Bundle r3) {
            r2 = this;
            java.lang.String r0 = "outState"
            kotlin.jvm.internal.l.g(r3, r0)
            super.onSaveInstanceState(r3)
            androidx.fragment.app.t r0 = r2.getActivity()
            if (r0 == 0) goto L13
            boolean r0 = r0.isChangingConfigurations()
            goto L14
        L13:
            r0 = 0
        L14:
            java.lang.String r1 = com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.f40971b0
            r3.putBoolean(r1, r0)
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsEpoxyController r2 = r2.f40982V
            if (r2 == 0) goto L20
            r2.onSaveInstanceState(r3)
        L20:
            return
    }

    @Override // com.apple.android.music.common.actionsheet.ActionSheetDialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r4, android.os.Bundle r5) {
            r3 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r4, r0)
            super.onViewCreated(r4, r5)
            androidx.fragment.app.t r5 = r3.getActivity()
            boolean r5 = r5 instanceof com.apple.android.music.common.activity.PlayerActivity
            if (r5 == 0) goto L37
            androidx.fragment.app.t r5 = r3.getActivity()
            java.lang.String r0 = "null cannot be cast to non-null type com.apple.android.music.common.activity.PlayerActivity"
            kotlin.jvm.internal.l.e(r5, r0)
            com.apple.android.music.common.activity.PlayerActivity r5 = (com.apple.android.music.common.activity.PlayerActivity) r5
            N8.e r5 = r5.d1()
            if (r5 == 0) goto L37
            com.apple.android.music.model.CollectionItemView r0 = r3.f40977L
            r1 = 0
            if (r0 == 0) goto L31
            N8.s r2 = new N8.s
            r2.<init>(r5, r0)
            com.apple.android.music.metrics.b r5 = com.apple.android.music.metrics.b.INSTANCE
            com.apple.android.music.metrics.c.i(r2, r1)
            goto L37
        L31:
            java.lang.String r3 = "mItemToShare"
            kotlin.jvm.internal.l.m(r3)
            throw r1
        L37:
            java.lang.Boolean r5 = r3.f40985Y
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r5 = kotlin.jvm.internal.l.c(r5, r0)
            if (r5 != 0) goto L80
            android.content.Context r5 = r3.getContext()
            if (r5 == 0) goto L57
            android.content.res.Resources r5 = r5.getResources()
            if (r5 == 0) goto L57
            r0 = 2131034140(0x7f05001c, float:1.767879E38)
            boolean r5 = r5.getBoolean(r0)
            if (r5 != 0) goto L57
            goto L80
        L57:
            java.lang.Integer r5 = r3.g1()
            if (r5 == 0) goto L6a
            int r5 = r5.intValue()
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$r r0 = new com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$r
            r0.<init>(r4, r3, r5, r4)
            p468x2.ViewTreeObserverOnPreDrawListenerC6775t.a(r4, r0)
            return
        L6a:
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.actionsheet.v> r4 = r3.f40987a0
            androidx.lifecycle.C r5 = r3.getViewLifecycleOwner()
            K.n1 r0 = new K.n1
            r1 = 4
            r0.<init>(r3, r1)
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$sam$androidx_lifecycle_Observer$0 r3 = new com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$sam$androidx_lifecycle_Observer$0
            r3.<init>(r0)
            r4.observe(r5, r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
        L80:
            return
    }
}
