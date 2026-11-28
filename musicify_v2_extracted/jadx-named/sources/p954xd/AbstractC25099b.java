package p954xd;

import de.AbstractC18125f;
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
import p035Bd.C0358g;
import p035Bd.C0370s;
import p035Bd.InterfaceC0359h;
import p674hd.InterfaceC18939i;
import p674hd.InterfaceC18946p;
import p798od.AbstractC21183a;
import p798od.AbstractC21189g;
import p798od.AbstractC21194l;
import p798od.AbstractC21205w;
import p798od.C21191i;
import p798od.C21203u;
import p798od.EnumC21196n;
import p798od.InterfaceC21193k;
import p818pd.InterfaceC21629e;
import p898ud.AbstractC23492g;
import p898ud.C23486a;
import p898ud.C23499n;
import p903uj.AbstractC23577g;
import p915vd.AbstractC23742d;
import p915vd.C23739a;
import p915vd.InterfaceC23741c;
import p933wd.C24685h;
import p996zd.AbstractC25813U;
import p996zd.C25794A;
import p996zd.C25795B;
import p996zd.C25796C;
import p996zd.C25797D;
import p996zd.C25801H;
import p996zd.C25802I;
import p996zd.C25803J;
import p996zd.C25806M;
import p996zd.C25807N;
import p996zd.C25808O;
import p996zd.C25809P;
import p996zd.C25814V;
import p996zd.C25816X;
import p996zd.C25817Y;
import p996zd.C25818Z;
import p996zd.C25823e;
import p996zd.C25826h;
import p996zd.C25827i;
import p996zd.C25829k;
import p996zd.C25833o;
import p996zd.C25837s;
import p996zd.C25839u;
import p996zd.C25840v;
import p996zd.C25843y;
import p996zd.C25844z;

