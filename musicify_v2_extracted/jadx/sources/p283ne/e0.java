package p283ne;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import com.apple.android.music.playback.model.PlaybackSource;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e0 implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f0 f65992a;

    public /* synthetic */ e0(f0 f0Var) {
        Objects.requireNonNull(f0Var);
        this.f65992a = f0Var;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i10 = message.what;
        if (i10 == 0) {
            f0 f0Var = this.f65992a;
            synchronized (f0Var.f66008d) {
                try {
                    c0 c0Var = (c0) message.obj;
                    d0 d0Var = (d0) f0Var.f66008d.get(c0Var);
                    if (d0Var != null && d0Var.f65979a.isEmpty()) {
                        if (d0Var.f65981c) {
                            c0 c0Var2 = d0Var.f65983e;
                            f0 f0Var2 = d0Var.f65985g;
                            f0Var2.f66010f.removeMessages(1, c0Var2);
                            f0Var2.f66011g.c(f0Var2.f66009e, d0Var);
                            d0Var.f65981c = false;
                            d0Var.f65980b = 2;
                        }
                        f0Var.f66008d.remove(c0Var);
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
        f0 f0Var3 = this.f65992a;
        synchronized (f0Var3.f66008d) {
            try {
                c0 c0Var3 = (c0) message.obj;
                d0 d0Var2 = (d0) f0Var3.f66008d.get(c0Var3);
                if (d0Var2 != null && d0Var2.f65980b == 3) {
                    new StringBuilder(String.valueOf(c0Var3).length() + 47);
                    new Exception();
                    ComponentName componentName = d0Var2.f65984f;
                    if (componentName == null) {
                        c0Var3.getClass();
                        componentName = null;
                    }
                    if (componentName == null) {
                        String str = c0Var3.f65965b;
                        C5538m.h(str);
                        componentName = new ComponentName(str, PlaybackSource.UNKNOWN);
                    }
                    d0Var2.onServiceDisconnected(componentName);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return true;
    }
}
