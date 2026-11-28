package p421uc;

import E1.C1059s;
import H0.i;
import N5.Y;
import O1.f;
import O1.h;
import Sa.A;
import Sb.C2307w1;
import X2.C2699a;
import X2.C2701c;
import X2.j;
import X2.s;
import android.content.Context;
import android.graphics.Bitmap;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p005a3.m;
import p005a3.n;
import p135g3.k;
import p263mc.H;
import p263mc.O;
import p302oc.b;
import p308oi.a;
import p308oi.q;
import p322pc.C5708l;
import p322pc.I;
import p506z0.E1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class E implements q<k, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bitmap f76553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f76554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f76555c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ H f76556d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f76557e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f76558f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f76559g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f76560h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f76561j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ ArrayList f76562k;

    public E(Bitmap bitmap, float f10, Context context, H h3, boolean z10, boolean z11, boolean z12, InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1, ArrayList arrayList) {
        this.f76553a = bitmap;
        this.f76554b = f10;
        this.f76555c = context;
        this.f76556d = h3;
        this.f76557e = z10;
        this.f76558f = z11;
        this.f76559g = z12;
        this.f76560h = interfaceC7000t0;
        this.f76561j = interfaceC7000t1;
        this.f76562k = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.q
    public final Unit invoke(k kVar, InterfaceC6988n interfaceC6988n, Integer num) {
        k kVar2;
        InterfaceC7000t0 interfaceC7000t0;
        int i10;
        InterfaceC7000t0 interfaceC7000t1;
        k Column = kVar;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        num.intValue();
        l.g(Column, "$this$Column");
        E1 e10 = j.f25516a;
        int iA = f.a(h.c(((h) interfaceC6988n2.y(e10)).f14399a), b.f67326V);
        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
        InterfaceC7000t0 interfaceC7000t2 = this.f76560h;
        Context context = this.f76555c;
        InterfaceC7000t0 interfaceC7000t3 = this.f76561j;
        H h3 = this.f76556d;
        if (iA >= 0) {
            interfaceC6988n2.P(-1498145231);
            if (((Boolean) interfaceC7000t2.getValue()).booleanValue()) {
                interfaceC6988n2.P(-1498085246);
                String str = ((O.d) interfaceC7000t3.getValue()).f65284a;
                String str2 = ((O.d) interfaceC7000t3.getValue()).f65285b;
                String string = context.getString(R.string.appwidget_playing_title);
                String string2 = context.getString(R.string.ax_appwidget_open_now_playing_description);
                l.f(string2, "getString(...)");
                O.f65263a.getClass();
                m mVarA = n.a(O.g(context));
                boolean z10 = ((O.d) interfaceC7000t3.getValue()).f65292i;
                interfaceC6988n2.P(-1572323603);
                Object objA = interfaceC6988n2.A();
                if (objA == c0912a) {
                    objA = new Qa.b(8);
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                interfaceC7000t1 = interfaceC7000t3;
                kVar2 = Column;
                i10 = 2;
                interfaceC7000t0 = interfaceC7000t2;
                G.d(this.f76553a, this.f76554b, R.drawable.placeholder_music_default_artwork, str, str2, string, string2, mVarA, z10, C1059s.c((a) objA, interfaceC6988n2), interfaceC6988n2, BR.showDescription, 0);
                interfaceC6988n2.J();
            } else {
                kVar2 = Column;
                interfaceC7000t0 = interfaceC7000t2;
                i10 = 2;
                interfaceC7000t1 = interfaceC7000t3;
                if (h3 != null) {
                    interfaceC6988n2.P(-1497121115);
                    int iD = I.d(h3);
                    String strI = G.i(h3);
                    String string3 = context.getString(R.string.ax_appwidget_open_container_description, h3.f65232b);
                    l.f(string3, "getString(...)");
                    m mVarA2 = n.a(O.f(O.f65263a, h3.f65234d, 2));
                    interfaceC6988n2.P(-1572295168);
                    boolean zC = interfaceC6988n2.C(h3);
                    Object objA2 = interfaceC6988n2.A();
                    if (zC || objA2 == c0912a) {
                        objA2 = new C2307w1(h3, 13);
                        interfaceC6988n2.t(objA2);
                    }
                    interfaceC6988n2.J();
                    G.d(this.f76553a, this.f76554b, iD, strI, h3.f65236f, null, string3, mVarA2, false, C1059s.c((a) objA2, interfaceC6988n2), interfaceC6988n2, 100663296, 32);
                    interfaceC6988n2.J();
                } else {
                    interfaceC6988n2.P(-1496278318);
                    interfaceC6988n2.J();
                }
            }
            interfaceC6988n2.J();
        } else {
            kVar2 = Column;
            interfaceC7000t0 = interfaceC7000t2;
            i10 = 2;
            interfaceC7000t1 = interfaceC7000t3;
            interfaceC6988n2.P(-1496201531);
            if (((Boolean) interfaceC7000t0.getValue()).booleanValue()) {
                interfaceC6988n2.P(-1496145948);
                String str3 = ((O.d) interfaceC7000t1.getValue()).f65284a;
                String str4 = ((O.d) interfaceC7000t1.getValue()).f65285b;
                String string4 = context.getString(R.string.ax_appwidget_open_now_playing_description);
                l.f(string4, "getString(...)");
                O.f65263a.getClass();
                m mVarA3 = n.a(O.g(context));
                boolean z11 = ((O.d) interfaceC7000t1.getValue()).f65292i;
                interfaceC6988n2.P(-1572263316);
                Object objA3 = interfaceC6988n2.A();
                if (objA3 == c0912a) {
                    objA3 = new A(5);
                    interfaceC6988n2.t(objA3);
                }
                interfaceC6988n2.J();
                G.g(this.f76553a, R.drawable.placeholder_music_default_artwork, str3, str4, string4, mVarA3, z11, C1059s.c((a) objA3, interfaceC6988n2), this.f76557e, interfaceC6988n2, BR.textColorOverride);
                interfaceC6988n2 = interfaceC6988n2;
                interfaceC6988n2.J();
            } else if (h3 != null) {
                interfaceC6988n2.P(-1495212972);
                int iD2 = I.d(h3);
                String strI2 = G.i(h3);
                String string5 = context.getString(R.string.ax_appwidget_open_container_description, h3.f65232b);
                l.f(string5, "getString(...)");
                m mVarA4 = n.a(O.f(O.f65263a, h3.f65234d, 2));
                interfaceC6988n2.P(-1572233313);
                boolean zC2 = interfaceC6988n2.C(h3);
                Object objA4 = interfaceC6988n2.A();
                if (zC2 || objA4 == c0912a) {
                    objA4 = new Y(h3, 10);
                    interfaceC6988n2.t(objA4);
                }
                interfaceC6988n2.J();
                G.g(this.f76553a, iD2, strI2, h3.f65236f, string5, mVarA4, false, C1059s.c((a) objA4, interfaceC6988n2), this.f76557e, interfaceC6988n2, 12582960);
                interfaceC6988n2 = interfaceC6988n2;
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.P(-1494323086);
                interfaceC6988n2.J();
            }
            interfaceC6988n2.J();
        }
        interfaceC6988n2.P(-1572222120);
        boolean z12 = !this.f76558f && f.a(h.b(((h) interfaceC6988n2.y(e10)).f14399a), b.f67327W) > 0;
        interfaceC6988n2.J();
        if (z12) {
            p135g3.j.a(C2701c.a(kVar2.a(s.a.f25535a), new C2699a(R.drawable.appwidget_shield), C5708l.b(this.f76559g, interfaceC6988n2), i10), 0, 0, i.c(-1046228098, true, new D(this.f76562k, interfaceC7000t0, interfaceC7000t1), interfaceC6988n2), interfaceC6988n2, 3072, 6);
        }
        return Unit.f62964a;
    }
}
