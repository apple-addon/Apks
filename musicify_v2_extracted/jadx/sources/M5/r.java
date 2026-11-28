package M5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f12281a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile a f12282b;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends r {
    }

    public static r a() {
        a aVar;
        synchronized (f12281a) {
            try {
                if (f12282b == null) {
                    f12282b = new a();
                }
                aVar = f12282b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return aVar;
    }

    public static String b(String str) {
        int length = str.length();
        StringBuilder sb2 = new StringBuilder(23);
        sb2.append("WM-");
        if (length >= 20) {
            sb2.append(str.substring(0, 20));
        } else {
            sb2.append(str);
        }
        return sb2.toString();
    }
}
