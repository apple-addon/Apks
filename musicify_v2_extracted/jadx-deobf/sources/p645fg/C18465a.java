package p645fg;

import android.content.Context;
import bg.C10026e;
import bg.C10028g;
import bg.C10029h;
import bg.C10038q;
import com.google.crypto.tink.shaded.protobuf.AbstractC17746h;
import com.google.crypto.tink.shaded.protobuf.AbstractC17774w;
import com.google.crypto.tink.shaded.protobuf.C17760o;
import com.google.crypto.tink.shaded.protobuf.C17777z;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStoreException;
import java.security.ProviderException;
import p118F9.C1364j;
import p194J2.C2443a;
import p696ig.C19175A;
import p696ig.C19177C;
import p696ig.C19178D;
import p696ig.C19206t;
import p696ig.EnumC19212z;

/* JADX INFO: renamed from: fg.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18465a {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f59691b = 0;

    /* JADX INFO: renamed from: a */
    public final C10029h f59692a;

    /* JADX INFO: renamed from: fg.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public C18468d f59693a = null;

        /* JADX INFO: renamed from: b */
        public C18469e f59694b = null;

        /* JADX INFO: renamed from: c */
        public String f59695c = null;

        /* JADX INFO: renamed from: d */
        public C18466b f59696d = null;

        /* JADX INFO: renamed from: e */
        public C10026e f59697e = null;

        /* JADX INFO: renamed from: f */
        public C10029h f59698f;

        /* JADX INFO: renamed from: a */
        public final synchronized C18465a m24610a() throws GeneralSecurityException, IOException {
            try {
                if (this.f59695c != null) {
                    this.f59696d = m24612c();
                }
                this.f59698f = m24611b();
            } catch (Throwable th2) {
                throw th2;
            }
            return new C18465a(this);
        }

        /* JADX INFO: renamed from: b */
        public final C10029h m24611b() throws GeneralSecurityException, IOException {
            try {
                C18466b c18466b = this.f59696d;
                if (c18466b != null) {
                    try {
                        C19177C c19177c = C10028g.m14277b(this.f59693a, c18466b).f36693a;
                        AbstractC17774w.a aVar = (AbstractC17774w.a) c19177c.mo23003i(AbstractC17774w.f.NEW_BUILDER);
                        aVar.m23009i(c19177c);
                        return new C10029h((C19177C.b) aVar);
                    } catch (C17777z | GeneralSecurityException unused) {
                    }
                }
                C19177C c19177cM25408x = C19177C.m25408x(this.f59693a.m24618a(), C17760o.m22927a());
                if (c19177cM25408x.m25410t() <= 0) {
                    throw new GeneralSecurityException("empty keyset");
                }
                AbstractC17774w.a aVar2 = (AbstractC17774w.a) c19177cM25408x.mo23003i(AbstractC17774w.f.NEW_BUILDER);
                aVar2.m23009i(c19177cM25408x);
                return new C10029h((C19177C.b) aVar2);
            } catch (FileNotFoundException unused2) {
                if (this.f59697e == null) {
                    throw new GeneralSecurityException("cannot read or generate keyset");
                }
                C19177C.b bVarM25407w = C19177C.m25407w();
                C10029h c10029h = new C10029h(bVarM25407w);
                C10026e c10026e = this.f59697e;
                synchronized (c10029h) {
                    C19175A c19175a = c10026e.f36685a;
                    synchronized (c10029h) {
                        C19177C.c cVarM14282c = c10029h.m14282c(c19175a);
                        bVarM25407w.m23008h();
                        C19177C.m25406r((C19177C) bVarM25407w.f57008b, cVarM14282c);
                        int iM25435u = C10038q.m14304a(c10029h.m14280a().f36693a).m25428s().m25435u();
                        synchronized (c10029h) {
                            for (int i10 = 0; i10 < ((C19177C) c10029h.f36694a.f57008b).m25410t(); i10++) {
                                C19177C.c cVarM25409s = ((C19177C) c10029h.f36694a.f57008b).m25409s(i10);
                                if (cVarM25409s.m25420v() == iM25435u) {
                                    if (!cVarM25409s.m25422x().equals(EnumC19212z.ENABLED)) {
                                        throw new GeneralSecurityException("cannot set key as primary because it's not enabled: " + iM25435u);
                                    }
                                    C19177C.b bVar = c10029h.f36694a;
                                    bVar.m23008h();
                                    C19177C.m25405q((C19177C) bVar.f57008b, iM25435u);
                                    if (this.f59696d != null) {
                                        C10028g c10028gM14280a = c10029h.m14280a();
                                        C18469e c18469e = this.f59694b;
                                        C18466b c18466b2 = this.f59696d;
                                        C19177C c19177c2 = c10028gM14280a.f36693a;
                                        byte[] bArrMo14261a = c18466b2.mo14261a(c19177c2.toByteArray(), new byte[0]);
                                        try {
                                            if (!C19177C.m25408x(c18466b2.mo14262b(bArrMo14261a, new byte[0]), C17760o.m22927a()).equals(c19177c2)) {
                                                throw new GeneralSecurityException("cannot encrypt keyset");
                                            }
                                            C19206t.b bVarM25564t = C19206t.m25564t();
                                            AbstractC17746h.f fVarM22794f = AbstractC17746h.m22794f(bArrMo14261a, 0, bArrMo14261a.length);
                                            bVarM25564t.m23008h();
                                            C19206t.m25562q((C19206t) bVarM25564t.f57008b, fVarM22794f);
                                            C19178D c19178dM14304a = C10038q.m14304a(c19177c2);
                                            bVarM25564t.m23008h();
                                            C19206t.m25563r((C19206t) bVarM25564t.f57008b, c19178dM14304a);
                                            C19206t c19206tM23006f = bVarM25564t.m23006f();
                                            c18469e.getClass();
                                            if (!c18469e.f59703a.putString(c18469e.f59704b, C2443a.m3843f(c19206tM23006f.toByteArray())).commit()) {
                                                throw new IOException("Failed to write to SharedPreferences");
                                            }
                                        } catch (C17777z unused3) {
                                            throw new GeneralSecurityException("invalid keyset, corrupted key material");
                                        }
                                    } else {
                                        C10028g c10028gM14280a2 = c10029h.m14280a();
                                        C18469e c18469e2 = this.f59694b;
                                        C19177C c19177c3 = c10028gM14280a2.f36693a;
                                        c18469e2.getClass();
                                        if (!c18469e2.f59703a.putString(c18469e2.f59704b, C2443a.m3843f(c19177c3.toByteArray())).commit()) {
                                            throw new IOException("Failed to write to SharedPreferences");
                                        }
                                    }
                                    return c10029h;
                                }
                            }
                            throw new GeneralSecurityException("key not found: " + iM25435u);
                        }
                    }
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public final C18466b m24612c() throws GeneralSecurityException {
            C18467c c18467c = new C18467c();
            boolean zM24617d = c18467c.m24617d(this.f59695c);
            if (!zM24617d) {
                try {
                    C18467c.m24616c(this.f59695c);
                } catch (GeneralSecurityException | ProviderException unused) {
                    return null;
                }
            }
            try {
                return c18467c.mo14284b(this.f59695c);
            } catch (GeneralSecurityException | ProviderException e10) {
                if (zM24617d) {
                    throw new KeyStoreException(C1364j.m2297c("the master key ", this.f59695c, " exists but is unusable"), e10);
                }
                return null;
            }
        }

        /* JADX INFO: renamed from: d */
        public final void m24613d(Context context, String str) throws IOException {
            if (context == null) {
                throw new IllegalArgumentException("need an Android context");
            }
            this.f59693a = new C18468d(context, str);
            this.f59694b = new C18469e(context, str);
        }
    }

    public C18465a(a aVar) throws GeneralSecurityException, IOException {
        C18469e c18469e = aVar.f59694b;
        this.f59692a = aVar.f59698f;
    }
}
