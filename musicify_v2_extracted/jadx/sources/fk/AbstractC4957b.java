package fk;

/* JADX INFO: renamed from: fk.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4957b<T> implements p044bk.c<T> {
    public p044bk.b<T> a(ek.a aVar, String str) {
        return aVar.a().R0(str, c());
    }

    public p044bk.j<T> b(ek.d encoder, T value) {
        kotlin.jvm.internal.l.g(encoder, "encoder");
        kotlin.jvm.internal.l.g(value, "value");
        return encoder.a().S0(c(), value);
    }

    public abstract p445vi.d<T> c();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p044bk.b
    public final T deserialize(ek.c decoder) {
        kotlin.jvm.internal.l.g(decoder, "decoder");
        p088dk.e descriptor = getDescriptor();
        ek.a aVarE = decoder.e(descriptor);
        kotlin.jvm.internal.F f10 = new kotlin.jvm.internal.F();
        T t9 = null;
        while (true) {
            int iV0 = aVarE.v0(getDescriptor());
            if (iV0 == -1) {
                if (t9 != null) {
                    aVarE.c(descriptor);
                    return t9;
                }
                throw new IllegalArgumentException(("Polymorphic value has not been read for class " + ((String) f10.f62969a)).toString());
            }
            if (iV0 == 0) {
                f10.f62969a = (T) aVarE.M(getDescriptor(), iV0);
            } else {
                if (iV0 != 1) {
                    StringBuilder sb2 = new StringBuilder("Invalid index in polymorphic deserialization of ");
                    String str = (String) f10.f62969a;
                    if (str == null) {
                        str = "unknown class";
                    }
                    sb2.append(str);
                    sb2.append("\n Expected 0, 1 or DECODE_DONE(-1), but found ");
                    sb2.append(iV0);
                    throw new p044bk.i(sb2.toString());
                }
                T t10 = f10.f62969a;
                if (t10 == 0) {
                    throw new IllegalArgumentException("Cannot read polymorphic value before its type token");
                }
                f10.f62969a = t10;
                t9 = (T) aVarE.i0(getDescriptor(), iV0, D0.n.d(this, aVarE, (String) t10), null);
            }
        }
    }

    @Override // p044bk.j
    public final void serialize(ek.d encoder, T value) {
        kotlin.jvm.internal.l.g(encoder, "encoder");
        kotlin.jvm.internal.l.g(value, "value");
        p044bk.j<? super T> jVarE = D0.n.e(this, encoder, value);
        p088dk.e descriptor = getDescriptor();
        ek.b bVarMo562e = encoder.mo562e(descriptor);
        bVarMo562e.w0(getDescriptor(), 0, jVarE.getDescriptor().h());
        bVarMo562e.v(getDescriptor(), 1, jVarE, value);
        bVarMo562e.c(descriptor);
    }
}
