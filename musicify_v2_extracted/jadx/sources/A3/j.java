package A3;

import C3.C0984b;
import C3.C0996n;
import android.content.Context;
import android.media.AudioManager;
import android.os.Looper;
import com.google.android.exoplayer2.util.MimeTypes;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static AudioManager f196a;

    public static synchronized AudioManager a(Context context) {
        try {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                f196a = null;
            }
            AudioManager audioManager = f196a;
            if (audioManager != null) {
                return audioManager;
            }
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper != null && looperMyLooper != Looper.getMainLooper()) {
                C0996n c0996n = new C0996n();
                C0984b.e().execute(new i(applicationContext, 0, c0996n));
                c0996n.b();
                AudioManager audioManager2 = f196a;
                audioManager2.getClass();
                return audioManager2;
            }
            AudioManager audioManager3 = (AudioManager) applicationContext.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
            f196a = audioManager3;
            audioManager3.getClass();
            return audioManager3;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
