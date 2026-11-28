package p478xd;

import Bd.h;
import Bd.s;
import java.io.File;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.URI;
import java.net.URL;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Currency;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
import p082de.AbstractC4927f;
import p164hd.InterfaceC5015i;
import p164hd.p;
import p303od.g;
import p303od.i;
import p303od.k;
import p303od.l;
import p303od.u;
import p303od.w;
import p323pd.e;
import p422ud.C6303a;
import p422ud.n;
import p426uj.AbstractC6315g;
import p440vd.c;
import p440vd.d;
import p518zd.A;
import p518zd.B;
import p518zd.C;
import p518zd.C7064e;
import p518zd.C7067h;
import p518zd.C7068i;
import p518zd.C7070k;
import p518zd.C7074o;
import p518zd.C7077s;
import p518zd.C7079u;
import p518zd.C7080v;
import p518zd.C7083y;
import p518zd.C7084z;
import p518zd.D;
import p518zd.H;
import p518zd.I;
import p518zd.J;
import p518zd.M;
import p518zd.N;
import p518zd.O;
import p518zd.P;
import p518zd.U;
import p518zd.V;
import p518zd.X;
import p518zd.Y;
import p518zd.Z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class b extends AbstractC6315g implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap<String, l<?>> f83782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap<String, Class<? extends l<?>>> f83783b;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f83784a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f83785b;

        static {
            int[] iArr = new int[p.a.values().length];
            f83785b = iArr;
            try {
                iArr[p.a.NON_DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f83785b[p.a.NON_ABSENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f83785b[p.a.NON_EMPTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f83785b[p.a.CUSTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f83785b[p.a.NON_NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f83785b[p.a.USE_DEFAULTS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr2 = new int[InterfaceC5015i.c.values().length];
            f83784a = iArr2;
            try {
                iArr2[InterfaceC5015i.c.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f83784a[InterfaceC5015i.c.OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f83784a[InterfaceC5015i.c.ARRAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    static {
        HashMap<String, Class<? extends l<?>>> map = new HashMap<>();
        HashMap<String, l<?>> map2 = new HashMap<>();
        map2.put(String.class.getName(), new V(String.class));
        X x10 = X.f87389c;
        map2.put(StringBuffer.class.getName(), x10);
        map2.put(StringBuilder.class.getName(), x10);
        map2.put(Character.class.getName(), x10);
        map2.put(Character.TYPE.getName(), x10);
        map2.put(Integer.class.getName(), new B(Integer.class));
        Class cls = Integer.TYPE;
        map2.put(cls.getName(), new B(cls));
        map2.put(Long.class.getName(), new C(Long.class));
        Class cls2 = Long.TYPE;
        map2.put(cls2.getName(), new C(cls2));
        String name = Byte.class.getName();
        A a10 = A.f87361c;
        map2.put(name, a10);
        map2.put(Byte.TYPE.getName(), a10);
        String name2 = Short.class.getName();
        D d10 = D.f87362c;
        map2.put(name2, d10);
        map2.put(Short.TYPE.getName(), d10);
        map2.put(Double.class.getName(), new C7083y(Double.class));
        Class cls3 = Double.TYPE;
        map2.put(cls3.getName(), new C7083y(cls3));
        String name3 = Float.class.getName();
        C7084z c7084z = C7084z.f87444c;
        map2.put(name3, c7084z);
        map2.put(Float.TYPE.getName(), c7084z);
        map2.put(Boolean.TYPE.getName(), new C7064e(true));
        map2.put(Boolean.class.getName(), new C7064e(false));
        map2.put(BigInteger.class.getName(), new C7080v(BigInteger.class));
        map2.put(BigDecimal.class.getName(), new C7080v(BigDecimal.class));
        map2.put(Calendar.class.getName(), C7067h.f87411f);
        String name4 = Date.class.getName();
        C7070k c7070k = C7070k.f87412f;
        map2.put(name4, c7070k);
        HashMap map3 = new HashMap();
        map3.put(URL.class, new X(0, URL.class));
        map3.put(URI.class, new X(0, URI.class));
        map3.put(Currency.class, new X(0, Currency.class));
        map3.put(UUID.class, new Z(UUID.class));
        map3.put(Pattern.class, new X(0, Pattern.class));
        map3.put(Locale.class, new X(0, Locale.class));
        map3.put(AtomicBoolean.class, N.class);
        map3.put(AtomicInteger.class, O.class);
        map3.put(AtomicLong.class, P.class);
        map3.put(File.class, C7074o.class);
        map3.put(Class.class, C7068i.class);
        C7079u c7079u = C7079u.f87440c;
        map3.put(Void.class, c7079u);
        map3.put(Void.TYPE, c7079u);
        try {
            map3.put(Timestamp.class, c7070k);
            map3.put(java.sql.Date.class, I.class);
            map3.put(Time.class, J.class);
        } catch (NoClassDefFoundError unused) {
        }
        for (Map.Entry entry : map3.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof l) {
                map2.put(((Class) entry.getKey()).getName(), (l) value);
            } else {
                map.put(((Class) entry.getKey()).getName(), (Class) value);
            }
        }
        map.put(s.class.getName(), Y.class);
        f83782a = map2;
        f83783b = map;
    }

    public static p.b d(w wVar, n nVar, g gVar, Class cls) throws i {
        p.b bVarY;
        u uVar = wVar.f67407a;
        p.b bVarA = uVar.f74290h.f74276a;
        p303od.a aVar = nVar.f76801d;
        if (aVar != null && (bVarY = aVar.y(nVar.f76802e)) != null) {
            bVarA = bVarA == null ? bVarY : bVarA.a(bVarY);
        }
        uVar.h(cls).getClass();
        uVar.h(gVar.f67370b).getClass();
        return bVarA;
    }

    public static U f(w wVar, g gVar, n nVar) throws i {
        if (k.class.isAssignableFrom(gVar.f67370b)) {
            return H.f87377c;
        }
        p422ud.g gVarC = nVar.c();
        if (gVarC == null) {
            return null;
        }
        u uVar = wVar.f67407a;
        uVar.getClass();
        if (uVar.g(p303od.n.CAN_OVERRIDE_ACCESS_MODIFIERS)) {
            Bd.g.c(gVarC.j1(), uVar.g(p303od.n.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
        }
        return new C7077s(gVarC, g(wVar, gVarC));
    }

    public static l g(w wVar, AbstractC4927f abstractC4927f) throws i {
        u uVar = wVar.f67407a;
        Object objI = uVar.c().I(abstractC4927f);
        if (objI == null) {
            return null;
        }
        l<Object> lVarX = wVar.x(abstractC4927f, objI);
        Object objE = uVar.c().E(abstractC4927f);
        h hVarB = objE != null ? wVar.b(objE) : null;
        if (hVarB == null) {
            return lVarX;
        }
        wVar.o();
        return new M(hVarB, hVarB.a(), lVarX);
    }

    public static boolean h(u uVar, n nVar) {
        e.b bVarH = uVar.c().H(nVar.f76802e);
        if (bVarH == null || bVarH == e.b.DEFAULT_TYPING) {
            return uVar.g(p303od.n.USE_STATIC_TYPING);
        }
        return bVarH == e.b.STATIC;
    }

    public final d e(u uVar, g gVar) {
        ArrayList arrayList;
        n nVarF = uVar.f(uVar.b(gVar.f67370b));
        p303od.a aVarC = uVar.c();
        C6303a c6303a = nVarF.f76802e;
        c cVarM = aVarC.M(gVar, uVar, c6303a);
        if (cVarM == null) {
            uVar.f74283b.getClass();
            arrayList = null;
            cVarM = null;
        } else {
            uVar.f74287e.getClass();
            p303od.a aVarC2 = uVar.c();
            HashMap map = new HashMap();
            p459wd.h.d(c6303a, new p440vd.a(c6303a.f76737c, null), uVar, aVarC2, map);
            arrayList = new ArrayList(map.values());
        }
        if (cVarM == null) {
            return null;
        }
        return cVarM.a(uVar, gVar, arrayList);
    }
}
