package p196J4;

import android.os.Handler;
import java.util.ArrayList;
import java.util.Iterator;
import p047C3.C0550x;
import p108F.C1199a;
import p533Zf.AbstractC8282b;

/* JADX INFO: renamed from: J4.q4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2769q4 {

    /* JADX INFO: renamed from: b */
    public int f9077b;

    /* JADX INFO: renamed from: d */
    public RunnableC2659Y0 f9079d;

    /* JADX INFO: renamed from: e */
    public Handler f9080e;

    /* JADX INFO: renamed from: f */
    public boolean f9081f;

    /* JADX INFO: renamed from: a */
    public final Object f9076a = new Object();

    /* JADX INFO: renamed from: c */
    public final C1199a<Integer, a<?>> f9078c = new C1199a<>();

    /* JADX INFO: renamed from: J4.q4$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends AbstractC8282b<T> {

        /* JADX INFO: renamed from: h */
        public final int f9082h;

        /* JADX INFO: renamed from: j */
        public final C2799v4 f9083j;

        public a(int i10, C2799v4 c2799v4) {
            this.f9082h = i10;
            this.f9083j = c2799v4;
        }

        /* JADX INFO: renamed from: q */
        public final void m4610q() {
            super.m10833l(this.f9083j);
        }
    }

    /* JADX INFO: renamed from: a */
    public final a m4606a(C2799v4 c2799v4) {
        a<?> aVar;
        synchronized (this.f9076a) {
            try {
                int iM4607b = m4607b();
                aVar = new a<>(iM4607b, c2799v4);
                if (this.f9081f) {
                    aVar.m4610q();
                } else {
                    this.f9078c.put(Integer.valueOf(iM4607b), aVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return aVar;
    }

    /* JADX INFO: renamed from: b */
    public final int m4607b() {
        int i10;
        synchronized (this.f9076a) {
            i10 = this.f9077b;
            this.f9077b = i10 + 1;
        }
        return i10;
    }

    /* JADX INFO: renamed from: c */
    public final void m4608c() {
        ArrayList arrayList;
        synchronized (this.f9076a) {
            try {
                this.f9081f = true;
                arrayList = new ArrayList(this.f9078c.values());
                this.f9078c.clear();
                if (this.f9079d != null) {
                    Handler handler = this.f9080e;
                    handler.getClass();
                    handler.post(this.f9079d);
                    this.f9079d = null;
                    this.f9080e = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((a) it.next()).m4610q();
        }
    }

    /* JADX INFO: renamed from: d */
    public final <T> void m4609d(int i10, T t9) {
        synchronized (this.f9076a) {
            try {
                a<?> aVarRemove = this.f9078c.remove(Integer.valueOf(i10));
                if (aVarRemove != null) {
                    if (aVarRemove.f9083j.getClass() == t9.getClass()) {
                        aVarRemove.m10833l(t9);
                    } else {
                        C0550x.m1062g("Type mismatch, expected " + aVarRemove.f9083j.getClass() + ", but was " + t9.getClass());
                    }
                }
                if (this.f9079d != null && this.f9078c.isEmpty()) {
                    m4608c();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
