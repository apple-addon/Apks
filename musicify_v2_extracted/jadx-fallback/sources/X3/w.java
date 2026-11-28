package X3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w {
    public static /* bridge */ /* synthetic */ java.io.Serializable a(java.lang.String r1, android.content.Intent r2) {
            java.lang.Class<com.apple.android.music.navigation.NavigationIntentFragmentRequestCode> r0 = com.apple.android.music.navigation.NavigationIntentFragmentRequestCode.class
            java.io.Serializable r1 = r2.getSerializableExtra(r1, r0)
            return r1
    }

    public static /* bridge */ /* synthetic */ void b(android.view.Choreographer r0, android.view.Choreographer$VsyncCallback r1) {
            r0.postVsyncCallback(r1)
            return
    }
}
