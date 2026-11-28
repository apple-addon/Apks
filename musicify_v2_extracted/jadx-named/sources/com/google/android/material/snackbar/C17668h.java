package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.google.android.material.snackbar.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17668h {

    /* JADX INFO: renamed from: e */
    public static C17668h f56551e;

    /* JADX INFO: renamed from: a */
    public final Object f56552a = new Object();

    /* JADX INFO: renamed from: b */
    public final Handler f56553b = new Handler(Looper.getMainLooper(), new a());

    /* JADX INFO: renamed from: c */
    public c f56554c;

    /* JADX INFO: renamed from: d */
    public c f56555d;

    /* JADX INFO: renamed from: com.google.android.material.snackbar.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Handler.Callback {
        public a() {
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            C17668h c17668h = C17668h.this;
            c cVar = (c) message.obj;
            synchronized (c17668h.f56552a) {
                try {
                    if (c17668h.f56554c == cVar || c17668h.f56555d == cVar) {
                        c17668h.m22499a(cVar, 2);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.h$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo22490a();

        /* JADX INFO: renamed from: b */
        void mo22491b(int i10);
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.h$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a */
        public final WeakReference<b> f56557a;

        /* JADX INFO: renamed from: b */
        public int f56558b;

        /* JADX INFO: renamed from: c */
        public boolean f56559c;

        public c(int i10, BaseTransientBottomBar.C17655c c17655c) {
            this.f56557a = new WeakReference<>(c17655c);
            this.f56558b = i10;
        }
    }

    /* JADX INFO: renamed from: b */
    public static C17668h m22498b() {
        if (f56551e == null) {
            f56551e = new C17668h();
        }
        return f56551e;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m22499a(c cVar, int i10) {
        b bVar = cVar.f56557a.get();
        if (bVar == null) {
            return false;
        }
        this.f56553b.removeCallbacksAndMessages(cVar);
        bVar.mo22491b(i10);
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m22500c(b bVar) {
        c cVar = this.f56554c;
        return (cVar == null || bVar == null || cVar.f56557a.get() != bVar) ? false : true;
    }

    /* JADX INFO: renamed from: d */
    public final void m22501d(BaseTransientBottomBar.C17655c c17655c) {
        synchronized (this.f56552a) {
            try {
                if (m22500c(c17655c)) {
                    c cVar = this.f56554c;
                    if (!cVar.f56559c) {
                        cVar.f56559c = true;
                        this.f56553b.removeCallbacksAndMessages(cVar);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m22502e(BaseTransientBottomBar.C17655c c17655c) {
        synchronized (this.f56552a) {
            try {
                if (m22500c(c17655c)) {
                    c cVar = this.f56554c;
                    if (cVar.f56559c) {
                        cVar.f56559c = false;
                        m22503f(cVar);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m22503f(c cVar) {
        int i10 = cVar.f56558b;
        if (i10 == -2) {
            return;
        }
        if (i10 <= 0) {
            i10 = i10 == -1 ? 1500 : 2750;
        }
        Handler handler = this.f56553b;
        handler.removeCallbacksAndMessages(cVar);
        handler.sendMessageDelayed(Message.obtain(handler, 0, cVar), i10);
    }
}
