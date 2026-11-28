package p574c3;

import androidx.glance.appwidget.protobuf.AbstractC9096j;
import androidx.glance.appwidget.protobuf.AbstractC9121x;
import androidx.glance.appwidget.protobuf.C9053A;
import androidx.glance.appwidget.protobuf.C9085d0;
import androidx.glance.appwidget.protobuf.C9087e0;
import androidx.glance.appwidget.protobuf.C9089f0;
import androidx.glance.appwidget.protobuf.C9098k;
import androidx.glance.appwidget.protobuf.C9101l0;
import androidx.glance.appwidget.protobuf.C9108p;
import androidx.glance.appwidget.protobuf.C9123z;
import androidx.glance.appwidget.protobuf.InterfaceC9071T;
import androidx.glance.appwidget.protobuf.InterfaceC9079a0;
import androidx.glance.appwidget.protobuf.InterfaceC9091g0;
import java.io.FileInputStream;
import java.io.IOException;

/* JADX INFO: renamed from: c3.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10126f extends AbstractC9121x<C10126f, a> implements InterfaceC9071T {
    private static final C10126f DEFAULT_INSTANCE;
    public static final int LAYOUT_FIELD_NUMBER = 1;
    public static final int NEXT_INDEX_FIELD_NUMBER = 2;
    private static volatile InterfaceC9079a0<C10126f> PARSER;
    private C9123z.e<C10127g> layout_ = C9087e0.f31737d;
    private int nextIndex_;

    /* JADX INFO: renamed from: c3.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC9121x.a<C10126f, a> implements InterfaceC9071T {
        public a() {
            super(C10126f.DEFAULT_INSTANCE);
        }
    }

    static {
        C10126f c10126f = new C10126f();
        DEFAULT_INSTANCE = c10126f;
        AbstractC9121x.m12751p(C10126f.class, c10126f);
    }

    /* JADX INFO: renamed from: r */
    public static void m14644r(C10126f c10126f, C10127g c10127g) {
        c10126f.getClass();
        C9123z.e<C10127g> eVar = c10126f.layout_;
        if (!eVar.mo12474j()) {
            int size = eVar.size();
            c10126f.layout_ = eVar.mo12394k(size == 0 ? 10 : size * 2);
        }
        c10126f.layout_.add(c10127g);
    }

    /* JADX INFO: renamed from: s */
    public static void m14645s(C10126f c10126f) {
        c10126f.getClass();
        c10126f.layout_ = C9087e0.f31737d;
    }

    /* JADX INFO: renamed from: t */
    public static void m14646t(C10126f c10126f, int i10) {
        c10126f.nextIndex_ = i10;
    }

    /* JADX INFO: renamed from: u */
    public static C10126f m14647u() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: x */
    public static C10126f m14648x(FileInputStream fileInputStream) throws IOException {
        C10126f c10126f = DEFAULT_INSTANCE;
        AbstractC9096j.b bVar = new AbstractC9096j.b(fileInputStream);
        C9108p c9108pM12679a = C9108p.m12679a();
        C10126f c10126fM12756o = c10126f.m12756o();
        try {
            C9085d0 c9085d0 = C9085d0.f31729c;
            c9085d0.getClass();
            InterfaceC9091g0 interfaceC9091g0M12476a = c9085d0.m12476a(c10126fM12756o.getClass());
            C9098k c9098k = bVar.f31761d;
            if (c9098k == null) {
                c9098k = new C9098k(bVar);
            }
            interfaceC9091g0M12476a.mo12446e(c10126fM12756o, c9098k, c9108pM12679a);
            interfaceC9091g0M12476a.mo12443b(c10126fM12756o);
            if (AbstractC9121x.m12750l(c10126fM12756o, true)) {
                return c10126fM12756o;
            }
            throw new C9053A(new C9101l0().getMessage());
        } catch (C9053A e10) {
            if (e10.f31685a) {
                throw new C9053A(e10.getMessage(), e10);
            }
            throw e10;
        } catch (C9101l0 e11) {
            throw new C9053A(e11.getMessage());
        } catch (IOException e12) {
            if (e12.getCause() instanceof C9053A) {
                throw ((C9053A) e12.getCause());
            }
            throw new C9053A(e12.getMessage(), e12);
        } catch (RuntimeException e13) {
            if (e13.getCause() instanceof C9053A) {
                throw ((C9053A) e13.getCause());
            }
            throw e13;
        }
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9121x
    /* JADX INFO: renamed from: i */
    public final Object mo12753i(AbstractC9121x.f fVar) {
        InterfaceC9079a0 bVar;
        switch (C10121a.f37126a[fVar.ordinal()]) {
            case 1:
                return new C10126f();
            case 2:
                return new a();
            case 3:
                return new C9089f0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002\u0004", new Object[]{"layout_", C10127g.class, "nextIndex_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC9079a0<C10126f> interfaceC9079a0 = PARSER;
                if (interfaceC9079a0 != null) {
                    return interfaceC9079a0;
                }
                synchronized (C10126f.class) {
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

    /* JADX INFO: renamed from: v */
    public final C9123z.e m14649v() {
        return this.layout_;
    }

    /* JADX INFO: renamed from: w */
    public final int m14650w() {
        return this.nextIndex_;
    }
}
