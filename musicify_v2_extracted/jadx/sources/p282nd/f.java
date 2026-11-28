package p282nd;

import com.apple.android.music.playback.BR;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends ConcurrentHashMap<String, String> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f65882b = new f();
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f65883a;

    public f() {
        super(BR.horizontalMargin, 0.8f, 4);
        this.f65883a = new Object();
    }

    public final String a(String str) {
        String str2 = get(str);
        if (str2 != null) {
            return str2;
        }
        if (size() >= 180) {
            synchronized (this.f65883a) {
                try {
                    if (size() >= 180) {
                        clear();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        String strIntern = str.intern();
        put(strIntern, strIntern);
        return strIntern;
    }
}
