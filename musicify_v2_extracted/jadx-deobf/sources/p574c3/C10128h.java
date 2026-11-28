package p574c3;

import androidx.glance.appwidget.protobuf.AbstractC9078a;
import androidx.glance.appwidget.protobuf.AbstractC9121x;
import androidx.glance.appwidget.protobuf.C9087e0;
import androidx.glance.appwidget.protobuf.C9089f0;
import androidx.glance.appwidget.protobuf.C9123z;
import androidx.glance.appwidget.protobuf.InterfaceC9071T;
import androidx.glance.appwidget.protobuf.InterfaceC9079a0;
import java.util.ArrayList;

/* JADX INFO: renamed from: c3.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10128h extends AbstractC9121x<C10128h, a> implements InterfaceC9071T {
    public static final int CHILDREN_FIELD_NUMBER = 7;
    private static final C10128h DEFAULT_INSTANCE;
    public static final int HASACTION_FIELD_NUMBER = 9;
    public static final int HAS_IMAGE_ALPHA_FIELD_NUMBER = 12;
    public static final int HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER = 11;
    public static final int HAS_IMAGE_DESCRIPTION_FIELD_NUMBER = 10;
    public static final int HEIGHT_FIELD_NUMBER = 3;
    public static final int HORIZONTAL_ALIGNMENT_FIELD_NUMBER = 4;
    public static final int IDENTITY_FIELD_NUMBER = 8;
    public static final int IMAGE_SCALE_FIELD_NUMBER = 6;
    private static volatile InterfaceC9079a0<C10128h> PARSER = null;
    public static final int TYPE_FIELD_NUMBER = 1;
    public static final int VERTICAL_ALIGNMENT_FIELD_NUMBER = 5;
    public static final int WIDTH_FIELD_NUMBER = 2;
    private C9123z.e<C10128h> children_ = C9087e0.f31737d;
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

    /* JADX INFO: renamed from: c3.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC9121x.a<C10128h, a> implements InterfaceC9071T {
        public a() {
            super(C10128h.DEFAULT_INSTANCE);
        }
    }

    static {
        C10128h c10128h = new C10128h();
        DEFAULT_INSTANCE = c10128h;
        AbstractC9121x.m12751p(C10128h.class, c10128h);
    }

    /* JADX INFO: renamed from: A */
    public static void m14657A(C10128h c10128h, boolean z10) {
        c10128h.hasImageDescription_ = z10;
    }

    /* JADX INFO: renamed from: B */
    public static void m14658B(C10128h c10128h, boolean z10) {
        c10128h.hasImageColorFilter_ = z10;
    }

    /* JADX INFO: renamed from: C */
    public static void m14659C(C10128h c10128h, boolean z10) {
        c10128h.hasImageAlpha_ = z10;
    }

    /* JADX INFO: renamed from: D */
    public static C10128h m14660D() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: E */
    public static a m14661E() {
        return DEFAULT_INSTANCE.m12752h();
    }

    /* JADX INFO: renamed from: r */
    public static void m14663r(C10128h c10128h, EnumC10129i enumC10129i) {
        c10128h.getClass();
        c10128h.type_ = enumC10129i.getNumber();
    }

    /* JADX INFO: renamed from: s */
    public static void m14664s(C10128h c10128h, EnumC10124d enumC10124d) {
        c10128h.getClass();
        c10128h.width_ = enumC10124d.getNumber();
    }

    /* JADX INFO: renamed from: t */
    public static void m14665t(C10128h c10128h, EnumC10124d enumC10124d) {
        c10128h.getClass();
        c10128h.height_ = enumC10124d.getNumber();
    }

    /* JADX INFO: renamed from: u */
    public static void m14666u(C10128h c10128h, EnumC10125e enumC10125e) {
        c10128h.getClass();
        c10128h.horizontalAlignment_ = enumC10125e.getNumber();
    }

    /* JADX INFO: renamed from: v */
    public static void m14667v(C10128h c10128h, EnumC10131k enumC10131k) {
        c10128h.getClass();
        c10128h.verticalAlignment_ = enumC10131k.getNumber();
    }

    /* JADX INFO: renamed from: w */
    public static void m14668w(C10128h c10128h, EnumC10123c enumC10123c) {
        c10128h.getClass();
        c10128h.imageScale_ = enumC10123c.getNumber();
    }

    /* JADX INFO: renamed from: x */
    public static void m14669x(C10128h c10128h, EnumC10130j enumC10130j) {
        c10128h.getClass();
        c10128h.identity_ = enumC10130j.getNumber();
    }

    /* JADX INFO: renamed from: y */
    public static void m14670y(C10128h c10128h, boolean z10) {
        c10128h.hasAction_ = z10;
    }

    /* JADX INFO: renamed from: z */
    public static void m14671z(C10128h c10128h, ArrayList arrayList) {
        C9123z.e<C10128h> eVar = c10128h.children_;
        if (!eVar.mo12474j()) {
            int size = eVar.size();
            c10128h.children_ = eVar.mo12394k(size == 0 ? 10 : size * 2);
        }
        AbstractC9078a.m12467c(arrayList, c10128h.children_);
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9121x
    /* JADX INFO: renamed from: i */
    public final Object mo12753i(AbstractC9121x.f fVar) {
        InterfaceC9079a0 bVar;
        switch (C10121a.f37126a[fVar.ordinal()]) {
            case 1:
                return new C10128h();
            case 2:
                return new a();
            case 3:
                return new C9089f0(DEFAULT_INSTANCE, "\u0000\f\u0000\u0000\u0001\f\f\u0000\u0001\u0000\u0001\f\u0002\f\u0003\f\u0004\f\u0005\f\u0006\f\u0007\u001b\b\f\t\u0007\n\u0007\u000b\u0007\f\u0007", new Object[]{"type_", "width_", "height_", "horizontalAlignment_", "verticalAlignment_", "imageScale_", "children_", C10128h.class, "identity_", "hasAction_", "hasImageDescription_", "hasImageColorFilter_", "hasImageAlpha_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC9079a0<C10128h> interfaceC9079a0 = PARSER;
                if (interfaceC9079a0 != null) {
                    return interfaceC9079a0;
                }
                synchronized (C10128h.class) {
                    try {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new AbstractC9121x.b();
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
