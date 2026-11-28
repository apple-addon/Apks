package ne;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import com.apple.android.music.playback.model.PlaybackSource;
import java.util.Objects;

/* JADX INFO: renamed from: ne.e0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20841e0 implements Handler.Callback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C20843f0 f67649a;

    public /* synthetic */ C20841e0(C20843f0 c20843f0) {
        Objects.requireNonNull(c20843f0);
        this.f67649a = c20843f0;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i10 = message.what;
        if (i10 == 0) {
            C20843f0 c20843f0 = this.f67649a;
            synchronized (c20843f0.f67666d) {
                try {
                    C20837c0 c20837c0 = (C20837c0) message.obj;
                    ServiceConnectionC20839d0 serviceConnectionC20839d0 = (ServiceConnectionC20839d0) c20843f0.f67666d.get(c20837c0);
                    if (serviceConnectionC20839d0 != null && serviceConnectionC20839d0.f67636a.isEmpty()) {
                        if (serviceConnectionC20839d0.f67638c) {
                            C20837c0 c20837c1 = serviceConnectionC20839d0.f67640e;
                            C20843f0 c20843f1 = serviceConnectionC20839d0.f67642g;
                            c20843f1.f67668f.removeMessages(1, c20837c1);
                            c20843f1.f67669g.m29273c(c20843f1.f67667e, serviceConnectionC20839d0);
                            serviceConnectionC20839d0.f67638c = false;
                            serviceConnectionC20839d0.f67637b = 2;
                        }
                        c20843f0.f67666d.remove(c20837c0);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return true;
        }
        if (i10 != 1) {
            return false;
        }
        C20843f0 c20843f2 = this.f67649a;
        synchronized (c20843f2.f67666d) {
            try {
                C20837c0 c20837c2 = (C20837c0) message.obj;
                ServiceConnectionC20839d0 serviceConnectionC20839d1 = (ServiceConnectionC20839d0) c20843f2.f67666d.get(c20837c2);
                if (serviceConnectionC20839d1 != null && serviceConnectionC20839d1.f67637b == 3) {
                    new StringBuilder(String.valueOf(c20837c2).length() + 47);
                    new Exception();
                    ComponentName componentName = serviceConnectionC20839d1.f67641f;
                    if (componentName == null) {
                        c20837c2.getClass();
                        componentName = null;
                    }
                    if (componentName == null) {
                        String str = c20837c2.f67622b;
                        C20856m.m27427h(str);
                        componentName = new ComponentName(str, PlaybackSource.UNKNOWN);
                    }
                    serviceConnectionC20839d1.onServiceDisconnected(componentName);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return true;
    }
}
