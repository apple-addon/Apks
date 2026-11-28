package p338Q2;

import android.view.View;
import de.AbstractC18125f;
import java.util.ArrayList;
import p338Q2.AbstractC4721b;

/* JADX INFO: renamed from: Q2.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4721b<T extends AbstractC4721b<T>> implements C4720a.b {

    /* JADX INFO: renamed from: m */
    public static final c f15817m = new c(5);

    /* JADX INFO: renamed from: n */
    public static final d f15818n = new d(5);

    /* JADX INFO: renamed from: o */
    public static final e f15819o = new e(5);

    /* JADX INFO: renamed from: p */
    public static final f f15820p = new f(5);

    /* JADX INFO: renamed from: q */
    public static final g f15821q = new g(5);

    /* JADX INFO: renamed from: r */
    public static final a f15822r = new a(5);

    /* JADX INFO: renamed from: a */
    public float f15823a;

    /* JADX INFO: renamed from: b */
    public float f15824b;

    /* JADX INFO: renamed from: c */
    public boolean f15825c;

    /* JADX INFO: renamed from: d */
    public final Object f15826d;

    /* JADX INFO: renamed from: e */
    public final AbstractC18125f f15827e;

    /* JADX INFO: renamed from: f */
    public boolean f15828f;

    /* JADX INFO: renamed from: g */
    public float f15829g;

    /* JADX INFO: renamed from: h */
    public float f15830h;

    /* JADX INFO: renamed from: i */
    public long f15831i;

    /* JADX INFO: renamed from: j */
    public float f15832j;

    /* JADX INFO: renamed from: k */
    public final ArrayList<i> f15833k;

    /* JADX INFO: renamed from: l */
    public final ArrayList<j> f15834l;

    /* JADX INFO: renamed from: Q2.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends k {
        @Override // de.AbstractC18125f
        /* JADX INFO: renamed from: W0 */
        public final float mo7015W0(Object obj) {
            return ((View) obj).getAlpha();
        }

        @Override // de.AbstractC18125f
        /* JADX INFO: renamed from: e1 */
        public final void mo7016e1(Object obj, float f10) {
            ((View) obj).setAlpha(f10);
        }
    }

    /* JADX INFO: renamed from: Q2.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b extends AbstractC18125f {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C4722c f15835b;

        public b(C4722c c4722c) {
            super(5);
            this.f15835b = c4722c;
        }

        @Override // de.AbstractC18125f
        /* JADX INFO: renamed from: W0 */
        public final float mo7015W0(Object obj) {
            return this.f15835b.f15838a;
        }

        @Override // de.AbstractC18125f
        /* JADX INFO: renamed from: e1 */
        public final void mo7016e1(Object obj, float f10) {
            this.f15835b.f15838a = f10;
        }
    }

    /* JADX INFO: renamed from: Q2.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c extends k {
        @Override // de.AbstractC18125f
        /* JADX INFO: renamed from: W0 */
        public final float mo7015W0(Object obj) {
            return ((View) obj).getScaleX();
        }

        @Override // de.AbstractC18125f
        /* JADX INFO: renamed from: e1 */
        public final void mo7016e1(Object obj, float f10) {
            ((View) obj).setScaleX(f10);
        }
    }

    /* JADX INFO: renamed from: Q2.b$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d extends k {
        @Override // de.AbstractC18125f
        /* JADX INFO: renamed from: W0 */
        public final float mo7015W0(Object obj) {
            return ((View) obj).getScaleY();
        }

        @Override // de.AbstractC18125f
        /* JADX INFO: renamed from: e1 */
        public final void mo7016e1(Object obj, float f10) {
            ((View) obj).setScaleY(f10);
        }
    }

    /* JADX INFO: renamed from: Q2.b$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class e extends k {
        @Override // de.AbstractC18125f
        /* JADX INFO: renamed from: W0 */
        public final float mo7015W0(Object obj) {
            return ((View) obj).getRotation();
        }

        @Override // de.AbstractC18125f
        /* JADX INFO: renamed from: e1 */
        public final void mo7016e1(Object obj, float f10) {
            ((View) obj).setRotation(f10);
        }
    }

    /* JADX INFO: renamed from: Q2.b$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class f extends k {
        @Override // de.AbstractC18125f
        /* JADX INFO: renamed from: W0 */
        public final float mo7015W0(Object obj) {
            return ((View) obj).getRotationX();
        }

        @Override // de.AbstractC18125f
        /* JADX INFO: renamed from: e1 */
        public final void mo7016e1(Object obj, float f10) {
            ((View) obj).setRotationX(f10);
        }
    }

    /* JADX INFO: renamed from: Q2.b$g */
    /* JADX INFO: compiled from: MusicApp */
    public static class g extends k {
        @Override // de.AbstractC18125f
        /* JADX INFO: renamed from: W0 */
        public final float mo7015W0(Object obj) {
            return ((View) obj).getRotationY();
        }

        @Override // de.AbstractC18125f
        /* JADX INFO: renamed from: e1 */
        public final void mo7016e1(Object obj, float f10) {
            ((View) obj).setRotationY(f10);
        }
    }

    /* JADX INFO: renamed from: Q2.b$h */
    /* JADX INFO: compiled from: MusicApp */
    public static class h {

        /* JADX INFO: renamed from: a */
        public float f15836a;

        /* JADX INFO: renamed from: b */
        public float f15837b;
    }

    /* JADX INFO: renamed from: Q2.b$i */
    /* JADX INFO: compiled from: MusicApp */
    public interface i {
        /* JADX INFO: renamed from: b */
        void mo6020b();
    }

    /* JADX INFO: renamed from: Q2.b$j */
    /* JADX INFO: compiled from: MusicApp */
    public interface j {
        /* JADX INFO: renamed from: a */
        void mo7017a(AbstractC4721b abstractC4721b, float f10, float f11);
    }

    /* JADX INFO: renamed from: Q2.b$k */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class k extends AbstractC18125f {
    }

    public AbstractC4721b(C4722c c4722c) {
        this.f15823a = 0.0f;
        this.f15824b = Float.MAX_VALUE;
        this.f15825c = false;
        this.f15828f = false;
        this.f15829g = Float.MAX_VALUE;
        this.f15830h = -3.4028235E38f;
        this.f15831i = 0L;
        this.f15833k = new ArrayList<>();
        this.f15834l = new ArrayList<>();
        this.f15826d = null;
        this.f15827e = new b(c4722c);
        this.f15832j = 1.0f;
    }

    @Override // p338Q2.C4720a.b
    /* JADX INFO: renamed from: a */
    public final boolean mo7011a(long j10) {
        long j11 = this.f15831i;
        if (j11 == 0) {
            this.f15831i = j10;
            m7014d(this.f15824b);
            return false;
        }
        long j12 = j10 - j11;
        this.f15831i = j10;
        C4723d c4723d = (C4723d) this;
        boolean z10 = true;
        if (c4723d.f15841u) {
            float f10 = c4723d.f15840t;
            if (f10 != Float.MAX_VALUE) {
                c4723d.f15839s.f15850i = f10;
                c4723d.f15840t = Float.MAX_VALUE;
            }
            c4723d.f15824b = (float) c4723d.f15839s.f15850i;
            c4723d.f15823a = 0.0f;
            c4723d.f15841u = false;
        } else {
            if (c4723d.f15840t != Float.MAX_VALUE) {
                C4724e c4724e = c4723d.f15839s;
                double d10 = c4724e.f15850i;
                long j13 = j12 / 2;
                h hVarM7022c = c4724e.m7022c(c4723d.f15824b, c4723d.f15823a, j13);
                C4724e c4724e2 = c4723d.f15839s;
                c4724e2.f15850i = c4723d.f15840t;
                c4723d.f15840t = Float.MAX_VALUE;
                h hVarM7022c2 = c4724e2.m7022c(hVarM7022c.f15836a, hVarM7022c.f15837b, j13);
                c4723d.f15824b = hVarM7022c2.f15836a;
                c4723d.f15823a = hVarM7022c2.f15837b;
            } else {
                h hVarM7022c3 = c4723d.f15839s.m7022c(c4723d.f15824b, c4723d.f15823a, j12);
                c4723d.f15824b = hVarM7022c3.f15836a;
                c4723d.f15823a = hVarM7022c3.f15837b;
            }
            float fMax = Math.max(c4723d.f15824b, c4723d.f15830h);
            c4723d.f15824b = fMax;
            float fMin = Math.min(fMax, c4723d.f15829g);
            c4723d.f15824b = fMin;
            float f11 = c4723d.f15823a;
            C4724e c4724e3 = c4723d.f15839s;
            c4724e3.getClass();
            if (Math.abs(f11) >= c4724e3.f15846e || Math.abs(fMin - ((float) c4724e3.f15850i)) >= c4724e3.f15845d) {
                z10 = false;
            } else {
                c4723d.f15824b = (float) c4723d.f15839s.f15850i;
                c4723d.f15823a = 0.0f;
            }
        }
        float fMin2 = Math.min(this.f15824b, this.f15829g);
        this.f15824b = fMin2;
        float fMax2 = Math.max(fMin2, this.f15830h);
        this.f15824b = fMax2;
        m7014d(fMax2);
        if (z10) {
            m7013c(false);
        }
        return z10;
    }

    /* JADX INFO: renamed from: b */
    public final void m7012b(j jVar) {
        if (this.f15828f) {
            throw new UnsupportedOperationException("Error: Update listeners must be added beforethe animation.");
        }
        ArrayList<j> arrayList = this.f15834l;
        if (arrayList.contains(jVar)) {
            return;
        }
        arrayList.add(jVar);
    }

    /* JADX INFO: renamed from: c */
    public final void m7013c(boolean z10) {
        ArrayList<i> arrayList;
        int i10 = 0;
        this.f15828f = false;
        ThreadLocal<C4720a> threadLocal = C4720a.f15806f;
        if (threadLocal.get() == null) {
            threadLocal.set(new C4720a());
        }
        C4720a c4720a = threadLocal.get();
        c4720a.f15807a.remove(this);
        ArrayList<C4720a.b> arrayList2 = c4720a.f15808b;
        int iIndexOf = arrayList2.indexOf(this);
        if (iIndexOf >= 0) {
            arrayList2.set(iIndexOf, null);
            c4720a.f15811e = true;
        }
        this.f15831i = 0L;
        this.f15825c = false;
        while (true) {
            arrayList = this.f15833k;
            if (i10 >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i10) != null) {
                arrayList.get(i10).mo6020b();
            }
            i10++;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m7014d(float f10) {
        ArrayList<j> arrayList;
        this.f15827e.mo7016e1(this.f15826d, f10);
        int i10 = 0;
        while (true) {
            arrayList = this.f15834l;
            if (i10 >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i10) != null) {
                arrayList.get(i10).mo7017a(this, this.f15824b, this.f15823a);
            }
            i10++;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    public AbstractC4721b(AbstractC18125f abstractC18125f, Object obj) {
        this.f15823a = 0.0f;
        this.f15824b = Float.MAX_VALUE;
        this.f15825c = false;
        this.f15828f = false;
        this.f15829g = Float.MAX_VALUE;
        this.f15830h = -3.4028235E38f;
        this.f15831i = 0L;
        this.f15833k = new ArrayList<>();
        this.f15834l = new ArrayList<>();
        this.f15826d = obj;
        this.f15827e = abstractC18125f;
        if (abstractC18125f != f15819o && abstractC18125f != f15820p && abstractC18125f != f15821q) {
            if (abstractC18125f == f15822r) {
                this.f15832j = 0.00390625f;
                return;
            } else if (abstractC18125f != f15817m && abstractC18125f != f15818n) {
                this.f15832j = 1.0f;
                return;
            } else {
                this.f15832j = 0.00390625f;
                return;
            }
        }
        this.f15832j = 0.1f;
    }
}
