package Vb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class O implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23819a;

    public /* synthetic */ O(int r1) {
            r0 = this;
            r0.f23819a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r2 = this;
            int r2 = r2.f23819a
            switch(r2) {
                case 0: goto L39;
                case 1: goto L34;
                case 2: goto L2f;
                case 3: goto L26;
                case 4: goto L23;
                case 5: goto Le;
                case 6: goto Lb;
                case 7: goto L8;
                default: goto L5;
            }
        L5:
            z1.X r2 = p486y0.X.f84530a
            return r2
        L8:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        Lb:
            java.lang.String r2 = "classical app bar button"
            return r2
        Le:
            com.google.gson.GsonBuilder r2 = new com.google.gson.GsonBuilder
            r2.<init>()
            jb.t r0 = new jb.t
            r0.<init>()
            java.lang.Class<android.net.Uri> r1 = android.net.Uri.class
            com.google.gson.GsonBuilder r2 = r2.registerTypeAdapter(r1, r0)
            com.google.gson.Gson r2 = r2.create()
            return r2
        L23:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L26:
            int r2 = com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment.f49374l0
            r2 = 100
            int r2 = r2 / 0
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L2f:
            bk.c r2 = com.apple.android.music.model.notifications.Button.NotificationClicksTypes.a()
            return r2
        L34:
            androidx.lifecycle.MutableLiveData r2 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.c()
            return r2
        L39:
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            z0.C0 r2 = C4.f.h(r2)
            return r2
    }
}
