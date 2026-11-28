package p502yh;

import Eh.c;
import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import java.util.concurrent.TimeUnit;
import p522zh.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f85637c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f85638d = true;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends l.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Handler f85639a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f85640b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile boolean f85641c;

        public a(Handler handler, boolean z10) {
            this.f85639a = handler;
            this.f85640b = z10;
        }

        @Override // zh.l.b
        @SuppressLint({"NewApi"})
        public final Ah.b c(Runnable runnable, long j10, TimeUnit timeUnit) {
            if (timeUnit == null) {
                throw new NullPointerException("unit == null");
            }
            if (this.f85641c) {
                return c.INSTANCE;
            }
            Handler handler = this.f85639a;
            RunnableC0910b runnableC0910b = new RunnableC0910b(handler, runnable);
            Message messageObtain = Message.obtain(handler, runnableC0910b);
            messageObtain.obj = this;
            if (this.f85640b) {
                messageObtain.setAsynchronous(true);
            }
            this.f85639a.sendMessageDelayed(messageObtain, timeUnit.toMillis(j10));
            if (!this.f85641c) {
                return runnableC0910b;
            }
            this.f85639a.removeCallbacks(runnableC0910b);
            return c.INSTANCE;
        }

        @Override // Ah.b
        public final void dispose() {
            this.f85641c = true;
            this.f85639a.removeCallbacksAndMessages(this);
        }

        @Override // Ah.b
        public final boolean e() {
            return this.f85641c;
        }
    }

    /* JADX INFO: renamed from: yh.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class RunnableC0910b implements Runnable, Ah.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Handler f85642a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Runnable f85643b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile boolean f85644c;

        public RunnableC0910b(Handler handler, Runnable runnable) {
            this.f85642a = handler;
            this.f85643b = runnable;
        }

        @Override // Ah.b
        public final void dispose() {
            this.f85642a.removeCallbacks(this);
            this.f85644c = true;
        }

        @Override // Ah.b
        public final boolean e() {
            return this.f85644c;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.f85643b.run();
            } catch (Throwable th2) {
                Vh.a.a(th2);
            }
        }
    }

    public b(Handler handler) {
        this.f85637c = handler;
    }

    @Override // p522zh.l
    public final l.b b() {
        return new a(this.f85637c, this.f85638d);
    }

    @Override // p522zh.l
    @SuppressLint({"NewApi"})
    public final Ah.b d(Runnable runnable, long j10, TimeUnit timeUnit) {
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        if (timeUnit2 == null) {
            throw new NullPointerException("unit == null");
        }
        Handler handler = this.f85637c;
        RunnableC0910b runnableC0910b = new RunnableC0910b(handler, runnable);
        Message messageObtain = Message.obtain(handler, runnableC0910b);
        if (this.f85638d) {
            messageObtain.setAsynchronous(true);
        }
        handler.sendMessageDelayed(messageObtain, timeUnit2.toMillis(0L));
        return runnableC0910b;
    }
}
