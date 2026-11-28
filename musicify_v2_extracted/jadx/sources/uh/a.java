package uh;

import Bd.g;
import E1.M;
import J4.C1480w1;
import com.fasterxml.jackson.core.i;
import java.io.IOException;
import p282nd.c;
import p303od.o;
import p303od.p;
import p406th.m;
import p406th.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a<T> implements n<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p f76972b = new p();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f76973a;

    public a() {
        p pVar = f76972b;
        M.n(pVar, "ObjectMapper cannot be null.");
        this.f76973a = pVar;
    }

    public final byte[] a(T t9) throws i {
        byte[] bArr;
        p pVar = this.f76973a;
        pVar.getClass();
        o oVar = pVar.f67383a;
        c cVar = new c(oVar.a());
        try {
            pVar.a(oVar.b(cVar, com.fasterxml.jackson.core.c.UTF8), t9);
            byte[] bArrC = cVar.c();
            cVar.reset();
            p282nd.a aVar = cVar.f65864a;
            if (aVar != null && (bArr = cVar.f65867d) != null) {
                aVar.f65858a[2] = bArr;
                cVar.f65867d = null;
            }
            return bArrC;
        } catch (i e10) {
            throw e10;
        } catch (IOException e11) {
            throw new p303od.i(null, C1480w1.d("Unexpected IOException (of type ", e11.getClass().getName(), "): ", g.f(e11)));
        }
    }

    @Override // p406th.n
    public final byte[] serialize(T t9) throws m {
        M.n(t9, "Object to serialize cannot be null.");
        try {
            return a(t9);
        } catch (i e10) {
            throw new m("Unable to serialize object: " + e10.getMessage(), e10);
        }
    }
}
