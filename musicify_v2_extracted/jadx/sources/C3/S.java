package C3;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S implements InterfaceC1001t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ArrayList f1687b = new ArrayList(50);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f1688a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC1001t.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Message f1689a;

        public final void a() {
            this.f1689a = null;
            ArrayList arrayList = S.f1687b;
            synchronized (arrayList) {
                if (arrayList.size() < 50) {
                    arrayList.add(this);
                }
            }
        }

        public final void b() {
            Message message = this.f1689a;
            message.getClass();
            message.sendToTarget();
            a();
        }
    }

    public S(Handler handler) {
        this.f1688a = handler;
    }

    public static a g() {
        a aVar;
        ArrayList arrayList = f1687b;
        synchronized (arrayList) {
            try {
                aVar = arrayList.isEmpty() ? new a() : (a) arrayList.remove(arrayList.size() - 1);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return aVar;
    }

    @Override // C3.InterfaceC1001t
    public final boolean a(int i10, int i11) {
        return this.f1688a.sendEmptyMessageDelayed(i10, i11);
    }

    @Override // C3.InterfaceC1001t
    public final void b() {
        this.f1688a.removeCallbacksAndMessages(null);
    }

    @Override // C3.InterfaceC1001t
    public final boolean c(int i10) {
        return this.f1688a.hasMessages(i10);
    }

    @Override // C3.InterfaceC1001t
    public final boolean d(InterfaceC1001t.a aVar) {
        a aVar2 = (a) aVar;
        Message message = aVar2.f1689a;
        message.getClass();
        boolean zSendMessageAtFrontOfQueue = this.f1688a.sendMessageAtFrontOfQueue(message);
        aVar2.a();
        return zSendMessageAtFrontOfQueue;
    }

    @Override // C3.InterfaceC1001t
    public final boolean e(Runnable runnable) {
        return this.f1688a.postDelayed(runnable, 1000L);
    }

    @Override // C3.InterfaceC1001t
    public final boolean f(long j10) {
        return this.f1688a.sendEmptyMessageAtTime(2, j10);
    }

    @Override // C3.InterfaceC1001t
    public final Looper getLooper() {
        return this.f1688a.getLooper();
    }

    @Override // C3.InterfaceC1001t
    public final a obtainMessage(int i10) {
        a aVarG = g();
        aVarG.f1689a = this.f1688a.obtainMessage(i10);
        return aVarG;
    }

    @Override // C3.InterfaceC1001t
    public final boolean post(Runnable runnable) {
        return this.f1688a.post(runnable);
    }

    @Override // C3.InterfaceC1001t
    public final void removeMessages(int i10) {
        F3.m.n(i10 != 0);
        this.f1688a.removeMessages(i10);
    }

    @Override // C3.InterfaceC1001t
    public final boolean sendEmptyMessage(int i10) {
        return this.f1688a.sendEmptyMessage(i10);
    }

    @Override // C3.InterfaceC1001t
    public final a obtainMessage(int i10, Object obj) {
        a aVarG = g();
        aVarG.f1689a = this.f1688a.obtainMessage(i10, obj);
        return aVarG;
    }

    @Override // C3.InterfaceC1001t
    public final a obtainMessage(int i10, int i11, int i12) {
        a aVarG = g();
        aVarG.f1689a = this.f1688a.obtainMessage(i10, i11, i12);
        return aVarG;
    }

    @Override // C3.InterfaceC1001t
    public final a obtainMessage(int i10, int i11, int i12, Object obj) {
        a aVarG = g();
        aVarG.f1689a = this.f1688a.obtainMessage(i10, i11, i12, obj);
        return aVarG;
    }
}
