package p049c3;

import androidx.glance.appwidget.protobuf.A;
import androidx.glance.appwidget.protobuf.AbstractC2878a;
import androidx.glance.appwidget.protobuf.AbstractC2880c;
import androidx.glance.appwidget.protobuf.AbstractC2886i;
import androidx.glance.appwidget.protobuf.AbstractC2900x;
import androidx.glance.appwidget.protobuf.C2882e;
import androidx.glance.appwidget.protobuf.C2893p;
import androidx.glance.appwidget.protobuf.C2901y;
import androidx.glance.appwidget.protobuf.C2902z;
import androidx.glance.appwidget.protobuf.T;
import androidx.glance.appwidget.protobuf.a0;
import androidx.glance.appwidget.protobuf.d0;
import androidx.glance.appwidget.protobuf.f0;
import androidx.glance.appwidget.protobuf.g0;
import androidx.glance.appwidget.protobuf.l0;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends AbstractC2900x<b, a> implements T {
    private static final b DEFAULT_INSTANCE;
    public static final int DELETE_FIELD_NUMBER = 3;
    public static final int LAMBDA_FIELD_NUMBER = 4;
    public static final int MY_PACKAGE_REPLACED_FIELD_NUMBER = 6;
    public static final int OPTIONS_CHANGED_FIELD_NUMBER = 2;
    private static volatile a0<b> PARSER = null;
    public static final int RUN_CALLBACK_FIELD_NUMBER = 5;
    public static final int UPDATE_FIELD_NUMBER = 1;
    private int requestCase_ = 0;
    private Object request_;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC2900x.a<b, a> implements T {
        public a() {
            super(b.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: renamed from: c3.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0445b extends AbstractC2900x<C0445b, a> implements T {
        public static final int APP_WIDGET_IDS_FIELD_NUMBER = 2;
        private static final C0445b DEFAULT_INSTANCE;
        private static volatile a0<C0445b> PARSER = null;
        public static final int RECEIVER_FIELD_NUMBER = 1;
        private int appWidgetIdsMemoizedSerializedSize = -1;
        private String receiver_ = "";
        private C2902z.d appWidgetIds_ = C2901y.f31386d;

        /* JADX INFO: renamed from: c3.b$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends AbstractC2900x.a<C0445b, a> implements T {
            public a() {
                super(C0445b.DEFAULT_INSTANCE);
            }
        }

        static {
            C0445b c0445b = new C0445b();
            DEFAULT_INSTANCE = c0445b;
            AbstractC2900x.p(C0445b.class, c0445b);
        }

        public static void r(C0445b c0445b, String str) {
            c0445b.getClass();
            str.getClass();
            c0445b.receiver_ = str;
        }

        public static void s(C0445b c0445b, Iterable iterable) {
            List list = c0445b.appWidgetIds_;
            if (!((AbstractC2880c) list).f31262a) {
                int size = list.size();
                int i10 = size == 0 ? 10 : size * 2;
                C2901y c2901y = (C2901y) list;
                if (i10 < c2901y.f31388c) {
                    throw new IllegalArgumentException();
                }
                c0445b.appWidgetIds_ = new C2901y(Arrays.copyOf(c2901y.f31387b, i10), c2901y.f31388c, true);
            }
            AbstractC2878a.c(iterable, c0445b.appWidgetIds_);
        }

        public static C0445b u() {
            return DEFAULT_INSTANCE;
        }

        public static a w() {
            return DEFAULT_INSTANCE.h();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2900x
        public final Object i(AbstractC2900x.f fVar) {
            a0 bVar;
            switch (p049c3.a.f36558a[fVar.ordinal()]) {
                case 1:
                    return new C0445b();
                case 2:
                    return new a();
                case 3:
                    return new f0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002'", new Object[]{"receiver_", "appWidgetIds_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    a0<C0445b> a0Var = PARSER;
                    if (a0Var != null) {
                        return a0Var;
                    }
                    synchronized (C0445b.class) {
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

        public final C2902z.d t() {
            return this.appWidgetIds_;
        }

        public final String v() {
            return this.receiver_;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC2900x<c, a> implements T {
        public static final int ACTIONKEY_FIELD_NUMBER = 3;
        public static final int APP_WIDGET_ID_FIELD_NUMBER = 2;
        private static final c DEFAULT_INSTANCE;
        private static volatile a0<c> PARSER = null;
        public static final int RECEIVER_FIELD_NUMBER = 1;
        private int appWidgetId_;
        private String receiver_ = "";
        private String actionKey_ = "";

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends AbstractC2900x.a<c, a> implements T {
            public a() {
                super(c.DEFAULT_INSTANCE);
            }
        }

        static {
            c cVar = new c();
            DEFAULT_INSTANCE = cVar;
            AbstractC2900x.p(c.class, cVar);
        }

        public static void r(c cVar, String str) {
            cVar.getClass();
            str.getClass();
            cVar.receiver_ = str;
        }

        public static void s(c cVar, int i10) {
            cVar.appWidgetId_ = i10;
        }

        public static void t(c cVar, String str) {
            cVar.getClass();
            cVar.actionKey_ = str;
        }

        public static c w() {
            return DEFAULT_INSTANCE;
        }

        public static a y() {
            return DEFAULT_INSTANCE.h();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2900x
        public final Object i(AbstractC2900x.f fVar) {
            a0 bVar;
            switch (p049c3.a.f36558a[fVar.ordinal()]) {
                case 1:
                    return new c();
                case 2:
                    return new a();
                case 3:
                    return new f0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\u0004\u0003Ȉ", new Object[]{"receiver_", "appWidgetId_", "actionKey_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    a0<c> a0Var = PARSER;
                    if (a0Var != null) {
                        return a0Var;
                    }
                    synchronized (c.class) {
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

        public final String u() {
            return this.actionKey_;
        }

        public final int v() {
            return this.appWidgetId_;
        }

        public final String x() {
            return this.receiver_;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC2900x<d, a> implements T {
        private static final d DEFAULT_INSTANCE;
        private static volatile a0<d> PARSER;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends AbstractC2900x.a<d, a> implements T {
            public a() {
                super(d.DEFAULT_INSTANCE);
            }
        }

        static {
            d dVar = new d();
            DEFAULT_INSTANCE = dVar;
            AbstractC2900x.p(d.class, dVar);
        }

        public static a r() {
            return DEFAULT_INSTANCE.h();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2900x
        public final Object i(AbstractC2900x.f fVar) {
            a0 bVar;
            switch (p049c3.a.f36558a[fVar.ordinal()]) {
                case 1:
                    return new d();
                case 2:
                    return new a();
                case 3:
                    return new f0(DEFAULT_INSTANCE, "\u0000\u0000", null);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    a0<d> a0Var = PARSER;
                    if (a0Var != null) {
                        return a0Var;
                    }
                    synchronized (d.class) {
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

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends AbstractC2900x<e, a> implements T {
        public static final int APP_WIDGET_ID_FIELD_NUMBER = 2;
        public static final int BUNDLE_FIELD_NUMBER = 3;
        private static final e DEFAULT_INSTANCE;
        private static volatile a0<e> PARSER = null;
        public static final int RECEIVER_FIELD_NUMBER = 1;
        private int appWidgetId_;
        private String receiver_ = "";
        private AbstractC2886i bundle_ = AbstractC2886i.f31288b;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends AbstractC2900x.a<e, a> implements T {
            public a() {
                super(e.DEFAULT_INSTANCE);
            }
        }

        static {
            e eVar = new e();
            DEFAULT_INSTANCE = eVar;
            AbstractC2900x.p(e.class, eVar);
        }

        public static void r(e eVar, String str) {
            eVar.getClass();
            str.getClass();
            eVar.receiver_ = str;
        }

        public static void s(e eVar, int i10) {
            eVar.appWidgetId_ = i10;
        }

        public static void t(e eVar, AbstractC2886i.f fVar) {
            eVar.getClass();
            eVar.bundle_ = fVar;
        }

        public static e w() {
            return DEFAULT_INSTANCE;
        }

        public static a y() {
            return DEFAULT_INSTANCE.h();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2900x
        public final Object i(AbstractC2900x.f fVar) {
            a0 bVar;
            switch (p049c3.a.f36558a[fVar.ordinal()]) {
                case 1:
                    return new e();
                case 2:
                    return new a();
                case 3:
                    return new f0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\u0004\u0003\n", new Object[]{"receiver_", "appWidgetId_", "bundle_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    a0<e> a0Var = PARSER;
                    if (a0Var != null) {
                        return a0Var;
                    }
                    synchronized (e.class) {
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

        public final int u() {
            return this.appWidgetId_;
        }

        public final AbstractC2886i v() {
            return this.bundle_;
        }

        public final String x() {
            return this.receiver_;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends AbstractC2900x<f, a> implements T {
        public static final int ACTION_PARAMETERS_FIELD_NUMBER = 3;
        public static final int APP_WIDGET_ID_FIELD_NUMBER = 2;
        public static final int CLASS_NAME_FIELD_NUMBER = 1;
        private static final f DEFAULT_INSTANCE;
        private static volatile a0<f> PARSER;
        private int appWidgetId_;
        private String className_ = "";
        private AbstractC2886i actionParameters_ = AbstractC2886i.f31288b;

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

        public static void r(f fVar, String str) {
            fVar.getClass();
            fVar.className_ = str;
        }

        public static void s(f fVar, int i10) {
            fVar.appWidgetId_ = i10;
        }

        public static void t(f fVar, AbstractC2886i.f fVar2) {
            fVar.getClass();
            fVar.actionParameters_ = fVar2;
        }

        public static f w() {
            return DEFAULT_INSTANCE;
        }

        public static a x() {
            return DEFAULT_INSTANCE.h();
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
                    return new f0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\u0004\u0003\n", new Object[]{"className_", "appWidgetId_", "actionParameters_"});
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

        public final AbstractC2886i u() {
            return this.actionParameters_;
        }

        public final String v() {
            return this.className_;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends AbstractC2900x<g, a> implements T {
        public static final int APP_WIDGET_IDS_FIELD_NUMBER = 2;
        private static final g DEFAULT_INSTANCE;
        private static volatile a0<g> PARSER = null;
        public static final int RECEIVER_FIELD_NUMBER = 1;
        private int appWidgetIdsMemoizedSerializedSize = -1;
        private String receiver_ = "";
        private C2902z.d appWidgetIds_ = C2901y.f31386d;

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

        public static void r(g gVar, String str) {
            gVar.getClass();
            str.getClass();
            gVar.receiver_ = str;
        }

        public static void s(g gVar, Iterable iterable) {
            List list = gVar.appWidgetIds_;
            if (!((AbstractC2880c) list).f31262a) {
                int size = list.size();
                int i10 = size == 0 ? 10 : size * 2;
                C2901y c2901y = (C2901y) list;
                if (i10 < c2901y.f31388c) {
                    throw new IllegalArgumentException();
                }
                gVar.appWidgetIds_ = new C2901y(Arrays.copyOf(c2901y.f31387b, i10), c2901y.f31388c, true);
            }
            AbstractC2878a.c(iterable, gVar.appWidgetIds_);
        }

        public static g u() {
            return DEFAULT_INSTANCE;
        }

        public static a w() {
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
                    return new f0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002'", new Object[]{"receiver_", "appWidgetIds_"});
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

        public final C2902z.d t() {
            return this.appWidgetIds_;
        }

        public final String v() {
            return this.receiver_;
        }
    }

    static {
        b bVar = new b();
        DEFAULT_INSTANCE = bVar;
        AbstractC2900x.p(b.class, bVar);
    }

    public static a I() {
        return DEFAULT_INSTANCE.h();
    }

    public static b J(byte[] bArr) throws A {
        b bVar = DEFAULT_INSTANCE;
        int length = bArr.length;
        C2893p c2893pA = C2893p.a();
        if (length != 0) {
            b bVarO = bVar.o();
            try {
                d0 d0Var = d0.f31265c;
                d0Var.getClass();
                g0 g0VarA = d0Var.a(bVarO.getClass());
                g0VarA.h(bVarO, bArr, 0, length, new C2882e.a(c2893pA));
                g0VarA.b(bVarO);
                bVar = bVarO;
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
            } catch (IndexOutOfBoundsException unused) {
                throw A.g();
            }
        }
        if (bVar == null || AbstractC2900x.l(bVar, true)) {
            return bVar;
        }
        throw new A(new l0().getMessage());
    }

    public static void r(b bVar, g gVar) {
        bVar.getClass();
        bVar.request_ = gVar;
        bVar.requestCase_ = 1;
    }

    public static void s(b bVar, e eVar) {
        bVar.getClass();
        bVar.request_ = eVar;
        bVar.requestCase_ = 2;
    }

    public static void t(b bVar, C0445b c0445b) {
        bVar.getClass();
        bVar.request_ = c0445b;
        bVar.requestCase_ = 3;
    }

    public static void u(b bVar, c cVar) {
        bVar.getClass();
        bVar.request_ = cVar;
        bVar.requestCase_ = 4;
    }

    public static void v(b bVar, f fVar) {
        bVar.getClass();
        bVar.request_ = fVar;
        bVar.requestCase_ = 5;
    }

    public static void w(b bVar, d dVar) {
        bVar.getClass();
        bVar.request_ = dVar;
        bVar.requestCase_ = 6;
    }

    public final f A() {
        return this.requestCase_ == 5 ? (f) this.request_ : f.w();
    }

    public final g B() {
        return this.requestCase_ == 1 ? (g) this.request_ : g.u();
    }

    public final boolean C() {
        return this.requestCase_ == 3;
    }

    public final boolean D() {
        return this.requestCase_ == 4;
    }

    public final boolean E() {
        return this.requestCase_ == 6;
    }

    public final boolean F() {
        return this.requestCase_ == 2;
    }

    public final boolean G() {
        return this.requestCase_ == 5;
    }

    public final boolean H() {
        return this.requestCase_ == 1;
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC2900x
    public final Object i(AbstractC2900x.f fVar) {
        a0 bVar;
        switch (p049c3.a.f36558a[fVar.ordinal()]) {
            case 1:
                return new b();
            case 2:
                return new a();
            case 3:
                return new f0(DEFAULT_INSTANCE, "\u0000\u0006\u0001\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000", new Object[]{"request_", "requestCase_", g.class, e.class, C0445b.class, c.class, f.class, d.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                a0<b> a0Var = PARSER;
                if (a0Var != null) {
                    return a0Var;
                }
                synchronized (b.class) {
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

    public final C0445b x() {
        return this.requestCase_ == 3 ? (C0445b) this.request_ : C0445b.u();
    }

    public final c y() {
        return this.requestCase_ == 4 ? (c) this.request_ : c.w();
    }

    public final e z() {
        return this.requestCase_ == 2 ? (e) this.request_ : e.w();
    }
}
