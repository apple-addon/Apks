package p897uc;

import android.content.Context;
import android.graphics.Bitmap;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mc.C20611H;
import mc.C20618O;
import p089E1.C0984s;
import p151H0.C1853i;
import p279N5.C3869Y;
import p295O1.C4292f;
import p295O1.C4294h;
import p346Qa.C4776b;
import p388Sa.C5764A;
import p389Sb.C6166w1;
import p480X2.C7598a;
import p480X2.C7600c;
import p480X2.C7607j;
import p480X2.InterfaceC7616s;
import p542a3.C8400m;
import p542a3.C8401n;
import p651g3.C18650j;
import p651g3.InterfaceC18651k;
import p797oc.C21181b;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21238q;
import p817pc.C21578I;
import p817pc.C21610l;
import p984z0.C25519E1;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: uc.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23448E implements InterfaceC21238q<InterfaceC18651k, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Bitmap f78302a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ float f78303b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Context f78304c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C20611H f78305d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ boolean f78306e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ boolean f78307f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ boolean f78308g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ InterfaceC25623t0 f78309h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ InterfaceC25623t0 f78310j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ArrayList f78311k;

    public C23448E(Bitmap bitmap, float f10, Context context, C20611H c20611h, boolean z10, boolean z11, boolean z12, InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1, ArrayList arrayList) {
        this.f78302a = bitmap;
        this.f78303b = f10;
        this.f78304c = context;
        this.f78305d = c20611h;
        this.f78306e = z10;
        this.f78307f = z11;
        this.f78308g = z12;
        this.f78309h = interfaceC25623t0;
        this.f78310j = interfaceC25623t1;
        this.f78311k = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC18651k interfaceC18651k, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC18651k interfaceC18651k2;
        InterfaceC25623t0 interfaceC25623t0;
        int i10;
        InterfaceC25623t0 interfaceC25623t1;
        InterfaceC18651k Column = interfaceC18651k;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        num.intValue();
        C19981l.m26525g(Column, "$this$Column");
        C25519E1 c25519e1 = C7607j.f25861a;
        int iM6471a = C4292f.m6471a(C4294h.m6477c(((C4294h) interfaceC25604n2.mo31835y(c25519e1)).f14582a), C21181b.f69001V);
        InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
        InterfaceC25623t0 interfaceC25623t2 = this.f78309h;
        Context context = this.f78304c;
        InterfaceC25623t0 interfaceC25623t3 = this.f78310j;
        C20611H c20611h = this.f78305d;
        if (iM6471a >= 0) {
            interfaceC25604n2.mo31810P(-1498145231);
            if (((Boolean) interfaceC25623t2.getValue()).booleanValue()) {
                interfaceC25604n2.mo31810P(-1498085246);
                String str = ((C20618O.d) interfaceC25623t3.getValue()).f66937a;
                String str2 = ((C20618O.d) interfaceC25623t3.getValue()).f66938b;
                String string = context.getString(R.string.appwidget_playing_title);
                String string2 = context.getString(R.string.ax_appwidget_open_now_playing_description);
                C19981l.m26524f(string2, "getString(...)");
                C20618O.f66915a.getClass();
                C8400m c8400mM10906a = C8401n.m10906a(C20618O.m27178g(context));
                boolean z10 = ((C20618O.d) interfaceC25623t3.getValue()).f66945i;
                interfaceC25604n2.mo31810P(-1572323603);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (objMo31795A == c26305a) {
                    objMo31795A = new C4776b(8);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                interfaceC25623t1 = interfaceC25623t3;
                interfaceC18651k2 = Column;
                i10 = 2;
                interfaceC25623t0 = interfaceC25623t2;
                C23450G.m29732d(this.f78302a, this.f78303b, R.drawable.placeholder_music_default_artwork, str, str2, string, string2, c8400mM10906a, z10, C0984s.m1701c((InterfaceC21222a) objMo31795A, interfaceC25604n2), interfaceC25604n2, C13449BR.showDescription, 0);
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC18651k2 = Column;
                interfaceC25623t0 = interfaceC25623t2;
                i10 = 2;
                interfaceC25623t1 = interfaceC25623t3;
                if (c20611h != null) {
                    interfaceC25604n2.mo31810P(-1497121115);
                    int iM28284d = C21578I.m28284d(c20611h);
                    String strM29737i = C23450G.m29737i(c20611h);
                    String string3 = context.getString(R.string.ax_appwidget_open_container_description, c20611h.f66884b);
                    C19981l.m26524f(string3, "getString(...)");
                    C8400m c8400mM10906a2 = C8401n.m10906a(C20618O.m27177f(C20618O.f66915a, c20611h.f66886d, 2));
                    interfaceC25604n2.mo31810P(-1572295168);
                    boolean zMo31797C = interfaceC25604n2.mo31797C(c20611h);
                    Object objMo31795A2 = interfaceC25604n2.mo31795A();
                    if (zMo31797C || objMo31795A2 == c26305a) {
                        objMo31795A2 = new C6166w1(c20611h, 13);
                        interfaceC25604n2.mo31830t(objMo31795A2);
                    }
                    interfaceC25604n2.mo31804J();
                    C23450G.m29732d(this.f78302a, this.f78303b, iM28284d, strM29737i, c20611h.f66888f, null, string3, c8400mM10906a2, false, C0984s.m1701c((InterfaceC21222a) objMo31795A2, interfaceC25604n2), interfaceC25604n2, 100663296, 32);
                    interfaceC25604n2.mo31804J();
                } else {
                    interfaceC25604n2.mo31810P(-1496278318);
                    interfaceC25604n2.mo31804J();
                }
            }
            interfaceC25604n2.mo31804J();
        } else {
            interfaceC18651k2 = Column;
            interfaceC25623t0 = interfaceC25623t2;
            i10 = 2;
            interfaceC25623t1 = interfaceC25623t3;
            interfaceC25604n2.mo31810P(-1496201531);
            if (((Boolean) interfaceC25623t0.getValue()).booleanValue()) {
                interfaceC25604n2.mo31810P(-1496145948);
                String str3 = ((C20618O.d) interfaceC25623t1.getValue()).f66937a;
                String str4 = ((C20618O.d) interfaceC25623t1.getValue()).f66938b;
                String string4 = context.getString(R.string.ax_appwidget_open_now_playing_description);
                C19981l.m26524f(string4, "getString(...)");
                C20618O.f66915a.getClass();
                C8400m c8400mM10906a3 = C8401n.m10906a(C20618O.m27178g(context));
                boolean z11 = ((C20618O.d) interfaceC25623t1.getValue()).f66945i;
                interfaceC25604n2.mo31810P(-1572263316);
                Object objMo31795A3 = interfaceC25604n2.mo31795A();
                if (objMo31795A3 == c26305a) {
                    objMo31795A3 = new C5764A(5);
                    interfaceC25604n2.mo31830t(objMo31795A3);
                }
                interfaceC25604n2.mo31804J();
                C23450G.m29735g(this.f78302a, R.drawable.placeholder_music_default_artwork, str3, str4, string4, c8400mM10906a3, z11, C0984s.m1701c((InterfaceC21222a) objMo31795A3, interfaceC25604n2), this.f78306e, interfaceC25604n2, C13449BR.textColorOverride);
                interfaceC25604n2 = interfaceC25604n2;
                interfaceC25604n2.mo31804J();
            } else if (c20611h != null) {
                interfaceC25604n2.mo31810P(-1495212972);
                int iM28284d2 = C21578I.m28284d(c20611h);
                String strM29737i2 = C23450G.m29737i(c20611h);
                String string5 = context.getString(R.string.ax_appwidget_open_container_description, c20611h.f66884b);
                C19981l.m26524f(string5, "getString(...)");
                C8400m c8400mM10906a4 = C8401n.m10906a(C20618O.m27177f(C20618O.f66915a, c20611h.f66886d, 2));
                interfaceC25604n2.mo31810P(-1572233313);
                boolean zMo31797C2 = interfaceC25604n2.mo31797C(c20611h);
                Object objMo31795A4 = interfaceC25604n2.mo31795A();
                if (zMo31797C2 || objMo31795A4 == c26305a) {
                    objMo31795A4 = new C3869Y(c20611h, 10);
                    interfaceC25604n2.mo31830t(objMo31795A4);
                }
                interfaceC25604n2.mo31804J();
                C23450G.m29735g(this.f78302a, iM28284d2, strM29737i2, c20611h.f66888f, string5, c8400mM10906a4, false, C0984s.m1701c((InterfaceC21222a) objMo31795A4, interfaceC25604n2), this.f78306e, interfaceC25604n2, 12582960);
                interfaceC25604n2 = interfaceC25604n2;
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n2.mo31810P(-1494323086);
                interfaceC25604n2.mo31804J();
            }
            interfaceC25604n2.mo31804J();
        }
        interfaceC25604n2.mo31810P(-1572222120);
        boolean z12 = !this.f78307f && C4292f.m6471a(C4294h.m6476b(((C4294h) interfaceC25604n2.mo31835y(c25519e1)).f14582a), C21181b.f69002W) > 0;
        interfaceC25604n2.mo31804J();
        if (z12) {
            C18650j.m24782a(C7600c.m10102a(interfaceC18651k2.mo24783a(InterfaceC7616s.a.f25880a), new C7598a(R.drawable.appwidget_shield), C21610l.m28290b(this.f78308g, interfaceC25604n2), i10), 0, 0, C1853i.m3073c(-1046228098, true, new C23447D(this.f78311k, interfaceC25623t0, interfaceC25623t1), interfaceC25604n2), interfaceC25604n2, 3072, 6);
        }
        return Unit.f64582a;
    }
}
