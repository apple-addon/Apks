package androidx.profileinstaller;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallerInitializer implements p376s5.b<androidx.profileinstaller.ProfileInstallerInitializer.a> {

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
    }

    public ProfileInstallerInitializer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // p376s5.b
    public final java.util.List<java.lang.Class<? extends p376s5.b<?>>> a() {
            r0 = this;
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            return r0
    }

    @Override // p376s5.b
    public final androidx.profileinstaller.ProfileInstallerInitializer.a b(android.content.Context r3) {
            r2 = this;
            android.content.Context r3 = r3.getApplicationContext()
            android.view.Choreographer r0 = android.view.Choreographer.getInstance()
            b5.e r1 = new b5.e
            r1.<init>(r2, r3)
            r0.postFrameCallback(r1)
            androidx.profileinstaller.ProfileInstallerInitializer$a r2 = new androidx.profileinstaller.ProfileInstallerInitializer$a
            r2.<init>()
            return r2
    }
}
