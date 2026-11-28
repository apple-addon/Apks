package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static h f55083e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f55084a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f55085b = new Handler(Looper.getMainLooper(), new a());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f55086c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f55087d;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Handler.Callback {
        public a() {
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            h hVar = h.this;
            c cVar = (c) message.obj;
            synchronized (hVar.f55084a) {
                try {
                    if (hVar.f55086c == cVar || hVar.f55087d == cVar) {
                        hVar.a(cVar, 2);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void a();

        void b(int i10);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<b> f55089a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f55090b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f55091c;

        public c(int i10, BaseTransientBottomBar.c cVar) {
            this.f55089a = new WeakReference<>(cVar);
            this.f55090b = i10;
        }
    }

    public static h b() {
        if (f55083e == null) {
            f55083e = new h();
        }
        return f55083e;
    }

    public final boolean a(c cVar, int i10) {
        b bVar = cVar.f55089a.get();
        if (bVar == null) {
            return false;
        }
        this.f55085b.removeCallbacksAndMessages(cVar);
        bVar.b(i10);
        return true;
    }

    public final boolean c(b bVar) {
        c cVar = this.f55086c;
        return (cVar == null || bVar == null || cVar.f55089a.get() != bVar) ? false : true;
    }

    public final void d(BaseTransientBottomBar.c cVar) {
        synchronized (this.f55084a) {
            try {
                if (c(cVar)) {
                    c cVar2 = this.f55086c;
                    if (!cVar2.f55091c) {
                        cVar2.f55091c = true;
                        this.f55085b.removeCallbacksAndMessages(cVar2);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void e(BaseTransientBottomBar.c cVar) {
        synchronized (this.f55084a) {
            try {
                if (c(cVar)) {
                    c cVar2 = this.f55086c;
                    if (cVar2.f55091c) {
                        cVar2.f55091c = false;
                        f(cVar2);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void f(c cVar) {
        int i10 = cVar.f55090b;
        if (i10 == -2) {
            return;
        }
        if (i10 <= 0) {
            i10 = i10 == -1 ? 1500 : 2750;
        }
        Handler handler = this.f55085b;
        handler.removeCallbacksAndMessages(cVar);
        handler.sendMessageDelayed(Message.obtain(handler, 0, cVar), i10);
    }
}
