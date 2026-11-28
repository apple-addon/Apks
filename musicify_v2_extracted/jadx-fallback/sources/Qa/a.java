package Qa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15779a;

    public /* synthetic */ a(int r1) {
            r0 = this;
            r0.f15779a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r3 = this;
            int r3 = r3.f15779a
            switch(r3) {
                case 0: goto L68;
                case 1: goto L61;
                case 2: goto L5c;
                case 3: goto L2b;
                case 4: goto L26;
                case 5: goto Lf;
                case 6: goto La;
                default: goto L5;
            }
        L5:
            androidx.lifecycle.MutableLiveData r3 = com.apple.android.music.room.viewmodel.PaginatedPathRoomViewModel.c()
            return r3
        La:
            z0.T r3 = p446w0.C6511v.f79860a
            w0.v1 r3 = p446w0.C6513v1.f79865a
            return r3
        Lf:
            ja.L0 r3 = p202ja.L0.f60507a
            ja.E0 r3 = p202ja.L0.a()
            O2.e$a<java.lang.String> r0 = p202ja.L0.f60511e
            java.lang.String r1 = "-1"
            Qj.g r3 = r3.c(r0, r1)
            Uj.d r0 = p202ja.L0.f60508b
            E5.c r2 = Qj.u0.a.f16218a
            Qj.l0 r3 = com.apple.android.music.library3.Q0.E(r3, r0, r2, r1)
            return r3
        L26:
            z0.t0 r3 = com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt.f()
            return r3
        L2b:
            com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r3 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r3 = r3.getResources()
            r0 = 2130903081(0x7f030029, float:1.741297E38)
            int[] r3 = r3.getIntArray(r0)
            java.lang.String r0 = "getIntArray(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2130903080(0x7f030028, float:1.7412968E38)
            int[] r1 = r1.getIntArray(r2)
            kotlin.jvm.internal.l.f(r1, r0)
            Sb.d3 r0 = com.apple.android.music.utils.i1.f51304e
            java.lang.Object r3 = r0.invoke(r3, r1)
            java.util.NavigableMap r3 = (java.util.NavigableMap) r3
            return r3
        L5c:
            kotlin.Unit r3 = com.apple.android.music.settings2.model.InternalDebugSettingsViewModel.g()
            return r3
        L61:
            java.lang.String r3 = "LocalAppleShapes"
            Rb.n.a(r3)
            r3 = 0
            throw r3
        L68:
            w9.a r3 = com.apple.android.music.settings.viewmodel.AccountSettingsViewModel.b()
            return r3
    }
}
