package p047C3;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import p441V3.C7032f;

/* JADX INFO: renamed from: C3.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0492F {

    /* JADX INFO: renamed from: f */
    public static C0492F f1609f;

    /* JADX INFO: renamed from: a */
    public final Executor f1610a;

    /* JADX INFO: renamed from: b */
    public final CopyOnWriteArrayList<b> f1611b;

    /* JADX INFO: renamed from: c */
    public final Object f1612c;

    /* JADX INFO: renamed from: d */
    public int f1613d;

    /* JADX INFO: renamed from: e */
    public boolean f1614e;

    /* JADX INFO: renamed from: C3.F$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo848a(int i10);
    }

    /* JADX INFO: renamed from: C3.F$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b {

        /* JADX INFO: renamed from: a */
        public final WeakReference<a> f1615a;

        /* JADX INFO: renamed from: b */
        public final Executor f1616b;

        public b(C7032f c7032f, Executor executor) {
            this.f1615a = new WeakReference<>(c7032f);
            this.f1616b = executor;
        }
    }

    /* JADX INFO: renamed from: C3.F$c */
    /* JADX INFO: compiled from: MusicApp */
    public final class c extends BroadcastReceiver {
        public c() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            C0492F.this.f1610a.execute(new RunnableC0494H(this, 0, context));
        }
    }

    public C0492F(Context context) {
        Executor executorM947e = C0514b.m947e();
        this.f1610a = executorM947e;
        this.f1611b = new CopyOnWriteArrayList<>();
        this.f1612c = new Object();
        this.f1613d = 0;
        executorM947e.execute(new RunnableC0488B(this, 0, context));
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C0492F m845a(Context context) {
        try {
            if (f1609f == null) {
                f1609f = new C0492F(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f1609f;
    }

    /* JADX INFO: renamed from: b */
    public final int m846b() {
        int i10;
        synchronized (this.f1612c) {
            i10 = this.f1613d;
        }
        return i10;
    }

    /* JADX INFO: renamed from: c */
    public final void m847c(int i10) {
        CopyOnWriteArrayList<b> copyOnWriteArrayList = this.f1611b;
        for (b bVar : copyOnWriteArrayList) {
            if (bVar.f1615a.get() == null) {
                copyOnWriteArrayList.remove(bVar);
            }
        }
        synchronized (this.f1612c) {
            try {
                if (this.f1614e && this.f1613d == i10) {
                    return;
                }
                this.f1614e = true;
                this.f1613d = i10;
                for (b bVar2 : this.f1611b) {
                    bVar2.getClass();
                    bVar2.f1616b.execute(new RunnableC0493G(bVar2));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
