package D0;

import Ki.C1633f;
import N5.b0;
import Re.Q;
import com.google.android.gms.internal.measurement.C4609h0;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.L4;
import com.google.crypto.tink.shaded.protobuf.AbstractC4857h;
import fk.AbstractC4957b;
import java.lang.reflect.Method;
import kotlin.jvm.internal.G;
import p503yi.o0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n implements Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2491a;

    public /* synthetic */ n(int i10) {
        this.f2491a = i10;
    }

    public static final String b(Method method) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(method.getName());
        Class<?>[] parameterTypes = method.getParameterTypes();
        kotlin.jvm.internal.l.f(parameterTypes, "getParameterTypes(...)");
        sb2.append(p042bi.n.b0(parameterTypes, "", "(", ")", o0.f85774a, 24));
        Class<?> returnType = method.getReturnType();
        kotlin.jvm.internal.l.f(returnType, "getReturnType(...)");
        sb2.append(C1633f.b(returnType));
        return sb2.toString();
    }

    public static String c(AbstractC4857h abstractC4857h) {
        StringBuilder sb2 = new StringBuilder(abstractC4857h.size());
        for (int i10 = 0; i10 < abstractC4857h.size(); i10++) {
            byte bD = abstractC4857h.d(i10);
            if (bD == 34) {
                sb2.append("\\\"");
            } else if (bD == 39) {
                sb2.append("\\'");
            } else if (bD != 92) {
                switch (bD) {
                    case 7:
                        sb2.append("\\a");
                        break;
                    case 8:
                        sb2.append("\\b");
                        break;
                    case 9:
                        sb2.append("\\t");
                        break;
                    case 10:
                        sb2.append("\\n");
                        break;
                    case 11:
                        sb2.append("\\v");
                        break;
                    case 12:
                        sb2.append("\\f");
                        break;
                    case 13:
                        sb2.append("\\r");
                        break;
                    default:
                        if (bD < 32 || bD > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((bD >>> 6) & 3) + 48));
                            sb2.append((char) (((bD >>> 3) & 7) + 48));
                            sb2.append((char) ((bD & 7) + 48));
                        } else {
                            sb2.append((char) bD);
                        }
                        break;
                }
            } else {
                sb2.append("\\\\");
            }
        }
        return sb2.toString();
    }

    public static final p044bk.b d(AbstractC4957b abstractC4957b, ek.a aVar, String str) {
        kotlin.jvm.internal.l.g(abstractC4957b, "<this>");
        p044bk.b bVarA = abstractC4957b.a(aVar, str);
        if (bVarA != null) {
            return bVarA;
        }
        C4609h0.i(str, abstractC4957b.c());
        throw null;
    }

    public static final p044bk.j e(AbstractC4957b abstractC4957b, ek.d encoder, Object value) {
        kotlin.jvm.internal.l.g(abstractC4957b, "<this>");
        kotlin.jvm.internal.l.g(encoder, "encoder");
        kotlin.jvm.internal.l.g(value, "value");
        p044bk.j jVarB = abstractC4957b.b(encoder, value);
        if (jVarB != null) {
            return jVarB;
        }
        p445vi.d dVarB = G.f62970a.b(value.getClass());
        p445vi.d baseClass = abstractC4957b.c();
        kotlin.jvm.internal.l.g(baseClass, "baseClass");
        String strI = dVarB.i();
        if (strI == null) {
            strI = String.valueOf(dVarB);
        }
        C4609h0.i(strI, baseClass);
        throw null;
    }

    public static final long f(p295o5.a aVar) throws Exception {
        if (g(aVar) == 0) {
            return -1L;
        }
        p295o5.c cVarJ0 = aVar.J0("SELECT last_insert_rowid()");
        try {
            cVarJ0.H0();
            long jN0 = cVarJ0.n0(0);
            cVarJ0.close();
            return jN0;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                b0.b(cVarJ0, th2);
                throw th3;
            }
        }
    }

    public static final int g(p295o5.a connection) throws Exception {
        kotlin.jvm.internal.l.g(connection, "connection");
        p295o5.c cVarJ0 = connection.J0("SELECT changes()");
        try {
            cVarJ0.H0();
            int iN0 = (int) cVarJ0.n0(0);
            cVarJ0.close();
            return iN0;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                b0.b(cVarJ0, th2);
                throw th3;
            }
        }
    }

    public static final int h(int i10, int i11) {
        return (i10 >> i11) & 31;
    }

    @Override // Re.Q
    public Object a() {
        switch (this.f2491a) {
            case 2:
                return ((L4) I4.f53457b.get()).F();
            default:
                return Boolean.valueOf(((L4) I4.f53457b.get()).d0());
        }
    }
}
