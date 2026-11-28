package O;

import I.C1273x0;
import android.view.ViewConfiguration;
import com.google.android.exoplayer2.util.Log;
import java.util.Collection;
import kotlin.Unit;
import p173i1.C5058o;

/* JADX INFO: renamed from: O.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1767o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m1 f14145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1770q f14146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Z0 f14147c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public O1.c f14148d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Pj.c f14149e = Pj.k.a(Log.LOG_LEVEL_OFF, 6, null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f14150f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Nj.J0 f14151g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final A0 f14152h;

    /* JADX INFO: renamed from: O.o0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f14153a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f14154b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f14155c;

        public a(long j10, long j11, boolean z10) {
            this.f14153a = j10;
            this.f14154b = j11;
            this.f14155c = z10;
        }

        public final a a(a aVar) {
            return new a(U0.c.f(this.f14153a, aVar.f14153a), Math.max(this.f14154b, aVar.f14154b), this.f14155c);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return U0.c.b(this.f14153a, aVar.f14153a) && this.f14154b == aVar.f14154b && this.f14155c == aVar.f14155c;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f14155c) + F9.h.b(Long.hashCode(this.f14153a) * 31, 31, this.f14154b);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("MouseWheelScrollDelta(value=");
            sb2.append((Object) U0.c.h(this.f14153a));
            sb2.append(", timeMillis=");
            sb2.append(this.f14154b);
            sb2.append(", shouldApplyImmediately=");
            return I8.a.a(sb2, this.f14155c, ')');
        }
    }

    public C1767o0(m1 m1Var, C1770q c1770q, Z0 z10, O1.c cVar) {
        this.f14145a = m1Var;
        this.f14146b = c1770q;
        this.f14147c = z10;
        this.f14148d = cVar;
        A0 a10 = new A0();
        a10.f13692a = new p193j1.d();
        a10.f13693b = new p193j1.d();
        this.f14152h = a10;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0122, code lost:
    
        if (kotlin.Unit.f62964a == r10) goto L40;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [O.o0$a, T] */
    /* JADX WARN: Type inference failed for: r0v8, types: [I.n, T] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(O.C1767o0 r16, O.m1 r17, O.C1767o0.a r18, float r19, float r20, p150gi.c r21) {
        /*
            Method dump skipped, instruction units count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: O.C1767o0.a(O.o0, O.m1, O.o0$a, float, float, gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [I.n, T] */
    /* JADX WARN: Type inference failed for: r3v3, types: [O.o0$a, T] */
    public static final Object b(C1767o0 c1767o0, kotlin.jvm.internal.F f10, kotlin.jvm.internal.C c10, m1 m1Var, kotlin.jvm.internal.F f11, long j10, p150gi.c cVar) {
        C1778u0 c1778u0;
        m1 m1Var2;
        kotlin.jvm.internal.F f12;
        kotlin.jvm.internal.F f13;
        kotlin.jvm.internal.C c11;
        boolean z10;
        if (cVar instanceof C1778u0) {
            c1778u0 = (C1778u0) cVar;
            int i10 = c1778u0.f14267g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1778u0.f14267g = i10 - Integer.MIN_VALUE;
            } else {
                c1778u0 = new C1778u0(cVar);
            }
        } else {
            c1778u0 = new C1778u0(cVar);
        }
        Object objD = c1778u0.f14266f;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c1778u0.f14267g;
        if (i11 == 0) {
            p020ai.r.b(objD);
            if (j10 < 0) {
                return Boolean.FALSE;
            }
            C1780v0 c1780v0 = new C1780v0(c1767o0, null);
            c1778u0.f14261a = c1767o0;
            c1778u0.f14262b = f10;
            c1778u0.f14263c = c10;
            m1Var2 = m1Var;
            c1778u0.f14264d = m1Var2;
            f12 = f11;
            c1778u0.f14265e = f12;
            c1778u0.f14267g = 1;
            objD = Nj.S0.d(j10, c1780v0, c1778u0);
            if (objD == aVar) {
                return aVar;
            }
            f13 = f10;
            c11 = c10;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.jvm.internal.F f14 = c1778u0.f14265e;
            m1 m1Var3 = c1778u0.f14264d;
            c11 = c1778u0.f14263c;
            f13 = c1778u0.f14262b;
            C1767o0 c1767o1 = c1778u0.f14261a;
            p020ai.r.b(objD);
            f12 = f14;
            m1Var2 = m1Var3;
            c1767o0 = c1767o1;
        }
        a aVar2 = (a) objD;
        if (aVar2 != null) {
            boolean z11 = ((a) f13.f62969a).f14155c;
            long j11 = aVar2.f14153a;
            f13.f62969a = new a(j11, aVar2.f14154b, z11);
            c11.f62966a = m1Var2.i(m1Var2.e(j11));
            f12.f62969a = Gj.p.b(0.0f, 0.0f, 30);
            c1767o0.f(aVar2);
            z10 = !C1763m0.a(c11.f62966a);
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }

    public static a e(Pj.c cVar) {
        a aVar = null;
        Fj.j jVarL = com.apple.android.music.library3.librarypin.q.l(new C1784x0(new C1273x0(cVar, 1), null));
        while (jVarL.hasNext()) {
            a aVarA = (a) jVarL.next();
            if (aVar != null) {
                aVarA = aVar.a(aVarA);
            }
            aVar = aVarA;
        }
        return aVar;
    }

    public final float c(B0 b10, float f10) {
        m1 m1Var = this.f14145a;
        return m1Var.g(m1Var.e(b10.a(m1Var.h(m1Var.d(f10)))));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Object, java.util.List] */
    public final boolean d(C5058o c5058o, long j10) {
        long j11;
        ViewConfiguration viewConfiguration = this.f14146b.f14177a;
        float f10 = -viewConfiguration.getScaledVerticalScrollFactor();
        float f11 = -viewConfiguration.getScaledHorizontalScrollFactor();
        ?? r10 = c5058o.f59518a;
        U0.c cVar = new U0.c(0L);
        int size = ((Collection) r10).size();
        boolean zD = false;
        int i10 = 0;
        while (true) {
            j11 = cVar.f21743a;
            if (i10 >= size) {
                break;
            }
            cVar = new U0.c(U0.c.f(j11, ((p173i1.x) r10.get(i10)).f59540j));
            i10++;
        }
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j11 >> 32)) * f11)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j11 & 4294967295L)) * f10)) & 4294967295L);
        m1 m1Var = this.f14145a;
        float fI = m1Var.i(m1Var.e(jFloatToRawIntBits));
        if (fI != 0.0f) {
            zD = fI > 0.0f ? m1Var.f14090a.d() : m1Var.f14090a.c();
        }
        return zD ? !(this.f14149e.e(new a(jFloatToRawIntBits, ((p173i1.x) p042bi.v.b0(c5058o.f59518a)).f59532b, false)) instanceof Pj.l.b) : this.f14150f;
    }

    public final void f(a aVar) {
        long j10 = aVar.f14154b;
        A0 a10 = this.f14152h;
        a10.getClass();
        long j11 = aVar.f14153a;
        ((p193j1.d) a10.f13692a).a(j10, Float.intBitsToFloat((int) (j11 >> 32)));
        ((p193j1.d) a10.f13693b).a(j10, Float.intBitsToFloat((int) (j11 & 4294967295L)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(m1 m1Var, C1776t0 c1776t0, p150gi.c cVar) {
        C1786y0 c1786y0;
        if (cVar instanceof C1786y0) {
            c1786y0 = (C1786y0) cVar;
            int i10 = c1786y0.f14321c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1786y0.f14321c = i10 - Integer.MIN_VALUE;
            } else {
                c1786y0 = new C1786y0(this, cVar);
            }
        } else {
            c1786y0 = new C1786y0(this, cVar);
        }
        Object obj = c1786y0.f14319a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c1786y0.f14321c;
        if (i11 == 0) {
            p020ai.r.b(obj);
            this.f14150f = true;
            C1788z0 c1788z0 = new C1788z0(m1Var, c1776t0, null);
            c1786y0.f14321c = 1;
            Nj.K0 k10 = new Nj.K0(c1786y0, c1786y0.getContext());
            if (H1.a.l(k10, true, k10, c1788z0) == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        this.f14150f = false;
        return Unit.f62964a;
    }
}
