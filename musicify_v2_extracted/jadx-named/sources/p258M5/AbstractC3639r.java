package p258M5;

/* JADX INFO: renamed from: M5.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3639r {

    /* JADX INFO: renamed from: a */
    public static final Object f12433a = new Object();

    /* JADX INFO: renamed from: b */
    public static volatile a f12434b;

    /* JADX INFO: renamed from: M5.r$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractC3639r {
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC3639r m5643a() {
        a aVar;
        synchronized (f12433a) {
            try {
                if (f12434b == null) {
                    f12434b = new a();
                }
                aVar = f12434b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return aVar;
    }

    /* JADX INFO: renamed from: b */
    public static String m5644b(String str) {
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
