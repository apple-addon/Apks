package p780nd;

import com.apple.android.music.playback.C13449BR;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: nd.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20802f extends ConcurrentHashMap<String, String> {

    /* JADX INFO: renamed from: b */
    public static final C20802f f67538b = new C20802f();
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    public final Object f67539a;

    public C20802f() {
        super(C13449BR.horizontalMargin, 0.8f, 4);
        this.f67539a = new Object();
    }

    /* JADX INFO: renamed from: a */
    public final String m27383a(String str) {
        String str2 = get(str);
        if (str2 != null) {
            return str2;
        }
        if (size() >= 180) {
            synchronized (this.f67539a) {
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
