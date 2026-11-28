package bg;

import com.google.crypto.tink.shaded.protobuf.C17760o;
import com.google.crypto.tink.shaded.protobuf.C17777z;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import p645fg.C18466b;
import p645fg.C18468d;
import p696ig.C19177C;
import p696ig.C19206t;
import p696ig.C19211y;
import p696ig.EnumC19183I;
import p696ig.EnumC19212z;

/* JADX INFO: renamed from: bg.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10028g {

    /* JADX INFO: renamed from: a */
    public final C19177C f36693a;

    public C10028g(C19177C c19177c) {
        this.f36693a = c19177c;
    }

    /* JADX INFO: renamed from: b */
    public static final C10028g m14277b(C18468d c18468d, C18466b c18466b) throws GeneralSecurityException, IOException {
        C19206t c19206tM25565u = C19206t.m25565u(c18468d.m24618a(), C17760o.m22927a());
        if (c19206tM25565u.m25566s().size() == 0) {
            throw new GeneralSecurityException("empty keyset");
        }
        try {
            C19177C c19177cM25408x = C19177C.m25408x(c18466b.mo14262b(c19206tM25565u.m25566s().m22804y(), new byte[0]), C17760o.m22927a());
            if (c19177cM25408x.m25410t() > 0) {
                return new C10028g(c19177cM25408x);
            }
            throw new GeneralSecurityException("empty keyset");
        } catch (C17777z unused) {
            throw new GeneralSecurityException("invalid keyset, corrupted key material");
        }
    }

    /* JADX INFO: renamed from: a */
    public final <P> P m14278a(Class<P> cls) throws GeneralSecurityException {
        byte[] bArrArray;
        InterfaceC10034m interfaceC10034m = (InterfaceC10034m) C10037p.f36709e.get(cls);
        Class clsMo14291b = interfaceC10034m == null ? null : interfaceC10034m.mo14291b();
        if (clsMo14291b == null) {
            throw new GeneralSecurityException("No wrapper found for ".concat(cls.getName()));
        }
        int i10 = C10038q.f36710a;
        C19177C c19177c = this.f36693a;
        int iM25412v = c19177c.m25412v();
        boolean z10 = true;
        int i11 = 0;
        boolean z11 = false;
        for (C19177C.c cVar : c19177c.m25411u()) {
            if (cVar.m25422x() == EnumC19212z.ENABLED) {
                if (!cVar.m25423y()) {
                    throw new GeneralSecurityException(String.format("key %d has no key data", Integer.valueOf(cVar.m25420v())));
                }
                if (cVar.m25421w() == EnumC19183I.UNKNOWN_PREFIX) {
                    throw new GeneralSecurityException(String.format("key %d has unknown prefix", Integer.valueOf(cVar.m25420v())));
                }
                if (cVar.m25422x() == EnumC19212z.UNKNOWN_STATUS) {
                    throw new GeneralSecurityException(String.format("key %d has unknown status", Integer.valueOf(cVar.m25420v())));
                }
                if (cVar.m25420v() == iM25412v) {
                    if (z11) {
                        throw new GeneralSecurityException("keyset contains multiple primary keys");
                    }
                    z11 = true;
                }
                if (cVar.m25419u().m25590u() != C19211y.c.ASYMMETRIC_PUBLIC) {
                    z10 = false;
                }
                i11++;
            }
        }
        if (i11 == 0) {
            throw new GeneralSecurityException("keyset must contain at least one ENABLED key");
        }
        if (!z11 && !z10) {
            throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
        }
        C10033l c10033l = new C10033l(clsMo14291b);
        for (C19177C.c cVar2 : c19177c.m25411u()) {
            EnumC19212z enumC19212zM25422x = cVar2.m25422x();
            EnumC19212z enumC19212z = EnumC19212z.ENABLED;
            if (enumC19212zM25422x == enumC19212z) {
                Object objM14300d = C10037p.m14300d(cVar2.m25419u().m25591v(), cVar2.m25419u().m25592w(), clsMo14291b);
                if (cVar2.m25422x() != enumC19212z) {
                    throw new GeneralSecurityException("only ENABLED key is allowed");
                }
                int i12 = C10023b.a.f36682a[cVar2.m25421w().ordinal()];
                if (i12 == 1 || i12 == 2) {
                    bArrArray = ByteBuffer.allocate(5).put((byte) 0).putInt(cVar2.m25420v()).array();
                } else if (i12 == 3) {
                    bArrArray = ByteBuffer.allocate(5).put((byte) 1).putInt(cVar2.m25420v()).array();
                } else {
                    if (i12 != 4) {
                        throw new GeneralSecurityException("unknown output prefix type");
                    }
                    bArrArray = C10023b.f36681a;
                }
                C10033l.a<P> aVar = new C10033l.a<>(objM14300d, bArrArray, cVar2.m25422x(), cVar2.m25421w());
                ArrayList arrayList = new ArrayList();
                arrayList.add(aVar);
                C10033l.b bVar = new C10033l.b(aVar.m14289a());
                ConcurrentHashMap concurrentHashMap = c10033l.f36696a;
                List list = (List) concurrentHashMap.put(bVar, Collections.unmodifiableList(arrayList));
                if (list != null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.addAll(list);
                    arrayList2.add(aVar);
                    concurrentHashMap.put(bVar, Collections.unmodifiableList(arrayList2));
                }
                if (cVar2.m25420v() != c19177c.m25412v()) {
                    continue;
                } else {
                    if (aVar.f36701c != enumC19212z) {
                        throw new IllegalArgumentException("the primary entry has to be ENABLED");
                    }
                    if (c10033l.m14288a(aVar.m14289a()).isEmpty()) {
                        throw new IllegalArgumentException("the primary entry cannot be set to an entry which is not held by this primitive set");
                    }
                    c10033l.f36697b = aVar;
                }
            }
        }
        InterfaceC10034m interfaceC10034m2 = (InterfaceC10034m) C10037p.f36709e.get(cls);
        Class<P> cls2 = c10033l.f36698c;
        if (interfaceC10034m2 == null) {
            throw new GeneralSecurityException("No wrapper found for ".concat(cls2.getName()));
        }
        if (interfaceC10034m2.mo14291b().equals(cls2)) {
            return (P) interfaceC10034m2.mo14290a(c10033l);
        }
        throw new GeneralSecurityException("Wrong input primitive class, expected " + interfaceC10034m2.mo14291b() + ", got " + cls2);
    }

    public final String toString() {
        return C10038q.m14304a(this.f36693a).toString();
    }
}
