package p057cb;

/* JADX INFO: renamed from: cb.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3193w implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f37163b;

    public /* synthetic */ C3193w(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f37162a = r2
            r0.f37163b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r31, java.lang.Object r32) {
            r30 = this;
            r0 = r30
            java.lang.Object r2 = r0.f37163b
            r3 = 2
            r4 = 3
            int r0 = r0.f37162a
            switch(r0) {
                case 0: goto L216;
                default: goto Lb;
            }
        Lb:
            r10 = r31
            z0.n r10 = (p506z0.InterfaceC6988n) r10
            r0 = r32
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r0 = r0 & r4
            if (r0 != r3) goto L26
            boolean r0 = r10.j()
            if (r0 != 0) goto L21
            goto L26
        L21:
            r10.I()
            goto L20b
        L26:
            Ba.C r5 = Ba.C.f988a
            com.apple.android.music.library.fragments.h r0 = com.apple.android.music.library.fragments.C3625h.f44011a
            r0 = -136190828(0xfffffffff7e1e494, float:-9.163304E33)
            r10.P(r0)
            androidx.lifecycle.g0 r0 = p393t3.a.a(r10)
            if (r0 == 0) goto L20e
            boolean r6 = r0 instanceof androidx.lifecycle.InterfaceC2919q
            if (r6 == 0) goto L42
            r6 = r0
            androidx.lifecycle.q r6 = (androidx.lifecycle.InterfaceC2919q) r6
            s3.a r6 = r6.getDefaultViewModelCreationExtras()
            goto L44
        L42:
            s3.a$a r6 = p374s3.a.C0822a.f75177b
        L44:
            kotlin.jvm.internal.H r7 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.library.LibraryDetailsViewModel> r8 = com.apple.android.music.library.LibraryDetailsViewModel.class
            vi.d r7 = r7.b(r8)
            androidx.lifecycle.b0 r0 = p393t3.b.a(r7, r0, r6, r10)
            com.apple.android.music.library.LibraryDetailsViewModel r0 = (com.apple.android.music.library.LibraryDetailsViewModel) r0
            androidx.lifecycle.MutableLiveData r6 = r0.getInvalidateOptionMenuLiveData()
            z0.t0 r6 = com.apple.android.music.library3.librarypin.j.g(r6, r10)
            com.apple.android.music.library.model.LibrarySections r7 = r0.getDetailTypeSection()
            com.apple.android.music.library.model.LibrarySections r8 = r0.getLibrarySectionToShowAlbumSubSection()
            boolean r9 = r0.isFavoritedArtist()
            boolean r11 = r0.shouldShowFavoriteMenuItemFiltersForLibrarySection()
            z0.J r12 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29973c
            java.lang.Object r12 = r10.y(r12)
            android.content.res.Resources r12 = (android.content.res.Resources) r12
            z0.E1 r13 = Rb.n.f17009d
            java.lang.Object r14 = r10.y(r13)
            bc.a r14 = (p036bc.a) r14
            long r14 = r14.f35653j
            java.lang.Object r16 = r10.y(r13)
            r3 = r16
            bc.a r3 = (p036bc.a) r3
            r30 = r5
            long r4 = r3.f35623J
            java.lang.Object r3 = r10.y(r13)
            bc.a r3 = (p036bc.a) r3
            r18 = r2
            long r1 = r3.f35667z
            boolean r3 = r0.isOnlyFavoriteFilterActive()
            java.lang.Object r6 = r6.getValue()
            java.lang.Integer r6 = (java.lang.Integer) r6
            r13 = 1860377092(0x6ee31a04, float:3.5142274E28)
            r10.P(r13)
            boolean r6 = r10.O(r6)
            boolean r13 = r10.O(r7)
            r6 = r6 | r13
            boolean r13 = r10.O(r8)
            r6 = r6 | r13
            boolean r13 = r10.c(r9)
            r6 = r6 | r13
            boolean r13 = r10.c(r11)
            r6 = r6 | r13
            boolean r13 = r10.O(r12)
            r6 = r6 | r13
            boolean r13 = r10.f(r14)
            r6 = r6 | r13
            boolean r13 = r10.f(r4)
            r6 = r6 | r13
            boolean r13 = r10.f(r1)
            r6 = r6 | r13
            boolean r13 = r10.c(r3)
            r6 = r6 | r13
            java.lang.Object r13 = r10.A()
            r32 = r0
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            r19 = r1
            r1 = r18
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment r1 = (com.apple.android.music.library.fragments.LibraryDetailsPageFragment) r1
            if (r6 != 0) goto Le5
            if (r13 != r0) goto L1ca
        Le5:
            com.apple.android.music.library.fragments.g r6 = new com.apple.android.music.library.fragments.g
            r13 = 0
            r6.<init>(r13)
            ai.t r6 = p020ai.l.b(r6)
            com.apple.android.music.library.model.LibrarySections r13 = com.apple.android.music.library.model.LibrarySections.PLAYLISTS
            java.lang.String r2 = "getString(...)"
            if (r7 != r13) goto L127
            java.lang.Object r7 = r6.getValue()
            java.util.List r7 = (java.util.List) r7
            Ba.C$d r21 = new Ba.C$d
            r13 = 2132019076(0x7f140784, float:1.9676477E38)
            java.lang.String r13 = r12.getString(r13)
            kotlin.jvm.internal.l.f(r13, r2)
            r28 = r3
            Ba.P r3 = new Ba.P
            r29 = r6
            r6 = 4
            r3.<init>(r1, r6)
            r22 = r13
            r23 = 2131232853(0x7f080855, float:1.8081827E38)
            r27 = 12
            r24 = 0
            r25 = 0
            r26 = r3
            r21.<init>(r22, r23, r24, r25, r26, r27)
            r3 = r21
            r7.add(r3)
            goto L12b
        L127:
            r28 = r3
            r29 = r6
        L12b:
            com.apple.android.music.library.model.LibrarySections r3 = com.apple.android.music.library.model.LibrarySections.ARTISTS
            if (r8 != r3) goto L171
            java.lang.Object r3 = r29.getValue()
            java.util.List r3 = (java.util.List) r3
            Ba.C$d r21 = new Ba.C$d
            if (r9 == 0) goto L143
            r6 = 2132017749(0x7f140255, float:1.9673785E38)
            java.lang.String r6 = r12.getString(r6)
        L140:
            r22 = r6
            goto L14b
        L143:
            r6 = 2132017747(0x7f140253, float:1.9673781E38)
            java.lang.String r6 = r12.getString(r6)
            goto L140
        L14b:
            kotlin.jvm.internal.l.d(r22)
            if (r9 == 0) goto L151
            goto L153
        L151:
            r14 = r19
        L153:
            V0.y r6 = new V0.y
            r6.<init>(r14)
            K.k1 r7 = new K.k1
            r8 = 3
            r7.<init>(r1, r8)
            r25 = 0
            r27 = 8
            r23 = 2131232230(0x7f0805e6, float:1.8080563E38)
            r24 = r6
            r26 = r7
            r21.<init>(r22, r23, r24, r25, r26, r27)
            r6 = r21
            r3.add(r6)
        L171:
            if (r11 == 0) goto L1b8
            java.lang.Object r3 = r29.getValue()
            java.util.List r3 = (java.util.List) r3
            Ba.C$d r19 = new Ba.C$d
            r6 = 2132018666(0x7f1405ea, float:1.9675645E38)
            java.lang.String r6 = r12.getString(r6)
            kotlin.jvm.internal.l.f(r6, r2)
            int r21 = r32.resourceForFavoriteFilterStatus()
            if (r28 == 0) goto L193
            V0.y r2 = new V0.y
            r2.<init>(r4)
            r22 = r2
            goto L195
        L193:
            r22 = 0
        L195:
            boolean r2 = r1.N1()
            if (r2 == 0) goto L1a4
            U5.N r2 = new U5.N
            r13 = 4
            r2.<init>(r1, r13)
            r23 = r2
            goto L1a6
        L1a4:
            r23 = 0
        L1a6:
            Sa.e r2 = new Sa.e
            r8 = 3
            r2.<init>(r8)
            r24 = r2
            r20 = r6
            r19.<init>(r20, r21, r22, r23, r24)
            r2 = r19
            r3.add(r2)
        L1b8:
            boolean r2 = r29.isInitialized()
            if (r2 == 0) goto L1c6
            java.lang.Object r2 = r29.getValue()
            java.util.List r2 = (java.util.List) r2
            r13 = r2
            goto L1c7
        L1c6:
            r13 = 0
        L1c7:
            r10.t(r13)
        L1ca:
            r6 = r13
            java.util.List r6 = (java.util.List) r6
            r10.J()
            r10.J()
            r2 = -2118707413(0xffffffff81b7172b, float:-6.725683E-38)
            r10.P(r2)
            boolean r1 = r1.A1()
            if (r1 == 0) goto L1fc
            r1 = -2118705192(0xffffffff81b71fd8, float:-6.7269277E-38)
            r10.P(r1)
            java.lang.Object r1 = r10.A()
            if (r1 != r0) goto L1f4
            Sa.n r1 = new Sa.n
            r0 = 2
            r1.<init>(r0)
            r10.t(r1)
        L1f4:
            r2 = r1
            oi.a r2 = (p308oi.a) r2
            r10.J()
            r7 = r2
            goto L1fd
        L1fc:
            r7 = 0
        L1fd:
            r10.J()
            r11 = 24576(0x6000, float:3.4438E-41)
            r12 = 12
            r8 = 0
            r9 = 0
            r5 = r30
            r5.a(r6, r7, r8, r9, r10, r11, r12)
        L20b:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L20e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"
            r0.<init>(r1)
            throw r0
        L216:
            r18 = r2
            r23 = r31
            z0.n r23 = (p506z0.InterfaceC6988n) r23
            r0 = r32
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r16 = 3
            r0 = r0 & 3
            r1 = 2
            if (r0 != r1) goto L236
            boolean r0 = r23.j()
            if (r0 != 0) goto L232
            goto L236
        L232:
            r23.I()
            goto L25e
        L236:
            r25 = 0
            r26 = 262142(0x3fffe, float:3.67339E-40)
            r2 = r18
            java.lang.String r2 = (java.lang.String) r2
            r3 = 0
            r4 = 0
            r6 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r24 = 0
            p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
        L25e:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
