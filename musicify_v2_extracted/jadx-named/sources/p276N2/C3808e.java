package p276N2;

import androidx.datastore.preferences.protobuf.AbstractC8932i;
import androidx.datastore.preferences.protobuf.AbstractC8957w;
import androidx.datastore.preferences.protobuf.C8900J;
import androidx.datastore.preferences.protobuf.C8901K;
import androidx.datastore.preferences.protobuf.C8921c0;
import androidx.datastore.preferences.protobuf.C8925e0;
import androidx.datastore.preferences.protobuf.C8934j;
import androidx.datastore.preferences.protobuf.C8937k0;
import androidx.datastore.preferences.protobuf.C8944o;
import androidx.datastore.preferences.protobuf.C8960z;
import androidx.datastore.preferences.protobuf.EnumC8949q0;
import androidx.datastore.preferences.protobuf.InterfaceC8908S;
import androidx.datastore.preferences.protobuf.InterfaceC8915Z;
import androidx.datastore.preferences.protobuf.InterfaceC8927f0;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: N2.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3808e extends AbstractC8957w<C3808e, a> implements InterfaceC8908S {
    private static final C3808e DEFAULT_INSTANCE;
    private static volatile InterfaceC8915Z<C3808e> PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private C8901K<String, C3810g> preferences_ = C8901K.f31073b;

    /* JADX INFO: renamed from: N2.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC8957w.a<C3808e, a> implements InterfaceC8908S {
        public a() {
            super(C3808e.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: renamed from: N2.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public static final C8900J<String, C3810g> f12826a = new C8900J<>(EnumC8949q0.STRING, EnumC8949q0.MESSAGE, C3810g.m5799y());
    }

    static {
        C3808e c3808e = new C3808e();
        DEFAULT_INSTANCE = c3808e;
        AbstractC8957w.m12072m(C3808e.class, c3808e);
    }

    /* JADX INFO: renamed from: o */
    public static C8901K m5779o(C3808e c3808e) {
        C8901K<String, C3810g> c8901k = c3808e.preferences_;
        if (!c8901k.f31074a) {
            c3808e.preferences_ = c8901k.m11740c();
        }
        return c3808e.preferences_;
    }

    /* JADX INFO: renamed from: q */
    public static a m5780q() {
        return (a) ((AbstractC8957w.a) DEFAULT_INSTANCE.mo5782f(AbstractC8957w.f.NEW_BUILDER));
    }

    /* JADX INFO: renamed from: r */
    public static C3808e m5781r(FileInputStream fileInputStream) throws IOException {
        C3808e c3808e = DEFAULT_INSTANCE;
        AbstractC8932i.b bVar = new AbstractC8932i.b(fileInputStream);
        C8944o c8944oM12003a = C8944o.m12003a();
        C3808e c3808eM12075l = c3808e.m12075l();
        try {
            C8921c0 c8921c0 = C8921c0.f31102c;
            c8921c0.getClass();
            InterfaceC8927f0 interfaceC8927f0M11808a = c8921c0.m11808a(c3808eM12075l.getClass());
            C8934j c8934j = bVar.f31131d;
            if (c8934j == null) {
                c8934j = new C8934j(bVar);
            }
            interfaceC8927f0M11808a.mo11782f(c3808eM12075l, c8934j, c8944oM12003a);
            interfaceC8927f0M11808a.mo11778b(c3808eM12075l);
            if (AbstractC8957w.m12071i(c3808eM12075l, true)) {
                return c3808eM12075l;
            }
            throw new C8960z(new C8937k0().getMessage());
        } catch (C8937k0 e10) {
            throw new C8960z(e10.getMessage());
        } catch (C8960z e11) {
            if (e11.f31226a) {
                throw new C8960z(e11.getMessage(), e11);
            }
            throw e11;
        } catch (IOException e12) {
            if (e12.getCause() instanceof C8960z) {
                throw ((C8960z) e12.getCause());
            }
            throw new C8960z(e12.getMessage(), e12);
        } catch (RuntimeException e13) {
            if (e13.getCause() instanceof C8960z) {
                throw ((C8960z) e13.getCause());
            }
            throw e13;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8957w
    /* JADX INFO: renamed from: f */
    public final Object mo5782f(AbstractC8957w.f fVar) {
        InterfaceC8915Z bVar;
        switch (C3807d.f12825a[fVar.ordinal()]) {
            case 1:
                return new C3808e();
            case 2:
                return new a();
            case 3:
                return new C8925e0(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", b.f12826a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC8915Z<C3808e> interfaceC8915Z = PARSER;
                if (interfaceC8915Z != null) {
                    return interfaceC8915Z;
                }
                synchronized (C3808e.class) {
                    try {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new AbstractC8957w.b();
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

    /* JADX INFO: renamed from: p */
    public final Map<String, C3810g> m5783p() {
        return Collections.unmodifiableMap(this.preferences_);
    }
}
