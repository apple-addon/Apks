package p040bg;

import J4.C1480w1;
import com.google.crypto.tink.shaded.protobuf.AbstractC4857h;
import com.google.crypto.tink.shaded.protobuf.C4874z;
import com.google.crypto.tink.shaded.protobuf.P;
import java.security.GeneralSecurityException;
import p187ig.y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d<PrimitiveT, KeyProtoT extends P> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f<KeyProtoT> f36122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class<PrimitiveT> f36123b;

    public d(f<KeyProtoT> fVar, Class<PrimitiveT> cls) {
        if (!fVar.f36128b.keySet().contains(cls) && !Void.class.equals(cls)) {
            throw new IllegalArgumentException(C1480w1.d("Given internalKeyMananger ", fVar.toString(), " does not support primitive class ", cls.getName()));
        }
        this.f36122a = fVar;
        this.f36123b = cls;
    }

    public final y a(AbstractC4857h abstractC4857h) throws GeneralSecurityException {
        f<KeyProtoT> fVar = this.f36122a;
        try {
            f.a<?, KeyProtoT> aVarC = fVar.c();
            P pB = aVarC.b(abstractC4857h);
            aVarC.c(pB);
            KeyProtoT keyprototA = aVarC.a(pB);
            y.b bVarX = y.x();
            String strA = fVar.a();
            bVarX.h();
            y.q((y) bVarX.f55534b, strA);
            AbstractC4857h.f byteString = keyprototA.toByteString();
            bVarX.h();
            y.r((y) bVarX.f55534b, byteString);
            y.c cVarD = fVar.d();
            bVarX.h();
            y.s((y) bVarX.f55534b, cVarD);
            return bVarX.f();
        } catch (C4874z e10) {
            throw new GeneralSecurityException("Unexpected proto", e10);
        }
    }
}
