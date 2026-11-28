package p066D0;

import bi.C10075n;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.C17167h0;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import com.google.crypto.tink.shaded.protobuf.AbstractC17746h;
import fk.AbstractC18539b;
import java.lang.reflect.Method;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p231Ki.C3361f;
import p279N5.C3874b0;
import p371Re.InterfaceC5193Q;
import p569bk.InterfaceC10090b;
import p569bk.InterfaceC10098j;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18341d;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p980yi.C25487o0;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: D0.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0744n implements InterfaceC5193Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2490a;

    public /* synthetic */ C0744n(int i10) {
        this.f2490a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static final String m1351b(Method method) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(method.getName());
        Class<?>[] parameterTypes = method.getParameterTypes();
        C19981l.m26524f(parameterTypes, "getParameterTypes(...)");
        sb2.append(C10075n.m14368b0(parameterTypes, "", "(", ")", C25487o0.f87677a, 24));
        Class<?> returnType = method.getReturnType();
        C19981l.m26524f(returnType, "getReturnType(...)");
        sb2.append(C3361f.m5236b(returnType));
        return sb2.toString();
    }

    /* JADX INFO: renamed from: c */
    public static String m1352c(AbstractC17746h abstractC17746h) {
        StringBuilder sb2 = new StringBuilder(abstractC17746h.size());
        for (int i10 = 0; i10 < abstractC17746h.size(); i10++) {
            byte bMo22797d = abstractC17746h.mo22797d(i10);
            if (bMo22797d == 34) {
                sb2.append("\\\"");
            } else if (bMo22797d == 39) {
                sb2.append("\\'");
            } else if (bMo22797d != 92) {
                switch (bMo22797d) {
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
                        if (bMo22797d < 32 || bMo22797d > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((bMo22797d >>> 6) & 3) + 48));
                            sb2.append((char) (((bMo22797d >>> 3) & 7) + 48));
                            sb2.append((char) ((bMo22797d & 7) + 48));
                        } else {
                            sb2.append((char) bMo22797d);
                        }
                        break;
                }
            } else {
                sb2.append("\\\\");
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: d */
    public static final InterfaceC10090b m1353d(AbstractC18539b abstractC18539b, InterfaceC18338a interfaceC18338a, String str) {
        C19981l.m26525g(abstractC18539b, "<this>");
        InterfaceC10090b interfaceC10090bMo14488a = abstractC18539b.mo14488a(interfaceC18338a, str);
        if (interfaceC10090bMo14488a != null) {
            return interfaceC10090bMo14488a;
        }
        C17167h0.m21481i(str, abstractC18539b.mo14487c());
        throw null;
    }

    /* JADX INFO: renamed from: e */
    public static final InterfaceC10098j m1354e(AbstractC18539b abstractC18539b, InterfaceC18341d encoder, Object value) {
        C19981l.m26525g(abstractC18539b, "<this>");
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        InterfaceC10098j interfaceC10098jMo14489b = abstractC18539b.mo14489b(encoder, value);
        if (interfaceC10098jMo14489b != null) {
            return interfaceC10098jMo14489b;
        }
        InterfaceC23815d interfaceC23815dMo26494b = C19965G.f64588a.mo26494b(value.getClass());
        InterfaceC23815d baseClass = abstractC18539b.mo14487c();
        C19981l.m26525g(baseClass, "baseClass");
        String strMo26515i = interfaceC23815dMo26494b.mo26515i();
        if (strMo26515i == null) {
            strMo26515i = String.valueOf(interfaceC23815dMo26494b);
        }
        C17167h0.m21481i(strMo26515i, baseClass);
        throw null;
    }

    /* JADX INFO: renamed from: f */
    public static final long m1355f(InterfaceC21050a interfaceC21050a) throws Exception {
        if (m1356g(interfaceC21050a) == 0) {
            return -1L;
        }
        InterfaceC21052c interfaceC21052cMo24558J0 = interfaceC21050a.mo24558J0("SELECT last_insert_rowid()");
        try {
            interfaceC21052cMo24558J0.mo13839H0();
            long jMo13845n0 = interfaceC21052cMo24558J0.mo13845n0(0);
            interfaceC21052cMo24558J0.close();
            return jMo13845n0;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C3874b0.m5957b(interfaceC21052cMo24558J0, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static final int m1356g(InterfaceC21050a connection) throws Exception {
        C19981l.m26525g(connection, "connection");
        InterfaceC21052c interfaceC21052cMo24558J0 = connection.mo24558J0("SELECT changes()");
        try {
            interfaceC21052cMo24558J0.mo13839H0();
            int iMo13845n0 = (int) interfaceC21052cMo24558J0.mo13845n0(0);
            interfaceC21052cMo24558J0.close();
            return iMo13845n0;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C3874b0.m5957b(interfaceC21052cMo24558J0, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static final int m1357h(int i10, int i11) {
        return (i10 >> i11) & 31;
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f2490a) {
            case 2:
                return ((InterfaceC17012L4) C16991I4.f54898b.get()).mo20892F();
            default:
                return Boolean.valueOf(((InterfaceC17012L4) C16991I4.f54898b.get()).mo20920d0());
        }
    }
}
