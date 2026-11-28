package p047C3;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import p112F3.C1255m;

/* JADX INFO: renamed from: C3.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0504S implements InterfaceC0546t {

    /* JADX INFO: renamed from: b */
    public static final ArrayList f1680b = new ArrayList(50);

    /* JADX INFO: renamed from: a */
    public final Handler f1681a;

    /* JADX INFO: renamed from: C3.S$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC0546t.a {

        /* JADX INFO: renamed from: a */
        public Message f1682a;

        /* JADX INFO: renamed from: a */
        public final void m919a() {
            this.f1682a = null;
            ArrayList arrayList = C0504S.f1680b;
            synchronized (arrayList) {
                if (arrayList.size() < 50) {
                    arrayList.add(this);
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m920b() {
            Message message = this.f1682a;
            message.getClass();
            message.sendToTarget();
            m919a();
        }
    }

    public C0504S(Handler handler) {
        this.f1681a = handler;
    }

    /* JADX INFO: renamed from: g */
    public static a m912g() {
        a aVar;
        ArrayList arrayList = f1680b;
        synchronized (arrayList) {
            try {
                aVar = arrayList.isEmpty() ? new a() : (a) arrayList.remove(arrayList.size() - 1);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return aVar;
    }

    @Override // p047C3.InterfaceC0546t
    /* JADX INFO: renamed from: a */
    public final boolean mo913a(int i10, int i11) {
        return this.f1681a.sendEmptyMessageDelayed(i10, i11);
    }

    @Override // p047C3.InterfaceC0546t
    /* JADX INFO: renamed from: b */
    public final void mo914b() {
        this.f1681a.removeCallbacksAndMessages(null);
    }

    @Override // p047C3.InterfaceC0546t
    /* JADX INFO: renamed from: c */
    public final boolean mo915c(int i10) {
        return this.f1681a.hasMessages(i10);
    }

    @Override // p047C3.InterfaceC0546t
    /* JADX INFO: renamed from: d */
    public final boolean mo916d(InterfaceC0546t.a aVar) {
        a aVar2 = (a) aVar;
        Message message = aVar2.f1682a;
        message.getClass();
        boolean zSendMessageAtFrontOfQueue = this.f1681a.sendMessageAtFrontOfQueue(message);
        aVar2.m919a();
        return zSendMessageAtFrontOfQueue;
    }

    @Override // p047C3.InterfaceC0546t
    /* JADX INFO: renamed from: e */
    public final boolean mo917e(Runnable runnable) {
        return this.f1681a.postDelayed(runnable, 1000L);
    }

    @Override // p047C3.InterfaceC0546t
    /* JADX INFO: renamed from: f */
    public final boolean mo918f(long j10) {
        return this.f1681a.sendEmptyMessageAtTime(2, j10);
    }

    @Override // p047C3.InterfaceC0546t
    public final Looper getLooper() {
        return this.f1681a.getLooper();
    }

    @Override // p047C3.InterfaceC0546t
    public final a obtainMessage(int i10) {
        a aVarM912g = m912g();
        aVarM912g.f1682a = this.f1681a.obtainMessage(i10);
        return aVarM912g;
    }

    @Override // p047C3.InterfaceC0546t
    public final boolean post(Runnable runnable) {
        return this.f1681a.post(runnable);
    }

    @Override // p047C3.InterfaceC0546t
    public final void removeMessages(int i10) {
        C1255m.m2200n(i10 != 0);
        this.f1681a.removeMessages(i10);
    }

    @Override // p047C3.InterfaceC0546t
    public final boolean sendEmptyMessage(int i10) {
        return this.f1681a.sendEmptyMessage(i10);
    }

    @Override // p047C3.InterfaceC0546t
    public final a obtainMessage(int i10, Object obj) {
        a aVarM912g = m912g();
        aVarM912g.f1682a = this.f1681a.obtainMessage(i10, obj);
        return aVarM912g;
    }

    @Override // p047C3.InterfaceC0546t
    public final a obtainMessage(int i10, int i11, int i12) {
        a aVarM912g = m912g();
        aVarM912g.f1682a = this.f1681a.obtainMessage(i10, i11, i12);
        return aVarM912g;
    }

    @Override // p047C3.InterfaceC0546t
    public final a obtainMessage(int i10, int i11, int i12, Object obj) {
        a aVarM912g = m912g();
        aVarM912g.f1682a = this.f1681a.obtainMessage(i10, i11, i12, obj);
        return aVarM912g;
    }
}
