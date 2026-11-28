package bg;

import com.google.crypto.tink.shaded.protobuf.AbstractC17746h;
import com.google.crypto.tink.shaded.protobuf.C17777z;
import com.google.crypto.tink.shaded.protobuf.InterfaceC17722P;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p150H.C1787a;
import p696ig.C19211y;

/* JADX INFO: renamed from: bg.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC10027f<KeyProtoT extends InterfaceC17722P> {

    /* JADX INFO: renamed from: a */
    public final Class<KeyProtoT> f36688a;

    /* JADX INFO: renamed from: b */
    public final Map<Class<?>, b<?, KeyProtoT>> f36689b;

    /* JADX INFO: renamed from: c */
    public final Class<?> f36690c;

    /* JADX INFO: renamed from: bg.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<KeyFormatProtoT extends InterfaceC17722P, KeyT> {

        /* JADX INFO: renamed from: a */
        public final Class<KeyFormatProtoT> f36691a;

        public a(Class<KeyFormatProtoT> cls) {
            this.f36691a = cls;
        }

        /* JADX INFO: renamed from: a */
        public abstract KeyT mo14273a(KeyFormatProtoT keyformatprotot) throws GeneralSecurityException;

        /* JADX INFO: renamed from: b */
        public abstract KeyFormatProtoT mo14274b(AbstractC17746h abstractC17746h) throws C17777z;

        /* JADX INFO: renamed from: c */
        public abstract void mo14275c(KeyFormatProtoT keyformatprotot) throws GeneralSecurityException;
    }

    /* JADX INFO: renamed from: bg.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b<PrimitiveT, KeyT> {

        /* JADX INFO: renamed from: a */
        public final Class<PrimitiveT> f36692a;

        public b(Class<PrimitiveT> cls) {
            this.f36692a = cls;
        }

        /* JADX INFO: renamed from: a */
        public abstract Object mo14276a(InterfaceC17722P interfaceC17722P) throws GeneralSecurityException;
    }

    @SafeVarargs
    public AbstractC10027f(Class<KeyProtoT> cls, b<?, KeyProtoT>... bVarArr) {
        this.f36688a = cls;
        HashMap map = new HashMap();
        for (b<?, KeyProtoT> bVar : bVarArr) {
            boolean zContainsKey = map.containsKey(bVar.f36692a);
            Class<?> cls2 = bVar.f36692a;
            if (zContainsKey) {
                throw new IllegalArgumentException(C1787a.m3018d(cls2, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
            }
            map.put(cls2, bVar);
        }
        if (bVarArr.length > 0) {
            this.f36690c = bVarArr[0].f36692a;
        } else {
            this.f36690c = Void.class;
        }
        this.f36689b = Collections.unmodifiableMap(map);
    }

    /* JADX INFO: renamed from: a */
    public abstract String mo14267a();

    /* JADX INFO: renamed from: b */
    public final <P> P m14268b(KeyProtoT keyprotot, Class<P> cls) throws GeneralSecurityException {
        b<?, KeyProtoT> bVar = this.f36689b.get(cls);
        if (bVar != null) {
            return (P) bVar.mo14276a(keyprotot);
        }
        throw new IllegalArgumentException("Requested primitive class " + cls.getCanonicalName() + " not supported.");
    }

    /* JADX INFO: renamed from: c */
    public abstract a<?, KeyProtoT> mo14269c();

    /* JADX INFO: renamed from: d */
    public abstract C19211y.c mo14270d();

    /* JADX INFO: renamed from: e */
    public abstract KeyProtoT mo14271e(AbstractC17746h abstractC17746h) throws C17777z;

    /* JADX INFO: renamed from: f */
    public abstract void mo14272f(KeyProtoT keyprotot) throws GeneralSecurityException;
}
