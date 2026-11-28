package J4;

import C3.C1005x;
import F.C1093a;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8969b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Y0 f8971d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Handler f8972e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f8973f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8968a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C1093a<Integer, a<?>> f8970c = new C1093a<>();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends Zf.b<T> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f8974h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final v4 f8975j;

        public a(int i10, v4 v4Var) {
            this.f8974h = i10;
            this.f8975j = v4Var;
        }

        public final void q() {
            super.l(this.f8975j);
        }
    }

    public final a a(v4 v4Var) {
        a<?> aVar;
        synchronized (this.f8968a) {
            try {
                int iB = b();
                aVar = new a<>(iB, v4Var);
                if (this.f8973f) {
                    aVar.q();
                } else {
                    this.f8970c.put(Integer.valueOf(iB), aVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return aVar;
    }

    public final int b() {
        int i10;
        synchronized (this.f8968a) {
            i10 = this.f8969b;
            this.f8969b = i10 + 1;
        }
        return i10;
    }

    public final void c() {
        ArrayList arrayList;
        synchronized (this.f8968a) {
            try {
                this.f8973f = true;
                arrayList = new ArrayList(this.f8970c.values());
                this.f8970c.clear();
                if (this.f8971d != null) {
                    Handler handler = this.f8972e;
                    handler.getClass();
                    handler.post(this.f8971d);
                    this.f8971d = null;
                    this.f8972e = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((a) it.next()).q();
        }
    }

    public final <T> void d(int i10, T t9) {
        synchronized (this.f8968a) {
            try {
                a<?> aVarRemove = this.f8970c.remove(Integer.valueOf(i10));
                if (aVarRemove != null) {
                    if (aVarRemove.f8975j.getClass() == t9.getClass()) {
                        aVarRemove.l(t9);
                    } else {
                        C1005x.g("Type mismatch, expected " + aVarRemove.f8975j.getClass() + ", but was " + t9.getClass());
                    }
                }
                if (this.f8971d != null && this.f8970c.isEmpty()) {
                    c();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
