package O2;

import K2.C1574b;
import K2.d0;
import K2.o0;
import androidx.datastore.preferences.protobuf.AbstractC2835h;
import androidx.datastore.preferences.protobuf.AbstractC2838k;
import androidx.datastore.preferences.protobuf.C2851y;
import androidx.datastore.preferences.protobuf.C2852z;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p020ai.n;
import p042bi.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g implements d0<e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f14423a = new g();

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14424a;

        static {
            int[] iArr = new int[N2.g.b.values().length];
            try {
                iArr[N2.g.b.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[N2.g.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[N2.g.b.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[N2.g.b.INTEGER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[N2.g.b.LONG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[N2.g.b.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[N2.g.b.STRING_SET.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[N2.g.b.BYTES.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[N2.g.b.VALUE_NOT_SET.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f14424a = iArr;
        }
    }

    @Override // K2.d0
    public final Unit a(Object obj, o0 o0Var) throws IOException {
        N2.g gVarC;
        Map<e.a<?>, Object> mapA = ((e) obj).a();
        N2.e.a aVarQ = N2.e.q();
        for (Map.Entry<e.a<?>, Object> entry : mapA.entrySet()) {
            e.a<?> key = entry.getKey();
            Object value = entry.getValue();
            String str = key.f14422a;
            if (value instanceof Boolean) {
                N2.g.a aVarG = N2.g.G();
                boolean zBooleanValue = ((Boolean) value).booleanValue();
                aVarG.f();
                N2.g.t((N2.g) aVarG.f30765b, zBooleanValue);
                gVarC = aVarG.c();
            } else if (value instanceof Float) {
                N2.g.a aVarG2 = N2.g.G();
                float fFloatValue = ((Number) value).floatValue();
                aVarG2.f();
                N2.g.u((N2.g) aVarG2.f30765b, fFloatValue);
                gVarC = aVarG2.c();
            } else if (value instanceof Double) {
                N2.g.a aVarG3 = N2.g.G();
                double dDoubleValue = ((Number) value).doubleValue();
                aVarG3.f();
                N2.g.q((N2.g) aVarG3.f30765b, dDoubleValue);
                gVarC = aVarG3.c();
            } else if (value instanceof Integer) {
                N2.g.a aVarG4 = N2.g.G();
                int iIntValue = ((Number) value).intValue();
                aVarG4.f();
                N2.g.v((N2.g) aVarG4.f30765b, iIntValue);
                gVarC = aVarG4.c();
            } else if (value instanceof Long) {
                N2.g.a aVarG5 = N2.g.G();
                long jLongValue = ((Number) value).longValue();
                aVarG5.f();
                N2.g.n((N2.g) aVarG5.f30765b, jLongValue);
                gVarC = aVarG5.c();
            } else if (value instanceof String) {
                N2.g.a aVarG6 = N2.g.G();
                aVarG6.f();
                N2.g.o((N2.g) aVarG6.f30765b, (String) value);
                gVarC = aVarG6.c();
            } else if (value instanceof Set) {
                N2.g.a aVarG7 = N2.g.G();
                N2.f.a aVarR = N2.f.r();
                l.e(value, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
                aVarR.f();
                N2.f.o((N2.f) aVarR.f30765b, (Set) value);
                aVarG7.f();
                N2.g.p((N2.g) aVarG7.f30765b, aVarR.c());
                gVarC = aVarG7.c();
            } else {
                if (!(value instanceof byte[])) {
                    throw new IllegalStateException("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                }
                N2.g.a aVarG8 = N2.g.G();
                byte[] bArr = (byte[]) value;
                AbstractC2835h.f fVar = AbstractC2835h.f30667b;
                AbstractC2835h.f fVarF = AbstractC2835h.f(bArr, 0, bArr.length);
                aVarG8.f();
                N2.g.r((N2.g) aVarG8.f30765b, fVarF);
                gVarC = aVarG8.c();
            }
            aVarQ.getClass();
            str.getClass();
            aVarQ.f();
            N2.e.o((N2.e) aVarQ.f30765b).put(str, gVarC);
        }
        N2.e eVarC = aVarQ.c();
        int iD = eVarC.d(null);
        Logger logger = AbstractC2838k.f30715b;
        if (iD > 4096) {
            iD = 4096;
        }
        AbstractC2838k.d dVar = new AbstractC2838k.d(o0Var, iD);
        eVarC.b(dVar);
        if (dVar.f30720f > 0) {
            dVar.M();
        }
        return Unit.f62964a;
    }

    @Override // K2.d0
    public final e b() {
        return f.a();
    }

    @Override // K2.d0
    public final Object c(FileInputStream fileInputStream) throws IOException {
        byte[] bArr;
        try {
            N2.e eVarR = N2.e.r(fileInputStream);
            O2.a aVar = new O2.a(false, 1);
            e.b[] pairs = (e.b[]) Arrays.copyOf(new e.b[0], 0);
            l.g(pairs, "pairs");
            aVar.f();
            if (pairs.length > 0) {
                pairs[0].getClass();
                aVar.i(null, null);
                throw null;
            }
            Map<String, N2.g> mapP = eVarR.p();
            l.f(mapP, "preferencesProto.preferencesMap");
            for (Map.Entry<String, N2.g> entry : mapP.entrySet()) {
                String name = entry.getKey();
                N2.g value = entry.getValue();
                l.f(name, "name");
                l.f(value, "value");
                N2.g.b bVarF = value.F();
                switch (bVarF == null ? -1 : a.f14424a[bVarF.ordinal()]) {
                    case -1:
                        throw new C1574b("Value case is null.", null);
                    case 0:
                    default:
                        throw new n();
                    case 1:
                        aVar.i(h.a(name), Boolean.valueOf(value.w()));
                        break;
                    case 2:
                        aVar.i(new e.a<>(name), Float.valueOf(value.A()));
                        break;
                    case 3:
                        aVar.i(new e.a<>(name), Double.valueOf(value.z()));
                        break;
                    case 4:
                        aVar.i(h.b(name), Integer.valueOf(value.B()));
                        break;
                    case 5:
                        aVar.i(h.c(name), Long.valueOf(value.C()));
                        break;
                    case 6:
                        e.a<String> aVarD = h.d(name);
                        String strD = value.D();
                        l.f(strD, "value.string");
                        aVar.i(aVarD, strD);
                        break;
                    case 7:
                        e.a<Set<String>> aVarE = h.e(name);
                        C2851y.c cVarQ = value.E().q();
                        l.f(cVarQ, "value.stringSet.stringsList");
                        aVar.i(aVarE, v.R0(cVarQ));
                        break;
                    case 8:
                        e.a<?> aVar2 = new e.a<>(name);
                        AbstractC2835h abstractC2835hX = value.x();
                        int size = abstractC2835hX.size();
                        if (size == 0) {
                            bArr = C2851y.f30769b;
                        } else {
                            byte[] bArr2 = new byte[size];
                            abstractC2835hX.g(size, bArr2);
                            bArr = bArr2;
                        }
                        l.f(bArr, "value.bytes.toByteArray()");
                        aVar.i(aVar2, bArr);
                        break;
                    case 9:
                        throw new C1574b("Value not set.", null);
                }
            }
            return aVar.e();
        } catch (C2852z e10) {
            throw new C1574b("Unable to parse preferences proto.", e10);
        }
    }
}
