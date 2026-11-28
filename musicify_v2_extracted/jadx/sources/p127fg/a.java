package p127fg;

import F9.j;
import android.content.Context;
import com.google.crypto.tink.shaded.protobuf.AbstractC4857h;
import com.google.crypto.tink.shaded.protobuf.AbstractC4871w;
import com.google.crypto.tink.shaded.protobuf.C4864o;
import com.google.crypto.tink.shaded.protobuf.C4874z;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStoreException;
import java.security.ProviderException;
import p040bg.e;
import p040bg.g;
import p040bg.h;
import p040bg.q;
import p187ig.A;
import p187ig.C;
import p187ig.D;
import p187ig.t;
import p187ig.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f58143b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f58144a;

    /* JADX INFO: renamed from: fg.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0685a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public d f58145a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public e f58146b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f58147c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public b f58148d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public e f58149e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public h f58150f;

        public final synchronized a a() throws GeneralSecurityException, IOException {
            try {
                if (this.f58147c != null) {
                    this.f58148d = c();
                }
                this.f58150f = b();
            } catch (Throwable th2) {
                throw th2;
            }
            return new a(this);
        }

        public final h b() throws GeneralSecurityException, IOException {
            try {
                b bVar = this.f58148d;
                if (bVar != null) {
                    try {
                        C c10 = g.b(this.f58145a, bVar).f36132a;
                        AbstractC4871w.a aVar = (AbstractC4871w.a) c10.i(AbstractC4871w.f.NEW_BUILDER);
                        aVar.i(c10);
                        return new h((C.b) aVar);
                    } catch (C4874z | GeneralSecurityException unused) {
                    }
                }
                C cX = C.x(this.f58145a.a(), C4864o.a());
                if (cX.t() <= 0) {
                    throw new GeneralSecurityException("empty keyset");
                }
                AbstractC4871w.a aVar2 = (AbstractC4871w.a) cX.i(AbstractC4871w.f.NEW_BUILDER);
                aVar2.i(cX);
                return new h((C.b) aVar2);
            } catch (FileNotFoundException unused2) {
                if (this.f58149e == null) {
                    throw new GeneralSecurityException("cannot read or generate keyset");
                }
                C.b bVarW = C.w();
                h hVar = new h(bVarW);
                e eVar = this.f58149e;
                synchronized (hVar) {
                    A a10 = eVar.f36124a;
                    synchronized (hVar) {
                        C.c cVarC = hVar.c(a10);
                        bVarW.h();
                        C.r((C) bVarW.f55534b, cVarC);
                        int iU = q.a(hVar.a().f36132a).s().u();
                        synchronized (hVar) {
                            for (int i10 = 0; i10 < ((C) hVar.f36133a.f55534b).t(); i10++) {
                                C.c cVarS = ((C) hVar.f36133a.f55534b).s(i10);
                                if (cVarS.v() == iU) {
                                    if (!cVarS.x().equals(z.ENABLED)) {
                                        throw new GeneralSecurityException("cannot set key as primary because it's not enabled: " + iU);
                                    }
                                    C.b bVar2 = hVar.f36133a;
                                    bVar2.h();
                                    C.q((C) bVar2.f55534b, iU);
                                    if (this.f58148d != null) {
                                        g gVarA = hVar.a();
                                        e eVar2 = this.f58146b;
                                        b bVar3 = this.f58148d;
                                        C c11 = gVarA.f36132a;
                                        byte[] bArrA = bVar3.a(c11.toByteArray(), new byte[0]);
                                        try {
                                            if (!C.x(bVar3.b(bArrA, new byte[0]), C4864o.a()).equals(c11)) {
                                                throw new GeneralSecurityException("cannot encrypt keyset");
                                            }
                                            t.b bVarT = t.t();
                                            AbstractC4857h.f fVarF = AbstractC4857h.f(bArrA, 0, bArrA.length);
                                            bVarT.h();
                                            t.q((t) bVarT.f55534b, fVarF);
                                            D dA = q.a(c11);
                                            bVarT.h();
                                            t.r((t) bVarT.f55534b, dA);
                                            t tVarF = bVarT.f();
                                            eVar2.getClass();
                                            if (!eVar2.f58155a.putString(eVar2.f58156b, J2.a.f(tVarF.toByteArray())).commit()) {
                                                throw new IOException("Failed to write to SharedPreferences");
                                            }
                                        } catch (C4874z unused3) {
                                            throw new GeneralSecurityException("invalid keyset, corrupted key material");
                                        }
                                    } else {
                                        g gVarA2 = hVar.a();
                                        e eVar3 = this.f58146b;
                                        C c12 = gVarA2.f36132a;
                                        eVar3.getClass();
                                        if (!eVar3.f58155a.putString(eVar3.f58156b, J2.a.f(c12.toByteArray())).commit()) {
                                            throw new IOException("Failed to write to SharedPreferences");
                                        }
                                    }
                                    return hVar;
                                }
                            }
                            throw new GeneralSecurityException("key not found: " + iU);
                        }
                    }
                }
            }
        }

        public final b c() throws GeneralSecurityException {
            c cVar = new c();
            boolean zD = cVar.d(this.f58147c);
            if (!zD) {
                try {
                    c.c(this.f58147c);
                } catch (GeneralSecurityException | ProviderException unused) {
                    return null;
                }
            }
            try {
                return cVar.b(this.f58147c);
            } catch (GeneralSecurityException | ProviderException e10) {
                if (zD) {
                    throw new KeyStoreException(j.c("the master key ", this.f58147c, " exists but is unusable"), e10);
                }
                return null;
            }
        }

        public final void d(Context context, String str) throws IOException {
            if (context == null) {
                throw new IllegalArgumentException("need an Android context");
            }
            this.f58145a = new d(context, str);
            this.f58146b = new e(context, str);
        }
    }

    public a(C0685a c0685a) throws GeneralSecurityException, IOException {
        e eVar = c0685a.f58146b;
        this.f58144a = c0685a.f58150f;
    }
}
