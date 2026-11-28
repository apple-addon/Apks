package Ba;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1155a;

    public /* synthetic */ k0(int r1) {
            r0 = this;
            r0.f1155a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            int r1 = r1.f1155a
            switch(r1) {
                case 0: goto L21;
                case 1: goto L1c;
                case 2: goto L17;
                case 3: goto L12;
                case 4: goto Lf;
                case 5: goto La;
                default: goto L5;
            }
        L5:
            float r1 = p446w0.C6442l.f79334a
            w0.s1 r1 = p446w0.C6492s1.f79713a
            return r1
        La:
            bk.c r1 = com.apple.android.music.mediaapi.models.mli.ProgressAction.a()
            return r1
        Lf:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L12:
            com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r1 = com.apple.mediaservices.amsuikit.pageview.webcontainer.WebContainerViewThemeKt.c()
            return r1
        L17:
            androidx.lifecycle.MutableLiveData r1 = com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.c()
            return r1
        L1c:
            int r1 = p033b9.Z.f35461c
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L21:
            android.content.Context r1 = com.apple.android.music.U.a()
            r0 = 2131099680(0x7f060020, float:1.781172E38)
            int r1 = r1.getColor(r0)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            return r1
    }
}
