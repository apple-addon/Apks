package p049c3;

import androidx.glance.appwidget.protobuf.AbstractC2878a;
import androidx.glance.appwidget.protobuf.AbstractC2900x;
import androidx.glance.appwidget.protobuf.C2902z;
import androidx.glance.appwidget.protobuf.T;
import androidx.glance.appwidget.protobuf.a0;
import androidx.glance.appwidget.protobuf.e0;
import androidx.glance.appwidget.protobuf.f0;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h extends AbstractC2900x<h, a> implements T {
    public static final int CHILDREN_FIELD_NUMBER = 7;
    private static final h DEFAULT_INSTANCE;
    public static final int HASACTION_FIELD_NUMBER = 9;
    public static final int HAS_IMAGE_ALPHA_FIELD_NUMBER = 12;
    public static final int HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER = 11;
    public static final int HAS_IMAGE_DESCRIPTION_FIELD_NUMBER = 10;
    public static final int HEIGHT_FIELD_NUMBER = 3;
    public static final int HORIZONTAL_ALIGNMENT_FIELD_NUMBER = 4;
    public static final int IDENTITY_FIELD_NUMBER = 8;
    public static final int IMAGE_SCALE_FIELD_NUMBER = 6;
    private static volatile a0<h> PARSER = null;
    public static final int TYPE_FIELD_NUMBER = 1;
    public static final int VERTICAL_ALIGNMENT_FIELD_NUMBER = 5;
    public static final int WIDTH_FIELD_NUMBER = 2;
    private C2902z.e<h> children_ = e0.f31273d;
    private boolean hasAction_;
    private boolean hasImageAlpha_;
    private boolean hasImageColorFilter_;
    private boolean hasImageDescription_;
    private int height_;
    private int horizontalAlignment_;
    private int identity_;
    private int imageScale_;
    private int type_;
    private int verticalAlignment_;
    private int width_;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC2900x.a<h, a> implements T {
        public a() {
            super(h.DEFAULT_INSTANCE);
        }
    }

    static {
        h hVar = new h();
        DEFAULT_INSTANCE = hVar;
        AbstractC2900x.p(h.class, hVar);
    }

    public static void A(h hVar, boolean z10) {
        hVar.hasImageDescription_ = z10;
    }

    public static void B(h hVar, boolean z10) {
        hVar.hasImageColorFilter_ = z10;
    }

    public static void C(h hVar, boolean z10) {
        hVar.hasImageAlpha_ = z10;
    }

    public static h D() {
        return DEFAULT_INSTANCE;
    }

    public static a E() {
        return DEFAULT_INSTANCE.h();
    }

    public static void r(h hVar, i iVar) {
        hVar.getClass();
        hVar.type_ = iVar.getNumber();
    }

    public static void s(h hVar, d dVar) {
        hVar.getClass();
        hVar.width_ = dVar.getNumber();
    }

    public static void t(h hVar, d dVar) {
        hVar.getClass();
        hVar.height_ = dVar.getNumber();
    }

    public static void u(h hVar, e eVar) {
        hVar.getClass();
        hVar.horizontalAlignment_ = eVar.getNumber();
    }

    public static void v(h hVar, k kVar) {
        hVar.getClass();
        hVar.verticalAlignment_ = kVar.getNumber();
    }

    public static void w(h hVar, c cVar) {
        hVar.getClass();
        hVar.imageScale_ = cVar.getNumber();
    }

    public static void x(h hVar, j jVar) {
        hVar.getClass();
        hVar.identity_ = jVar.getNumber();
    }

    public static void y(h hVar, boolean z10) {
        hVar.hasAction_ = z10;
    }

    public static void z(h hVar, ArrayList arrayList) {
        C2902z.e<h> eVar = hVar.children_;
        if (!eVar.j()) {
            int size = eVar.size();
            hVar.children_ = eVar.k(size == 0 ? 10 : size * 2);
        }
        AbstractC2878a.c(arrayList, hVar.children_);
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC2900x
    public final Object i(AbstractC2900x.f fVar) {
        a0 bVar;
        switch (p049c3.a.f36558a[fVar.ordinal()]) {
            case 1:
                return new h();
            case 2:
                return new a();
            case 3:
                return new f0(DEFAULT_INSTANCE, "\u0000\f\u0000\u0000\u0001\f\f\u0000\u0001\u0000\u0001\f\u0002\f\u0003\f\u0004\f\u0005\f\u0006\f\u0007\u001b\b\f\t\u0007\n\u0007\u000b\u0007\f\u0007", new Object[]{"type_", "width_", "height_", "horizontalAlignment_", "verticalAlignment_", "imageScale_", "children_", h.class, "identity_", "hasAction_", "hasImageDescription_", "hasImageColorFilter_", "hasImageAlpha_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                a0<h> a0Var = PARSER;
                if (a0Var != null) {
                    return a0Var;
                }
                synchronized (h.class) {
                    try {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new AbstractC2900x.b();
                            PARSER = bVar;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return bVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
