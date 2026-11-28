package Q2;

import Q2.b;
import android.view.View;
import java.util.ArrayList;
import p082de.AbstractC4927f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class b<T extends b<T>> implements Q2.a.b {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final c f15622m = new c(5);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final d f15623n = new d(5);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final e f15624o = new e(5);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final f f15625p = new f(5);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final g f15626q = new g(5);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f15627r = new a(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f15628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f15629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f15630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f15631d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AbstractC4927f f15632e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f15633f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f15634g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f15635h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f15636i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f15637j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList<i> f15638k;
    public final ArrayList<j> l;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends k {
        @Override // p082de.AbstractC4927f
        public final float W0(Object obj) {
            return ((View) obj).getAlpha();
        }

        @Override // p082de.AbstractC4927f
        public final void e1(Object obj, float f10) {
            ((View) obj).setAlpha(f10);
        }
    }

    /* JADX INFO: renamed from: Q2.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0166b extends AbstractC4927f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Q2.c f15639b;

        public C0166b(Q2.c cVar) {
            super(5);
            this.f15639b = cVar;
        }

        @Override // p082de.AbstractC4927f
        public final float W0(Object obj) {
            return this.f15639b.f15642a;
        }

        @Override // p082de.AbstractC4927f
        public final void e1(Object obj, float f10) {
            this.f15639b.f15642a = f10;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends k {
        @Override // p082de.AbstractC4927f
        public final float W0(Object obj) {
            return ((View) obj).getScaleX();
        }

        @Override // p082de.AbstractC4927f
        public final void e1(Object obj, float f10) {
            ((View) obj).setScaleX(f10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d extends k {
        @Override // p082de.AbstractC4927f
        public final float W0(Object obj) {
            return ((View) obj).getScaleY();
        }

        @Override // p082de.AbstractC4927f
        public final void e1(Object obj, float f10) {
            ((View) obj).setScaleY(f10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e extends k {
        @Override // p082de.AbstractC4927f
        public final float W0(Object obj) {
            return ((View) obj).getRotation();
        }

        @Override // p082de.AbstractC4927f
        public final void e1(Object obj, float f10) {
            ((View) obj).setRotation(f10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f extends k {
        @Override // p082de.AbstractC4927f
        public final float W0(Object obj) {
            return ((View) obj).getRotationX();
        }

        @Override // p082de.AbstractC4927f
        public final void e1(Object obj, float f10) {
            ((View) obj).setRotationX(f10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class g extends k {
        @Override // p082de.AbstractC4927f
        public final float W0(Object obj) {
            return ((View) obj).getRotationY();
        }

        @Override // p082de.AbstractC4927f
        public final void e1(Object obj, float f10) {
            ((View) obj).setRotationY(f10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f15640a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f15641b;
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface i {
        void b();
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface j {
        void a(b bVar, float f10, float f11);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class k extends AbstractC4927f {
    }

    public b(Q2.c cVar) {
        this.f15628a = 0.0f;
        this.f15629b = Float.MAX_VALUE;
        this.f15630c = false;
        this.f15633f = false;
        this.f15634g = Float.MAX_VALUE;
        this.f15635h = -3.4028235E38f;
        this.f15636i = 0L;
        this.f15638k = new ArrayList<>();
        this.l = new ArrayList<>();
        this.f15631d = null;
        this.f15632e = new C0166b(cVar);
        this.f15637j = 1.0f;
    }

    @Override // Q2.a.b
    public final boolean a(long j10) {
        long j11 = this.f15636i;
        if (j11 == 0) {
            this.f15636i = j10;
            d(this.f15629b);
            return false;
        }
        long j12 = j10 - j11;
        this.f15636i = j10;
        Q2.d dVar = (Q2.d) this;
        boolean z10 = true;
        if (dVar.f15645u) {
            float f10 = dVar.f15644t;
            if (f10 != Float.MAX_VALUE) {
                dVar.f15643s.f15654i = f10;
                dVar.f15644t = Float.MAX_VALUE;
            }
            dVar.f15629b = (float) dVar.f15643s.f15654i;
            dVar.f15628a = 0.0f;
            dVar.f15645u = false;
        } else {
            if (dVar.f15644t != Float.MAX_VALUE) {
                Q2.e eVar = dVar.f15643s;
                double d10 = eVar.f15654i;
                long j13 = j12 / 2;
                h hVarC = eVar.c(dVar.f15629b, dVar.f15628a, j13);
                Q2.e eVar2 = dVar.f15643s;
                eVar2.f15654i = dVar.f15644t;
                dVar.f15644t = Float.MAX_VALUE;
                h hVarC2 = eVar2.c(hVarC.f15640a, hVarC.f15641b, j13);
                dVar.f15629b = hVarC2.f15640a;
                dVar.f15628a = hVarC2.f15641b;
            } else {
                h hVarC3 = dVar.f15643s.c(dVar.f15629b, dVar.f15628a, j12);
                dVar.f15629b = hVarC3.f15640a;
                dVar.f15628a = hVarC3.f15641b;
            }
            float fMax = Math.max(dVar.f15629b, dVar.f15635h);
            dVar.f15629b = fMax;
            float fMin = Math.min(fMax, dVar.f15634g);
            dVar.f15629b = fMin;
            float f11 = dVar.f15628a;
            Q2.e eVar3 = dVar.f15643s;
            eVar3.getClass();
            if (Math.abs(f11) >= eVar3.f15650e || Math.abs(fMin - ((float) eVar3.f15654i)) >= eVar3.f15649d) {
                z10 = false;
            } else {
                dVar.f15629b = (float) dVar.f15643s.f15654i;
                dVar.f15628a = 0.0f;
            }
        }
        float fMin2 = Math.min(this.f15629b, this.f15634g);
        this.f15629b = fMin2;
        float fMax2 = Math.max(fMin2, this.f15635h);
        this.f15629b = fMax2;
        d(fMax2);
        if (z10) {
            c(false);
        }
        return z10;
    }

    public final void b(j jVar) {
        if (this.f15633f) {
            throw new UnsupportedOperationException("Error: Update listeners must be added beforethe animation.");
        }
        ArrayList<j> arrayList = this.l;
        if (arrayList.contains(jVar)) {
            return;
        }
        arrayList.add(jVar);
    }

    public final void c(boolean z10) {
        ArrayList<i> arrayList;
        int i10 = 0;
        this.f15633f = false;
        ThreadLocal<Q2.a> threadLocal = Q2.a.f15611f;
        if (threadLocal.get() == null) {
            threadLocal.set(new Q2.a());
        }
        Q2.a aVar = threadLocal.get();
        aVar.f15612a.remove(this);
        ArrayList<Q2.a.b> arrayList2 = aVar.f15613b;
        int iIndexOf = arrayList2.indexOf(this);
        if (iIndexOf >= 0) {
            arrayList2.set(iIndexOf, null);
            aVar.f15616e = true;
        }
        this.f15636i = 0L;
        this.f15630c = false;
        while (true) {
            arrayList = this.f15638k;
            if (i10 >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i10) != null) {
                arrayList.get(i10).b();
            }
            i10++;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    public final void d(float f10) {
        ArrayList<j> arrayList;
        this.f15632e.e1(this.f15631d, f10);
        int i10 = 0;
        while (true) {
            arrayList = this.l;
            if (i10 >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i10) != null) {
                arrayList.get(i10).a(this, this.f15629b, this.f15628a);
            }
            i10++;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    public b(AbstractC4927f abstractC4927f, Object obj) {
        this.f15628a = 0.0f;
        this.f15629b = Float.MAX_VALUE;
        this.f15630c = false;
        this.f15633f = false;
        this.f15634g = Float.MAX_VALUE;
        this.f15635h = -3.4028235E38f;
        this.f15636i = 0L;
        this.f15638k = new ArrayList<>();
        this.l = new ArrayList<>();
        this.f15631d = obj;
        this.f15632e = abstractC4927f;
        if (abstractC4927f != f15624o && abstractC4927f != f15625p && abstractC4927f != f15626q) {
            if (abstractC4927f == f15627r) {
                this.f15637j = 0.00390625f;
                return;
            } else if (abstractC4927f != f15622m && abstractC4927f != f15623n) {
                this.f15637j = 1.0f;
                return;
            } else {
                this.f15637j = 0.00390625f;
                return;
            }
        }
        this.f15637j = 0.1f;
    }
}
