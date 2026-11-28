package Sa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class G implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19210a;

    public /* synthetic */ G(int r1) {
            r0 = this;
            r0.f19210a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r9 = this;
            int r9 = r9.f19210a
            switch(r9) {
                case 0: goto Lf6;
                case 1: goto Led;
                case 2: goto Lea;
                case 3: goto Le5;
                case 4: goto Lcc;
                case 5: goto Lc7;
                case 6: goto Lc2;
                case 7: goto Lbd;
                case 8: goto Lba;
                case 9: goto La;
                default: goto L5;
            }
        L5:
            java.util.UUID r9 = java.util.UUID.randomUUID()
            return r9
        La:
            lb.b$b r0 = new lb.b$b
            P8.a r9 = p242la.C5335f0.z()
            ai.t r9 = r9.f15326c
            java.lang.Object r9 = r9.getValue()
            Q8.a r9 = (Q8.a) r9
            r9.getClass()
            com.apple.android.music.foothill.impl.c r1 = new com.apple.android.music.foothill.impl.c
            r1.<init>()
            P8.a r9 = p242la.C5335f0.z()
            java.lang.String r2 = "StoreApi"
            com.apple.android.music.foothill.impl.e r2 = r9.b(r2)
            P8.a r9 = p242la.C5335f0.z()
            ai.t r9 = r9.f15326c
            java.lang.Object r9 = r9.getValue()
            Q8.a r9 = (Q8.a) r9
            r9.getClass()
            com.apple.android.music.foothill.impl.a r3 = new com.apple.android.music.foothill.impl.a
            g7.d r9 = r9.f15732a
            java.lang.String r4 = "connector"
            kotlin.jvm.internal.l.g(r9, r4)
            r3.<init>()
            Q9.f r4 = new Q9.f
            r5 = 4
            r4.<init>(r3, r5)
            ai.t r4 = p020ai.l.b(r4)
            java.lang.Object r4 = r4.getValue()
            java.lang.String r4 = (java.lang.String) r4
            java.io.File r9 = r9.b()
            java.lang.String r9 = r9.getAbsolutePath()
            com.apple.android.music.foothill.javanative.ADIInterface$Companion r4 = com.apple.android.music.foothill.javanative.ADIInterface.f43113a
            int r5 = r4.ADISetProvisioningPath(r9)
            H1.a.n(r5)
            int r5 = r4.ADILoadLibraryWithPath(r9)
            H1.a.n(r5)
            int r9 = r4.ADISetProvisioningPath(r9)
            H1.a.n(r9)
            ob.b r4 = new ob.b
            P8.a r9 = p242la.C5335f0.z()
            ai.t r9 = r9.f15326c
            java.lang.Object r9 = r9.getValue()
            Q8.a r9 = (Q8.a) r9
            r9.getClass()
            com.apple.android.music.foothill.impl.b r5 = new com.apple.android.music.foothill.impl.b
            g7.d r6 = r9.f15732a
            ee.j r9 = r9.f15733b
            java.lang.String r7 = "StoreApi-Basic"
            r5.<init>(r7, r6, r9)
            ob.b$a r9 = ob.b.a.Basic
            r4.<init>(r5, r9)
            ob.b r5 = new ob.b
            P8.a r9 = p242la.C5335f0.z()
            ai.t r9 = r9.f15326c
            java.lang.Object r9 = r9.getValue()
            Q8.a r9 = (Q8.a) r9
            r9.getClass()
            com.apple.android.music.foothill.impl.b r6 = new com.apple.android.music.foothill.impl.b
            g7.d r7 = r9.f15732a
            ee.j r9 = r9.f15733b
            java.lang.String r8 = "StoreApi-Full"
            r6.<init>(r8, r7, r9)
            ob.b$a r9 = ob.b.a.Full
            r5.<init>(r6, r9)
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
        Lba:
            java.lang.String r9 = "Error fetching follow requests"
            return r9
        Lbd:
            java.util.Map r9 = com.apple.mediaservices.amskit.bindings.StdErrorCode.u()
            return r9
        Lc2:
            androidx.lifecycle.MediatorLiveData r9 = com.apple.android.music.listennow.ListenNowUnsubscribedViewModel.b()
            return r9
        Lc7:
            java.util.Set r9 = com.apple.android.music.listennow.ListenNowEpoxyController.a()
            return r9
        Lcc:
            int r9 = com.apple.android.music.library2.LibraryRecyclerContentFragment.f44101d0
            h8.a r9 = new h8.a
            r0 = 2131363388(0x7f0a063c, float:1.8346583E38)
            r1 = 2131362002(0x7f0a00d2, float:1.8343772E38)
            r2 = 2131363387(0x7f0a063b, float:1.8346581E38)
            r9.<init>(r2, r0, r1)
            h8.a[] r9 = new p160h8.a[]{r9}
            java.util.ArrayList r9 = p042bi.o.v(r9)
            return r9
        Le5:
            androidx.lifecycle.MutableLiveData r9 = com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel.h()
            return r9
        Lea:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        Led:
            int r9 = com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment.f43321f
            java.lang.String r9 = ""
            z0.C0 r9 = C4.f.h(r9)
            return r9
        Lf6:
            kotlin.Unit r9 = com.apple.android.music.settings2.model.InternalDebugSettingsViewModel.u()
            return r9
    }
}
