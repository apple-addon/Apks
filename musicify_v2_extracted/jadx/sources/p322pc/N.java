package p322pc;

import E1.C1059s;
import G4.L;
import H0.i;
import O1.f;
import O1.h;
import Sa.U;
import Sa.r;
import X2.j;
import X2.s;
import Y2.e;
import Z2.H;
import android.content.Context;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p114f3.a;
import p135g3.B;
import p135g3.D;
import p135g3.t;
import p135g3.z;
import p263mc.C5496o;
import p263mc.E;
import p263mc.InterfaceC5482a;
import p263mc.O;
import p302oc.b;
import p302oc.c;
import p308oi.q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class N implements q<z, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC5482a f68393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f68394b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f68395c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f68396d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f68397e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f68398f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f68399g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f68400h;

    public N(InterfaceC5482a interfaceC5482a, float f10, float f11, String str, String str2, InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1, Context context) {
        this.f68393a = interfaceC5482a;
        this.f68394b = f10;
        this.f68395c = f11;
        this.f68396d = str;
        this.f68397e = str2;
        this.f68398f = interfaceC7000t0;
        this.f68399g = interfaceC7000t1;
        this.f68400h = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.q
    public final Unit invoke(z zVar, InterfaceC6988n interfaceC6988n, Integer num) {
        int i10;
        e eVarC;
        z Row = zVar;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        num.intValue();
        l.g(Row, "$this$Row");
        interfaceC6988n2.P(780472974);
        int iA = f.a(h.c(((h) interfaceC6988n2.y(j.f25516a)).f14399a), b.f67340i);
        s.a aVar = s.a.f25535a;
        boolean z10 = false;
        float f10 = this.f68394b;
        InterfaceC5482a interfaceC5482a = this.f68393a;
        if (iA >= 0) {
            C5496o c5496o = interfaceC5482a instanceof C5496o ? (C5496o) interfaceC5482a : null;
            Integer num2 = c5496o != null ? c5496o.f65405h : null;
            if (num2 != null) {
                p236l3.e.a(String.valueOf(num2.intValue() + 1), B.g(B.f(aVar, b.f67347q * f10)), c.a(c.f67358c, ((a) interfaceC6988n2.y(j.f25520e)).f57863t, interfaceC6988n2, 0), 0, interfaceC6988n2, 0, 8);
                interfaceC6988n2 = interfaceC6988n2;
                D.a(B.f(aVar, b.f67343m), interfaceC6988n2, 0);
            }
        }
        interfaceC6988n2.J();
        float f11 = b.f67343m;
        p135g3.f.a(t.d(aVar, 0.0f, f11, 0.0f, f11, 5), null, i.c(1339513441, true, new K(this.f68395c, interfaceC5482a), interfaceC6988n2), interfaceC6988n2, BR.showDescription, 2);
        InterfaceC6988n interfaceC6988n3 = interfaceC6988n2;
        p135g3.j.a(Row.a(t.d(B.g(aVar), b.l, 0.0f, b.f67345o, 0.0f, 10)), 1, 0, i.c(-122739895, true, new L(this.f68396d, interfaceC5482a, this.f68397e, f10), interfaceC6988n2), interfaceC6988n3, 3072, 4);
        if (((Boolean) this.f68398f.getValue()).booleanValue() && interfaceC5482a.isActive()) {
            z10 = true;
        }
        InterfaceC7000t0 interfaceC7000t0 = this.f68399g;
        if (z10) {
            i10 = ((O.d) interfaceC7000t0.getValue()).f65292i ? R.drawable.appwidget_ellipse_pause_fillable : R.drawable.appwidget_ellipse_play_fillable;
        } else {
            i10 = R.drawable.appwidget_ellipse_play;
        }
        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
        if (z10 || (interfaceC5482a instanceof E)) {
            interfaceC6988n3.P(-1571302602);
            interfaceC6988n3.P(780598053);
            Object objA = interfaceC6988n3.A();
            if (objA == c0912a) {
                objA = new U(3);
                interfaceC6988n3.t(objA);
            }
            interfaceC6988n3.J();
            eVarC = C1059s.c((p308oi.a) objA, interfaceC6988n3);
            interfaceC6988n3.J();
        } else {
            interfaceC6988n3.P(-1571014271);
            interfaceC6988n3.P(780607354);
            boolean zC = interfaceC6988n3.C(interfaceC5482a);
            Object objA2 = interfaceC6988n3.A();
            if (zC || objA2 == c0912a) {
                objA2 = new r(interfaceC5482a, 8);
                interfaceC6988n3.t(objA2);
            }
            interfaceC6988n3.J();
            eVarC = C1059s.c((p308oi.a) objA2, interfaceC6988n3);
            interfaceC6988n3.J();
        }
        p135g3.f.a(H.a(t.b(L.b(aVar, eVarC), f11), b.f67346p), null, i.c(1514243151, true, new M(i10, this.f68400h, z10, interfaceC7000t0), interfaceC6988n3), interfaceC6988n3, BR.showDescription, 2);
        return Unit.f62964a;
    }
}
