package p817pc;

import android.content.Context;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mc.C20608E;
import mc.C20618O;
import mc.C20640o;
import mc.InterfaceC20626a;
import p089E1.C0984s;
import p134G4.C1516L;
import p151H0.C1853i;
import p295O1.C4292f;
import p295O1.C4294h;
import p388Sa.C5783U;
import p388Sa.C5813r;
import p480X2.C7607j;
import p480X2.InterfaceC7616s;
import p500Y2.C7900e;
import p520Z2.C8063H;
import p632f3.AbstractC18383a;
import p651g3.C18637B;
import p651g3.C18639D;
import p651g3.C18646f;
import p651g3.C18650j;
import p651g3.C18660t;
import p651g3.InterfaceC18666z;
import p743l3.C20124e;
import p797oc.C21181b;
import p797oc.C21182c;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: pc.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C21583N implements InterfaceC21238q<InterfaceC18666z, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC20626a f70082a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ float f70083b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f70084c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f70085d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f70086e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC25623t0 f70087f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC25623t0 f70088g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ Context f70089h;

    public C21583N(InterfaceC20626a interfaceC20626a, float f10, float f11, String str, String str2, InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1, Context context) {
        this.f70082a = interfaceC20626a;
        this.f70083b = f10;
        this.f70084c = f11;
        this.f70085d = str;
        this.f70086e = str2;
        this.f70087f = interfaceC25623t0;
        this.f70088g = interfaceC25623t1;
        this.f70089h = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC18666z interfaceC18666z, InterfaceC25604n interfaceC25604n, Integer num) {
        int i10;
        C7900e c7900eM1701c;
        InterfaceC18666z Row = interfaceC18666z;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        num.intValue();
        C19981l.m26525g(Row, "$this$Row");
        interfaceC25604n2.mo31810P(780472974);
        int iM6471a = C4292f.m6471a(C4294h.m6477c(((C4294h) interfaceC25604n2.mo31835y(C7607j.f25861a)).f14582a), C21181b.f69015i);
        InterfaceC7616s.a aVar = InterfaceC7616s.a.f25880a;
        boolean z10 = false;
        float f10 = this.f70083b;
        InterfaceC20626a interfaceC20626a = this.f70082a;
        if (iM6471a >= 0) {
            C20640o c20640o = interfaceC20626a instanceof C20640o ? (C20640o) interfaceC20626a : null;
            Integer num2 = c20640o != null ? c20640o.f67059h : null;
            if (num2 != null) {
                C20124e.m26664a(String.valueOf(num2.intValue() + 1), C18637B.m24774g(C18637B.m24773f(aVar, C21181b.f69023q * f10)), C21182c.m27876a(C21182c.f69035c, ((AbstractC18383a) interfaceC25604n2.mo31835y(C7607j.f25865e)).f59404t, interfaceC25604n2, 0), 0, interfaceC25604n2, 0, 8);
                interfaceC25604n2 = interfaceC25604n2;
                C18639D.m24776a(C18637B.m24773f(aVar, C21181b.f69019m), interfaceC25604n2, 0);
            }
        }
        interfaceC25604n2.mo31804J();
        float f11 = C21181b.f69019m;
        C18646f.m24781a(C18660t.m24789d(aVar, 0.0f, f11, 0.0f, f11, 5), null, C1853i.m3073c(1339513441, true, new C21580K(this.f70084c, interfaceC20626a), interfaceC25604n2), interfaceC25604n2, C13449BR.showDescription, 2);
        InterfaceC25604n interfaceC25604n3 = interfaceC25604n2;
        C18650j.m24782a(Row.mo24767a(C18660t.m24789d(C18637B.m24774g(aVar), C21181b.f69018l, 0.0f, C21181b.f69021o, 0.0f, 10)), 1, 0, C1853i.m3073c(-122739895, true, new C21581L(this.f70085d, interfaceC20626a, this.f70086e, f10), interfaceC25604n2), interfaceC25604n3, 3072, 4);
        if (((Boolean) this.f70087f.getValue()).booleanValue() && interfaceC20626a.isActive()) {
            z10 = true;
        }
        InterfaceC25623t0 interfaceC25623t0 = this.f70088g;
        if (z10) {
            i10 = ((C20618O.d) interfaceC25623t0.getValue()).f66945i ? R.drawable.appwidget_ellipse_pause_fillable : R.drawable.appwidget_ellipse_play_fillable;
        } else {
            i10 = R.drawable.appwidget_ellipse_play;
        }
        InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
        if (z10 || (interfaceC20626a instanceof C20608E)) {
            interfaceC25604n3.mo31810P(-1571302602);
            interfaceC25604n3.mo31810P(780598053);
            Object objMo31795A = interfaceC25604n3.mo31795A();
            if (objMo31795A == c26305a) {
                objMo31795A = new C5783U(3);
                interfaceC25604n3.mo31830t(objMo31795A);
            }
            interfaceC25604n3.mo31804J();
            c7900eM1701c = C0984s.m1701c((InterfaceC21222a) objMo31795A, interfaceC25604n3);
            interfaceC25604n3.mo31804J();
        } else {
            interfaceC25604n3.mo31810P(-1571014271);
            interfaceC25604n3.mo31810P(780607354);
            boolean zMo31797C = interfaceC25604n3.mo31797C(interfaceC20626a);
            Object objMo31795A2 = interfaceC25604n3.mo31795A();
            if (zMo31797C || objMo31795A2 == c26305a) {
                objMo31795A2 = new C5813r(interfaceC20626a, 8);
                interfaceC25604n3.mo31830t(objMo31795A2);
            }
            interfaceC25604n3.mo31804J();
            c7900eM1701c = C0984s.m1701c((InterfaceC21222a) objMo31795A2, interfaceC25604n3);
            interfaceC25604n3.mo31804J();
        }
        C18646f.m24781a(C8063H.m10616a(C18660t.m24787b(C1516L.m2613b(aVar, c7900eM1701c), f11), C21181b.f69022p), null, C1853i.m3073c(1514243151, true, new C21582M(i10, this.f70089h, z10, interfaceC25623t0), interfaceC25604n3), interfaceC25604n3, C13449BR.showDescription, 2);
        return Unit.f64582a;
    }
}
