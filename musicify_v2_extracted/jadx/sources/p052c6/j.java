package p052c6;

import Gj.A;
import J3.C1334e;
import Nj.C1709l;
import Z5.f;
import Z5.o;
import Z5.q;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Looper;
import android.os.NetworkOnMainThreadException;
import android.webkit.MimeTypeMap;
import com.apple.android.music.library3.W;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import java.io.IOException;
import java.util.Map;
import jk.C5165d;
import jk.D;
import jk.F;
import jk.InterfaceC5166e;
import jk.w;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p020ai.t;
import p150gi.c;
import p150gi.e;
import p158h6.d;
import p178i6.k;
import p276n6.g;
import p276n6.h;
import wk.B;
import wk.C;
import wk.v;
import wk.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j implements h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C5165d f36578f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C5165d f36579g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f36581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t f36582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t f36583d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f36584e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements h.a<Uri> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final t f36585a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final t f36586b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f36587c;

        public a(t tVar, t tVar2, boolean z10) {
            this.f36585a = tVar;
            this.f36586b = tVar2;
            this.f36587c = z10;
        }

        @Override // c6.h.a
        public final h a(Object obj, k kVar) {
            Uri uri = (Uri) obj;
            if (l.c(uri.getScheme(), "http") || l.c(uri.getScheme(), "https")) {
                return new j(uri.toString(), kVar, this.f36585a, this.f36586b, this.f36587c);
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "coil.fetch.HttpUriFetcher", f = "HttpUriFetcher.kt", l = {77, 106}, m = "fetch")
    public static final class b extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public j f36588a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public a6.a.b f36589b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f36590c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ Object f36591d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f36593f;

        public b(c cVar) {
            super(cVar);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f36591d = obj;
            this.f36593f |= Integer.MIN_VALUE;
            return j.this.a(this);
        }
    }

    static {
        C5165d.a aVar = new C5165d.a();
        aVar.f61373a = true;
        aVar.f61374b = true;
        f36578f = aVar.a();
        C5165d.a aVar2 = new C5165d.a();
        aVar2.f61373a = true;
        aVar2.f61376d = true;
        f36579g = aVar2.a();
    }

    public j(String str, k kVar, t tVar, t tVar2, boolean z10) {
        this.f36580a = str;
        this.f36581b = kVar;
        this.f36582c = tVar;
        this.f36583d = tVar2;
        this.f36584e = z10;
    }

    public static String d(String str, w wVar) {
        String strB;
        String str2 = wVar != null ? wVar.f61472a : null;
        if ((str2 == null || Gj.w.E(str2, AppleHeaderName.ContentTypePlainText, false)) && (strB = g.b(MimeTypeMap.getSingleton(), str)) != null) {
            return strB;
        }
        if (str2 != null) {
            return A.h0(str2, ';');
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:87:0x01ad A[Catch: Exception -> 0x01db, TryCatch #1 {Exception -> 0x01db, blocks: (B:85:0x01a7, B:87:0x01ad, B:89:0x01d2, B:91:0x01d7, B:90:0x01d5, B:95:0x01e0, B:96:0x01e5), top: B:110:0x01a7 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x01d2 A[Catch: Exception -> 0x01db, TryCatch #1 {Exception -> 0x01db, blocks: (B:85:0x01a7, B:87:0x01ad, B:89:0x01d2, B:91:0x01d7, B:90:0x01d5, B:95:0x01e0, B:96:0x01e5), top: B:110:0x01a7 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01d5 A[Catch: Exception -> 0x01db, TryCatch #1 {Exception -> 0x01db, blocks: (B:85:0x01a7, B:87:0x01ad, B:89:0x01d2, B:91:0x01d7, B:90:0x01d5, B:95:0x01e0, B:96:0x01e5), top: B:110:0x01a7 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x01e0 A[Catch: Exception -> 0x01db, TryCatch #1 {Exception -> 0x01db, blocks: (B:85:0x01a7, B:87:0x01ad, B:89:0x01d2, B:91:0x01d7, B:90:0x01d5, B:95:0x01e0, B:96:0x01e5), top: B:110:0x01a7 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [ai.k, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v19, types: [ai.k, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v6, types: [ai.k, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v14 */
    @Override // p052c6.h
    public final Object a(Continuation<? super g> continuation) throws Exception {
        b bVar;
        a6.a.b bVarB;
        d dVarA;
        Object objB;
        p158h6.c cVar;
        p008a6.a aVar;
        a6.a.b bVar2;
        D d10;
        j jVar;
        D d11;
        F f10;
        f fVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f36593f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f36593f = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b((c) continuation);
            }
        } else {
            bVar = new b((c) continuation);
        }
        Object obj = bVar.f36591d;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        ?? r10 = bVar.f36593f;
        try {
            if (r10 == 0) {
                r.b(obj);
                k kVar = this.f36581b;
                boolean zA = kVar.f59648n.a();
                String str = this.f36580a;
                if (!zA || (aVar = (p008a6.a) this.f36583d.getValue()) == null) {
                    bVarB = null;
                } else {
                    String str2 = kVar.f59644i;
                    if (str2 == null) {
                        str2 = str;
                    }
                    bVarB = aVar.b(str2);
                }
                if (bVarB != null) {
                    Long l = c().e(bVarB.getMetadata()).f82429d;
                    if (l != null && l.longValue() == 0) {
                        return new m(g(bVarB), d(str, null), f.DISK);
                    }
                    if (!this.f36584e) {
                        o oVarG = g(bVarB);
                        p158h6.c cVarF = f(bVarB);
                        return new m(oVarG, d(str, cVarF != null ? (w) cVarF.f59060b.getValue() : null), f.DISK);
                    }
                    dVarA = new d.b(e(), f(bVarB)).a();
                    if (dVarA.f59065a == null && (cVar = dVarA.f59066b) != null) {
                        return new m(g(bVarB), d(str, (w) cVar.f59060b.getValue()), f.DISK);
                    }
                } else {
                    dVarA = new d.b(e(), null).a();
                }
                jk.A a10 = dVarA.f59065a;
                l.d(a10);
                bVar.f36588a = this;
                bVar.f36589b = bVarB;
                bVar.f36590c = dVarA;
                bVar.f36593f = 1;
                objB = b(a10, bVar);
                if (objB == aVar2) {
                }
                return aVar2;
            }
            if (r10 != 1) {
                if (r10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                d10 = (D) bVar.f36590c;
                bVar2 = bVar.f36589b;
                jVar = bVar.f36588a;
                try {
                    r.b(obj);
                    d11 = (D) obj;
                    try {
                        Bitmap.Config[] configArr = g.f65741a;
                        f10 = d11.f61299g;
                        if (f10 != null) {
                            throw new IllegalStateException("response body == null");
                        }
                        jVar.getClass();
                        Z5.t tVar = new Z5.t(f10.h(), new q(jVar.f36581b.f59636a), null);
                        String strD = d(jVar.f36580a, f10.c());
                        if (d11.f61300h != null) {
                            fVar = f.NETWORK;
                        } else {
                            fVar = f.DISK;
                        }
                        return new m(tVar, strD, fVar);
                    } catch (Exception e10) {
                        e = e10;
                        d10 = d11;
                        try {
                            g.a(d10);
                            throw e;
                        } catch (Exception e11) {
                            e = e11;
                            r10 = bVar2;
                            if (r10 != 0) {
                                g.a(r10);
                            }
                            throw e;
                        }
                    }
                } catch (Exception e12) {
                    e = e12;
                    g.a(d10);
                    throw e;
                }
            }
            d dVar = (d) bVar.f36590c;
            bVarB = bVar.f36589b;
            j jVar2 = bVar.f36588a;
            r.b(obj);
            dVarA = dVar;
            this = jVar2;
            objB = obj;
            D d12 = (D) objB;
            Bitmap.Config[] configArr2 = g.f65741a;
            F f11 = d12.f61299g;
            if (f11 == null) {
                throw new IllegalStateException("response body == null");
            }
            try {
                a6.a.b bVarH = this.h(bVarB, dVarA.f59065a, d12, dVarA.f59066b);
                String str3 = this.f36580a;
                try {
                    if (bVarH != null) {
                        o oVarG2 = this.g(bVarH);
                        p158h6.c cVarF2 = this.f(bVarH);
                        return new m(oVarG2, d(str3, cVarF2 != null ? (w) cVarF2.f59060b.getValue() : null), f.NETWORK);
                    }
                    if (f11.b() > 0) {
                        return new m(new Z5.t(f11.h(), new q(this.f36581b.f59636a), null), d(str3, f11.c()), d12.f61300h != null ? f.NETWORK : f.DISK);
                    }
                    g.a(d12);
                    jk.A aE = this.e();
                    bVar.f36588a = this;
                    bVar.f36589b = bVarH;
                    bVar.f36590c = d12;
                    bVar.f36593f = 2;
                    Object objB2 = this.b(aE, bVar);
                    if (objB2 != aVar2) {
                        bVar2 = bVarH;
                        obj = objB2;
                        jVar = this;
                        d10 = d12;
                        d11 = (D) obj;
                        Bitmap.Config[] configArr3 = g.f65741a;
                        f10 = d11.f61299g;
                        if (f10 != null) {
                            throw new IllegalStateException("response body == null");
                        }
                        jVar.getClass();
                        Z5.t tVar2 = new Z5.t(f10.h(), new q(jVar.f36581b.f59636a), null);
                        String strD2 = d(jVar.f36580a, f10.c());
                        if (d11.f61300h != null) {
                            fVar = f.NETWORK;
                        } else {
                            fVar = f.DISK;
                        }
                        return new m(tVar2, strD2, fVar);
                    }
                    return aVar2;
                } catch (Exception e13) {
                    bVar2 = bVarH;
                    e = e13;
                    d10 = d12;
                    g.a(d10);
                    throw e;
                }
            } catch (Exception e14) {
                e = e14;
                bVar2 = bVarB;
            }
        } catch (Exception e15) {
            e = e15;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(jk.A a10, c cVar) throws Throwable {
        k kVar;
        D d10;
        int i10;
        if (cVar instanceof k) {
            kVar = (k) cVar;
            int i11 = kVar.f36596c;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                kVar.f36596c = i11 - Integer.MIN_VALUE;
            } else {
                kVar = new k(this, cVar);
            }
        } else {
            kVar = new k(this, cVar);
        }
        Object objR = kVar.f36594a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i12 = kVar.f36596c;
        if (i12 == 0) {
            r.b(objR);
            Bitmap.Config[] configArr = g.f65741a;
            boolean zC = l.c(Looper.myLooper(), Looper.getMainLooper());
            t tVar = this.f36582c;
            if (!zC) {
                nk.e eVarA = ((InterfaceC5166e.a) tVar.getValue()).a(a10);
                kVar.f36596c = 1;
                C1709l c1709l = new C1709l(1, W.c(kVar));
                c1709l.s();
                h hVar = new h(eVarA, c1709l);
                eVarA.z0(hVar);
                c1709l.u(hVar);
                objR = c1709l.r();
                if (objR == aVar) {
                    return aVar;
                }
            } else {
                if (this.f36581b.f59649o.a()) {
                    throw new NetworkOnMainThreadException();
                }
                d10 = ((InterfaceC5166e.a) tVar.getValue()).a(a10).d();
            }
            if (!d10.c() || (i10 = d10.f61296d) == 304) {
                return d10;
            }
            F f10 = d10.f61299g;
            if (f10 != null) {
                g.a(f10);
            }
            StringBuilder sbC = C1334e.c(i10, "HTTP ", ": ");
            sbC.append(d10.f61295c);
            throw new p158h6.e(sbC.toString());
        }
        if (i12 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        r.b(objR);
        d10 = (D) objR;
        if (d10.c()) {
        }
        return d10;
    }

    public final wk.l c() {
        Object value = this.f36583d.getValue();
        l.d(value);
        return ((p008a6.a) value).c();
    }

    public final jk.A e() {
        jk.A.a aVar = new jk.A.a();
        aVar.h(this.f36580a);
        k kVar = this.f36581b;
        aVar.e(kVar.f59645j);
        for (Map.Entry<Class<?>, Object> entry : kVar.f59646k.f59665a.entrySet()) {
            Class<?> key = entry.getKey();
            l.e(key, "null cannot be cast to non-null type java.lang.Class<kotlin.Any>");
            aVar.g(key, entry.getValue());
        }
        p178i6.b bVar = kVar.f59648n;
        boolean zA = bVar.a();
        boolean zA2 = kVar.f59649o.a();
        if (!zA2 && zA) {
            aVar.c(C5165d.f61360o);
        } else if (!zA2 || zA) {
            if (!zA2 && !zA) {
                aVar.c(f36579g);
            }
        } else if (bVar.e()) {
            aVar.c(C5165d.f61359n);
        } else {
            aVar.c(f36578f);
        }
        return aVar.b();
    }

    public final p158h6.c f(a6.a.b bVar) throws Throwable {
        Throwable th2;
        p158h6.c cVar;
        try {
            C cB = v.b(c().i(bVar.getMetadata()));
            try {
                cVar = new p158h6.c(cB);
                try {
                    cB.close();
                    th2 = null;
                } catch (Throwable th3) {
                    th2 = th3;
                }
            } catch (Throwable th4) {
                try {
                    cB.close();
                } catch (Throwable th5) {
                    L0.a.g(th4, th5);
                }
                th2 = th4;
                cVar = null;
            }
            if (th2 != null) {
                throw th2;
            }
            l.d(cVar);
            return cVar;
        } catch (IOException unused) {
            return null;
        }
    }

    public final o g(a6.a.b bVar) {
        z data = bVar.getData();
        wk.l lVarC = c();
        String str = this.f36581b.f59644i;
        if (str == null) {
            str = this.f36580a;
        }
        return new o(data, lVarC, str, bVar);
    }

    /* JADX WARN: Code duplicated, block: B:82:0x0126 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x0128  */
    public final a6.a.b h(a6.a.b bVar, jk.A a10, D d10, p158h6.c cVar) {
        a6.f.a aVarA;
        Throwable th2;
        Unit unit;
        Long lValueOf;
        Unit unit2;
        k kVar = this.f36581b;
        Throwable th3 = null;
        if (kVar.f59648n.e()) {
            boolean z10 = this.f36584e;
            jk.t tVar = d10.f61298f;
            if (!z10 || (!a10.a().f61362b && !d10.a().f61362b && !l.c(tVar.d("Vary"), "*"))) {
                if (bVar != null) {
                    aVarA = bVar.r0();
                } else {
                    p008a6.a aVar = (p008a6.a) this.f36583d.getValue();
                    if (aVar != null) {
                        String str = kVar.f59644i;
                        if (str == null) {
                            str = this.f36580a;
                        }
                        aVarA = aVar.a(str);
                    } else {
                        aVarA = null;
                    }
                }
                try {
                    if (aVarA != null) {
                        try {
                            if (d10.f61296d != 304 || cVar == null) {
                                B bA = v.a(c().h(aVarA.b()));
                                try {
                                    new p158h6.c(d10).a(bA);
                                    unit = Unit.f62964a;
                                    try {
                                        bA.close();
                                        th2 = null;
                                    } catch (Throwable th4) {
                                        th2 = th4;
                                    }
                                } catch (Throwable th5) {
                                    try {
                                        bA.close();
                                    } catch (Throwable th6) {
                                        L0.a.g(th5, th6);
                                    }
                                    th2 = th5;
                                    unit = null;
                                }
                                if (th2 != null) {
                                    throw th2;
                                }
                                l.d(unit);
                                B bA2 = v.a(c().h(aVarA.f28820a.b(1)));
                                try {
                                    F f10 = d10.f61299g;
                                    l.d(f10);
                                    lValueOf = Long.valueOf(f10.h().T(bA2));
                                    try {
                                        bA2.close();
                                    } catch (Throwable th7) {
                                        th3 = th7;
                                    }
                                } catch (Throwable th8) {
                                    try {
                                        bA2.close();
                                    } catch (Throwable th9) {
                                        L0.a.g(th8, th9);
                                    }
                                    th3 = th8;
                                    lValueOf = null;
                                }
                                if (th3 != null) {
                                    throw th3;
                                }
                                l.d(lValueOf);
                            } else {
                                D.a aVarH = d10.h();
                                aVarH.c(d.a.a(cVar.f59064f, tVar));
                                D dA = aVarH.a();
                                B bA3 = v.a(c().h(aVarA.b()));
                                try {
                                    new p158h6.c(dA).a(bA3);
                                    unit2 = Unit.f62964a;
                                    try {
                                        bA3.close();
                                    } catch (Throwable th10) {
                                        th3 = th10;
                                    }
                                } catch (Throwable th11) {
                                    try {
                                        bA3.close();
                                    } catch (Throwable th12) {
                                        L0.a.g(th11, th12);
                                    }
                                    th3 = th11;
                                    unit2 = null;
                                }
                                if (th3 != null) {
                                    throw th3;
                                }
                                l.d(unit2);
                            }
                            a6.f.b bVarA = aVarA.a();
                            g.a(d10);
                            return bVarA;
                        } catch (Exception e10) {
                            Bitmap.Config[] configArr = g.f65741a;
                            try {
                                aVarA.f28820a.a(false);
                            } catch (Exception unused) {
                            }
                            throw e10;
                        }
                    }
                } catch (Throwable th13) {
                    g.a(d10);
                    throw th13;
                }
            } else if (bVar != null) {
                g.a(bVar);
            }
        } else if (bVar != null) {
            g.a(bVar);
        }
        return null;
    }
}
