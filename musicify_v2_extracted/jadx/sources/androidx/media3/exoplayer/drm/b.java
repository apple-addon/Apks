package androidx.media3.exoplayer.drm;

import C3.C1005x;
import C3.d0;
import J3.R0;
import R3.D;
import Uf.E;
import Uf.L;
import Uf.l0;
import android.annotation.SuppressLint;
import android.media.ResourceBusyException;
import android.media.UnsupportedSchemeException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Base64;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import p509z3.A;
import p509z3.C7048k;
import p509z3.C7053p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final UUID f31881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F9.g f31882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x f31883d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap<String, String> f31884e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f31885f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f31886g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f31887h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e f31888i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final V3.i f31889j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final f f31890k;
    public final long l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f31891m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Set<d> f31892n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Set<androidx.media3.exoplayer.drm.a> f31893o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f31894p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public p f31895q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public androidx.media3.exoplayer.drm.a f31896r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public androidx.media3.exoplayer.drm.a f31897s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Looper f31898t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Handler f31899u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public byte[] f31900v;
    public R0 w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public volatile HandlerC0375b f31901x;

    /* JADX INFO: compiled from: MusicApp */
    public class a {
        public a() {
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.drm.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @SuppressLint({"HandlerLeak"})
    public class HandlerC0375b extends Handler {
        public HandlerC0375b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            byte[] bArr = (byte[]) message.obj;
            if (bArr == null) {
                return;
            }
            C1005x.b("handleMessage() sessionId: " + Base64.encodeToString(bArr, 2));
            for (androidx.media3.exoplayer.drm.a aVar : b.this.f31891m) {
                aVar.l();
                if (Arrays.equals(aVar.w, bArr)) {
                    int i10 = message.what;
                    C1005x.b("onMediaDrmEvent() what: " + i10);
                    if (i10 != 2) {
                        return;
                    }
                    C1005x.b("onKeysRequired() mode: 0 state: " + aVar.f31864q);
                    if (aVar.f31864q == 4) {
                        int i11 = d0.f1720a;
                        aVar.f(false);
                        return;
                    }
                    return;
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends Exception {
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d implements k.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j.a f31904a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public androidx.media3.exoplayer.drm.f f31905b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f31906c;

        public d(j.a aVar) {
            this.f31904a = aVar;
        }

        @Override // androidx.media3.exoplayer.drm.k.b
        public final void release() {
            C1005x.b("release()");
            Handler handler = b.this.f31899u;
            handler.getClass();
            d0.S(handler, new D(this, 1));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e implements androidx.media3.exoplayer.drm.a.InterfaceC0374a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HashSet f31908a = new HashSet();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public androidx.media3.exoplayer.drm.a f31909b;

        /* JADX WARN: Multi-variable type inference failed */
        public final void a(Exception exc, boolean z10) {
            this.f31909b = null;
            HashSet hashSet = this.f31908a;
            E eY = E.y(hashSet);
            hashSet.clear();
            E.b bVarListIterator = eY.listIterator(0);
            while (bVarListIterator.hasNext()) {
                androidx.media3.exoplayer.drm.a aVar = (androidx.media3.exoplayer.drm.a) bVarListIterator.next();
                aVar.getClass();
                C1005x.b("onProvisionError() error: " + exc.getMessage() + " thrownByExoMediaDrm: " + z10);
                aVar.h(z10 ? 1 : 3, exc);
            }
        }

        public final void b(androidx.media3.exoplayer.drm.a aVar) {
            this.f31908a.add(aVar);
            if (this.f31909b != null) {
                return;
            }
            this.f31909b = aVar;
            aVar.getClass();
            C1005x.b("provision()");
            p.b provisionRequest = aVar.f31851c.getProvisionRequest();
            aVar.f31848A = provisionRequest;
            androidx.media3.exoplayer.drm.a.c cVar = aVar.f31867t;
            int i10 = d0.f1720a;
            provisionRequest.getClass();
            cVar.a(1, provisionRequest, true);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class f implements androidx.media3.exoplayer.drm.a.b {
        public f() {
        }
    }

    public b(UUID uuid, x xVar, HashMap map, boolean z10, int[] iArr, boolean z11, V3.i iVar) {
        F9.g gVar = t.f31961d;
        uuid.getClass();
        F3.m.m("Use C.CLEARKEY_UUID instead", !C7048k.f86766c.equals(uuid));
        this.f31881b = uuid;
        this.f31882c = gVar;
        this.f31883d = xVar;
        this.f31884e = map;
        this.f31885f = z10;
        this.f31886g = iArr;
        this.f31887h = z11;
        this.f31889j = iVar;
        this.f31888i = new e();
        this.f31890k = new f();
        this.f31891m = new ArrayList();
        this.f31892n = Collections.newSetFromMap(new IdentityHashMap());
        this.f31893o = Collections.newSetFromMap(new IdentityHashMap());
        this.l = 300000L;
    }

    public static boolean f(androidx.media3.exoplayer.drm.a aVar) {
        aVar.l();
        if (aVar.f31864q != 1) {
            return false;
        }
        androidx.media3.exoplayer.drm.f.a error = aVar.getError();
        error.getClass();
        Throwable cause = error.getCause();
        return (cause instanceof ResourceBusyException) || m.b(cause);
    }

    public static ArrayList j(C7053p c7053p, UUID uuid, boolean z10) {
        ArrayList arrayList = new ArrayList(c7053p.f86823d);
        for (int i10 = 0; i10 < c7053p.f86823d; i10++) {
            C7053p.b bVar = c7053p.f86820a[i10];
            if ((bVar.a(uuid) || (C7048k.f86767d.equals(uuid) && bVar.a(C7048k.f86766c))) && (bVar.f86828e != null || z10)) {
                arrayList.add(bVar);
            }
            if (C7048k.f86770g.equals(bVar.f86825b)) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    @Override // androidx.media3.exoplayer.drm.k
    public final int a(p509z3.r rVar) {
        m(false);
        p pVar = this.f31895q;
        pVar.getClass();
        int iF = pVar.f();
        C7053p c7053p = rVar.f86919s;
        if (c7053p == null) {
            int iH = A.h(rVar.f86915o);
            int i10 = 0;
            while (true) {
                int[] iArr = this.f31886g;
                if (i10 >= iArr.length) {
                    i10 = -1;
                    break;
                }
                if (iArr[i10] == iH) {
                    break;
                }
                i10++;
            }
            if (i10 == -1) {
                return 0;
            }
        } else if (this.f31900v == null) {
            UUID uuid = this.f31881b;
            if (j(c7053p, uuid, true).isEmpty()) {
                if (c7053p.f86823d == 1 && c7053p.f86820a[0].a(C7048k.f86766c)) {
                    C1005x.g("DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uuid);
                }
                return 1;
            }
            String str = c7053p.f86822c;
            if (str != null && !C.CENC_TYPE_cenc.equals(str) && !C.CENC_TYPE_cbcs.equals(str) && (C.CENC_TYPE_cbc1.equals(str) || C.CENC_TYPE_cens.equals(str))) {
                return 1;
            }
        }
        return iF;
    }

    @Override // androidx.media3.exoplayer.drm.k
    public final androidx.media3.exoplayer.drm.f b(j.a aVar, p509z3.r rVar) {
        byte[] bArr = this.f31900v;
        C1005x.b("acquireSession() prepareCallsCount: " + this.f31894p + " format: " + rVar + " nonce: null");
        m(false);
        F3.m.y(this.f31894p > 0);
        this.f31898t.getClass();
        return e(this.f31898t, aVar, rVar, true, bArr);
    }

    @Override // androidx.media3.exoplayer.drm.k
    public final k.b c(j.a aVar, final p509z3.r rVar) {
        final byte[] bArr = this.f31900v;
        C1005x.b("preacquireSession() prepareCallsCount: " + this.f31894p + " format: " + rVar);
        F3.m.y(this.f31894p > 0);
        this.f31898t.getClass();
        final d dVar = new d(aVar);
        Handler handler = this.f31899u;
        handler.getClass();
        handler.post(new Runnable() { // from class: androidx.media3.exoplayer.drm.c
            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder sb2 = new StringBuilder("acquire() IN prepareCallsCount: ");
                b.d dVar2 = dVar;
                b bVar = b.this;
                sb2.append(bVar.f31894p);
                sb2.append(" isReleased: ");
                sb2.append(dVar2.f31906c);
                C1005x.b(sb2.toString());
                if (bVar.f31894p == 0 || dVar2.f31906c) {
                    return;
                }
                Looper looper = bVar.f31898t;
                looper.getClass();
                dVar2.f31905b = bVar.e(looper, dVar2.f31904a, rVar, false, bArr);
                bVar.f31892n.add(dVar2);
                C1005x.b("acquire() OUT");
            }
        });
        return dVar;
    }

    @Override // androidx.media3.exoplayer.drm.k
    public final void d(Looper looper, R0 r10) {
        synchronized (this) {
            try {
                Looper looper2 = this.f31898t;
                if (looper2 == null) {
                    this.f31898t = looper;
                    this.f31899u = new Handler(looper);
                } else {
                    F3.m.y(looper2 == looper);
                    this.f31899u.getClass();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.w = r10;
    }

    public final androidx.media3.exoplayer.drm.f e(Looper looper, j.a aVar, p509z3.r rVar, boolean z10, byte[] bArr) {
        ArrayList arrayListI;
        b bVar;
        if (this.f31901x == null) {
            this.f31901x = new HandlerC0375b(looper);
        }
        StringBuilder sb2 = new StringBuilder("acquireSession() IN format: ");
        sb2.append(rVar);
        sb2.append(" offlineLicenseKeySetId: ");
        sb2.append(bArr != null ? Base64.encodeToString(bArr, 2) : "null");
        C1005x.b(sb2.toString());
        androidx.media3.exoplayer.drm.a aVar2 = null;
        if (rVar.f86919s == null) {
            int iH = A.h(rVar.f86915o);
            p pVar = this.f31895q;
            pVar.getClass();
            if (pVar.f() != 2 || !q.f31956c) {
                int[] iArr = this.f31886g;
                int i10 = 0;
                while (true) {
                    if (i10 >= iArr.length) {
                        i10 = -1;
                        break;
                    }
                    if (iArr[i10] == iH) {
                        break;
                    }
                    i10++;
                }
                if (i10 != -1 && pVar.f() != 1) {
                    androidx.media3.exoplayer.drm.a aVar3 = this.f31896r;
                    if (aVar3 == null) {
                        E.b bVar2 = E.f22670b;
                        bVar = this;
                        androidx.media3.exoplayer.drm.a aVarH = bVar.h(l0.f22820e, true, null, z10, this.f31900v);
                        bVar.f31891m.add(aVarH);
                        bVar.f31896r = aVarH;
                    } else {
                        bVar = this;
                        aVar3.c(null);
                    }
                    aVar2 = bVar.f31896r;
                }
            }
            C1005x.b("acquireSession() OUT Content is not encrypted");
            return aVar2;
        }
        if (bArr == null) {
            try {
                arrayListI = i(rVar);
            } catch (c e10) {
                if (aVar != null) {
                    aVar.d(e10);
                }
                return new o(new androidx.media3.exoplayer.drm.f.a(6003, e10));
            }
        } else {
            arrayListI = null;
        }
        C1005x.b("acquireSession() multiSession: " + this.f31885f);
        if (this.f31885f) {
            C1005x.b("acquireSession() Only use an existing session if it has matching init data");
            for (androidx.media3.exoplayer.drm.a aVar4 : this.f31891m) {
                if (Objects.equals(aVar4.f31849a, arrayListI)) {
                    aVar4.l();
                    byte[] bArr2 = aVar4.f31870x;
                    if (bArr2 == null || bArr == null) {
                        C1005x.b("acquireSession() found session!");
                    } else if (Arrays.equals(bArr, bArr2)) {
                        C1005x.b("acquireSession() FOUND with same offlineLicenseKeySetId: " + Base64.encodeToString(bArr, 2));
                    }
                    aVar2 = aVar4;
                    break;
                }
            }
        } else {
            aVar2 = this.f31897s;
        }
        if (aVar2 != null) {
            aVar2.c(aVar);
            return aVar2;
        }
        if (bArr != null) {
            try {
                arrayListI = i(rVar);
            } catch (c e11) {
                if (aVar != null) {
                    aVar.d(e11);
                }
                return new o(new androidx.media3.exoplayer.drm.f.a(6003, e11));
            }
        }
        ArrayList arrayList = arrayListI;
        C1005x.b("acquireSession() create a new session");
        androidx.media3.exoplayer.drm.a aVarH2 = h(arrayList, false, aVar, z10, bArr);
        if (!this.f31885f) {
            this.f31897s = aVarH2;
        }
        this.f31891m.add(aVarH2);
        return aVarH2;
    }

    public final androidx.media3.exoplayer.drm.a g(List list, boolean z10, j.a aVar, byte[] bArr) {
        this.f31895q.getClass();
        boolean z11 = this.f31887h | z10;
        StringBuilder sb2 = new StringBuilder("createAndAcquireSession() IN isPlaceholderSession: ");
        sb2.append(z10);
        sb2.append("sessionKeepaliveMs: ");
        long j10 = this.l;
        sb2.append(j10);
        C1005x.b(sb2.toString());
        p pVar = this.f31895q;
        Looper looper = this.f31898t;
        looper.getClass();
        R0 r10 = this.w;
        r10.getClass();
        androidx.media3.exoplayer.drm.a aVar2 = new androidx.media3.exoplayer.drm.a(this.f31881b, pVar, this.f31888i, this.f31890k, list, z11, z10, bArr, this.f31884e, this.f31883d, looper, this.f31889j, r10);
        C1005x.b("createAndAcquireSession() acquire the session...");
        aVar2.c(aVar);
        if (j10 != C.TIME_UNSET) {
            C1005x.b("createAndAcquireSession() aquire the session more than once to keep it alive");
            aVar2.c(null);
        }
        C1005x.b("createAndAcquireSession() OUT");
        return aVar2;
    }

    public final androidx.media3.exoplayer.drm.a h(List list, boolean z10, j.a aVar, boolean z11, byte[] bArr) {
        C1005x.b("createAndAcquireSessionWithRetry() IN");
        androidx.media3.exoplayer.drm.a aVarG = g(list, z10, aVar, bArr);
        boolean zF = f(aVarG);
        long j10 = this.l;
        Set<androidx.media3.exoplayer.drm.a> set = this.f31893o;
        if (zF && !set.isEmpty()) {
            Iterator it = L.y(set).iterator();
            while (it.hasNext()) {
                ((androidx.media3.exoplayer.drm.f) it.next()).d(null);
            }
            aVarG.d(aVar);
            if (j10 != C.TIME_UNSET) {
                aVarG.d(null);
            }
            aVarG = g(list, z10, aVar, bArr);
        }
        if (f(aVarG) && z11 && !this.f31892n.isEmpty()) {
            l();
            if (!set.isEmpty()) {
                Iterator it2 = L.y(set).iterator();
                while (it2.hasNext()) {
                    ((androidx.media3.exoplayer.drm.f) it2.next()).d(null);
                }
            }
            aVarG.d(aVar);
            if (j10 != C.TIME_UNSET) {
                aVarG.d(null);
            }
            aVarG = g(list, z10, aVar, bArr);
        }
        C1005x.b("createAndAcquireSessionWithRetry() OUT");
        return aVarG;
    }

    public final ArrayList i(p509z3.r rVar) throws c {
        C7053p c7053p = rVar.f86919s;
        c7053p.getClass();
        UUID uuid = this.f31881b;
        ArrayList arrayListJ = j(c7053p, uuid, false);
        C1005x.b("acquireSession() numOfSchemeDatas: " + arrayListJ.size());
        if (!arrayListJ.isEmpty()) {
            return arrayListJ;
        }
        C1005x.b("acquireSession() OUT MissingSchemeDataException");
        throw new c("Media does not support uuid: " + uuid);
    }

    public final void k() {
        C1005x.b("maybeReleaseMediaDrm()");
        if (this.f31895q != null && this.f31894p == 0 && this.f31891m.isEmpty() && this.f31892n.isEmpty()) {
            p pVar = this.f31895q;
            pVar.getClass();
            pVar.release();
            this.f31895q = null;
        }
    }

    public final void l() {
        C1005x.b("releaseAllPreacquiredSessions()");
        Iterator it = L.y(this.f31892n).iterator();
        while (it.hasNext()) {
            ((d) it.next()).release();
        }
    }

    public final void m(boolean z10) {
        if (z10 && this.f31898t == null) {
            C1005x.h("DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        Thread threadCurrentThread = Thread.currentThread();
        Looper looper = this.f31898t;
        looper.getClass();
        if (threadCurrentThread != looper.getThread()) {
            C1005x.h("DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.f31898t.getThread().getName(), new IllegalStateException());
        }
    }

    @Override // androidx.media3.exoplayer.drm.k
    public final void prepare() {
        p nVar;
        StringBuilder sb2 = new StringBuilder("prepare() prepareCallsCount: ");
        sb2.append(this.f31894p);
        sb2.append(" sessionKeepaliveMs: ");
        long j10 = this.l;
        sb2.append(j10);
        C1005x.b(sb2.toString());
        m(true);
        int i10 = this.f31894p;
        this.f31894p = i10 + 1;
        if (i10 != 0) {
            return;
        }
        if (this.f31895q == null) {
            StringBuilder sb3 = new StringBuilder("prepare() aquireExoMediaDrm uuid: ");
            UUID uuid = this.f31881b;
            sb3.append(uuid);
            C1005x.b(sb3.toString());
            this.f31882c.getClass();
            try {
                try {
                    nVar = new t(uuid);
                } catch (z unused) {
                    C1005x.d("Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
                    nVar = new n();
                }
                this.f31895q = nVar;
                nVar.e(new a());
                return;
            } catch (UnsupportedSchemeException e10) {
                throw new z(e10);
            } catch (Exception e11) {
                throw new z(e11);
            }
        }
        if (j10 == C.TIME_UNSET) {
            return;
        }
        C1005x.b("prepare() reacquire the keepalive for any active session");
        int i11 = 0;
        while (true) {
            ArrayList arrayList = this.f31891m;
            if (i11 >= arrayList.size()) {
                return;
            }
            ((androidx.media3.exoplayer.drm.a) arrayList.get(i11)).c(null);
            i11++;
        }
    }

    @Override // androidx.media3.exoplayer.drm.k
    public final void release() {
        StringBuilder sb2 = new StringBuilder("release() prepareCallsCount: ");
        sb2.append(this.f31894p);
        sb2.append(" sessionKeepaliveMs: ");
        long j10 = this.l;
        sb2.append(j10);
        C1005x.b(sb2.toString());
        m(true);
        int i10 = this.f31894p - 1;
        this.f31894p = i10;
        if (i10 != 0) {
            return;
        }
        if (j10 != C.TIME_UNSET) {
            ArrayList arrayList = new ArrayList(this.f31891m);
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                ((androidx.media3.exoplayer.drm.a) arrayList.get(i11)).d(null);
            }
        }
        l();
        k();
    }
}
