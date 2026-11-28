package p040bg;

import com.google.crypto.tink.shaded.protobuf.C4864o;
import com.google.crypto.tink.shaded.protobuf.C4874z;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import p127fg.b;
import p127fg.d;
import p187ig.C;
import p187ig.I;
import p187ig.t;
import p187ig.y;
import p187ig.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C f36132a;

    public g(C c10) {
        this.f36132a = c10;
    }

    public static final g b(d dVar, b bVar) throws GeneralSecurityException, IOException {
        t tVarU = t.u(dVar.a(), C4864o.a());
        if (tVarU.s().size() == 0) {
            throw new GeneralSecurityException("empty keyset");
        }
        try {
            C cX = C.x(bVar.b(tVarU.s().y(), new byte[0]), C4864o.a());
            if (cX.t() > 0) {
                return new g(cX);
            }
            throw new GeneralSecurityException("empty keyset");
        } catch (C4874z unused) {
            throw new GeneralSecurityException("invalid keyset, corrupted key material");
        }
    }

    public final <P> P a(Class<P> cls) throws GeneralSecurityException {
        byte[] bArrArray;
        m mVar = (m) p.f36148e.get(cls);
        Class clsB = mVar == null ? null : mVar.b();
        if (clsB == null) {
            throw new GeneralSecurityException("No wrapper found for ".concat(cls.getName()));
        }
        int i10 = q.f36149a;
        C c10 = this.f36132a;
        int iV = c10.v();
        boolean z10 = true;
        int i11 = 0;
        boolean z11 = false;
        for (C.c cVar : c10.u()) {
            if (cVar.x() == z.ENABLED) {
                if (!cVar.y()) {
                    throw new GeneralSecurityException(String.format("key %d has no key data", Integer.valueOf(cVar.v())));
                }
                if (cVar.w() == I.UNKNOWN_PREFIX) {
                    throw new GeneralSecurityException(String.format("key %d has unknown prefix", Integer.valueOf(cVar.v())));
                }
                if (cVar.x() == z.UNKNOWN_STATUS) {
                    throw new GeneralSecurityException(String.format("key %d has unknown status", Integer.valueOf(cVar.v())));
                }
                if (cVar.v() == iV) {
                    if (z11) {
                        throw new GeneralSecurityException("keyset contains multiple primary keys");
                    }
                    z11 = true;
                }
                if (cVar.u().u() != y.c.ASYMMETRIC_PUBLIC) {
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
        l lVar = new l(clsB);
        for (C.c cVar2 : c10.u()) {
            z zVarX = cVar2.x();
            z zVar = z.ENABLED;
            if (zVarX == zVar) {
                Object objD = p.d(cVar2.u().v(), cVar2.u().w(), clsB);
                if (cVar2.x() != zVar) {
                    throw new GeneralSecurityException("only ENABLED key is allowed");
                }
                int i12 = b.a.f36121a[cVar2.w().ordinal()];
                if (i12 == 1 || i12 == 2) {
                    bArrArray = ByteBuffer.allocate(5).put((byte) 0).putInt(cVar2.v()).array();
                } else if (i12 == 3) {
                    bArrArray = ByteBuffer.allocate(5).put((byte) 1).putInt(cVar2.v()).array();
                } else {
                    if (i12 != 4) {
                        throw new GeneralSecurityException("unknown output prefix type");
                    }
                    bArrArray = b.f36120a;
                }
                l.a<P> aVar = new l.a<>(objD, bArrArray, cVar2.x(), cVar2.w());
                ArrayList arrayList = new ArrayList();
                arrayList.add(aVar);
                l.b bVar = new l.b(aVar.a());
                ConcurrentHashMap concurrentHashMap = lVar.f36135a;
                List list = (List) concurrentHashMap.put(bVar, Collections.unmodifiableList(arrayList));
                if (list != null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.addAll(list);
                    arrayList2.add(aVar);
                    concurrentHashMap.put(bVar, Collections.unmodifiableList(arrayList2));
                }
                if (cVar2.v() != c10.v()) {
                    continue;
                } else {
                    if (aVar.f36140c != zVar) {
                        throw new IllegalArgumentException("the primary entry has to be ENABLED");
                    }
                    if (lVar.a(aVar.a()).isEmpty()) {
                        throw new IllegalArgumentException("the primary entry cannot be set to an entry which is not held by this primitive set");
                    }
                    lVar.f36136b = aVar;
                }
            }
        }
        m mVar2 = (m) p.f36148e.get(cls);
        Class<P> cls2 = lVar.f36137c;
        if (mVar2 == null) {
            throw new GeneralSecurityException("No wrapper found for ".concat(cls2.getName()));
        }
        if (mVar2.b().equals(cls2)) {
            return (P) mVar2.a(lVar);
        }
        throw new GeneralSecurityException("Wrong input primitive class, expected " + mVar2.b() + ", got " + cls2);
    }

    public final String toString() {
        return q.a(this.f36132a).toString();
    }
}
