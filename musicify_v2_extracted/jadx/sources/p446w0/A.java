package p446w0;

import B3.h;
import O0.i;
import S.O0;
import U5.C2442p;
import V0.C2558y;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import kotlin.Unit;
import p003a0.a;
import p308oi.l;
import p308oi.p;
import p447w1.v;
import p486y0.EnumC6893m;
import p486y0.I;
import p486y0.L;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final A f77935a = new A();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f77936b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f77937c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f77938d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f77939e;

    static {
        EnumC6893m enumC6893m = L.f84286a;
        f77936b = L.f84291f;
        f77937c = 640;
        f77938d = 56;
        f77939e = 125;
    }

    public static long b(InterfaceC6988n interfaceC6988n) {
        return C2558y.b(C6478q0.e(I.f84269a, interfaceC6988n), 0.32f);
    }

    public final void a(i.a aVar, float f10, float f11, a aVar2, long j10, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994q;
        final i.a aVar3;
        final float f12;
        final float f13;
        final a aVar4;
        final long j11;
        i.a aVar5;
        float f14;
        float f15;
        long jE;
        a aVar6;
        C6994q c6994qI = interfaceC6988n.i(-1364277227);
        int i11 = i10 | 9654;
        if (c6994qI.s(i11 & 1, (i11 & 9363) != 9362)) {
            c6994qI.z0();
            if ((i10 & 1) == 0 || c6994qI.g0()) {
                aVar5 = i.a.f14365a;
                f14 = L.f84290e;
                f15 = L.f84289d;
                a aVar7 = ((C6384c4) c6994qI.y(C6391d4.f79061a)).f79022e;
                jE = C6478q0.e(L.f84288c, c6994qI);
                aVar6 = aVar7;
            } else {
                c6994qI.I();
                aVar5 = aVar;
                f14 = f10;
                f15 = f11;
                aVar6 = aVar2;
                jE = j10;
            }
            c6994qI.Z();
            String strL = h.l(c6994qI, R.string.m3c_bottom_sheet_drag_handle_description);
            i iVarH = O0.h(aVar5, 0.0f, C6440k4.f79331a, 1);
            boolean zO = c6994qI.O(strL);
            Object objA = c6994qI.A();
            if (zO || objA == InterfaceC6988n.a.f86081a) {
                objA = new C2442p(strL, 2);
                c6994qI.t(objA);
            }
            c6994q = c6994qI;
            C6455m5.a(v.b(iVarH, false, (l) objA), aVar6, jE, 0L, 0.0f, 0.0f, null, H0.i.c(-1039573072, true, new C6539z(f14, f15), c6994qI), c6994q, 12582912, 120);
            f13 = f15;
            aVar4 = aVar6;
            j11 = jE;
            f12 = f14;
            aVar3 = aVar5;
        } else {
            c6994q = c6994qI;
            c6994q.I();
            aVar3 = aVar;
            f12 = f10;
            f13 = f11;
            aVar4 = aVar2;
            j11 = j10;
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(aVar3, f12, f13, aVar4, j11, i10) { // from class: w0.y

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ i.a f79978b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ float f79979c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ float f79980d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ a f79981e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ long f79982f;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(196609);
                    a aVar8 = this.f79981e;
                    long j12 = this.f79982f;
                    this.f79977a.a(this.f79978b, this.f79979c, this.f79980d, aVar8, j12, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
