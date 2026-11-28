package androidx.media3.exoplayer.drm;

import C3.C0998p;
import C3.C1005x;
import C3.d0;
import J3.R0;
import R3.C1867q;
import Uf.E;
import android.annotation.SuppressLint;
import android.media.DeniedByServerException;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Base64;
import android.util.Pair;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.drm.WidevineUtil;
import java.io.IOException;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import p509z3.C7048k;
import p509z3.C7053p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements androidx.media3.exoplayer.drm.f {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public p.b f31848A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<C7053p.b> f31849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractCollection f31850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p f31851c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InterfaceC0374a f31852d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f31853e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f31854f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f31855g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap<String, String> f31856h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0998p<j.a> f31857i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final V3.i f31858j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final R0 f31859k;
    public final x l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final UUID f31860m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Looper f31861n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final e f31862o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Object f31863p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f31864q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f31865r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public HandlerThread f31866s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public c f31867t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public H3.b f31868u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public androidx.media3.exoplayer.drm.f.a f31869v;
    public byte[] w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public byte[] f31870x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public p.a f31871y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public v.a f31872z;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.drm.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC0374a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
    }

    /* JADX INFO: compiled from: MusicApp */
    @SuppressLint({"HandlerLeak"})
    public class c extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f31873a;

        public c(Looper looper) {
            super(looper);
        }

        public final void a(int i10, Object obj, boolean z10) {
            obtainMessage(i10, new d(C1867q.f16792g.getAndIncrement(), z10, SystemClock.elapsedRealtime(), obj)).sendToTarget();
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Object aVar;
            C1867q c1867q;
            d dVar = (d) message.obj;
            try {
                int i10 = message.what;
                if (i10 == 1) {
                    C1005x.b("RequestHandler::handleMessage() MSG_PROVISION executeProvisionRequest uuid: " + a.this.f31860m);
                    a aVar2 = a.this;
                    aVar = aVar2.l.executeProvisionRequest(aVar2.f31860m, (p.b) dVar.f31878d);
                } else if (i10 == 2) {
                    C1005x.b("RequestHandler::handleMessage() MSG_KEYS executeKeyRequest uuid: " + a.this.f31860m);
                    a aVar3 = a.this;
                    x.a aVarExecuteLicenseKeyRequest = aVar3.l.executeLicenseKeyRequest(aVar3.f31860m, (p.a) dVar.f31878d);
                    synchronized (a.this.f31863p) {
                        try {
                            v.a aVar4 = a.this.f31872z;
                            if (aVar4 != null && (c1867q = aVarExecuteLicenseKeyRequest.f31969b) != null) {
                                aVar4.f31967a.c(new C1867q(c1867q.f16793a, c1867q.f16794b, c1867q.f16795c, c1867q.f16796d, SystemClock.elapsedRealtime() - dVar.f31877c, c1867q.f16798f));
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    aVar = aVarExecuteLicenseKeyRequest;
                } else {
                    if (i10 != 3) {
                        throw new RuntimeException();
                    }
                    C1005x.b("RequestHandler::handleMessage() MSG_CERT executeKeyRequest uuid: " + a.this.f31860m);
                    byte[] bArrD = a.this.f31851c.d();
                    if (bArrD.length == 0) {
                        a aVar5 = a.this;
                        aVar = aVar5.l.executeCertRequest(aVar5.f31860m);
                    } else {
                        C1005x.b("RequestHandler::handleMessage() FOUND A LOCAL CERT");
                        aVar = new x.a(bArrD);
                    }
                }
            } catch (y e10) {
                d dVar2 = (d) message.obj;
                aVar = e10;
                if (dVar2.f31876b) {
                    int i11 = dVar2.f31879e + 1;
                    dVar2.f31879e = i11;
                    aVar = e10;
                    if (i11 <= a.this.f31858j.getMinimumLoadableRetryCount(3)) {
                        C1867q c1867q2 = new C1867q(e10.f31974a, e10.f31975b, e10.f31976c, SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime() - dVar2.f31877c, e10.f31977d);
                        long jA = a.this.f31858j.a(new V3.i.c(dVar2.f31879e, e10.getCause() instanceof IOException ? (IOException) e10.getCause() : new f(e10.getCause())));
                        aVar = e10;
                        if (jA != C.TIME_UNSET) {
                            synchronized (a.this.f31863p) {
                                v.a aVar6 = a.this.f31872z;
                                if (aVar6 != null) {
                                    aVar6.f31967a.c(c1867q2);
                                }
                                synchronized (this) {
                                    try {
                                        if (!this.f31873a) {
                                            sendMessageDelayed(Message.obtain(message), jA);
                                            return;
                                        }
                                        aVar = e10;
                                    } catch (Throwable th3) {
                                        throw th3;
                                    }
                                }
                            }
                        }
                    }
                }
            } catch (Exception e11) {
                C1005x.h("Key/provisioning request produced an unexpected exception. Not retrying.", e11);
                aVar = e11;
            }
            V3.i iVar = a.this.f31858j;
            long j10 = dVar.f31875a;
            iVar.getClass();
            synchronized (this) {
                try {
                    if (!this.f31873a) {
                        a.this.f31862o.obtainMessage(message.what, Pair.create(dVar.f31878d, aVar)).sendToTarget();
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f31875a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f31876b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f31877c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Object f31878d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f31879e;

        public d(long j10, boolean z10, long j11, Object obj) {
            this.f31875a = j10;
            this.f31876b = z10;
            this.f31877c = j11;
            this.f31878d = obj;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @SuppressLint({"HandlerLeak"})
    public class e extends Handler {
        public e(Looper looper) {
            super(looper);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            v vVar;
            Set<j.a> set;
            Pair pair = (Pair) message.obj;
            Object obj = pair.first;
            Object obj2 = pair.second;
            int i10 = message.what;
            if (i10 == 1) {
                C1005x.b("ResponseHandler::handleMessage() MSG_PROVISION");
                a aVar = a.this;
                if (obj == aVar.f31848A) {
                    if (aVar.f31864q == 2 || aVar.g()) {
                        aVar.f31848A = null;
                        boolean z10 = obj2 instanceof Exception;
                        InterfaceC0374a interfaceC0374a = aVar.f31852d;
                        if (z10) {
                            ((androidx.media3.exoplayer.drm.b.e) interfaceC0374a).a((Exception) obj2, false);
                            return;
                        }
                        try {
                            aVar.f31851c.provideProvisionResponse(((x.a) obj2).f31968a);
                            androidx.media3.exoplayer.drm.b.e eVar = (androidx.media3.exoplayer.drm.b.e) interfaceC0374a;
                            eVar.f31909b = null;
                            HashSet hashSet = eVar.f31908a;
                            E eY = E.y(hashSet);
                            hashSet.clear();
                            E.b bVarListIterator = eY.listIterator(0);
                            while (bVarListIterator.hasNext()) {
                                a aVar2 = (a) bVarListIterator.next();
                                aVar2.getClass();
                                C1005x.b("onProvisionCompleted()");
                                if (aVar2.j()) {
                                    aVar2.f(true);
                                }
                            }
                            return;
                        } catch (Exception e10) {
                            ((androidx.media3.exoplayer.drm.b.e) interfaceC0374a).a(e10, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            if (i10 != 2) {
                if (i10 != 3) {
                    return;
                }
                C1005x.b("ResponseHandler::handleMessage() MSG_CERT");
                a aVar3 = a.this;
                aVar3.getClass();
                C1005x.b("onCertificateResponse() IN");
                if (!aVar3.g()) {
                    C1005x.b("onCertificateResponse() This event is stale");
                    return;
                }
                if (obj2 instanceof Exception) {
                    Exception exc = (Exception) obj2;
                    C1005x.d("onCertificateResponse() ERROR " + exc.getMessage());
                    aVar3.i(exc, false);
                    return;
                }
                try {
                    byte[] bArr = ((x.a) obj2).f31968a;
                    C1005x.b("onCertificateResponse() certificateData: " + bArr.length);
                    aVar3.f31851c.a(bArr);
                    if (aVar3.j()) {
                        aVar3.f(true);
                    }
                } catch (Exception e11) {
                    C1005x.d("onCertificateResponse() ERROR " + e11.getMessage());
                    aVar3.i(e11, false);
                }
                C1005x.b("onCertificateResponse() OUT");
                return;
            }
            C1005x.b("ResponseHandler::handleMessage() MSG_KEYS");
            a aVar4 = a.this;
            if (obj != aVar4.f31871y || !aVar4.g()) {
                C1005x.b("onKeyResponse() This event is stale");
                if (obj2 instanceof Exception) {
                    C1005x.b("onKeyResponse() stale response is an Exception");
                    aVar4.i((Exception) obj2, false);
                    return;
                }
                return;
            }
            synchronized (aVar4.f31863p) {
                v.a aVar5 = aVar4.f31872z;
                aVar5.getClass();
                vVar = new v();
                aVar5.f31967a.g();
                aVar4.f31872z = null;
            }
            if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                C1005x.b("onKeyResponse() response is an Exception");
                aVar4.i((Throwable) obj2, false);
                return;
            }
            try {
                androidx.media3.exoplayer.drm.e eVar2 = ((x.a) obj2).f31970c;
                byte[] bArr2 = eVar2.f31917c;
                C1005x.b("onKeyResponse() mode: 0, status: 0");
                C1005x.b("onKeyResponse() pushing keys sessionId: " + d0.a0(aVar4.w) + " key: " + d0.a0(bArr2));
                byte[] bArrProvideKeyResponse = aVar4.f31851c.provideKeyResponse(aVar4.w, bArr2);
                StringBuilder sb2 = new StringBuilder("onKeyResponse() keySetIdLen: ");
                sb2.append(bArrProvideKeyResponse != null ? bArrProvideKeyResponse.length : -1);
                C1005x.b(sb2.toString());
                if (aVar4.f31870x != null && bArrProvideKeyResponse != null && bArrProvideKeyResponse.length != 0) {
                    aVar4.f31870x = bArrProvideKeyResponse;
                    androidx.media3.exoplayer.drm.e.a aVarA = eVar2.a();
                    aVarA.f31925c = bArrProvideKeyResponse;
                    new androidx.media3.exoplayer.drm.e(aVarA);
                }
                if (eVar2.f31915a != C.TIME_UNSET || eVar2.f31918d != C.TIME_UNSET) {
                    System.currentTimeMillis();
                }
                aVar4.f31864q = 4;
                C1005x.b("onKeyResponse() state: " + aVar4.f31864q + " drmKeysLoaded");
                C0998p<j.a> c0998p = aVar4.f31857i;
                synchronized (c0998p.f1798a) {
                    set = c0998p.f1800c;
                }
                Iterator<j.a> it = set.iterator();
                while (it.hasNext()) {
                    it.next().a(vVar);
                }
            } catch (Exception | NoSuchMethodError e12) {
                C1005x.d("onKeyResponse() ERROR " + e12.getMessage());
                aVar4.i(e12, true);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends IOException {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(UUID uuid, p pVar, InterfaceC0374a interfaceC0374a, b bVar, List list, boolean z10, boolean z11, byte[] bArr, HashMap map, x xVar, Looper looper, V3.i iVar, R0 r10) {
        this.f31860m = uuid;
        this.f31852d = interfaceC0374a;
        this.f31853e = bVar;
        this.f31851c = pVar;
        this.f31854f = z10;
        this.f31855g = z11;
        if (bArr != null) {
            StringBuilder sb2 = new StringBuilder("DefaultDrmSession() offlineLicenseKeySetId: ");
            int i10 = d0.f1720a;
            sb2.append(Base64.encodeToString(bArr, 2));
            sb2.append(" hasSchemaData: ");
            sb2.append(list != 0);
            C1005x.b(sb2.toString());
            this.f31870x = bArr;
            this.f31850b = (AbstractCollection) list;
            this.f31849a = null;
        } else {
            this.f31850b = null;
            C1005x.b("DefaultDrmSession() numOfSchemeDatas: " + list.size());
            this.f31849a = Collections.unmodifiableList(list);
        }
        this.f31856h = map;
        this.l = xVar;
        this.f31857i = new C0998p<>();
        this.f31858j = iVar;
        this.f31859k = r10;
        this.f31864q = 2;
        this.f31861n = looper;
        this.f31862o = new e(looper);
        this.f31863p = new Object();
    }

    @Override // androidx.media3.exoplayer.drm.f
    public final UUID a() {
        l();
        return this.f31860m;
    }

    @Override // androidx.media3.exoplayer.drm.f
    public final H3.b b() {
        l();
        return this.f31868u;
    }

    @Override // androidx.media3.exoplayer.drm.f
    public final void c(j.a aVar) {
        l();
        C1005x.b("acquire() IN currReferenceCount: " + this.f31865r);
        if (this.f31865r < 0) {
            C1005x.d("acquire() Session reference count less than zero: " + this.f31865r);
            this.f31865r = 0;
        }
        if (aVar != null) {
            C0998p<j.a> c0998p = this.f31857i;
            synchronized (c0998p.f1798a) {
                try {
                    ArrayList arrayList = new ArrayList(c0998p.f1801d);
                    arrayList.add(aVar);
                    c0998p.f1801d = Collections.unmodifiableList(arrayList);
                    Integer num = (Integer) c0998p.f1799b.get(aVar);
                    if (num == null) {
                        HashSet hashSet = new HashSet(c0998p.f1800c);
                        hashSet.add(aVar);
                        c0998p.f1800c = Collections.unmodifiableSet(hashSet);
                    }
                    c0998p.f1799b.put(aVar, Integer.valueOf(num != null ? num.intValue() + 1 : 1));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        int i10 = this.f31865r + 1;
        this.f31865r = i10;
        if (i10 == 1) {
            F3.m.y(this.f31864q == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.f31866s = handlerThread;
            handlerThread.start();
            this.f31867t = new c(this.f31866s.getLooper());
            if (j()) {
                f(true);
            }
        } else if (aVar != null && g() && this.f31857i.d(aVar) == 1) {
            aVar.c(this.f31864q);
        }
        androidx.media3.exoplayer.drm.b bVar = androidx.media3.exoplayer.drm.b.this;
        if (bVar.l != C.TIME_UNSET) {
            bVar.f31893o.remove(this);
            Handler handler = bVar.f31899u;
            handler.getClass();
            handler.removeCallbacksAndMessages(this);
        }
    }

    @Override // androidx.media3.exoplayer.drm.f
    public final void d(j.a aVar) {
        l();
        C1005x.b("release() IN sessionId: " + d0.a0(this.w) + " referenceCount: " + this.f31865r);
        int i10 = this.f31865r;
        if (i10 <= 0) {
            C1005x.d("release() called on a session that's already fully released.");
            return;
        }
        int i11 = i10 - 1;
        this.f31865r = i11;
        if (i11 == 0) {
            this.f31864q = 0;
            this.f31862o.removeCallbacksAndMessages(null);
            c cVar = this.f31867t;
            synchronized (cVar) {
                cVar.removeCallbacksAndMessages(null);
                cVar.f31873a = true;
            }
            this.f31867t = null;
            this.f31866s.quit();
            this.f31866s = null;
            this.f31868u = null;
            this.f31869v = null;
            this.f31871y = null;
            synchronized (this.f31863p) {
                this.f31872z = null;
            }
            this.f31848A = null;
            byte[] bArr = this.w;
            if (bArr != null) {
                this.f31851c.closeSession(bArr);
                this.w = null;
            }
        }
        if (aVar != null) {
            C0998p<j.a> c0998p = this.f31857i;
            synchronized (c0998p.f1798a) {
                try {
                    Integer num = (Integer) c0998p.f1799b.get(aVar);
                    if (num != null) {
                        ArrayList arrayList = new ArrayList(c0998p.f1801d);
                        arrayList.remove(aVar);
                        c0998p.f1801d = Collections.unmodifiableList(arrayList);
                        if (num.intValue() == 1) {
                            c0998p.f1799b.remove(aVar);
                            HashSet hashSet = new HashSet(c0998p.f1800c);
                            hashSet.remove(aVar);
                            c0998p.f1800c = Collections.unmodifiableSet(hashSet);
                        } else {
                            c0998p.f1799b.put(aVar, Integer.valueOf(num.intValue() - 1));
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (this.f31857i.d(aVar) == 0) {
                aVar.e();
            }
        }
        b bVar = this.f31853e;
        int i12 = this.f31865r;
        androidx.media3.exoplayer.drm.b.f fVar = (androidx.media3.exoplayer.drm.b.f) bVar;
        fVar.getClass();
        C1005x.b("onReferenceCountDecremented() session: " + this);
        androidx.media3.exoplayer.drm.b bVar2 = androidx.media3.exoplayer.drm.b.this;
        if (i12 == 1 && bVar2.f31894p > 0 && bVar2.l != C.TIME_UNSET) {
            bVar2.f31893o.add(this);
            Handler handler = bVar2.f31899u;
            handler.getClass();
            handler.postAtTime(new X3.x(this, 1), this, SystemClock.uptimeMillis() + bVar2.l);
        } else if (i12 == 0) {
            bVar2.f31891m.remove(this);
            if (bVar2.f31896r == this) {
                bVar2.f31896r = null;
            }
            if (bVar2.f31897s == this) {
                bVar2.f31897s = null;
            }
            androidx.media3.exoplayer.drm.b.e eVar = bVar2.f31888i;
            HashSet hashSet2 = eVar.f31908a;
            hashSet2.remove(this);
            if (eVar.f31909b == this) {
                eVar.f31909b = null;
                if (!hashSet2.isEmpty()) {
                    a aVar2 = (a) hashSet2.iterator().next();
                    eVar.f31909b = aVar2;
                    aVar2.getClass();
                    C1005x.b("provision()");
                    p.b provisionRequest = aVar2.f31851c.getProvisionRequest();
                    aVar2.f31848A = provisionRequest;
                    c cVar2 = aVar2.f31867t;
                    provisionRequest.getClass();
                    cVar2.a(1, provisionRequest, true);
                }
            }
            if (bVar2.l != C.TIME_UNSET) {
                Handler handler2 = bVar2.f31899u;
                handler2.getClass();
                handler2.removeCallbacksAndMessages(this);
                bVar2.f31893o.remove(this);
            }
        }
        bVar2.k();
        C1005x.b("release() OUT referenceCount: " + this.f31865r);
    }

    @Override // androidx.media3.exoplayer.drm.f
    public final boolean e(String str) {
        l();
        byte[] bArr = this.w;
        bArr.getClass();
        return this.f31851c.j(str, bArr);
    }

    public final void f(boolean z10) {
        long jMin;
        long j10;
        Set<j.a> set;
        byte[] bArrD;
        boolean z11 = true;
        C1005x.b("doLicense() isPlaceholderSession: " + this.f31855g + " allowRetry: " + z10);
        if (this.f31855g) {
            return;
        }
        Pair pair = null;
        if (g() && ((bArrD = this.f31851c.d()) == null || bArrD.length == 0)) {
            try {
                c cVar = this.f31867t;
                int i10 = d0.f1720a;
                cVar.a(3, null, true);
                return;
            } catch (Exception | NoSuchMethodError e10) {
                i(e10, true);
                return;
            }
        }
        byte[] bArr = this.w;
        int i11 = d0.f1720a;
        C1005x.b("doLicense() mode: 0 sessionId: " + d0.a0(bArr) + " state: " + this.f31864q);
        C1005x.b("doLicense() MODE_PLAYBACK | MODE_QUERY");
        if (this.f31870x == null) {
            C1005x.b("doLicense() posting keyRequest type KEY_TYPE_STREAMING");
            k(bArr, 1, z10);
            return;
        }
        if (this.f31864q != 4) {
            C1005x.b("restoreKeys() sessionId: " + d0.a0(this.w) + " offlineLicenseKeySetId: " + d0.a0(this.f31870x));
            try {
                this.f31851c.restoreKeys(this.w, this.f31870x);
            } catch (Exception | NoSuchMethodError e11) {
                C1005x.d("restoreKeys() error: " + e11.getMessage());
                h(1, e11);
                z11 = false;
            }
            if (!z11) {
                return;
            }
        }
        if (C7048k.f86768e.equals(this.f31860m)) {
            l();
            byte[] bArr2 = this.w;
            Map<String, String> mapQueryKeyStatus = bArr2 == null ? null : this.f31851c.queryKeyStatus(bArr2);
            if (mapQueryKeyStatus != null) {
                long j11 = C.TIME_UNSET;
                try {
                    String str = mapQueryKeyStatus.get(WidevineUtil.PROPERTY_LICENSE_DURATION_REMAINING);
                    j10 = str != null ? Long.parseLong(str) : -9223372036854775807L;
                } catch (NumberFormatException unused) {
                }
                Long lValueOf = Long.valueOf(j10);
                try {
                    String str2 = mapQueryKeyStatus.get(WidevineUtil.PROPERTY_PLAYBACK_DURATION_REMAINING);
                    if (str2 != null) {
                        j11 = Long.parseLong(str2);
                    }
                } catch (NumberFormatException unused2) {
                }
                pair = new Pair(lValueOf, Long.valueOf(j11));
            }
            pair.getClass();
            jMin = Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
        } else {
            jMin = Long.MAX_VALUE;
        }
        C1005x.b("doLicense() state: " + this.f31864q + " licenseDurationRemainingSec: " + jMin);
        if (jMin <= 60) {
            C1005x.b("Offline license has expired or will expire soon. Remaining seconds: " + jMin);
            C1005x.b("doLicense() posting keyRequest type KEY_TYPE_OFFLINE");
            k(bArr, 2, z10);
            return;
        }
        if (jMin <= 0) {
            C1005x.b("doLicense() KeysExpiredException ERROR_SOURCE_LICENSE_ACQUISITION");
            h(2, new w());
            return;
        }
        this.f31864q = 4;
        C0998p<j.a> c0998p = this.f31857i;
        synchronized (c0998p.f1798a) {
            set = c0998p.f1800c;
        }
        Iterator<j.a> it = set.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    public final boolean g() {
        int i10 = this.f31864q;
        return i10 == 3 || i10 == 4;
    }

    @Override // androidx.media3.exoplayer.drm.f
    public final androidx.media3.exoplayer.drm.f.a getError() {
        l();
        if (this.f31864q == 1) {
            return this.f31869v;
        }
        return null;
    }

    @Override // androidx.media3.exoplayer.drm.f
    public final int getState() {
        l();
        return this.f31864q;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    public final void h(int i10, Throwable th2) {
        int iW;
        Set<j.a> set;
        if (th2 instanceof MediaDrm.MediaDrmStateException) {
            iW = d0.w(d0.x(((MediaDrm.MediaDrmStateException) th2).getDiagnosticInfo()));
        } else if (th2 instanceof MediaDrmResetException) {
            iW = 6006;
        } else if ((th2 instanceof NotProvisionedException) || m.a(th2)) {
            iW = 6002;
        } else if (th2 instanceof DeniedByServerException) {
            iW = 6007;
        } else if (th2 instanceof z) {
            iW = 6001;
        } else if (th2 instanceof androidx.media3.exoplayer.drm.b.c) {
            iW = 6003;
        } else if (th2 instanceof w) {
            iW = 6008;
        } else if (i10 == 1) {
            iW = 6006;
        } else if (i10 == 2) {
            iW = 6004;
        } else {
            if (i10 != 3) {
                throw new IllegalArgumentException();
            }
            iW = 6002;
        }
        this.f31869v = new androidx.media3.exoplayer.drm.f.a(iW, th2);
        C1005x.e("DRM session error", th2);
        if (th2 instanceof Exception) {
            C0998p<j.a> c0998p = this.f31857i;
            synchronized (c0998p.f1798a) {
                set = c0998p.f1800c;
            }
            Iterator<j.a> it = set.iterator();
            while (it.hasNext()) {
                it.next().d((Exception) th2);
            }
        } else {
            if (!(th2 instanceof Error)) {
                throw new IllegalStateException("Unexpected Throwable subclass", th2);
            }
            if (!m.b(th2) && !m.a(th2)) {
                throw ((Error) th2);
            }
        }
        if (this.f31864q != 4) {
            this.f31864q = 1;
        }
    }

    public final void i(Throwable th2, boolean z10) {
        C1005x.d("onKeysError() msg: " + th2.getMessage() + " thrownByExoMediaDrm: " + z10);
        if ((th2 instanceof NotProvisionedException) || m.a(th2)) {
            ((androidx.media3.exoplayer.drm.b.e) this.f31852d).b(this);
        } else {
            h(z10 ? 1 : 2, th2);
        }
    }

    public final boolean j() {
        Set<j.a> set;
        C1005x.b("openInternal() IN");
        if (g()) {
            C1005x.b("openInternal() already opened");
            return true;
        }
        try {
            try {
                byte[] bArrOpenSession = this.f31851c.openSession();
                this.w = bArrOpenSession;
                this.f31851c.c(bArrOpenSession, this.f31859k);
                this.f31868u = this.f31851c.h(this.w);
                this.f31864q = 3;
                C0998p<j.a> c0998p = this.f31857i;
                synchronized (c0998p.f1798a) {
                    set = c0998p.f1800c;
                }
                Iterator<j.a> it = set.iterator();
                while (it.hasNext()) {
                    it.next().c(3);
                }
                C1005x.b("openInternal() OUT sessionId: " + d0.a0(this.w) + "we good STATE_OPENED");
                this.w.getClass();
                return true;
            } catch (NotProvisionedException e10) {
                C1005x.d("openInternal() NotProvisionedException msg: " + e10.getMessage());
                ((androidx.media3.exoplayer.drm.b.e) this.f31852d).b(this);
                C1005x.b("openInternal() OUT not good");
                return false;
            }
        } catch (Exception | NoSuchMethodError e11) {
            C1005x.d("openInternal() Exception msg: " + e11.getMessage());
            if (m.a(e11)) {
                ((androidx.media3.exoplayer.drm.b.e) this.f31852d).b(this);
            } else {
                h(1, e11);
            }
            C1005x.b("openInternal() OUT not good");
            return false;
        }
    }

    /* JADX WARN: Type inference failed for: r12v2, types: [java.util.AbstractCollection, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.AbstractCollection, java.util.List] */
    public final void k(byte[] bArr, int i10, boolean z10) {
        try {
            C1005x.b("postKeyRequest() sessionId: " + d0.a0(this.w) + " type: " + i10 + " mode: 0");
            c cVar = this.f31867t;
            if (cVar.hasMessages(2)) {
                C1005x.b("postKeyRequest() sessionId: " + d0.a0(this.w) + " already have MSG_KEYS request in progress");
                return;
            }
            if (this.f31862o.hasMessages(2)) {
                C1005x.b("postKeyRequest() sessionId: " + d0.a0(this.w) + " already have MSG_KEYS response in progress");
                return;
            }
            synchronized (this.f31863p) {
                this.f31872z = new v.a();
                AbstractCollection abstractCollection = this.f31850b;
                if (abstractCollection != null) {
                    E.y(abstractCollection);
                } else {
                    List<C7053p.b> list = this.f31849a;
                    if (list != null) {
                        E.y(list);
                    }
                }
            }
            this.f31871y = this.f31851c.b(this.w, bArr, this.f31849a, i10, this.f31856h);
            if (this.f31850b != null) {
                C1005x.b("postKeyRequest() decorating with offlineSchemeData");
                t.k(this.f31860m, this.f31850b);
                p.a aVar = this.f31871y;
                this.f31871y = new p.a(aVar.f31952c, aVar.f31951b, this.f31850b, aVar.f31950a);
            }
            p.a aVar2 = this.f31871y;
            aVar2.getClass();
            cVar.a(2, aVar2, z10);
        } catch (Exception | NoSuchMethodError e10) {
            i(e10, true);
        }
    }

    public final void l() {
        Thread threadCurrentThread = Thread.currentThread();
        Looper looper = this.f31861n;
        if (threadCurrentThread != looper.getThread()) {
            C1005x.h("DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + looper.getThread().getName(), new IllegalStateException());
        }
    }

    @Override // androidx.media3.exoplayer.drm.f
    public final boolean playClearSamplesWithoutKeys() {
        l();
        return this.f31854f;
    }
}
