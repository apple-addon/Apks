package U1;

/* JADX INFO: renamed from: U1.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2423f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ p445vi.l<Object>[] f21781j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f21782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Y1.f f21783b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C2424g f21784c = new C2424g("parent");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t f21785d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C2426i f21786e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final t f21787f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C2426i f21788g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f21789h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f21790i;

    /* JADX INFO: renamed from: U1.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends p368ri.a<v> {
        public a(w wVar) {
            super(wVar);
        }

        @Override // p368ri.a
        public final void a(p445vi.l lVar, v vVar, v vVar2) {
            Y1.c cVarC;
            v vVar3 = vVar2;
            Y1.f fVar = C2423f.this.f21783b;
            String name = lVar.getName();
            kotlin.jvm.internal.l.e(vVar3, "null cannot be cast to non-null type androidx.constraintlayout.compose.DimensionDescription");
            w wVar = (w) vVar3;
            Ji.d dVar = wVar.f21831b;
            boolean z10 = ((String) dVar.f9410a) == null;
            Ji.d dVar2 = wVar.f21830a;
            Ji.d dVar3 = wVar.f21832c;
            if (z10 && ((String) dVar3.f9410a) == null) {
                cVarC = dVar2.c();
            } else {
                Y1.f fVar2 = new Y1.f(new char[0]);
                if (((String) dVar.f9410a) != null) {
                    fVar2.P("min", dVar.c());
                }
                if (((String) dVar3.f9410a) != null) {
                    fVar2.P("max", dVar3.c());
                }
                fVar2.P("value", dVar2.c());
                cVarC = fVar2;
            }
            fVar.P(name, cVarC);
        }
    }

    static {
        kotlin.jvm.internal.r rVar = new kotlin.jvm.internal.r(C2423f.class, "width", "getWidth()Landroidx/constraintlayout/compose/Dimension;", 0);
        kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
        f21781j = new p445vi.l[]{h3.e(rVar), G4.I.c(C2423f.class, "height", "getHeight()Landroidx/constraintlayout/compose/Dimension;", 0, h3), G4.I.c(C2423f.class, "visibility", "getVisibility()Landroidx/constraintlayout/compose/Visibility;", 0, h3), G4.I.c(C2423f.class, "scaleX", "getScaleX()F", 0, h3), G4.I.c(C2423f.class, "scaleY", "getScaleY()F", 0, h3), G4.I.c(C2423f.class, "rotationX", "getRotationX()F", 0, h3), G4.I.c(C2423f.class, "rotationY", "getRotationY()F", 0, h3), G4.I.c(C2423f.class, "rotationZ", "getRotationZ()F", 0, h3), G4.I.c(C2423f.class, "translationX", "getTranslationX-D9Ej5fM()F", 0, h3), G4.I.c(C2423f.class, "translationY", "getTranslationY-D9Ej5fM()F", 0, h3), G4.I.c(C2423f.class, "translationZ", "getTranslationZ-D9Ej5fM()F", 0, h3), G4.I.c(C2423f.class, "pivotX", "getPivotX()F", 0, h3), G4.I.c(C2423f.class, "pivotY", "getPivotY()F", 0, h3), G4.I.c(C2423f.class, "horizontalChainWeight", "getHorizontalChainWeight()F", 0, h3), G4.I.c(C2423f.class, "verticalChainWeight", "getVerticalChainWeight()F", 0, h3)};
    }

    public C2423f(Object obj, Y1.f fVar) {
        this.f21782a = obj;
        this.f21783b = fVar;
        this.f21785d = new t(fVar, -2);
        new t(fVar, 0);
        this.f21786e = new C2426i(fVar, 0);
        this.f21787f = new t(fVar, -1);
        new t(fVar, 1);
        this.f21788g = new C2426i(fVar, 1);
        this.f21789h = new a(new w("wrap"));
        this.f21790i = new a(new w("wrap"));
    }

    public static void a(C2423f c2423f, C2424g c2424g) {
        c2423f.getClass();
        b(c2423f, c2424g.f21794e, c2424g.f21796g, 0.0f, 0.0f, 0.5f, 60);
    }

    public static void b(C2423f c2423f, j.a aVar, j.a aVar2, float f10, float f11, float f12, int i10) {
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
        c2423f.f21786e.a(aVar, f10, f13);
        c2423f.f21788g.a(aVar2, f11, f14);
        c2423f.f21783b.Q("vBias", f12);
    }

    public static void c(C2423f c2423f, j.b bVar, j.b bVar2, float f10, float f11, int i10) {
        if ((i10 & 4) != 0) {
            f10 = 0;
        }
        if ((i10 & 8) != 0) {
            f11 = 0;
        }
        float f12 = 0;
        float f13 = 0;
        float f14 = (i10 & 64) != 0 ? 0.5f : 0.0f;
        c2423f.f21785d.b(bVar, f10, f12);
        c2423f.f21787f.b(bVar2, f11, f13);
        c2423f.f21783b.Q("hRtlBias", f14);
    }

    public final void d(w wVar) {
        this.f21789h.d(wVar, f21781j[0]);
    }
}
