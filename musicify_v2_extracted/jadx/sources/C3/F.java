package C3;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static F f1616f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f1617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList<b> f1618b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1620d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1621e;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void a(int i10);
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<a> f1622a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Executor f1623b;

        public b(V3.f fVar, Executor executor) {
            this.f1622a = new WeakReference<>(fVar);
            this.f1623b = executor;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c extends BroadcastReceiver {
        public c() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            F.this.f1617a.execute(new H(this, 0, context));
        }
    }

    public F(Context context) {
        Executor executorE = C0984b.e();
        this.f1617a = executorE;
        this.f1618b = new CopyOnWriteArrayList<>();
        this.f1619c = new Object();
        this.f1620d = 0;
        executorE.execute(new B(this, 0, context));
    }

    public static synchronized F a(Context context) {
        try {
            if (f1616f == null) {
                f1616f = new F(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f1616f;
    }

    public final int b() {
        int i10;
        synchronized (this.f1619c) {
            i10 = this.f1620d;
        }
        return i10;
    }

    public final void c(int i10) {
        CopyOnWriteArrayList<b> copyOnWriteArrayList = this.f1618b;
        for (b bVar : copyOnWriteArrayList) {
            if (bVar.f1622a.get() == null) {
                copyOnWriteArrayList.remove(bVar);
            }
        }
        synchronized (this.f1619c) {
            try {
                if (this.f1621e && this.f1620d == i10) {
                    return;
                }
                this.f1621e = true;
                this.f1620d = i10;
                for (b bVar2 : this.f1618b) {
                    bVar2.getClass();
                    bVar2.f1623b.execute(new G(bVar2));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