/* JADX INFO: renamed from: xd.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC25099b extends AbstractC23577g implements Serializable {

    /* JADX INFO: renamed from: a */
    public static final HashMap<String, AbstractC21194l<?>> f85637a;

    /* JADX INFO: renamed from: b */
    public static final HashMap<String, Class<? extends AbstractC21194l<?>>> f85638b;

    /* JADX INFO: renamed from: xd.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f85639a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f85640b;

        static {
            int[] iArr = new int[InterfaceC18946p.a.values().length];
            f85640b = iArr;
            try {
                iArr[InterfaceC18946p.a.NON_DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f85640b[InterfaceC18946p.a.NON_ABSENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f85640b[InterfaceC18946p.a.NON_EMPTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f85640b[InterfaceC18946p.a.CUSTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f85640b[InterfaceC18946p.a.NON_NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f85640b[InterfaceC18946p.a.USE_DEFAULTS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr2 = new int[InterfaceC18939i.c.values().length];
            f85639a = iArr2;
            try {
                iArr2[InterfaceC18939i.c.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f85639a[InterfaceC18939i.c.OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f85639a[InterfaceC18939i.c.ARRAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    static {
        HashMap<String, Class<? extends AbstractC21194l<?>>> map = new HashMap<>();
        HashMap<String, AbstractC21194l<?>> map2 = new HashMap<>();
        map2.put(String.class.getName(), new C25814V(String.class));
        C25816X c25816x = C25816X.f89336c;
        map2.put(StringBuffer.class.getName(), c25816x);
        map2.put(StringBuilder.class.getName(), c25816x);
        map2.put(Character.class.getName(), c25816x);
        map2.put(Character.TYPE.getName(), c25816x);
        map2.put(Integer.class.getName(), new C25795B(Integer.class));
        Class cls = Integer.TYPE;
        map2.put(cls.getName(), new C25795B(cls));
        map2.put(Long.class.getName(), new C25796C(Long.class));
        Class cls2 = Long.TYPE;
        map2.put(cls2.getName(), new C25796C(cls2));
        String name = Byte.class.getName();
        C25794A c25794a = C25794A.f89307c;
        map2.put(name, c25794a);
        map2.put(Byte.TYPE.getName(), c25794a);
        String name2 = Short.class.getName();
        C25797D c25797d = C25797D.f89308c;
        map2.put(name2, c25797d);
        map2.put(Short.TYPE.getName(), c25797d);
        map2.put(Double.class.getName(), new C25843y(Double.class));
        Class cls3 = Double.TYPE;
        map2.put(cls3.getName(), new C25843y(cls3));
        String name3 = Float.class.getName();
        C25844z c25844z = C25844z.f89393c;
        map2.put(name3, c25844z);
        map2.put(Float.TYPE.getName(), c25844z);
        map2.put(Boolean.TYPE.getName(), new C25823e(true));
        map2.put(Boolean.class.getName(), new C25823e(false));
        map2.put(BigInteger.class.getName(), new C25840v(BigInteger.class));
        map2.put(BigDecimal.class.getName(), new C25840v(BigDecimal.class));
        map2.put(Calendar.class.getName(), C25826h.f89359f);
        String name4 = Date.class.getName();
        C25829k c25829k = C25829k.f89360f;
        map2.put(name4, c25829k);
        HashMap map3 = new HashMap();
        map3.put(URL.class, new C25816X(0, URL.class));
        map3.put(URI.class, new C25816X(0, URI.class));
        map3.put(Currency.class, new C25816X(0, Currency.class));
        map3.put(UUID.class, new C25818Z(UUID.class));
        map3.put(Pattern.class, new C25816X(0, Pattern.class));
        map3.put(Locale.class, new C25816X(0, Locale.class));
        map3.put(AtomicBoolean.class, C25807N.class);
        map3.put(AtomicInteger.class, C25808O.class);
        map3.put(AtomicLong.class, C25809P.class);
        map3.put(File.class, C25833o.class);
        map3.put(Class.class, C25827i.class);
        C25839u c25839u = C25839u.f89389c;
        map3.put(Void.class, c25839u);
        map3.put(Void.TYPE, c25839u);
        try {
            map3.put(Timestamp.class, c25829k);
            map3.put(java.sql.Date.class, C25802I.class);
            map3.put(Time.class, C25803J.class);
        } catch (NoClassDefFoundError unused) {
        }
        for (Map.Entry entry : map3.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof AbstractC21194l) {
                map2.put(((Class) entry.getKey()).getName(), (AbstractC21194l) value);
            } else {
                map.put(((Class) entry.getKey()).getName(), (Class) value);
            }
        }
        map.put(C0370s.class.getName(), C25817Y.class);
        f85637a = map2;
        f85638b = map;
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC18946p.b m31192d(AbstractC21205w abstractC21205w, C23499n c23499n, AbstractC21189g abstractC21189g, Class cls) throws C21191i {
        InterfaceC18946p.b bVarMo27929y;
        C21203u c21203u = abstractC21205w.f69085a;
        InterfaceC18946p.b bVarM25145a = c21203u.f76003h.f75988a;
        AbstractC21183a abstractC21183a = c23499n.f78553d;
        if (abstractC21183a != null && (bVarMo27929y = abstractC21183a.mo27929y(c23499n.f78554e)) != null) {
            bVarM25145a = bVarM25145a == null ? bVarMo27929y : bVarM25145a.m25145a(bVarMo27929y);
        }
        c21203u.m29126h(cls).getClass();
        c21203u.m29126h(abstractC21189g.f69047b).getClass();
        return bVarM25145a;
    }

    /* JADX INFO: renamed from: f */
    public static AbstractC25813U m31193f(AbstractC21205w abstractC21205w, AbstractC21189g abstractC21189g, C23499n c23499n) throws C21191i {
        if (InterfaceC21193k.class.isAssignableFrom(abstractC21189g.f69047b)) {
            return C25801H.f89324c;
        }
        AbstractC23492g abstractC23492gM29783c = c23499n.m29783c();
        if (abstractC23492gM29783c == null) {
            return null;
        }
        C21203u c21203u = abstractC21205w.f69085a;
        c21203u.getClass();
        if (c21203u.m29125g(EnumC21196n.CAN_OVERRIDE_ACCESS_MODIFIERS)) {
            C0358g.m579c(abstractC23492gM29783c.mo29752j1(), c21203u.m29125g(EnumC21196n.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
        }
        return new C25837s(abstractC23492gM29783c, m31194g(abstractC21205w, abstractC23492gM29783c));
    }

    /* JADX INFO: renamed from: g */
    public static AbstractC21194l m31194g(AbstractC21205w abstractC21205w, AbstractC18125f abstractC18125f) throws C21191i {
        C21203u c21203u = abstractC21205w.f69085a;
        Object objMo27885I = c21203u.m29121c().mo27885I(abstractC18125f);
        if (objMo27885I == null) {
            return null;
        }
        AbstractC21194l<Object> abstractC21194lMo27984x = abstractC21205w.mo27984x(abstractC18125f, objMo27885I);
        Object objMo27881E = c21203u.m29121c().mo27881E(abstractC18125f);
        InterfaceC0359h interfaceC0359hM27935b = objMo27881E != null ? abstractC21205w.m27935b(objMo27881E) : null;
        if (interfaceC0359hM27935b == null) {
            return abstractC21194lMo27984x;
        }
        abstractC21205w.m27975o();
        return new C25806M(interfaceC0359hM27935b, interfaceC0359hM27935b.m596a(), abstractC21194lMo27984x);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m31195h(C21203u c21203u, C23499n c23499n) {
        InterfaceC21629e.b bVarMo27884H = c21203u.m29121c().mo27884H(c23499n.f78554e);
        if (bVarMo27884H == null || bVarMo27884H == InterfaceC21629e.b.DEFAULT_TYPING) {
            return c21203u.m29125g(EnumC21196n.USE_STATIC_TYPING);
        }
        return bVarMo27884H == InterfaceC21629e.b.STATIC;
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC23742d m31196e(C21203u c21203u, AbstractC21189g abstractC21189g) {
        ArrayList arrayList;
        C23499n c23499nM29124f = c21203u.m29124f(c21203u.m29120b(abstractC21189g.f69047b));
        AbstractC21183a abstractC21183aM29121c = c21203u.m29121c();
        C23486a c23486a = c23499nM29124f.f78554e;
        InterfaceC23741c interfaceC23741cMo27889M = abstractC21183aM29121c.mo27889M(abstractC21189g, c21203u, c23486a);
        if (interfaceC23741cMo27889M == null) {
            c21203u.f75995b.getClass();
            arrayList = null;
            interfaceC23741cMo27889M = null;
        } else {
            c21203u.f76000e.getClass();
            AbstractC21183a abstractC21183aM29121c2 = c21203u.m29121c();
            HashMap map = new HashMap();
            C24685h.m30692d(c23486a, new C23739a(c23486a.f78488c, null), c21203u, abstractC21183aM29121c2, map);
            arrayList = new ArrayList(map.values());
        }
        if (interfaceC23741cMo27889M == null) {
            return null;
        }
        return interfaceC23741cMo27889M.mo30089a(c21203u, abstractC21189g, arrayList);
    }
}
