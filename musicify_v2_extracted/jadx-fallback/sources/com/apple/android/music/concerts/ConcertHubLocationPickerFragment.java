package com.apple.android.music.concerts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\r²\u0006\u000e\u0010\u0005\u001a\u0004\u0018\u00010\u00048\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0006\u001a\u0004\u0018\u00010\u00048\nX\u008a\u0084\u0002²\u0006\u0012\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00078\nX\u008a\u0084\u0002²\u0006\u000e\u0010\n\u001a\u0004\u0018\u00010\t8\nX\u008a\u0084\u0002²\u0006\f\u0010\f\u001a\u00020\u000b8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment;", "LYb/f;", "<init>", "()V", "Lj8/C;", "selectedLocationState", "nearbyLocationState", "LSb/B3;", "recentLocationsState", "", "queryState", "Lcom/apple/android/music/concerts/z;", "searchResultUiState", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConcertHubLocationPickerFragment extends Yb.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f42762b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.d0 f42763a;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends kotlin.jvm.internal.C5267k implements p308oi.l<java.lang.String, kotlin.Unit> {
        @Override // p308oi.l
        public final kotlin.Unit invoke(java.lang.String r2) {
                r1 = this;
                java.lang.String r2 = (java.lang.String) r2
                java.lang.String r0 = "p0"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.Object r1 = r1.receiver
                com.apple.android.music.concerts.ConcertHubLocationViewModel r1 = (com.apple.android.music.concerts.ConcertHubLocationViewModel) r1
                r1.onQueryChanged(r2)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b extends kotlin.jvm.internal.C5267k implements p308oi.p<p200j8.C, p308oi.a<? extends kotlin.Unit>, kotlin.Unit> {
        @Override // p308oi.p
        public final kotlin.Unit invoke(p200j8.C r2, p308oi.a<? extends kotlin.Unit> r3) {
                r1 = this;
                j8.C r2 = (p200j8.C) r2
                oi.a r3 = (p308oi.a) r3
                java.lang.String r0 = "p1"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.Object r1 = r1.receiver
                com.apple.android.music.concerts.ConcertHubLocationViewModel r1 = (com.apple.android.music.concerts.ConcertHubLocationViewModel) r1
                r1.updateSelection(r2, r3)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c extends kotlin.jvm.internal.C5267k implements p308oi.a<kotlin.Unit> {
        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r0 = this;
                java.lang.Object r0 = r0.receiver
                com.apple.android.music.concerts.ConcertHubLocationViewModel r0 = (com.apple.android.music.concerts.ConcertHubLocationViewModel) r0
                r0.fetchNearbyLocation()
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class d extends kotlin.jvm.internal.C5267k implements p308oi.a<kotlin.Unit> {
        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r0 = this;
                java.lang.Object r0 = r0.receiver
                com.apple.android.music.concerts.ConcertHubLocationViewModel r0 = (com.apple.android.music.concerts.ConcertHubLocationViewModel) r0
                r0.clearRecentLocations()
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.concerts.ConcertHubLocationPickerFragment f42764a;

        public e(com.apple.android.music.concerts.ConcertHubLocationPickerFragment r1) {
                r0 = this;
                r0.f42764a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.concerts.ConcertHubLocationPickerFragment r0 = r0.f42764a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.concerts.ConcertHubLocationPickerFragment.e f42765a;

        public f(com.apple.android.music.concerts.ConcertHubLocationPickerFragment.e r1) {
                r0 = this;
                r0.f42765a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.concerts.ConcertHubLocationPickerFragment$e r0 = r0.f42765a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f42766a;

        public g(p020ai.k r1) {
                r0 = this;
                r0.f42766a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f42766a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f42767a;

        public h(p020ai.k r1) {
                r0 = this;
                r0.f42767a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f42767a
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
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.concerts.ConcertHubLocationPickerFragment f42768a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f42769b;

        public i(com.apple.android.music.concerts.ConcertHubLocationPickerFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f42768a = r1
                r0.f42769b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f42769b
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
                com.apple.android.music.concerts.ConcertHubLocationPickerFragment r2 = r2.f42768a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    public ConcertHubLocationPickerFragment() {
            r5 = this;
            r5.<init>()
            com.apple.android.music.concerts.ConcertHubLocationPickerFragment$e r0 = new com.apple.android.music.concerts.ConcertHubLocationPickerFragment$e
            r0.<init>(r5)
            ai.m r1 = p020ai.m.NONE
            com.apple.android.music.concerts.ConcertHubLocationPickerFragment$f r2 = new com.apple.android.music.concerts.ConcertHubLocationPickerFragment$f
            r2.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r2)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.concerts.ConcertHubLocationViewModel> r2 = com.apple.android.music.concerts.ConcertHubLocationViewModel.class
            vi.d r1 = r1.b(r2)
            com.apple.android.music.concerts.ConcertHubLocationPickerFragment$g r2 = new com.apple.android.music.concerts.ConcertHubLocationPickerFragment$g
            r2.<init>(r0)
            com.apple.android.music.concerts.ConcertHubLocationPickerFragment$h r3 = new com.apple.android.music.concerts.ConcertHubLocationPickerFragment$h
            r3.<init>(r0)
            com.apple.android.music.concerts.ConcertHubLocationPickerFragment$i r4 = new com.apple.android.music.concerts.ConcertHubLocationPickerFragment$i
            r4.<init>(r5, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f42763a = r0
            return
    }

    @Override // Yb.f
    public final void PageContent(p506z0.InterfaceC6988n r26, int r27) {
            r25 = this;
            r0 = r25
            r1 = r26
            r2 = 455672978(0x1b290492, float:1.3980829E-22)
            r1.P(r2)
            com.apple.android.music.concerts.ConcertHubLocationViewModel r2 = r0.s1()
            Qj.x0 r2 = r2.getSelectedLocationStateFlow()
            z0.t0 r2 = p333q3.b.c(r2, r1)
            com.apple.android.music.concerts.ConcertHubLocationViewModel r3 = r0.s1()
            Qj.x0 r3 = r3.getNearbyLocationStateFlow()
            z0.t0 r3 = p333q3.b.c(r3, r1)
            com.apple.android.music.concerts.ConcertHubLocationViewModel r4 = r0.s1()
            Qj.x0 r4 = r4.getRecentLocationsStateFlow()
            z0.t0 r4 = p333q3.b.c(r4, r1)
            com.apple.android.music.concerts.ConcertHubLocationViewModel r5 = r0.s1()
            Qj.x0 r5 = r5.getSearchQueryStateFlow()
            z0.t0 r5 = p333q3.b.c(r5, r1)
            com.apple.android.music.concerts.ConcertHubLocationViewModel r6 = r0.s1()
            Qj.x0 r6 = r6.getSearchResultUiStateFlow()
            z0.t0 r6 = p333q3.b.c(r6, r1)
            java.lang.Object r7 = r2.getValue()
            j8.C r7 = (p200j8.C) r7
            java.lang.Object r8 = r3.getValue()
            j8.C r8 = (p200j8.C) r8
            java.lang.Object r9 = r4.getValue()
            Sb.B3 r9 = (Sb.B3) r9
            java.lang.Object r10 = r5.getValue()
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r11 = r6.getValue()
            com.apple.android.music.concerts.z r11 = (com.apple.android.music.concerts.z) r11
            r12 = 1208811583(0x480d003f, float:144384.98)
            r1.P(r12)
            boolean r7 = r1.O(r7)
            boolean r8 = r1.O(r8)
            r7 = r7 | r8
            boolean r8 = r1.O(r9)
            r7 = r7 | r8
            boolean r8 = r1.O(r10)
            r7 = r7 | r8
            boolean r8 = r1.O(r11)
            r7 = r7 | r8
            java.lang.Object r8 = r1.A()
            z0.n$a$a r9 = p506z0.InterfaceC6988n.a.f86081a
            if (r7 != 0) goto L8c
            if (r8 != r9) goto L106
        L8c:
            j8.c r10 = new j8.c
            java.lang.Object r2 = r2.getValue()
            r11 = r2
            j8.C r11 = (p200j8.C) r11
            java.lang.Object r2 = r3.getValue()
            r12 = r2
            j8.C r12 = (p200j8.C) r12
            java.lang.Object r2 = r4.getValue()
            r13 = r2
            Sb.B3 r13 = (Sb.B3) r13
            java.lang.Object r2 = r5.getValue()
            r14 = r2
            java.lang.String r14 = (java.lang.String) r14
            java.lang.Object r2 = r6.getValue()
            r15 = r2
            com.apple.android.music.concerts.z r15 = (com.apple.android.music.concerts.z) r15
            com.apple.android.music.concerts.ConcertHubLocationPickerFragment$a r16 = new com.apple.android.music.concerts.ConcertHubLocationPickerFragment$a
            com.apple.android.music.concerts.ConcertHubLocationViewModel r4 = r0.s1()
            java.lang.String r7 = "onQueryChanged(Ljava/lang/String;)V"
            r8 = 0
            r3 = 1
            java.lang.Class<com.apple.android.music.concerts.ConcertHubLocationViewModel> r5 = com.apple.android.music.concerts.ConcertHubLocationViewModel.class
            java.lang.String r6 = "onQueryChanged"
            r2 = r16
            r2.<init>(r3, r4, r5, r6, r7, r8)
            com.apple.android.music.concerts.ConcertHubLocationPickerFragment$b r17 = new com.apple.android.music.concerts.ConcertHubLocationPickerFragment$b
            com.apple.android.music.concerts.ConcertHubLocationViewModel r4 = r0.s1()
            java.lang.String r7 = "updateSelection(Lcom/apple/android/music/concerts/LocationOption;Lkotlin/jvm/functions/Function0;)V"
            r8 = 0
            r3 = 2
            java.lang.Class<com.apple.android.music.concerts.ConcertHubLocationViewModel> r5 = com.apple.android.music.concerts.ConcertHubLocationViewModel.class
            java.lang.String r6 = "updateSelection"
            r2 = r17
            r2.<init>(r3, r4, r5, r6, r7, r8)
            com.apple.android.music.concerts.ConcertHubLocationPickerFragment$c r2 = new com.apple.android.music.concerts.ConcertHubLocationPickerFragment$c
            com.apple.android.music.concerts.ConcertHubLocationViewModel r4 = r0.s1()
            java.lang.String r7 = "fetchNearbyLocation()V"
            r8 = 0
            r3 = 0
            java.lang.Class<com.apple.android.music.concerts.ConcertHubLocationViewModel> r5 = com.apple.android.music.concerts.ConcertHubLocationViewModel.class
            java.lang.String r6 = "fetchNearbyLocation"
            r2.<init>(r3, r4, r5, r6, r7, r8)
            com.apple.android.music.concerts.ConcertHubLocationPickerFragment$d r18 = new com.apple.android.music.concerts.ConcertHubLocationPickerFragment$d
            com.apple.android.music.concerts.ConcertHubLocationViewModel r20 = r0.s1()
            java.lang.String r23 = "clearRecentLocations()V"
            r24 = 0
            r19 = 0
            java.lang.Class<com.apple.android.music.concerts.ConcertHubLocationViewModel> r21 = com.apple.android.music.concerts.ConcertHubLocationViewModel.class
            java.lang.String r22 = "clearRecentLocations"
            r18.<init>(r19, r20, r21, r22, r23, r24)
            r19 = r18
            r18 = r2
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r1.t(r10)
            r8 = r10
        L106:
            j8.c r8 = (p200j8.C5094c) r8
            r1.J()
            r2 = 1208839491(0x480d6d43, float:144821.05)
            r1.P(r2)
            boolean r2 = r1.C(r0)
            java.lang.Object r3 = r1.A()
            if (r2 != 0) goto L11d
            if (r3 != r9) goto L127
        L11d:
            O4.B r3 = new O4.B
            r2 = 12
            r3.<init>(r0, r2)
            r1.t(r3)
        L127:
            oi.a r3 = (p308oi.a) r3
            r1.J()
            r0 = 0
            r2 = 0
            p221k8.C5202k1.c(r8, r3, r2, r1, r0)
            r1.J()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageId() {
            r0 = this;
            com.apple.android.music.concerts.ConcertHubLocationViewModel r0 = r0.s1()
            Qj.x0 r0 = r0.getSearchQueryStateFlow()
            java.lang.Object r0 = r0.getValue()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            if (r0 == 0) goto L1a
            int r0 = r0.length()
            if (r0 != 0) goto L17
            goto L1a
        L17:
            java.lang.String r0 = "LocationSearchResults"
            return r0
        L1a:
            java.lang.String r0 = "LocationSearch"
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageType() {
            r0 = this;
            java.lang.String r0 = "Concerts"
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isMetricImpressionEnabled() {
            r0 = this;
            r0 = 1
            return r0
    }

    public final com.apple.android.music.concerts.ConcertHubLocationViewModel s1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f42763a
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.concerts.ConcertHubLocationViewModel r0 = (com.apple.android.music.concerts.ConcertHubLocationViewModel) r0
            return r0
    }
}
