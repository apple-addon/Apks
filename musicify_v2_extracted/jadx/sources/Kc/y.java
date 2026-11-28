package Kc;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f10957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f10958b = new Handler(Looper.getMainLooper(), new a());

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((v) message.obj).b();
            return true;
        }
    }

    public final synchronized void a(v<?> vVar, boolean z10) {
        try {
            if (this.f10957a || z10) {
                this.f10958b.obtainMessage(1, vVar).sendToTarget();
            } else {
                this.f10957a = true;
                vVar.b();
                this.f10957a = false;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
