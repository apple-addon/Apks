package bg;

import com.google.crypto.tink.shaded.protobuf.AbstractC17746h;
import com.google.crypto.tink.shaded.protobuf.C17777z;
import com.google.crypto.tink.shaded.protobuf.InterfaceC17722P;
import java.security.GeneralSecurityException;
import p196J4.C2802w1;
import p696ig.C19211y;

/* JADX INFO: renamed from: bg.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10025d<PrimitiveT, KeyProtoT extends InterfaceC17722P> {

    /* JADX INFO: renamed from: a */
    public final AbstractC10027f<KeyProtoT> f36683a;

    /* JADX INFO: renamed from: b */
    public final Class<PrimitiveT> f36684b;

    public C10025d(AbstractC10027f<KeyProtoT> abstractC10027f, Class<PrimitiveT> cls) {
        if (!abstractC10027f.f36689b.keySet().contains(cls) && !Void.class.equals(cls)) {
            throw new IllegalArgumentException(C2802w1.m4655d("Given internalKeyMananger ", abstractC10027f.toString(), " does not support primitive class ", cls.getName()));
        }
        this.f36683a = abstractC10027f;
        this.f36684b = cls;
    }

    /* JADX INFO: renamed from: a */
    public final C19211y m14265a(AbstractC17746h abstractC17746h) throws GeneralSecurityException {
        AbstractC10027f<KeyProtoT> abstractC10027f = this.f36683a;
        try {
            AbstractC10027f.a<?, KeyProtoT> aVarMo14269c = abstractC10027f.mo14269c();
            InterfaceC17722P interfaceC17722PMo14274b = aVarMo14269c.mo14274b(abstractC17746h);
            aVarMo14269c.mo14275c(interfaceC17722PMo14274b);
            KeyProtoT keyprototMo14273a = aVarMo14269c.mo14273a(interfaceC17722PMo14274b);
            C19211y.b bVarM25589x = C19211y.m25589x();
            String strMo14267a = abstractC10027f.mo14267a();
            bVarM25589x.m23008h();
            C19211y.m25585q((C19211y) bVarM25589x.f57008b, strMo14267a);
            AbstractC17746h.f byteString = keyprototMo14273a.toByteString();
            bVarM25589x.m23008h();
            C19211y.m25586r((C19211y) bVarM25589x.f57008b, byteString);
            C19211y.c cVarMo14270d = abstractC10027f.mo14270d();
            bVarM25589x.m23008h();
            C19211y.m25587s((C19211y) bVarM25589x.f57008b, cVarMo14270d);
            return bVarM25589x.m23006f();
        } catch (C17777z e10) {
            throw new GeneralSecurityException("Unexpected proto", e10);
        }
    }
}
