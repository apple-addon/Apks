package p040bg;

import H.C1151a;
import com.google.crypto.tink.shaded.protobuf.AbstractC4857h;
import com.google.crypto.tink.shaded.protobuf.C4874z;
import com.google.crypto.tink.shaded.protobuf.P;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p187ig.y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class f<KeyProtoT extends P> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<KeyProtoT> f36127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<Class<?>, b<?, KeyProtoT>> f36128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Class<?> f36129c;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<KeyFormatProtoT extends P, KeyT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<KeyFormatProtoT> f36130a;

        public a(Class<KeyFormatProtoT> cls) {
            this.f36130a = cls;
        }

        public abstract KeyT a(KeyFormatProtoT keyformatprotot) throws GeneralSecurityException;

        public abstract KeyFormatProtoT b(AbstractC4857h abstractC4857h) throws C4874z;

        public abstract void c(KeyFormatProtoT keyformatprotot) throws GeneralSecurityException;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b<PrimitiveT, KeyT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<PrimitiveT> f36131a;

        public b(Class<PrimitiveT> cls) {
            this.f36131a = cls;
        }

        public abstract Object a(P p8) throws GeneralSecurityException;
    }

    @SafeVarargs
    public f(Class<KeyProtoT> cls, b<?, KeyProtoT>... bVarArr) {
        this.f36127a = cls;
        HashMap map = new HashMap();
        for (b<?, KeyProtoT> bVar : bVarArr) {
            boolean zContainsKey = map.containsKey(bVar.f36131a);
            Class<?> cls2 = bVar.f36131a;
            if (zContainsKey) {
                throw new IllegalArgumentException(C1151a.d(cls2, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
            }
            map.put(cls2, bVar);
        }
        if (bVarArr.length > 0) {
            this.f36129c = bVarArr[0].f36131a;
        } else {
            this.f36129c = Void.class;
        }
        this.f36128b = Collections.unmodifiableMap(map);
    }

    public abstract String a();

    public final <P> P b(KeyProtoT keyprotot, Class<P> cls) throws GeneralSecurityException {
        b<?, KeyProtoT> bVar = this.f36128b.get(cls);
        if (bVar != null) {
            return (P) bVar.a(keyprotot);
        }
        throw new IllegalArgumentException("Requested primitive class " + cls.getCanonicalName() + " not supported.");
    }

    public abstract a<?, KeyProtoT> c();

    public abstract y.c d();

    public abstract KeyProtoT e(AbstractC4857h abstractC4857h) throws C4874z;

    public abstract void f(KeyProtoT keyprotot) throws GeneralSecurityException;
}
