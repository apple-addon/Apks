package bg;

import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.util.Collections;
import java.util.Iterator;
import p696ig.C19175A;
import p696ig.C19177C;
import p696ig.C19211y;
import p696ig.EnumC19183I;
import p696ig.EnumC19212z;

/* JADX INFO: renamed from: bg.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10029h {

    /* JADX INFO: renamed from: a */
    public final C19177C.b f36694a;

    public C10029h(C19177C.b bVar) {
        this.f36694a = bVar;
    }

    /* JADX INFO: renamed from: d */
    public static int m14279d() {
        SecureRandom secureRandom = new SecureRandom();
        byte[] bArr = new byte[4];
        int i10 = 0;
        while (i10 == 0) {
            secureRandom.nextBytes(bArr);
            i10 = ((bArr[0] & 127) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        }
        return i10;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized C10028g m14280a() throws GeneralSecurityException {
        C19177C c19177cM23006f;
        c19177cM23006f = this.f36694a.m23006f();
        if (c19177cM23006f.m25410t() <= 0) {
            throw new GeneralSecurityException("empty keyset");
        }
        return new C10028g(c19177cM23006f);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized boolean m14281b(int i10) {
        Iterator it = Collections.unmodifiableList(((C19177C) this.f36694a.f57008b).m25411u()).iterator();
        while (it.hasNext()) {
            if (((C19177C.c) it.next()).m25420v() == i10) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized C19177C.c m14282c(C19175A c19175a) throws GeneralSecurityException {
        C19211y c19211yM14301e;
        int iM14279d;
        try {
            c19211yM14301e = C10037p.m14301e(c19175a);
            synchronized (this) {
                iM14279d = m14279d();
                while (m14281b(iM14279d)) {
                    iM14279d = m14279d();
                }
            }
            return aVarM25418z.m23006f();
        } catch (Throwable th2) {
            throw th2;
        }
        EnumC19183I enumC19183IM25401u = c19175a.m25401u();
        if (enumC19183IM25401u == EnumC19183I.UNKNOWN_PREFIX) {
            enumC19183IM25401u = EnumC19183I.TINK;
        }
        C19177C.c.a aVarM25418z = C19177C.c.m25418z();
        aVarM25418z.m23008h();
        C19177C.c.m25414q((C19177C.c) aVarM25418z.f57008b, c19211yM14301e);
        aVarM25418z.m23008h();
        C19177C.c.m25417t((C19177C.c) aVarM25418z.f57008b, iM14279d);
        EnumC19212z enumC19212z = EnumC19212z.ENABLED;
        aVarM25418z.m23008h();
        C19177C.c.m25416s((C19177C.c) aVarM25418z.f57008b, enumC19212z);
        aVarM25418z.m23008h();
        C19177C.c.m25415r((C19177C.c) aVarM25418z.f57008b, enumC19183IM25401u);
        return aVarM25418z.m23006f();
    }
}
