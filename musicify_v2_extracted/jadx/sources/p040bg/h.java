package p040bg;

import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.util.Collections;
import java.util.Iterator;
import p187ig.A;
import p187ig.C;
import p187ig.I;
import p187ig.y;
import p187ig.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C.b f36133a;

    public h(C.b bVar) {
        this.f36133a = bVar;
    }

    public static int d() {
        SecureRandom secureRandom = new SecureRandom();
        byte[] bArr = new byte[4];
        int i10 = 0;
        while (i10 == 0) {
            secureRandom.nextBytes(bArr);
            i10 = ((bArr[0] & 127) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        }
        return i10;
    }

    public final synchronized g a() throws GeneralSecurityException {
        C cF;
        cF = this.f36133a.f();
        if (cF.t() <= 0) {
            throw new GeneralSecurityException("empty keyset");
        }
        return new g(cF);
    }

    public final synchronized boolean b(int i10) {
        Iterator it = Collections.unmodifiableList(((C) this.f36133a.f55534b).u()).iterator();
        while (it.hasNext()) {
            if (((C.c) it.next()).v() == i10) {
                return true;
            }
        }
        return false;
    }

    public final synchronized C.c c(A a10) throws GeneralSecurityException {
        y yVarE;
        int iD;
        try {
            yVarE = p.e(a10);
            synchronized (this) {
                iD = d();
                while (b(iD)) {
                    iD = d();
                }
            }
            return aVarZ.f();
        } catch (Throwable th2) {
            throw th2;
        }
        I iU = a10.u();
        if (iU == I.UNKNOWN_PREFIX) {
            iU = I.TINK;
        }
        C.c.a aVarZ = C.c.z();
        aVarZ.h();
        C.c.q((C.c) aVarZ.f55534b, yVarE);
        aVarZ.h();
        C.c.t((C.c) aVarZ.f55534b, iD);
        z zVar = z.ENABLED;
        aVarZ.h();
        C.c.s((C.c) aVarZ.f55534b, zVar);
        aVarZ.h();
        C.c.r((C.c) aVarZ.f55534b, iU);
        return aVarZ.f();
    }
}
