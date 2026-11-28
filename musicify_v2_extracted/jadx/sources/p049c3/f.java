package p049c3;

import androidx.glance.appwidget.protobuf.A;
import androidx.glance.appwidget.protobuf.AbstractC2887j;
import androidx.glance.appwidget.protobuf.AbstractC2900x;
import androidx.glance.appwidget.protobuf.C2888k;
import androidx.glance.appwidget.protobuf.C2893p;
import androidx.glance.appwidget.protobuf.C2902z;
import androidx.glance.appwidget.protobuf.T;
import androidx.glance.appwidget.protobuf.a0;
import androidx.glance.appwidget.protobuf.d0;
import androidx.glance.appwidget.protobuf.e0;
import androidx.glance.appwidget.protobuf.f0;
import androidx.glance.appwidget.protobuf.g0;
import androidx.glance.appwidget.protobuf.l0;
import java.io.FileInputStream;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends AbstractC2900x<f, a> implements T {
    private static final f DEFAULT_INSTANCE;
    public static final int LAYOUT_FIELD_NUMBER = 1;
    public static final int NEXT_INDEX_FIELD_NUMBER = 2;
    private static volatile a0<f> PARSER;
    private C2902z.e<g> layout_ = e0.f31273d;
    private int nextIndex_;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC2900x.a<f, a> implements T {
        public a() {
            super(f.DEFAULT_INSTANCE);
        }
    }

    static {
        f fVar = new f();
        DEFAULT_INSTANCE = fVar;
        AbstractC2900x.p(f.class, fVar);
    }

    public static void r(f fVar, g gVar) {
        fVar.getClass();
        C2902z.e<g> eVar = fVar.layout_;
        if (!eVar.j()) {
            int size = eVar.size();
            fVar.layout_ = eVar.k(size == 0 ? 10 : size * 2);
        }
        fVar.layout_.add(gVar);
    }

    public static void s(f fVar) {
        fVar.getClass();
        fVar.layout_ = e0.f31273d;
    }

    public static void t(f fVar, int i10) {
        fVar.nextIndex_ = i10;
    }

    public static f u() {
        return DEFAULT_INSTANCE;
    }

    public static f x(FileInputStream fileInputStream) throws IOException {
        f fVar = DEFAULT_INSTANCE;
        AbstractC2887j.b bVar = new AbstractC2887j.b(fileInputStream);
        C2893p c2893pA = C2893p.a();
        f fVarO = fVar.o();
        try {
            d0 d0Var = d0.f31265c;
            d0Var.getClass();
            g0 g0VarA = d0Var.a(fVarO.getClass());
            C2888k c2888k = bVar.f31297d;
            if (c2888k == null) {
                c2888k = new C2888k(bVar);
            }
            g0VarA.e(fVarO, c2888k, c2893pA);
            g0VarA.b(fVarO);
            if (AbstractC2900x.l(fVarO, true)) {
                return fVarO;
            }
            throw new A(new l0().getMessage());
        } catch (A e10) {
            if (e10.f31222a) {
                throw new A(e10.getMessage(), e10);
            }
            throw e10;
        } catch (l0 e11) {
            throw new A(e11.getMessage());
        } catch (IOException e12) {
            if (e12.getCause() instanceof A) {
                throw ((A) e12.getCause());
            }
            throw new A(e12.getMessage(), e12);
        } catch (RuntimeException e13) {
            if (e13.getCause() instanceof A) {
                throw ((A) e13.getCause());
            }
            throw e13;
        }
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC2900x
    public final Object i(AbstractC2900x.f fVar) {
        a0 bVar;
        switch (p049c3.a.f36558a[fVar.ordinal()]) {
            case 1:
                return new f();
            case 2:
                return new a();
            case 3:
                return new f0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002\u0004", new Object[]{"layout_", g.class, "nextIndex_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                a0<f> a0Var = PARSER;
                if (a0Var != null) {
                    return a0Var;
                }
                synchronized (f.class) {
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

    public final C2902z.e v() {
        return this.layout_;
    }

    public final int w() {
        return this.nextIndex_;
    }
}
