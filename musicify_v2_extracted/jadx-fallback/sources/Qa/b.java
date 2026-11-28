package Qa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15780a;

    public /* synthetic */ b(int r1) {
            r0 = this;
            r0.f15780a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r3 = this;
            int r3 = r3.f15780a
            switch(r3) {
                case 0: goto L7b;
                case 1: goto L75;
                case 2: goto L70;
                case 3: goto L6b;
                case 4: goto L3a;
                case 5: goto L35;
                case 6: goto L2c;
                case 7: goto L15;
                case 8: goto La;
                default: goto L5;
            }
        L5:
            androidx.lifecycle.MutableLiveData r3 = com.apple.android.music.room.viewmodel.PathRoomViewModel.b()
            return r3
        La:
            mc.O r3 = p263mc.O.f65263a
            r3.getClass()
            p263mc.O.j()
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L15:
            ja.L0 r3 = p202ja.L0.f60507a
            ja.E0 r3 = p202ja.L0.a()
            O2.e$a<java.lang.String> r0 = p202ja.L0.f60514h
            java.lang.String r1 = ""
            Qj.g r3 = r3.c(r0, r1)
            Uj.d r0 = p202ja.L0.f60508b
            E5.c r2 = Qj.u0.a.f16218a
            Qj.l0 r3 = com.apple.android.music.library3.Q0.E(r3, r0, r2, r1)
            return r3
        L2c:
            long r0 = java.lang.System.nanoTime()
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
            return r3
        L35:
            z0.t0 r3 = com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt.c()
            return r3
        L3a:
            com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r3 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r3 = r3.getResources()
            r0 = 2130903091(0x7f030033, float:1.741299E38)
            int[] r3 = r3.getIntArray(r0)
            java.lang.String r0 = "getIntArray(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2130903090(0x7f030032, float:1.7412988E38)
            int[] r1 = r1.getIntArray(r2)
            kotlin.jvm.internal.l.f(r1, r0)
            Sb.d3 r0 = com.apple.android.music.utils.i1.f51304e
            java.lang.Object r3 = r0.invoke(r3, r1)
            java.util.NavigableMap r3 = (java.util.NavigableMap) r3
            return r3
        L6b:
            androidx.media3.exoplayer.drm.u r3 = com.apple.android.music.playback.player.drm.fpdi.FPDIDrmSessionManagerProvider.a()
            return r3
        L70:
            kotlin.Unit r3 = com.apple.android.music.settings2.model.InternalDebugSettingsViewModel.a()
            return r3
        L75:
            Qd.b r3 = new Qd.b
            r3.<init>()
            return r3
        L7b:
            w9.a r3 = com.apple.android.music.settings.viewmodel.AccountSettingsViewModel.a()
            return r3
    }
}
