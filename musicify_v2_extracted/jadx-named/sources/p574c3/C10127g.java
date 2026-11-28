package p574c3;

import androidx.glance.appwidget.protobuf.AbstractC9121x;
import androidx.glance.appwidget.protobuf.C9089f0;
import androidx.glance.appwidget.protobuf.InterfaceC9071T;
import androidx.glance.appwidget.protobuf.InterfaceC9079a0;

/* JADX INFO: renamed from: c3.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10127g extends AbstractC9121x<C10127g, a> implements InterfaceC9071T {
    private static final C10127g DEFAULT_INSTANCE;
    public static final int LAYOUT_FIELD_NUMBER = 1;
    public static final int LAYOUT_INDEX_FIELD_NUMBER = 2;
    private static volatile InterfaceC9079a0<C10127g> PARSER;
    private int bitField0_;
    private int layoutIndex_;
    private C10128h layout_;

    /* JADX INFO: renamed from: c3.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC9121x.a<C10127g, a> implements InterfaceC9071T {
        public a() {
            super(C10127g.DEFAULT_INSTANCE);
        }
    }

    static {
        C10127g c10127g = new C10127g();
        DEFAULT_INSTANCE = c10127g;
        AbstractC9121x.m12751p(C10127g.class, c10127g);
    }

    /* JADX INFO: renamed from: r */
    public static void m14652r(C10127g c10127g, C10128h c10128h) {
        c10127g.getClass();
        c10128h.getClass();
        c10127g.layout_ = c10128h;
        c10127g.bitField0_ |= 1;
    }

    /* JADX INFO: renamed from: s */
    public static void m14653s(C10127g c10127g, int i10) {
        c10127g.layoutIndex_ = i10;
    }

    /* JADX INFO: renamed from: v */
    public static a m14654v() {
        return DEFAULT_INSTANCE.m12752h();
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9121x
    /* JADX INFO: renamed from: i */
    public final Object mo12753i(AbstractC9121x.f fVar) {
        InterfaceC9079a0 bVar;
        switch (C10121a.f37126a[fVar.ordinal()]) {
            case 1:
                return new C10127g();
            case 2:
                return new a();
            case 3:
                return new C9089f0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u0004", new Object[]{"bitField0_", "layout_", "layoutIndex_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC9079a0<C10127g> interfaceC9079a0 = PARSER;
                if (interfaceC9079a0 != null) {
                    return interfaceC9079a0;
                }
                synchronized (C10127g.class) {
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

    /* JADX INFO: renamed from: t */
    public final C10128h m14655t() {
        C10128h c10128h = this.layout_;
        return c10128h == null ? C10128h.m14660D() : c10128h;
    }

    /* JADX INFO: renamed from: u */
    public final int m14656u() {
        return this.layoutIndex_;
    }
}
