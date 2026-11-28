package p979yh;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import java.util.concurrent.TimeUnit;
import p017Ah.InterfaceC0136b;
import p1000zh.AbstractC25926l;
import p105Eh.EnumC1102c;
import p455Vh.C7220a;

/* JADX INFO: renamed from: yh.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25432b extends AbstractC25926l {

    /* JADX INFO: renamed from: c */
    public final Handler f87538c;

    /* JADX INFO: renamed from: d */
    public final boolean f87539d = true;

    /* JADX INFO: renamed from: yh.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC25926l.b {

        /* JADX INFO: renamed from: a */
        public final Handler f87540a;

        /* JADX INFO: renamed from: b */
        public final boolean f87541b;

        /* JADX INFO: renamed from: c */
        public volatile boolean f87542c;

        public a(Handler handler, boolean z10) {
            this.f87540a = handler;
            this.f87541b = z10;
        }

        @Override // p1000zh.AbstractC25926l.b
        @SuppressLint({"NewApi"})
        /* JADX INFO: renamed from: c */
        public final InterfaceC0136b mo6838c(Runnable runnable, long j10, TimeUnit timeUnit) {
            if (timeUnit == null) {
                throw new NullPointerException("unit == null");
            }
            if (this.f87542c) {
                return EnumC1102c.INSTANCE;
            }
            Handler handler = this.f87540a;
            b bVar = new b(handler, runnable);
            Message messageObtain = Message.obtain(handler, bVar);
            messageObtain.obj = this;
            if (this.f87541b) {
                messageObtain.setAsynchronous(true);
            }
            this.f87540a.sendMessageDelayed(messageObtain, timeUnit.toMillis(j10));
            if (!this.f87542c) {
                return bVar;
            }
            this.f87540a.removeCallbacks(bVar);
            return EnumC1102c.INSTANCE;
        }

        @Override // p017Ah.InterfaceC0136b
        public final void dispose() {
            this.f87542c = true;
            this.f87540a.removeCallbacksAndMessages(this);
        }

        @Override // p017Ah.InterfaceC0136b
        /* JADX INFO: renamed from: e */
        public final boolean mo318e() {
            return this.f87542c;
        }
    }

    /* JADX INFO: renamed from: yh.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Runnable, InterfaceC0136b {

        /* JADX INFO: renamed from: a */
        public final Handler f87543a;

        /* JADX INFO: renamed from: b */
        public final Runnable f87544b;

        /* JADX INFO: renamed from: c */
        public volatile boolean f87545c;

        public b(Handler handler, Runnable runnable) {
            this.f87543a = handler;
            this.f87544b = runnable;
        }

        @Override // p017Ah.InterfaceC0136b
        public final void dispose() {
            this.f87543a.removeCallbacks(this);
            this.f87545c = true;
        }

        @Override // p017Ah.InterfaceC0136b
        /* JADX INFO: renamed from: e */
        public final boolean mo318e() {
            return this.f87545c;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.f87544b.run();
            } catch (Throwable th2) {
                C7220a.m9702a(th2);
            }
        }
    }

    public C25432b(Handler handler) {
        this.f87538c = handler;
    }

    @Override // p1000zh.AbstractC25926l
    /* JADX INFO: renamed from: b */
    public final AbstractC25926l.b mo6834b() {
        return new a(this.f87538c, this.f87539d);
    }

    @Override // p1000zh.AbstractC25926l
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: d */
    public final InterfaceC0136b mo6835d(Runnable runnable, long j10, TimeUnit timeUnit) {
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        if (timeUnit2 == null) {
            throw new NullPointerException("unit == null");
        }
        Handler handler = this.f87538c;
        b bVar = new b(handler, runnable);
        Message messageObtain = Message.obtain(handler, bVar);
        if (this.f87539d) {
            messageObtain.setAsynchronous(true);
        }
        handler.sendMessageDelayed(messageObtain, timeUnit2.toMillis(0L));
        return bVar;
    }
}
