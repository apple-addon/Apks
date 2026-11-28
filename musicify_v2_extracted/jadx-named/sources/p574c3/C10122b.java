package p574c3;

import androidx.glance.appwidget.protobuf.AbstractC9078a;
import androidx.glance.appwidget.protobuf.AbstractC9082c;
import androidx.glance.appwidget.protobuf.AbstractC9094i;
import androidx.glance.appwidget.protobuf.AbstractC9121x;
import androidx.glance.appwidget.protobuf.C9053A;
import androidx.glance.appwidget.protobuf.C9085d0;
import androidx.glance.appwidget.protobuf.C9086e;
import androidx.glance.appwidget.protobuf.C9089f0;
import androidx.glance.appwidget.protobuf.C9101l0;
import androidx.glance.appwidget.protobuf.C9108p;
import androidx.glance.appwidget.protobuf.C9122y;
import androidx.glance.appwidget.protobuf.C9123z;
import androidx.glance.appwidget.protobuf.InterfaceC9071T;
import androidx.glance.appwidget.protobuf.InterfaceC9079a0;
import androidx.glance.appwidget.protobuf.InterfaceC9091g0;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: c3.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10122b extends AbstractC9121x<C10122b, a> implements InterfaceC9071T {
    private static final C10122b DEFAULT_INSTANCE;
    public static final int DELETE_FIELD_NUMBER = 3;
    public static final int LAMBDA_FIELD_NUMBER = 4;
    public static final int MY_PACKAGE_REPLACED_FIELD_NUMBER = 6;
    public static final int OPTIONS_CHANGED_FIELD_NUMBER = 2;
    private static volatile InterfaceC9079a0<C10122b> PARSER = null;
    public static final int RUN_CALLBACK_FIELD_NUMBER = 5;
    public static final int UPDATE_FIELD_NUMBER = 1;
    private int requestCase_ = 0;
    private Object request_;

    /* JADX INFO: renamed from: c3.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC9121x.a<C10122b, a> implements InterfaceC9071T {
        public a() {
            super(C10122b.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: renamed from: c3.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC9121x<b, a> implements InterfaceC9071T {
        public static final int APP_WIDGET_IDS_FIELD_NUMBER = 2;
        private static final b DEFAULT_INSTANCE;
        private static volatile InterfaceC9079a0<b> PARSER = null;
        public static final int RECEIVER_FIELD_NUMBER = 1;
        private int appWidgetIdsMemoizedSerializedSize = -1;
        private String receiver_ = "";
        private C9123z.d appWidgetIds_ = C9122y.f31851d;

        /* JADX INFO: renamed from: c3.b$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends AbstractC9121x.a<b, a> implements InterfaceC9071T {
            public a() {
                super(b.DEFAULT_INSTANCE);
            }
        }

        static {
            b bVar = new b();
            DEFAULT_INSTANCE = bVar;
            AbstractC9121x.m12751p(b.class, bVar);
        }

        /* JADX INFO: renamed from: r */
        public static void m14602r(b bVar, String str) {
            bVar.getClass();
            str.getClass();
            bVar.receiver_ = str;
        }

        /* JADX INFO: renamed from: s */
        public static void m14603s(b bVar, Iterable iterable) {
            List list = bVar.appWidgetIds_;
            if (!((AbstractC9082c) list).f31726a) {
                int size = list.size();
                int i10 = size == 0 ? 10 : size * 2;
                C9122y c9122y = (C9122y) list;
                if (i10 < c9122y.f31853c) {
                    throw new IllegalArgumentException();
                }
                bVar.appWidgetIds_ = new C9122y(Arrays.copyOf(c9122y.f31852b, i10), c9122y.f31853c, true);
            }
            AbstractC9078a.m12467c(iterable, bVar.appWidgetIds_);
        }

        /* JADX INFO: renamed from: u */
        public static b m14604u() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: w */
        public static a m14605w() {
            return DEFAULT_INSTANCE.m12752h();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9121x
        /* JADX INFO: renamed from: i */
        public final Object mo12753i(AbstractC9121x.f fVar) {
            InterfaceC9079a0 bVar;
            switch (C10121a.f37126a[fVar.ordinal()]) {
                case 1:
                    return new b();
                case 2:
                    return new a();
                case 3:
                    return new C9089f0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002'", new Object[]{"receiver_", "appWidgetIds_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    InterfaceC9079a0<b> interfaceC9079a0 = PARSER;
                    if (interfaceC9079a0 != null) {
                        return interfaceC9079a0;
                    }
                    synchronized (b.class) {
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
        public final C9123z.d m14606t() {
            return this.appWidgetIds_;
        }

        /* JADX INFO: renamed from: v */
        public final String m14607v() {
            return this.receiver_;
        }
    }

    /* JADX INFO: renamed from: c3.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC9121x<c, a> implements InterfaceC9071T {
        public static final int ACTIONKEY_FIELD_NUMBER = 3;
        public static final int APP_WIDGET_ID_FIELD_NUMBER = 2;
        private static final c DEFAULT_INSTANCE;
        private static volatile InterfaceC9079a0<c> PARSER = null;
        public static final int RECEIVER_FIELD_NUMBER = 1;
        private int appWidgetId_;
        private String receiver_ = "";
        private String actionKey_ = "";

        /* JADX INFO: renamed from: c3.b$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends AbstractC9121x.a<c, a> implements InterfaceC9071T {
            public a() {
                super(c.DEFAULT_INSTANCE);
            }
        }

        static {
            c cVar = new c();
            DEFAULT_INSTANCE = cVar;
            AbstractC9121x.m12751p(c.class, cVar);
        }

        /* JADX INFO: renamed from: r */
        public static void m14609r(c cVar, String str) {
            cVar.getClass();
            str.getClass();
            cVar.receiver_ = str;
        }

        /* JADX INFO: renamed from: s */
        public static void m14610s(c cVar, int i10) {
            cVar.appWidgetId_ = i10;
        }

        /* JADX INFO: renamed from: t */
        public static void m14611t(c cVar, String str) {
            cVar.getClass();
            cVar.actionKey_ = str;
        }

        /* JADX INFO: renamed from: w */
        public static c m14612w() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: y */
        public static a m14613y() {
            return DEFAULT_INSTANCE.m12752h();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9121x
        /* JADX INFO: renamed from: i */
        public final Object mo12753i(AbstractC9121x.f fVar) {
            InterfaceC9079a0 bVar;
            switch (C10121a.f37126a[fVar.ordinal()]) {
                case 1:
                    return new c();
                case 2:
                    return new a();
                case 3:
                    return new C9089f0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\u0004\u0003Ȉ", new Object[]{"receiver_", "appWidgetId_", "actionKey_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    InterfaceC9079a0<c> interfaceC9079a0 = PARSER;
                    if (interfaceC9079a0 != null) {
                        return interfaceC9079a0;
                    }
                    synchronized (c.class) {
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

        /* JADX INFO: renamed from: u */
        public final String m14614u() {
            return this.actionKey_;
        }

        /* JADX INFO: renamed from: v */
        public final int m14615v() {
            return this.appWidgetId_;
        }

        /* JADX INFO: renamed from: x */
        public final String m14616x() {
            return this.receiver_;
        }
    }

    /* JADX INFO: renamed from: c3.b$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC9121x<d, a> implements InterfaceC9071T {
        private static final d DEFAULT_INSTANCE;
        private static volatile InterfaceC9079a0<d> PARSER;

        /* JADX INFO: renamed from: c3.b$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends AbstractC9121x.a<d, a> implements InterfaceC9071T {
            public a() {
                super(d.DEFAULT_INSTANCE);
            }
        }

        static {
            d dVar = new d();
            DEFAULT_INSTANCE = dVar;
            AbstractC9121x.m12751p(d.class, dVar);
        }

        /* JADX INFO: renamed from: r */
        public static a m14618r() {
            return DEFAULT_INSTANCE.m12752h();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9121x
        /* JADX INFO: renamed from: i */
        public final Object mo12753i(AbstractC9121x.f fVar) {
            InterfaceC9079a0 bVar;
            switch (C10121a.f37126a[fVar.ordinal()]) {
                case 1:
                    return new d();
                case 2:
                    return new a();
                case 3:
                    return new C9089f0(DEFAULT_INSTANCE, "\u0000\u0000", null);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    InterfaceC9079a0<d> interfaceC9079a0 = PARSER;
                    if (interfaceC9079a0 != null) {
                        return interfaceC9079a0;
                    }
                    synchronized (d.class) {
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

    /* JADX INFO: renamed from: c3.b$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends AbstractC9121x<e, a> implements InterfaceC9071T {
        public static final int APP_WIDGET_ID_FIELD_NUMBER = 2;
        public static final int BUNDLE_FIELD_NUMBER = 3;
        private static final e DEFAULT_INSTANCE;
        private static volatile InterfaceC9079a0<e> PARSER = null;
        public static final int RECEIVER_FIELD_NUMBER = 1;
        private int appWidgetId_;
        private String receiver_ = "";
        private AbstractC9094i bundle_ = AbstractC9094i.f31752b;

        /* JADX INFO: renamed from: c3.b$e$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends AbstractC9121x.a<e, a> implements InterfaceC9071T {
            public a() {
                super(e.DEFAULT_INSTANCE);
            }
        }

        static {
            e eVar = new e();
            DEFAULT_INSTANCE = eVar;
            AbstractC9121x.m12751p(e.class, eVar);
        }

        /* JADX INFO: renamed from: r */
        public static void m14620r(e eVar, String str) {
            eVar.getClass();
            str.getClass();
            eVar.receiver_ = str;
        }

        /* JADX INFO: renamed from: s */
        public static void m14621s(e eVar, int i10) {
            eVar.appWidgetId_ = i10;
        }

        /* JADX INFO: renamed from: t */
        public static void m14622t(e eVar, AbstractC9094i.f fVar) {
            eVar.getClass();
            eVar.bundle_ = fVar;
        }

        /* JADX INFO: renamed from: w */
        public static e m14623w() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: y */
        public static a m14624y() {
            return DEFAULT_INSTANCE.m12752h();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9121x
        /* JADX INFO: renamed from: i */
        public final Object mo12753i(AbstractC9121x.f fVar) {
            InterfaceC9079a0 bVar;
            switch (C10121a.f37126a[fVar.ordinal()]) {
                case 1:
                    return new e();
                case 2:
                    return new a();
                case 3:
                    return new C9089f0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\u0004\u0003\n", new Object[]{"receiver_", "appWidgetId_", "bundle_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    InterfaceC9079a0<e> interfaceC9079a0 = PARSER;
                    if (interfaceC9079a0 != null) {
                        return interfaceC9079a0;
                    }
                    synchronized (e.class) {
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

        /* JADX INFO: renamed from: u */
        public final int m14625u() {
            return this.appWidgetId_;
        }

        /* JADX INFO: renamed from: v */
        public final AbstractC9094i m14626v() {
            return this.bundle_;
        }

        /* JADX INFO: renamed from: x */
        public final String m14627x() {
            return this.receiver_;
        }
    }

    /* JADX INFO: renamed from: c3.b$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends AbstractC9121x<f, a> implements InterfaceC9071T {
        public static final int ACTION_PARAMETERS_FIELD_NUMBER = 3;
        public static final int APP_WIDGET_ID_FIELD_NUMBER = 2;
        public static final int CLASS_NAME_FIELD_NUMBER = 1;
        private static final f DEFAULT_INSTANCE;
        private static volatile InterfaceC9079a0<f> PARSER;
        private int appWidgetId_;
        private String className_ = "";
        private AbstractC9094i actionParameters_ = AbstractC9094i.f31752b;

        /* JADX INFO: renamed from: c3.b$f$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends AbstractC9121x.a<f, a> implements InterfaceC9071T {
            public a() {
                super(f.DEFAULT_INSTANCE);
            }
        }

        static {
            f fVar = new f();
            DEFAULT_INSTANCE = fVar;
            AbstractC9121x.m12751p(f.class, fVar);
        }

        /* JADX INFO: renamed from: r */
        public static void m14629r(f fVar, String str) {
            fVar.getClass();
            fVar.className_ = str;
        }

        /* JADX INFO: renamed from: s */
        public static void m14630s(f fVar, int i10) {
            fVar.appWidgetId_ = i10;
        }

        /* JADX INFO: renamed from: t */
        public static void m14631t(f fVar, AbstractC9094i.f fVar2) {
            fVar.getClass();
            fVar.actionParameters_ = fVar2;
        }

        /* JADX INFO: renamed from: w */
        public static f m14632w() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: x */
        public static a m14633x() {
            return DEFAULT_INSTANCE.m12752h();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9121x
        /* JADX INFO: renamed from: i */
        public final Object mo12753i(AbstractC9121x.f fVar) {
            InterfaceC9079a0 bVar;
            switch (C10121a.f37126a[fVar.ordinal()]) {
                case 1:
                    return new f();
                case 2:
                    return new a();
                case 3:
                    return new C9089f0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\u0004\u0003\n", new Object[]{"className_", "appWidgetId_", "actionParameters_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    InterfaceC9079a0<f> interfaceC9079a0 = PARSER;
                    if (interfaceC9079a0 != null) {
                        return interfaceC9079a0;
                    }
                    synchronized (f.class) {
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

        /* JADX INFO: renamed from: u */
        public final AbstractC9094i m14634u() {
            return this.actionParameters_;
        }

        /* JADX INFO: renamed from: v */
        public final String m14635v() {
            return this.className_;
        }
    }

    /* JADX INFO: renamed from: c3.b$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends AbstractC9121x<g, a> implements InterfaceC9071T {
        public static final int APP_WIDGET_IDS_FIELD_NUMBER = 2;
        private static final g DEFAULT_INSTANCE;
        private static volatile InterfaceC9079a0<g> PARSER = null;
        public static final int RECEIVER_FIELD_NUMBER = 1;
        private int appWidgetIdsMemoizedSerializedSize = -1;
        private String receiver_ = "";
        private C9123z.d appWidgetIds_ = C9122y.f31851d;

        /* JADX INFO: renamed from: c3.b$g$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends AbstractC9121x.a<g, a> implements InterfaceC9071T {
            public a() {
                super(g.DEFAULT_INSTANCE);
            }
        }

        static {
            g gVar = new g();
            DEFAULT_INSTANCE = gVar;
            AbstractC9121x.m12751p(g.class, gVar);
        }

        /* JADX INFO: renamed from: r */
        public static void m14637r(g gVar, String str) {
            gVar.getClass();
            str.getClass();
            gVar.receiver_ = str;
        }

        /* JADX INFO: renamed from: s */
        public static void m14638s(g gVar, Iterable iterable) {
            List list = gVar.appWidgetIds_;
            if (!((AbstractC9082c) list).f31726a) {
                int size = list.size();
                int i10 = size == 0 ? 10 : size * 2;
                C9122y c9122y = (C9122y) list;
                if (i10 < c9122y.f31853c) {
                    throw new IllegalArgumentException();
                }
                gVar.appWidgetIds_ = new C9122y(Arrays.copyOf(c9122y.f31852b, i10), c9122y.f31853c, true);
            }
            AbstractC9078a.m12467c(iterable, gVar.appWidgetIds_);
        }

        /* JADX INFO: renamed from: u */
        public static g m14639u() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: w */
        public static a m14640w() {
            return DEFAULT_INSTANCE.m12752h();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9121x
        /* JADX INFO: renamed from: i */
        public final Object mo12753i(AbstractC9121x.f fVar) {
            InterfaceC9079a0 bVar;
            switch (C10121a.f37126a[fVar.ordinal()]) {
                case 1:
                    return new g();
                case 2:
                    return new a();
                case 3:
                    return new C9089f0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002'", new Object[]{"receiver_", "appWidgetIds_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    InterfaceC9079a0<g> interfaceC9079a0 = PARSER;
                    if (interfaceC9079a0 != null) {
                        return interfaceC9079a0;
                    }
                    synchronized (g.class) {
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
        public final C9123z.d m14641t() {
            return this.appWidgetIds_;
        }

        /* JADX INFO: renamed from: v */
        public final String m14642v() {
            return this.receiver_;
        }
    }

    static {
        C10122b c10122b = new C10122b();
        DEFAULT_INSTANCE = c10122b;
        AbstractC9121x.m12751p(C10122b.class, c10122b);
    }

    /* JADX INFO: renamed from: I */
    public static a m14581I() {
        return DEFAULT_INSTANCE.m12752h();
    }

    /* JADX INFO: renamed from: J */
    public static C10122b m14582J(byte[] bArr) throws C9053A {
        C10122b c10122b = DEFAULT_INSTANCE;
        int length = bArr.length;
        C9108p c9108pM12679a = C9108p.m12679a();
        if (length != 0) {
            C10122b c10122bM12756o = c10122b.m12756o();
            try {
                C9085d0 c9085d0 = C9085d0.f31729c;
                c9085d0.getClass();
                InterfaceC9091g0 interfaceC9091g0M12476a = c9085d0.m12476a(c10122bM12756o.getClass());
                interfaceC9091g0M12476a.mo12449h(c10122bM12756o, bArr, 0, length, new C9086e.a(c9108pM12679a));
                interfaceC9091g0M12476a.mo12443b(c10122bM12756o);
                c10122b = c10122bM12756o;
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
            } catch (IndexOutOfBoundsException unused) {
                throw C9053A.m12381g();
            }
        }
        if (c10122b == null || AbstractC9121x.m12750l(c10122b, true)) {
            return c10122b;
        }
        throw new C9053A(new C9101l0().getMessage());
    }

    /* JADX INFO: renamed from: r */
    public static void m14584r(C10122b c10122b, g gVar) {
        c10122b.getClass();
        c10122b.request_ = gVar;
        c10122b.requestCase_ = 1;
    }

    /* JADX INFO: renamed from: s */
    public static void m14585s(C10122b c10122b, e eVar) {
        c10122b.getClass();
        c10122b.request_ = eVar;
        c10122b.requestCase_ = 2;
    }

    /* JADX INFO: renamed from: t */
    public static void m14586t(C10122b c10122b, b bVar) {
        c10122b.getClass();
        c10122b.request_ = bVar;
        c10122b.requestCase_ = 3;
    }

    /* JADX INFO: renamed from: u */
    public static void m14587u(C10122b c10122b, c cVar) {
        c10122b.getClass();
        c10122b.request_ = cVar;
        c10122b.requestCase_ = 4;
    }

    /* JADX INFO: renamed from: v */
    public static void m14588v(C10122b c10122b, f fVar) {
        c10122b.getClass();
        c10122b.request_ = fVar;
        c10122b.requestCase_ = 5;
    }

    /* JADX INFO: renamed from: w */
    public static void m14589w(C10122b c10122b, d dVar) {
        c10122b.getClass();
        c10122b.request_ = dVar;
        c10122b.requestCase_ = 6;
    }

    /* JADX INFO: renamed from: A */
    public final f m14590A() {
        return this.requestCase_ == 5 ? (f) this.request_ : f.m14632w();
    }

    /* JADX INFO: renamed from: B */
    public final g m14591B() {
        return this.requestCase_ == 1 ? (g) this.request_ : g.m14639u();
    }

    /* JADX INFO: renamed from: C */
    public final boolean m14592C() {
        return this.requestCase_ == 3;
    }

    /* JADX INFO: renamed from: D */
    public final boolean m14593D() {
        return this.requestCase_ == 4;
    }

    /* JADX INFO: renamed from: E */
    public final boolean m14594E() {
        return this.requestCase_ == 6;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m14595F() {
        return this.requestCase_ == 2;
    }

    /* JADX INFO: renamed from: G */
    public final boolean m14596G() {
        return this.requestCase_ == 5;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m14597H() {
        return this.requestCase_ == 1;
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9121x
    /* JADX INFO: renamed from: i */
    public final Object mo12753i(AbstractC9121x.f fVar) {
        InterfaceC9079a0 bVar;
        switch (C10121a.f37126a[fVar.ordinal()]) {
            case 1:
                return new C10122b();
            case 2:
                return new a();
            case 3:
                return new C9089f0(DEFAULT_INSTANCE, "\u0000\u0006\u0001\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000", new Object[]{"request_", "requestCase_", g.class, e.class, b.class, c.class, f.class, d.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC9079a0<C10122b> interfaceC9079a0 = PARSER;
                if (interfaceC9079a0 != null) {
                    return interfaceC9079a0;
                }
                synchronized (C10122b.class) {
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

    /* JADX INFO: renamed from: x */
    public final b m14598x() {
        return this.requestCase_ == 3 ? (b) this.request_ : b.m14604u();
    }

    /* JADX INFO: renamed from: y */
    public final c m14599y() {
        return this.requestCase_ == 4 ? (c) this.request_ : c.m14612w();
    }

    /* JADX INFO: renamed from: z */
    public final e m14600z() {
        return this.requestCase_ == 2 ? (e) this.request_ : e.m14623w();
    }
}
