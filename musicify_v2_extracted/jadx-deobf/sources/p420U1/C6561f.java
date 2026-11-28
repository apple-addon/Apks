package p420U1;

import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.C19987r;
import p134G4.C1513I;
import p210Ji.C2932d;
import p499Y1.C7890c;
import p499Y1.C7893f;
import p858ri.AbstractC22997a;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: U1.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6561f {

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ InterfaceC23823l<Object>[] f22058j;

    /* JADX INFO: renamed from: a */
    public final Object f22059a;

    /* JADX INFO: renamed from: b */
    public final C7893f f22060b;

    /* JADX INFO: renamed from: c */
    public final C6562g f22061c = new C6562g("parent");

    /* JADX INFO: renamed from: d */
    public final C6575t f22062d;

    /* JADX INFO: renamed from: e */
    public final C6564i f22063e;

    /* JADX INFO: renamed from: f */
    public final C6575t f22064f;

    /* JADX INFO: renamed from: g */
    public final C6564i f22065g;

    /* JADX INFO: renamed from: h */
    public final a f22066h;

    /* JADX INFO: renamed from: i */
    public final a f22067i;

    /* JADX INFO: renamed from: U1.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends AbstractC22997a<InterfaceC6577v> {
        public a(C6578w c6578w) {
            super(c6578w);
        }

        @Override // p858ri.AbstractC22997a
        /* JADX INFO: renamed from: a */
        public final void mo8856a(InterfaceC23823l interfaceC23823l, InterfaceC6577v interfaceC6577v, InterfaceC6577v interfaceC6577v2) {
            C7890c c7890cM4754c;
            InterfaceC6577v interfaceC6577v3 = interfaceC6577v2;
            C7893f c7893f = C6561f.this.f22060b;
            String name = interfaceC23823l.getName();
            C19981l.m26523e(interfaceC6577v3, "null cannot be cast to non-null type androidx.constraintlayout.compose.DimensionDescription");
            C6578w c6578w = (C6578w) interfaceC6577v3;
            C2932d c2932d = c6578w.f22108b;
            boolean z10 = ((String) c2932d.f9522a) == null;
            C2932d c2932d2 = c6578w.f22107a;
            C2932d c2932d3 = c6578w.f22109c;
            if (z10 && ((String) c2932d3.f9522a) == null) {
                c7890cM4754c = c2932d2.m4754c();
            } else {
                C7893f c7893f2 = new C7893f(new char[0]);
                if (((String) c2932d.f9522a) != null) {
                    c7893f2.m10354P("min", c2932d.m4754c());
                }
                if (((String) c2932d3.f9522a) != null) {
                    c7893f2.m10354P("max", c2932d3.m4754c());
                }
                c7893f2.m10354P("value", c2932d2.m4754c());
                c7890cM4754c = c7893f2;
            }
            c7893f.m10354P(name, c7890cM4754c);
        }
    }

    static {
        C19987r c19987r = new C19987r(C6561f.class, "width", "getWidth()Landroidx/constraintlayout/compose/Dimension;", 0);
        C19966H c19966h = C19965G.f64588a;
        f22058j = new InterfaceC23823l[]{c19966h.mo26497e(c19987r), C1513I.m2609c(C6561f.class, "height", "getHeight()Landroidx/constraintlayout/compose/Dimension;", 0, c19966h), C1513I.m2609c(C6561f.class, "visibility", "getVisibility()Landroidx/constraintlayout/compose/Visibility;", 0, c19966h), C1513I.m2609c(C6561f.class, "scaleX", "getScaleX()F", 0, c19966h), C1513I.m2609c(C6561f.class, "scaleY", "getScaleY()F", 0, c19966h), C1513I.m2609c(C6561f.class, "rotationX", "getRotationX()F", 0, c19966h), C1513I.m2609c(C6561f.class, "rotationY", "getRotationY()F", 0, c19966h), C1513I.m2609c(C6561f.class, "rotationZ", "getRotationZ()F", 0, c19966h), C1513I.m2609c(C6561f.class, "translationX", "getTranslationX-D9Ej5fM()F", 0, c19966h), C1513I.m2609c(C6561f.class, "translationY", "getTranslationY-D9Ej5fM()F", 0, c19966h), C1513I.m2609c(C6561f.class, "translationZ", "getTranslationZ-D9Ej5fM()F", 0, c19966h), C1513I.m2609c(C6561f.class, "pivotX", "getPivotX()F", 0, c19966h), C1513I.m2609c(C6561f.class, "pivotY", "getPivotY()F", 0, c19966h), C1513I.m2609c(C6561f.class, "horizontalChainWeight", "getHorizontalChainWeight()F", 0, c19966h), C1513I.m2609c(C6561f.class, "verticalChainWeight", "getVerticalChainWeight()F", 0, c19966h)};
    }

    public C6561f(Object obj, C7893f c7893f) {
        this.f22059a = obj;
        this.f22060b = c7893f;
        this.f22062d = new C6575t(c7893f, -2);
        new C6575t(c7893f, 0);
        this.f22063e = new C6564i(c7893f, 0);
        this.f22064f = new C6575t(c7893f, -1);
        new C6575t(c7893f, 1);
        this.f22065g = new C6564i(c7893f, 1);
        this.f22066h = new a(new C6578w("wrap"));
        this.f22067i = new a(new C6578w("wrap"));
    }

    /* JADX INFO: renamed from: a */
    public static void m8852a(C6561f c6561f, C6562g c6562g) {
        c6561f.getClass();
        m8853b(c6561f, c6562g.f22071e, c6562g.f22073g, 0.0f, 0.0f, 0.5f, 60);
    }

    /* JADX INFO: renamed from: b */
    public static void m8853b(C6561f c6561f, AbstractC6565j.a aVar, AbstractC6565j.a aVar2, float f10, float f11, float f12, int i10) {
        if ((i10 & 4) != 0) {
            f10 = 0;
        }
        if ((i10 & 8) != 0) {
            f11 = 0;
        }
        float f13 = 0;
        float f14 = 0;
        if ((i10 & 64) != 0) {
            f12 = 0.5f;
        }
        c6561f.f22063e.mo8851a(aVar, f10, f13);
        c6561f.f22065g.mo8851a(aVar2, f11, f14);
        c6561f.f22060b.m10355Q("vBias", f12);
    }

    /* JADX INFO: renamed from: c */
    public static void m8854c(C6561f c6561f, AbstractC6565j.b bVar, AbstractC6565j.b bVar2, float f10, float f11, int i10) {
        if ((i10 & 4) != 0) {
            f10 = 0;
        }
        if ((i10 & 8) != 0) {
            f11 = 0;
        }
        float f12 = 0;
        float f13 = 0;
        float f14 = (i10 & 64) != 0 ? 0.5f : 0.0f;
        c6561f.f22062d.mo8850b(bVar, f10, f12);
        c6561f.f22064f.mo8850b(bVar2, f11, f13);
        c6561f.f22060b.m10355Q("hRtlBias", f14);
    }

    /* JADX INFO: renamed from: d */
    public final void m8855d(C6578w c6578w) {
        this.f22066h.m29330d(c6578w, f22058j[0]);
    }
}
