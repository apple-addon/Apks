package L1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f11377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f11378c;

    public /* synthetic */ i(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f11376a = r2
            r0.f11377b = r1
            r0.f11378c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r6 = this;
            r0 = 0
            r1 = 1
            java.lang.Object r2 = r6.f11378c
            java.lang.Object r3 = r6.f11377b
            int r6 = r6.f11376a
            switch(r6) {
                case 0: goto Lae;
                case 1: goto La2;
                case 2: goto L63;
                case 3: goto L4f;
                case 4: goto L42;
                case 5: goto L19;
                default: goto Lb;
            }
        Lb:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
            oi.p r3 = (p308oi.p) r3
            java.util.List r2 = (java.util.List) r2
            r3.invoke(r6, r2)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L19:
            l0.P0 r3 = (p233l0.P0) r3
            l0.m1 r6 = r3.f63079V
            r6.d()
            boolean r6 = r3.f14366H
            if (r6 == 0) goto L33
            z0.E1 r6 = p312p1.C5675o0.f67977t
            java.lang.Object r6 = p291o1.C5567i.a(r3, r6)
            p1.r1 r6 = (p312p1.r1) r6
            boolean r6 = r6.b()
            if (r6 == 0) goto L33
            goto L34
        L33:
            r1 = 2
        L34:
            kotlin.jvm.internal.D r2 = (kotlin.jvm.internal.D) r2
            int r6 = r2.f62967a
            int r1 = r1 * r6
            int r6 = r6 * (-1)
            r2.f62967a = r6
            java.lang.Integer r6 = java.lang.Integer.valueOf(r1)
            return r6
        L42:
            oi.a r2 = (p308oi.a) r2
            java.lang.Object r6 = r2.invoke()
            kotlin.jvm.internal.F r3 = (kotlin.jvm.internal.F) r3
            r3.f62969a = r6
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L4f:
            com.apple.android.music.player2.m r6 = com.apple.android.music.player2.EnumC3996m.OVERFLOW
            com.apple.android.music.player2.m r2 = (com.apple.android.music.player2.EnumC3996m) r2
            int r0 = r2.getId()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            oi.p r3 = (p308oi.p) r3
            r3.invoke(r6, r0)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L63:
            int r6 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
            z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
            java.lang.Object r6 = r2.getValue()
            java.util.List r6 = (java.util.List) r6
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L73:
            boolean r4 = r6.hasNext()
            if (r4 == 0) goto L90
            java.lang.Object r4 = r6.next()
            int r5 = r0 + 1
            if (r0 < 0) goto L8b
            com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
            r4.getTitle()
            r4.getPersistentId()
            r0 = r5
            goto L73
        L8b:
            p042bi.o.z()
            r6 = 0
            throw r6
        L90:
            com.apple.android.music.library3.LibraryComposeContentFragment r3 = (com.apple.android.music.library3.LibraryComposeContentFragment) r3
            com.apple.android.music.library2.LibraryViewModel r6 = r3.getLibraryViewModel()
            java.lang.Object r0 = r2.getValue()
            java.util.List r0 = (java.util.List) r0
            r6.cacheNewItemPositions(r0)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        La2:
            java.util.HashMap<java.lang.String, java.lang.String> r6 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r3 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment) r3
            com.apple.android.music.ui.modal.O0 r2 = (com.apple.android.music.ui.modal.O0) r2
            r3.showModalBottomSheet(r2)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        Lae:
            int r6 = androidx.compose.ui.tooling.PreviewActivity.f30175W
            z0.r0 r3 = (p506z0.InterfaceC6996r0) r3
            int r6 = r3.p()
            int r6 = r6 + r1
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            int r0 = r2.length
            int r6 = r6 % r0
            r3.f(r6)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
