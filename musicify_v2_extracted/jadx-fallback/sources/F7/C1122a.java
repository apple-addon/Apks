package F7;

/* JADX INFO: renamed from: F7.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1122a implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3989a;

    public /* synthetic */ C1122a(int r1) {
            r0 = this;
            r0.f3989a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r3 = this;
            int r3 = r3.f3989a
            switch(r3) {
                case 0: goto L4b;
                case 1: goto L46;
                case 2: goto L41;
                case 3: goto L10;
                case 4: goto La;
                default: goto L5;
            }
        L5:
            z0.E1 r3 = p331q0.C5754d0.f69125a
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            return r3
        La:
            jb.s r3 = new jb.s
            r3.<init>()
            return r3
        L10:
            com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r3 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r3 = r3.getResources()
            r0 = 2130903058(0x7f030012, float:1.7412923E38)
            int[] r3 = r3.getIntArray(r0)
            java.lang.String r0 = "getIntArray(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2130903057(0x7f030011, float:1.7412921E38)
            int[] r1 = r1.getIntArray(r2)
            kotlin.jvm.internal.l.f(r1, r0)
            Sb.d3 r0 = com.apple.android.music.utils.i1.f51304e
            java.lang.Object r3 = r0.invoke(r3, r1)
            java.util.NavigableMap r3 = (java.util.NavigableMap) r3
            return r3
        L41:
            androidx.lifecycle.MediatorLiveData r3 = com.apple.android.music.listennow.ListenNowRoomViewModel.b()
            return r3
        L46:
            kotlin.Unit r3 = com.apple.android.music.settings2.model.InternalDebugSettingsViewModel.t()
            return r3
        L4b:
            Qj.j0 r3 = com.apple.android.music.collection2.viewmodel.AlbumViewModel.q()
            return r3
    }
}
