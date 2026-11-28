package p049c3;

import androidx.glance.appwidget.protobuf.AbstractC2900x;
import androidx.glance.appwidget.protobuf.T;
import androidx.glance.appwidget.protobuf.a0;
import androidx.glance.appwidget.protobuf.f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends AbstractC2900x<g, a> implements T {
    private static final g DEFAULT_INSTANCE;
    public static final int LAYOUT_FIELD_NUMBER = 1;
    public static final int LAYOUT_INDEX_FIELD_NUMBER = 2;
    private static volatile a0<g> PARSER;
    private int bitField0_;
    private int layoutIndex_;
    private h layout_;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC2900x.a<g, a> implements T {
        public a() {
            super(g.DEFAULT_INSTANCE);
        }
    }

    static {
        g gVar = new g();
        DEFAULT_INSTANCE = gVar;
        AbstractC2900x.p(g.class, gVar);
    }

    public static void r(g gVar, h hVar) {
        gVar.getClass();
        hVar.getClass();
        gVar.layout_ = hVar;
        gVar.bitField0_ |= 1;
    }

    public static void s(g gVar, int i10) {
        gVar.layoutIndex_ = i10;
    }

    public static a v() {
        return DEFAULT_INSTANCE.h();
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC2900x
    public final Object i(AbstractC2900x.f fVar) {
        a0 bVar;
        switch (p049c3.a.f36558a[fVar.ordinal()]) {
            case 1:
                return new g();
            case 2:
                return new a();
            case 3:
                return new f0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u0004", new Object[]{"bitField0_", "layout_", "layoutIndex_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                a0<g> a0Var = PARSER;
                if (a0Var != null) {
                    return a0Var;
                }
                synchronized (g.class) {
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

    public final h t() {
        h hVar = this.layout_;
        return hVar == null ? h.D() : hVar;
    }

    public final int u() {
        return this.layoutIndex_;
    }
}
