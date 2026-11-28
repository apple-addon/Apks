package p225Kc;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: renamed from: Kc.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3284y {

    /* JADX INFO: renamed from: a */
    public boolean f11082a;

    /* JADX INFO: renamed from: b */
    public final Handler f11083b = new Handler(Looper.getMainLooper(), new a());

    /* JADX INFO: renamed from: Kc.y$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((InterfaceC3281v) message.obj).mo5162b();
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m5172a(InterfaceC3281v<?> interfaceC3281v, boolean z10) {
        try {
            if (this.f11082a || z10) {
                this.f11083b.obtainMessage(1, interfaceC3281v).sendToTarget();
            } else {
                this.f11082a = true;
                interfaceC3281v.mo5162b();
                this.f11082a = false;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
