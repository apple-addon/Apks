package p296O2;

import ai.C8537n;
import androidx.datastore.preferences.protobuf.AbstractC8930h;
import androidx.datastore.preferences.protobuf.AbstractC8936k;
import androidx.datastore.preferences.protobuf.C8959y;
import androidx.datastore.preferences.protobuf.C8960z;
import bi.C10083v;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p215K2.C3111b;
import p215K2.C3138o0;
import p215K2.InterfaceC3116d0;
import p276N2.C3808e;
import p276N2.C3809f;
import p276N2.C3810g;

/* JADX INFO: renamed from: O2.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4312g implements InterfaceC3116d0<AbstractC4310e> {

    /* JADX INFO: renamed from: a */
    public static final C4312g f14606a = new C4312g();

    /* JADX INFO: renamed from: O2.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f14607a;

        static {
            int[] iArr = new int[C3810g.b.values().length];
            try {
                iArr[C3810g.b.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C3810g.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C3810g.b.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C3810g.b.INTEGER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[C3810g.b.LONG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[C3810g.b.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[C3810g.b.STRING_SET.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[C3810g.b.BYTES.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[C3810g.b.VALUE_NOT_SET.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f14607a = iArr;
        }
    }

    @Override // p215K2.InterfaceC3116d0
    /* JADX INFO: renamed from: a */
    public final Unit mo4914a(Object obj, C3138o0 c3138o0) throws IOException {
        C3810g c3810gM12076c;
        Map<AbstractC4310e.a<?>, Object> mapMo6532a = ((AbstractC4310e) obj).mo6532a();
        C3808e.a aVarM5780q = C3808e.m5780q();
        for (Map.Entry<AbstractC4310e.a<?>, Object> entry : mapMo6532a.entrySet()) {
            AbstractC4310e.a<?> key = entry.getKey();
            Object value = entry.getValue();
            String str = key.f14605a;
            if (value instanceof Boolean) {
                C3810g.a aVarM5789G = C3810g.m5789G();
                boolean zBooleanValue = ((Boolean) value).booleanValue();
                aVarM5789G.m12078f();
                C3810g.m5796t((C3810g) aVarM5789G.f31221b, zBooleanValue);
                c3810gM12076c = aVarM5789G.m12076c();
            } else if (value instanceof Float) {
                C3810g.a aVarM5789G2 = C3810g.m5789G();
                float fFloatValue = ((Number) value).floatValue();
                aVarM5789G2.m12078f();
                C3810g.m5797u((C3810g) aVarM5789G2.f31221b, fFloatValue);
                c3810gM12076c = aVarM5789G2.m12076c();
            } else if (value instanceof Double) {
                C3810g.a aVarM5789G3 = C3810g.m5789G();
                double dDoubleValue = ((Number) value).doubleValue();
                aVarM5789G3.m12078f();
                C3810g.m5793q((C3810g) aVarM5789G3.f31221b, dDoubleValue);
                c3810gM12076c = aVarM5789G3.m12076c();
            } else if (value instanceof Integer) {
                C3810g.a aVarM5789G4 = C3810g.m5789G();
                int iIntValue = ((Number) value).intValue();
                aVarM5789G4.m12078f();
                C3810g.m5798v((C3810g) aVarM5789G4.f31221b, iIntValue);
                c3810gM12076c = aVarM5789G4.m12076c();
            } else if (value instanceof Long) {
                C3810g.a aVarM5789G5 = C3810g.m5789G();
                long jLongValue = ((Number) value).longValue();
                aVarM5789G5.m12078f();
                C3810g.m5790n((C3810g) aVarM5789G5.f31221b, jLongValue);
                c3810gM12076c = aVarM5789G5.m12076c();
            } else if (value instanceof String) {
                C3810g.a aVarM5789G6 = C3810g.m5789G();
                aVarM5789G6.m12078f();
                C3810g.m5791o((C3810g) aVarM5789G6.f31221b, (String) value);
                c3810gM12076c = aVarM5789G6.m12076c();
            } else if (value instanceof Set) {
                C3810g.a aVarM5789G7 = C3810g.m5789G();
                C3809f.a aVarM5787r = C3809f.m5787r();
                C19981l.m26523e(value, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
                aVarM5787r.m12078f();
                C3809f.m5785o((C3809f) aVarM5787r.f31221b, (Set) value);
                aVarM5789G7.m12078f();
                C3810g.m5792p((C3810g) aVarM5789G7.f31221b, aVarM5787r.m12076c());
                c3810gM12076c = aVarM5789G7.m12076c();
            } else {
                if (!(value instanceof byte[])) {
                    throw new IllegalStateException("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                }
                C3810g.a aVarM5789G8 = C3810g.m5789G();
                byte[] bArr = (byte[]) value;
                AbstractC8930h.f fVar = AbstractC8930h.f31122b;
                AbstractC8930h.f fVarM11846f = AbstractC8930h.m11846f(bArr, 0, bArr.length);
                aVarM5789G8.m12078f();
                C3810g.m5794r((C3810g) aVarM5789G8.f31221b, fVarM11846f);
                c3810gM12076c = aVarM5789G8.m12076c();
            }
            aVarM5780q.getClass();
            str.getClass();
            aVarM5780q.m12078f();
            C3808e.m5779o((C3808e) aVarM5780q.f31221b).put(str, c3810gM12076c);
        }
        C3808e c3808eM12076c = aVarM5780q.m12076c();
        int iMo11803d = c3808eM12076c.mo11803d(null);
        Logger logger = AbstractC8936k.f31171b;
        if (iMo11803d > 4096) {
            iMo11803d = 4096;
        }
        AbstractC8936k.d dVar = new AbstractC8936k.d(c3138o0, iMo11803d);
        c3808eM12076c.mo11752b(dVar);
        if (dVar.f31176f > 0) {
            dVar.m11973M();
        }
        return Unit.f64582a;
    }

    @Override // p215K2.InterfaceC3116d0
    /* JADX INFO: renamed from: b */
    public final AbstractC4310e mo4915b() {
        return C4311f.m6541a();
    }

    @Override // p215K2.InterfaceC3116d0
    /* JADX INFO: renamed from: c */
    public final Object mo4916c(FileInputStream fileInputStream) throws IOException {
        byte[] bArr;
        try {
            C3808e c3808eM5781r = C3808e.m5781r(fileInputStream);
            C4306a c4306a = new C4306a(false, 1);
            AbstractC4310e.b[] pairs = (AbstractC4310e.b[]) Arrays.copyOf(new AbstractC4310e.b[0], 0);
            C19981l.m26525g(pairs, "pairs");
            c4306a.m6535f();
            if (pairs.length > 0) {
                pairs[0].getClass();
                c4306a.m6538i(null, null);
                throw null;
            }
            Map<String, C3810g> mapM5783p = c3808eM5781r.m5783p();
            C19981l.m26524f(mapM5783p, "preferencesProto.preferencesMap");
            for (Map.Entry<String, C3810g> entry : mapM5783p.entrySet()) {
                String name = entry.getKey();
                C3810g value = entry.getValue();
                C19981l.m26524f(name, "name");
                C19981l.m26524f(value, "value");
                C3810g.b bVarM5805F = value.m5805F();
                switch (bVarM5805F == null ? -1 : a.f14607a[bVarM5805F.ordinal()]) {
                    case -1:
                        throw new C3111b("Value case is null.", null);
                    case 0:
                    default:
                        throw new C8537n();
                    case 1:
                        c4306a.m6538i(C4313h.m6542a(name), Boolean.valueOf(value.m5806w()));
                        break;
                    case 2:
                        c4306a.m6538i(new AbstractC4310e.a<>(name), Float.valueOf(value.m5800A()));
                        break;
                    case 3:
                        c4306a.m6538i(new AbstractC4310e.a<>(name), Double.valueOf(value.m5808z()));
                        break;
                    case 4:
                        c4306a.m6538i(C4313h.m6543b(name), Integer.valueOf(value.m5801B()));
                        break;
                    case 5:
                        c4306a.m6538i(C4313h.m6544c(name), Long.valueOf(value.m5802C()));
                        break;
                    case 6:
                        AbstractC4310e.a<String> aVarM6545d = C4313h.m6545d(name);
                        String strM5803D = value.m5803D();
                        C19981l.m26524f(strM5803D, "value.string");
                        c4306a.m6538i(aVarM6545d, strM5803D);
                        break;
                    case 7:
                        AbstractC4310e.a<Set<String>> aVarM6546e = C4313h.m6546e(name);
                        C8959y.c cVarM5788q = value.m5804E().m5788q();
                        C19981l.m26524f(cVarM5788q, "value.stringSet.stringsList");
                        c4306a.m6538i(aVarM6546e, C10083v.m14433R0(cVarM5788q));
                        break;
                    case 8:
                        AbstractC4310e.a<?> aVar = new AbstractC4310e.a<>(name);
                        AbstractC8930h abstractC8930hM5807x = value.m5807x();
                        int size = abstractC8930hM5807x.size();
                        if (size == 0) {
                            bArr = C8959y.f31225b;
                        } else {
                            byte[] bArr2 = new byte[size];
                            abstractC8930hM5807x.mo11848g(size, bArr2);
                            bArr = bArr2;
                        }
                        C19981l.m26524f(bArr, "value.bytes.toByteArray()");
                        c4306a.m6538i(aVar, bArr);
                        break;
                    case 9:
                        throw new C3111b("Value not set.", null);
                }
            }
            return c4306a.m6540e();
        } catch (C8960z e10) {
            throw new C3111b("Unable to parse preferences proto.", e10);
        }
    }
}
