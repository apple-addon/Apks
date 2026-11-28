package N2;

import androidx.datastore.preferences.protobuf.AbstractC2836i;
import androidx.datastore.preferences.protobuf.AbstractC2849w;
import androidx.datastore.preferences.protobuf.C2837j;
import androidx.datastore.preferences.protobuf.C2842o;
import androidx.datastore.preferences.protobuf.C2852z;
import androidx.datastore.preferences.protobuf.J;
import androidx.datastore.preferences.protobuf.K;
import androidx.datastore.preferences.protobuf.S;
import androidx.datastore.preferences.protobuf.Z;
import androidx.datastore.preferences.protobuf.c0;
import androidx.datastore.preferences.protobuf.e0;
import androidx.datastore.preferences.protobuf.f0;
import androidx.datastore.preferences.protobuf.k0;
import androidx.datastore.preferences.protobuf.q0;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends AbstractC2849w<e, a> implements S {
    private static final e DEFAULT_INSTANCE;
    private static volatile Z<e> PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private K<String, g> preferences_ = K.f30619b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC2849w.a<e, a> implements S {
        public a() {
            super(e.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final J<String, g> f12672a = new J<>(q0.STRING, q0.MESSAGE, g.y());
    }

    static {
        e eVar = new e();
        DEFAULT_INSTANCE = eVar;
        AbstractC2849w.m(e.class, eVar);
    }

    public static K o(e eVar) {
        K<String, g> k10 = eVar.preferences_;
        if (!k10.f30620a) {
            eVar.preferences_ = k10.c();
        }
        return eVar.preferences_;
    }

    public static a q() {
        return (a) ((AbstractC2849w.a) DEFAULT_INSTANCE.f(AbstractC2849w.f.NEW_BUILDER));
    }

    public static e r(FileInputStream fileInputStream) throws IOException {
        e eVar = DEFAULT_INSTANCE;
        AbstractC2836i.b bVar = new AbstractC2836i.b(fileInputStream);
        C2842o c2842oA = C2842o.a();
        e eVarL = eVar.l();
        try {
            c0 c0Var = c0.f30647c;
            c0Var.getClass();
            f0 f0VarA = c0Var.a(eVarL.getClass());
            C2837j c2837j = bVar.f30676d;
            if (c2837j == null) {
                c2837j = new C2837j(bVar);
            }
            f0VarA.f(eVarL, c2837j, c2842oA);
            f0VarA.b(eVarL);
            if (AbstractC2849w.i(eVarL, true)) {
                return eVarL;
            }
            throw new C2852z(new k0().getMessage());
        } catch (k0 e10) {
            throw new C2852z(e10.getMessage());
        } catch (C2852z e11) {
            if (e11.f30770a) {
                throw new C2852z(e11.getMessage(), e11);
            }
            throw e11;
        } catch (IOException e12) {
            if (e12.getCause() instanceof C2852z) {
                throw ((C2852z) e12.getCause());
            }
            throw new C2852z(e12.getMessage(), e12);
        } catch (RuntimeException e13) {
            if (e13.getCause() instanceof C2852z) {
                throw ((C2852z) e13.getCause());
            }
            throw e13;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2849w
    public final Object f(AbstractC2849w.f fVar) {
        Z bVar;
        switch (d.f12671a[fVar.ordinal()]) {
            case 1:
                return new e();
            case 2:
                return new a();
            case 3:
                return new e0(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", b.f12672a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Z<e> z10 = PARSER;
                if (z10 != null) {
                    return z10;
                }
                synchronized (e.class) {
                    try {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new AbstractC2849w.b();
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

    public final Map<String, g> p() {
        return Collections.unmodifiableMap(this.preferences_);
    }
}
