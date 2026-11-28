package mk;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import kotlin.Unit;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f65629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f65630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f65631c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f65632d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f65633e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f65634f;

    public c(d taskRunner, String name) {
        l.g(taskRunner, "taskRunner");
        l.g(name, "name");
        this.f65629a = taskRunner;
        this.f65630b = name;
        this.f65633e = new ArrayList();
    }

    public final void a() {
        byte[] bArr = kk.b.f62957a;
        synchronized (this.f65629a) {
            try {
                if (b()) {
                    this.f65629a.d(this);
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean b() {
        a aVar = this.f65632d;
        if (aVar != null && aVar.f65625b) {
            this.f65634f = true;
        }
        ArrayList arrayList = this.f65633e;
        boolean z10 = false;
        for (int size = arrayList.size() - 1; -1 < size; size--) {
            if (((a) arrayList.get(size)).f65625b) {
                a aVar2 = (a) arrayList.get(size);
                if (d.f65636i.isLoggable(Level.FINE)) {
                    G.b.c(aVar2, this, "canceled");
                }
                arrayList.remove(size);
                z10 = true;
            }
        }
        return z10;
    }

    public final void c(a task, long j10) {
        l.g(task, "task");
        synchronized (this.f65629a) {
            if (!this.f65631c) {
                if (e(task, j10, false)) {
                    this.f65629a.d(this);
                }
                Unit unit = Unit.f62964a;
            } else if (task.f65625b) {
                if (d.f65636i.isLoggable(Level.FINE)) {
                    G.b.c(task, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                if (d.f65636i.isLoggable(Level.FINE)) {
                    G.b.c(task, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0047 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0049  */
    /* JADX WARN: Code duplicated, block: B:20:0x0055  */
    /* JADX WARN: Code duplicated, block: B:25:0x006e  */
    /* JADX WARN: Code duplicated, block: B:28:0x007c A[LOOP:0: B:23:0x0068->B:28:0x007c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x0082  */
    /* JADX WARN: Code duplicated, block: B:34:0x008b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x007f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x0080 A[EDGE_INSN: B:40:0x0080->B:30:0x0080 BREAK  A[LOOP:0: B:23:0x0068->B:28:0x007c], SYNTHETIC] */
    public final boolean e(a task, long j10, boolean z10) {
        Iterator it;
        int size;
        String strConcat;
        l.g(task, "task");
        c cVar = task.f65626c;
        if (cVar != this) {
            if (cVar != null) {
                throw new IllegalStateException("task is in multiple queues");
            }
            task.f65626c = this;
        }
        d.a aVar = this.f65629a.f65637a;
        long jNanoTime = System.nanoTime();
        long j11 = jNanoTime + j10;
        ArrayList arrayList = this.f65633e;
        int iIndexOf = arrayList.indexOf(task);
        if (iIndexOf == -1) {
            task.f65627d = j11;
            if (d.f65636i.isLoggable(Level.FINE)) {
                if (z10) {
                    strConcat = "run again after ".concat(G.b.k(j11 - jNanoTime));
                } else {
                    strConcat = "scheduled after ".concat(G.b.k(j11 - jNanoTime));
                }
                G.b.c(task, this, strConcat);
            }
            it = arrayList.iterator();
            size = 0;
            while (true) {
                if (it.hasNext()) {
                    size = -1;
                    break;
                }
                if (((a) it.next()).f65627d - jNanoTime > j10) {
                    break;
                }
                size++;
            }
            if (size == -1) {
                size = arrayList.size();
            }
            arrayList.add(size, task);
            if (size == 0) {
                return true;
            }
        } else if (task.f65627d > j11) {
            arrayList.remove(iIndexOf);
            task.f65627d = j11;
            if (d.f65636i.isLoggable(Level.FINE)) {
                if (z10) {
                    strConcat = "run again after ".concat(G.b.k(j11 - jNanoTime));
                } else {
                    strConcat = "scheduled after ".concat(G.b.k(j11 - jNanoTime));
                }
                G.b.c(task, this, strConcat);
            }
            it = arrayList.iterator();
            size = 0;
            while (true) {
                if (it.hasNext()) {
                    size = -1;
                    break;
                }
                if (((a) it.next()).f65627d - jNanoTime > j10) {
                    break;
                    break;
                }
                size++;
            }
            if (size == -1) {
                size = arrayList.size();
            }
            arrayList.add(size, task);
            if (size == 0) {
                return true;
            }
        } else if (d.f65636i.isLoggable(Level.FINE)) {
            G.b.c(task, this, "already scheduled");
            return false;
        }
        return false;
    }

    public final void f() {
        byte[] bArr = kk.b.f62957a;
        synchronized (this.f65629a) {
            try {
                this.f65631c = true;
                if (b()) {
                    this.f65629a.d(this);
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final String toString() {
        return this.f65630b;
    }
}
