package p024b0;

import E1.B;
import E1.L;
import I.a1;
import M0.g;
import O1.a;
import O1.b;
import O1.c;
import O1.f;
import O1.n;
import com.google.android.exoplayer2.util.Log;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import p042bi.H;
import p252m1.C5435b;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.InterfaceC5472u;
import p252m1.InterfaceC5474v;
import p252m1.Z;
import p308oi.l;
import p425ui.j;
import p507z1.C7030s;
import p507z1.C7031t;
import p507z1.P;
import p507z1.Q;

/* JADX INFO: renamed from: b0.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3052w0 implements InterfaceC5434a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ U0 f34725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l<Q, Unit> f34726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ L f34727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ B f34728d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f34729e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f34730f;

    /* JADX WARN: Multi-variable type inference failed */
    public C3052w0(U0 u9, l<? super Q, Unit> lVar, L l, B b10, c cVar, int i10) {
        this.f34725a = u9;
        this.f34726b = lVar;
        this.f34727c = l;
        this.f34728d = b10;
        this.f34729e = cVar;
        this.f34730f = i10;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:53:0x0109 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:54:0x010b  */
    /* JADX WARN: Code duplicated, block: B:59:0x011b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:61:0x0120  */
    /* JADX WARN: Code duplicated, block: B:65:0x0127  */
    /* JADX WARN: Code duplicated, block: B:67:0x012b  */
    /* JADX WARN: Code duplicated, block: B:70:0x013d  */
    /* JADX WARN: Code duplicated, block: B:85:0x0238  */
    /* JADX WARN: Code duplicated, block: B:87:0x023e  */
    @Override // p252m1.InterfaceC5434a0
    public final InterfaceC5436b0 h(InterfaceC5440d0 interfaceC5440d0, List<? extends Z> list, long j10) {
        O1 o10;
        int iJ;
        int iH;
        int i10;
        C7031t c7031t;
        Q q2;
        Q q10;
        C7031t c7031t2;
        C3052w0 c3052w0;
        U0 u9;
        U0 u10 = this.f34725a;
        g gVarA = g.a.a();
        l<Object, Unit> lVarE = gVarA != null ? gVarA.e() : null;
        g gVarB = g.a.b(gVarA);
        try {
            O1 o1D = u10.d();
            g.a.d(gVarA, gVarB, lVarE);
            Q q11 = o1D != null ? o1D.f34333a : null;
            C3018k1 c3018k1 = u10.f34390a;
            n layoutDirection = interfaceC5440d0.getLayoutDirection();
            int i11 = c3018k1.f34571f;
            boolean z10 = c3018k1.f34570e;
            int i12 = c3018k1.f34568c;
            if (q11 != null) {
                C7030s c7030s = q11.f86314b;
                if (c7030s.f86397a.a()) {
                    o10 = o1D;
                    c3018k1.a(layoutDirection);
                    iJ = a.j(j10);
                    iH = ((!z10 || i11 == 2) && a.d(j10)) ? a.h(j10) : Log.LOG_LEVEL_OFF;
                    if (z10 && i11 == 2) {
                        i10 = 1;
                    } else {
                        i10 = i12;
                    }
                    if (iJ != iH) {
                        c7031t2 = c3018k1.f34575j;
                        if (c7031t2 == null) {
                            throw new IllegalStateException("layoutIntrinsics must be called first");
                        }
                        iH = j.h(C3021l1.a(c7031t2.b()), iJ, iH);
                    }
                    c7031t = c3018k1.f34575j;
                    if (c7031t == null) {
                        throw new IllegalStateException("layoutIntrinsics must be called first");
                    }
                    C7030s c7030s2 = new C7030s(c7031t, a.C0145a.b(0, iH, 0, a.g(j10)), i10, c3018k1.f34571f);
                    q2 = q11;
                    q10 = new Q(new P(c3018k1.f34566a, c3018k1.f34567b, c3018k1.f34574i, c3018k1.f34568c, c3018k1.f34570e, c3018k1.f34571f, c3018k1.f34572g, layoutDirection, c3018k1.f34573h, j10), c7030s2, b.d(j10, (((long) C3021l1.a(c7030s2.f86400d)) << 32) | (((long) C3021l1.a(c7030s2.f86401e)) & 4294967295L)));
                } else {
                    P p8 = q11.f86313a;
                    if (kotlin.jvm.internal.l.c(p8.f86303a, c3018k1.f34566a) && p8.f86304b.c(c3018k1.f34567b) && kotlin.jvm.internal.l.c(p8.f86305c, c3018k1.f34574i) && p8.f86306d == i12 && p8.f86307e == z10 && p8.f86308f == i11 && kotlin.jvm.internal.l.c(p8.f86309g, c3018k1.f34572g) && p8.f86310h == layoutDirection && kotlin.jvm.internal.l.c(p8.f86311i, c3018k1.f34573h)) {
                        int iJ2 = a.j(j10);
                        o10 = o1D;
                        long j11 = p8.f86312j;
                        if (iJ2 == a.j(j11) && ((!z10 && i11 != 2) || (a.h(j10) == a.h(j11) && a.g(j10) == a.g(j11)))) {
                            Q q12 = q11;
                            q10 = new Q(new P(p8.f86303a, c3018k1.f34567b, p8.f86305c, p8.f86306d, p8.f86307e, p8.f86308f, p8.f86309g, p8.f86310h, p8.f86311i, j10), c7030s, b.d(j10, (((long) C3021l1.a(c7030s.f86401e)) & 4294967295L) | (((long) C3021l1.a(c7030s.f86400d)) << 32)));
                            q2 = q12;
                        }
                    } else {
                        o10 = o1D;
                    }
                    c3018k1.a(layoutDirection);
                    iJ = a.j(j10);
                    if (z10) {
                    }
                    if (z10) {
                        i10 = i12;
                    } else {
                        i10 = i12;
                    }
                    if (iJ != iH) {
                        c7031t2 = c3018k1.f34575j;
                        if (c7031t2 == null) {
                            throw new IllegalStateException("layoutIntrinsics must be called first");
                        }
                        iH = j.h(C3021l1.a(c7031t2.b()), iJ, iH);
                    }
                    c7031t = c3018k1.f34575j;
                    if (c7031t == null) {
                        throw new IllegalStateException("layoutIntrinsics must be called first");
                    }
                    C7030s c7030s3 = new C7030s(c7031t, a.C0145a.b(0, iH, 0, a.g(j10)), i10, c3018k1.f34571f);
                    q2 = q11;
                    q10 = new Q(new P(c3018k1.f34566a, c3018k1.f34567b, c3018k1.f34574i, c3018k1.f34568c, c3018k1.f34570e, c3018k1.f34571f, c3018k1.f34572g, layoutDirection, c3018k1.f34573h, j10), c7030s3, b.d(j10, (((long) C3021l1.a(c7030s3.f86400d)) << 32) | (((long) C3021l1.a(c7030s3.f86401e)) & 4294967295L)));
                }
            } else {
                o10 = o1D;
                c3018k1.a(layoutDirection);
                iJ = a.j(j10);
                if (z10) {
                }
                if (z10) {
                    i10 = i12;
                } else {
                    i10 = i12;
                }
                if (iJ != iH) {
                    c7031t2 = c3018k1.f34575j;
                    if (c7031t2 == null) {
                        throw new IllegalStateException("layoutIntrinsics must be called first");
                    }
                    iH = j.h(C3021l1.a(c7031t2.b()), iJ, iH);
                }
                c7031t = c3018k1.f34575j;
                if (c7031t == null) {
                    throw new IllegalStateException("layoutIntrinsics must be called first");
                }
                C7030s c7030s4 = new C7030s(c7031t, a.C0145a.b(0, iH, 0, a.g(j10)), i10, c3018k1.f34571f);
                q2 = q11;
                q10 = new Q(new P(c3018k1.f34566a, c3018k1.f34567b, c3018k1.f34574i, c3018k1.f34568c, c3018k1.f34570e, c3018k1.f34571f, c3018k1.f34572g, layoutDirection, c3018k1.f34573h, j10), c7030s4, b.d(j10, (((long) C3021l1.a(c7030s4.f86400d)) << 32) | (((long) C3021l1.a(c7030s4.f86401e)) & 4294967295L)));
            }
            long j12 = q10.f86315c;
            Integer numValueOf = Integer.valueOf((int) (j12 >> 32));
            Integer numValueOf2 = Integer.valueOf((int) (j12 & 4294967295L));
            int iIntValue = numValueOf.intValue();
            int iIntValue2 = numValueOf2.intValue();
            if (kotlin.jvm.internal.l.c(q2, q10)) {
                c3052w0 = this;
                u9 = u10;
            } else {
                u9 = u10;
                u9.f34398i.setValue(new O1(o10 != null ? o10.f34335c : null, q10));
                u9.f34404p = false;
                c3052w0 = this;
                c3052w0.f34726b.invoke(q10);
                B0.f(u9, c3052w0.f34727c, c3052w0.f34728d);
            }
            u9.f34396g.setValue(new f(c3052w0.f34729e.q1(c3052w0.f34730f == 1 ? C3021l1.a(q10.f86314b.b(0)) : 0)));
            return interfaceC5440d0.G0(iIntValue, iIntValue2, H.s(new Pair(C5435b.f64951a, Integer.valueOf(Math.round(q10.f86316d))), new Pair(C5435b.f64952b, Integer.valueOf(Math.round(q10.f86317e)))), new a1(5));
        } catch (Throwable th2) {
            g.a.d(gVarA, gVarB, lVarE);
            throw th2;
        }
    }

    @Override // p252m1.InterfaceC5434a0
    public final int l(InterfaceC5474v interfaceC5474v, List<? extends InterfaceC5472u> list, int i10) {
        U0 u9 = this.f34725a;
        u9.f34390a.a(interfaceC5474v.getLayoutDirection());
        C7031t c7031t = u9.f34390a.f34575j;
        if (c7031t != null) {
            return C3021l1.a(c7031t.b());
        }
        throw new IllegalStateException("layoutIntrinsics must be called first");
    }
}
