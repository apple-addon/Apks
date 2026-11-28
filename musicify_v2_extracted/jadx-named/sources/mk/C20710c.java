package mk;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p129G.C1477b;
import p739kk.C19958b;

/* JADX INFO: renamed from: mk.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20710c {

    /* JADX INFO: renamed from: a */
    public final C20711d f67285a;

    /* JADX INFO: renamed from: b */
    public final String f67286b;

    /* JADX INFO: renamed from: c */
    public boolean f67287c;

    /* JADX INFO: renamed from: d */
    public AbstractC20708a f67288d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f67289e;

    /* JADX INFO: renamed from: f */
    public boolean f67290f;

    public C20710c(C20711d taskRunner, String name) {
        C19981l.m26525g(taskRunner, "taskRunner");
        C19981l.m26525g(name, "name");
        this.f67285a = taskRunner;
        this.f67286b = name;
        this.f67289e = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public final void m27268a() {
        byte[] bArr = C19958b.f64575a;
        synchronized (this.f67285a) {
            try {
                if (m27269b()) {
                    this.f67285a.m27276d(this);
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m27269b() {
        AbstractC20708a abstractC20708a = this.f67288d;
        if (abstractC20708a != null && abstractC20708a.f67281b) {
            this.f67290f = true;
        }
        ArrayList arrayList = this.f67289e;
        boolean z10 = false;
        for (int size = arrayList.size() - 1; -1 < size; size--) {
            if (((AbstractC20708a) arrayList.get(size)).f67281b) {
                AbstractC20708a abstractC20708a2 = (AbstractC20708a) arrayList.get(size);
                if (C20711d.f67292i.isLoggable(Level.FINE)) {
                    C1477b.m2529c(abstractC20708a2, this, "canceled");
                }
                arrayList.remove(size);
                z10 = true;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: c */
    public final void m27270c(AbstractC20708a task, long j10) {
        C19981l.m26525g(task, "task");
        synchronized (this.f67285a) {
            if (!this.f67287c) {
                if (m27271e(task, j10, false)) {
                    this.f67285a.m27276d(this);
                }
                Unit unit = Unit.f64582a;
            } else if (task.f67281b) {
                if (C20711d.f67292i.isLoggable(Level.FINE)) {
                    C1477b.m2529c(task, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                if (C20711d.f67292i.isLoggable(Level.FINE)) {
                    C1477b.m2529c(task, this, "schedule failed (queue is shutdown)");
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
    /* JADX INFO: renamed from: e */
    public final boolean m27271e(AbstractC20708a task, long j10, boolean z10) {
        Iterator it;
        int size;
        String strConcat;
        C19981l.m26525g(task, "task");
        C20710c c20710c = task.f67282c;
        if (c20710c != this) {
            if (c20710c != null) {
                throw new IllegalStateException("task is in multiple queues");
            }
            task.f67282c = this;
        }
        C20711d.a aVar = this.f67285a.f67293a;
        long jNanoTime = System.nanoTime();
        long j11 = jNanoTime + j10;
        ArrayList arrayList = this.f67289e;
        int iIndexOf = arrayList.indexOf(task);
        if (iIndexOf == -1) {
            task.f67283d = j11;
            if (C20711d.f67292i.isLoggable(Level.FINE)) {
                if (z10) {
                    strConcat = "run again after ".concat(C1477b.m2537k(j11 - jNanoTime));
                } else {
                    strConcat = "scheduled after ".concat(C1477b.m2537k(j11 - jNanoTime));
                }
                C1477b.m2529c(task, this, strConcat);
            }
            it = arrayList.iterator();
            size = 0;
            while (true) {
                if (it.hasNext()) {
                    size = -1;
                    break;
                }
                if (((AbstractC20708a) it.next()).f67283d - jNanoTime > j10) {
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
        } else if (task.f67283d > j11) {
            arrayList.remove(iIndexOf);
            task.f67283d = j11;
            if (C20711d.f67292i.isLoggable(Level.FINE)) {
                if (z10) {
                    strConcat = "run again after ".concat(C1477b.m2537k(j11 - jNanoTime));
                } else {
                    strConcat = "scheduled after ".concat(C1477b.m2537k(j11 - jNanoTime));
                }
                C1477b.m2529c(task, this, strConcat);
            }
            it = arrayList.iterator();
            size = 0;
            while (true) {
                if (it.hasNext()) {
                    size = -1;
                    break;
                }
                if (((AbstractC20708a) it.next()).f67283d - jNanoTime > j10) {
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
        } else if (C20711d.f67292i.isLoggable(Level.FINE)) {
            C1477b.m2529c(task, this, "already scheduled");
            return false;
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m27272f() {
        byte[] bArr = C19958b.f64575a;
        synchronized (this.f67285a) {
            try {
                this.f67287c = true;
                if (m27269b()) {
                    this.f67285a.m27276d(this);
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final String toString() {
        return this.f67286b;
    }
}
