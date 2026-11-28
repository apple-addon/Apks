package p003A3;

import android.content.Context;
import android.media.AudioManager;
import android.os.Looper;
import com.google.android.exoplayer2.util.MimeTypes;
import p047C3.C0514b;
import p047C3.C0538n;

/* JADX INFO: renamed from: A3.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0055j {

    /* JADX INFO: renamed from: a */
    public static AudioManager f157a;

    /* JADX INFO: renamed from: a */
    public static synchronized AudioManager m141a(Context context) {
        try {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                f157a = null;
            }
            AudioManager audioManager = f157a;
            if (audioManager != null) {
                return audioManager;
            }
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper != null && looperMyLooper != Looper.getMainLooper()) {
                C0538n c0538n = new C0538n();
                C0514b.m947e().execute(new RunnableC0054i(applicationContext, 0, c0538n));
                c0538n.m1036b();
                AudioManager audioManager2 = f157a;
                audioManager2.getClass();
                return audioManager2;
            }
            AudioManager audioManager3 = (AudioManager) applicationContext.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
            f157a = audioManager3;
            audioManager3.getClass();
            return audioManager3;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
