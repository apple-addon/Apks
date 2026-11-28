package p352r2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i {
    public static boolean a(android.content.Context r1) {
            java.lang.Class<android.os.UserManager> r0 = android.os.UserManager.class
            java.lang.Object r1 = r1.getSystemService(r0)
            android.os.UserManager r1 = (android.os.UserManager) r1
            boolean r1 = r1.isUserUnlocked()
            return r1
    }
}
