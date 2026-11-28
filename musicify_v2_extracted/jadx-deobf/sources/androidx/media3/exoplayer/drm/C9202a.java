package androidx.media3.exoplayer.drm;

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
import com.google.android.exoplayer2.C16311C;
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
import p047C3.C0519d0;
import p047C3.C0542p;
import p047C3.C0550x;
import p112F3.C1255m;
import p154H3.InterfaceC1886b;
import p195J3.C2478R0;
import p360R3.C4994q;
import p434Uf.AbstractC6765E;
import p441V3.InterfaceC7035i;
import p481X3.RunnableC7657x;
import p987z3.C25732k;
import p987z3.C25737p;

/* JADX INFO: renamed from: androidx.media3.exoplayer.drm.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9202a implements InterfaceC9207f {

    /* JADX INFO: renamed from: A */
    public InterfaceC9217p.b f32320A;

    /* JADX INFO: renamed from: a */
    public final List<C25737p.b> f32321a;

    /* JADX INFO: renamed from: b */
    public final AbstractCollection f32322b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC9217p f32323c;

    /* JADX INFO: renamed from: d */
    public final a f32324d;

    /* JADX INFO: renamed from: e */
    public final b f32325e;

    /* JADX INFO: renamed from: f */
    public final boolean f32326f;

    /* JADX INFO: renamed from: g */
    public final boolean f32327g;

    /* JADX INFO: renamed from: h */
    public final HashMap<String, String> f32328h;

    /* JADX INFO: renamed from: i */
    public final C0542p<InterfaceC9211j.a> f32329i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC7035i f32330j;

    /* JADX INFO: renamed from: k */
    public final C2478R0 f32331k;

    /* JADX INFO: renamed from: l */
    public final InterfaceC9225x f32332l;

    /* JADX INFO: renamed from: m */
    public final UUID f32333m;

    /* JADX INFO: renamed from: n */
    public final Looper f32334n;

    /* JADX INFO: renamed from: o */
    public final e f32335o;

    /* JADX INFO: renamed from: p */
    public final Object f32336p;

    /* JADX INFO: renamed from: q */
    public int f32337q;

    /* JADX INFO: renamed from: r */
    public int f32338r;

    /* JADX INFO: renamed from: s */
    public HandlerThread f32339s;

    /* JADX INFO: renamed from: t */
    public c f32340t;

    /* JADX INFO: renamed from: u */
    public InterfaceC1886b f32341u;

    /* JADX INFO: renamed from: v */
    public InterfaceC9207f.a f32342v;

    /* JADX INFO: renamed from: w */
    public byte[] f32343w;

    /* JADX INFO: renamed from: x */
    public byte[] f32344x;

    /* JADX INFO: renamed from: y */
    public InterfaceC9217p.a f32345y;

    /* JADX INFO: renamed from: z */
    public C9223v.a f32346z;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.drm.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.drm.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.drm.a$c */
    /* JADX INFO: compiled from: MusicApp */
    @SuppressLint({"HandlerLeak"})
    public class c extends Handler {

        /* JADX INFO: renamed from: a */
        public boolean f32347a;

        public c(Looper looper) {
            super(looper);
        }

        /* JADX INFO: renamed from: a */
        public final void m12971a(int i10, Object obj, boolean z10) {
            obtainMessage(i10, new d(C4994q.f17004g.getAndIncrement(), z10, SystemClock.elapsedRealtime(), obj)).sendToTarget();
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Object aVar;
            C4994q c4994q;
            d dVar = (d) message.obj;
            try {
                int i10 = message.what;
                if (i10 == 1) {
                    C0550x.m1057b("RequestHandler::handleMessage() MSG_PROVISION executeProvisionRequest uuid: " + C9202a.this.f32333m);
                    C9202a c9202a = C9202a.this;
                    aVar = c9202a.f32332l.executeProvisionRequest(c9202a.f32333m, (InterfaceC9217p.b) dVar.f32352d);
                } else if (i10 == 2) {
                    C0550x.m1057b("RequestHandler::handleMessage() MSG_KEYS executeKeyRequest uuid: " + C9202a.this.f32333m);
                    C9202a c9202a2 = C9202a.this;
                    InterfaceC9225x.a aVarExecuteLicenseKeyRequest = c9202a2.f32332l.executeLicenseKeyRequest(c9202a2.f32333m, (InterfaceC9217p.a) dVar.f32352d);
                    synchronized (C9202a.this.f32336p) {
                        try {
                            C9223v.a aVar2 = C9202a.this.f32346z;
                            if (aVar2 != null && (c4994q = aVarExecuteLicenseKeyRequest.f32445b) != null) {
                                aVar2.f32443a.m9111c(new C4994q(c4994q.f17005a, c4994q.f17006b, c4994q.f17007c, c4994q.f17008d, SystemClock.elapsedRealtime() - dVar.f32351c, c4994q.f17010f));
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
                    C0550x.m1057b("RequestHandler::handleMessage() MSG_CERT executeKeyRequest uuid: " + C9202a.this.f32333m);
                    byte[] bArrMo12996d = C9202a.this.f32323c.mo12996d();
                    if (bArrMo12996d.length == 0) {
                        C9202a c9202a3 = C9202a.this;
                        aVar = c9202a3.f32332l.executeCertRequest(c9202a3.f32333m);
                    } else {
                        C0550x.m1057b("RequestHandler::handleMessage() FOUND A LOCAL CERT");
                        aVar = new InterfaceC9225x.a(bArrMo12996d);
                    }
                }
            } catch (C9226y e10) {
                d dVar2 = (d) message.obj;
                aVar = e10;
                if (dVar2.f32350b) {
                    int i11 = dVar2.f32353e + 1;
                    dVar2.f32353e = i11;
                    aVar = e10;
                    if (i11 <= C9202a.this.f32330j.getMinimumLoadableRetryCount(3)) {
                        C4994q c4994q2 = new C4994q(e10.f32450a, e10.f32451b, e10.f32452c, SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime() - dVar2.f32351c, e10.f32453d);
                        long jMo9534a = C9202a.this.f32330j.mo9534a(new InterfaceC7035i.c(dVar2.f32353e, e10.getCause() instanceof IOException ? (IOException) e10.getCause() : new f(e10.getCause())));
                        aVar = e10;
                        if (jMo9534a != C16311C.TIME_UNSET) {
                            synchronized (C9202a.this.f32336p) {
                                C9223v.a aVar3 = C9202a.this.f32346z;
                                if (aVar3 != null) {
                                    aVar3.f32443a.m9111c(c4994q2);
                                }
                                synchronized (this) {
                                    try {
                                        if (!this.f32347a) {
                                            sendMessageDelayed(Message.obtain(message), jMo9534a);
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
                C0550x.m1063h("Key/provisioning request produced an unexpected exception. Not retrying.", e11);
                aVar = e11;
            }
            InterfaceC7035i interfaceC7035i = C9202a.this.f32330j;
            long j10 = dVar.f32349a;
            interfaceC7035i.getClass();
            synchronized (this) {
                try {
                    if (!this.f32347a) {
                        C9202a.this.f32335o.obtainMessage(message.what, Pair.create(dVar.f32352d, aVar)).sendToTarget();
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.drm.a$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final long f32349a;

        /* JADX INFO: renamed from: b */
        public final boolean f32350b;

        /* JADX INFO: renamed from: c */
        public final long f32351c;

        /* JADX INFO: renamed from: d */
        public final Object f32352d;

        /* JADX INFO: renamed from: e */
        public int f32353e;

        public d(long j10, boolean z10, long j11, Object obj) {
            this.f32349a = j10;
            this.f32350b = z10;
            this.f32351c = j11;
            this.f32352d = obj;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.drm.a$e */
    /* JADX INFO: compiled from: MusicApp */
    @SuppressLint({"HandlerLeak"})
    public class e extends Handler {
        public e(Looper looper) {
            super(looper);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            C9223v c9223v;
            Set<InterfaceC9211j.a> set;
            Pair pair = (Pair) message.obj;
            Object obj = pair.first;
            Object obj2 = pair.second;
            int i10 = message.what;
            if (i10 == 1) {
                C0550x.m1057b("ResponseHandler::handleMessage() MSG_PROVISION");
                C9202a c9202a = C9202a.this;
                if (obj == c9202a.f32320A) {
                    if (c9202a.f32337q == 2 || c9202a.m12965g()) {
                        c9202a.f32320A = null;
                        boolean z10 = obj2 instanceof Exception;
                        a aVar = c9202a.f32324d;
                        if (z10) {
                            ((C9203b.e) aVar).m12985a((Exception) obj2, false);
                            return;
                        }
                        try {
                            c9202a.f32323c.provideProvisionResponse(((InterfaceC9225x.a) obj2).f32444a);
                            C9203b.e eVar = (C9203b.e) aVar;
                            eVar.f32385b = null;
                            HashSet hashSet = eVar.f32384a;
                            AbstractC6765E abstractC6765EM9125y = AbstractC6765E.m9125y(hashSet);
                            hashSet.clear();
                            AbstractC6765E.b bVarListIterator = abstractC6765EM9125y.listIterator(0);
                            while (bVarListIterator.hasNext()) {
                                C9202a c9202a2 = (C9202a) bVarListIterator.next();
                                c9202a2.getClass();
                                C0550x.m1057b("onProvisionCompleted()");
                                if (c9202a2.m12968j()) {
                                    c9202a2.m12964f(true);
                                }
                            }
                            return;
                        } catch (Exception e10) {
                            ((C9203b.e) aVar).m12985a(e10, true);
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
                C0550x.m1057b("ResponseHandler::handleMessage() MSG_CERT");
                C9202a c9202a3 = C9202a.this;
                c9202a3.getClass();
                C0550x.m1057b("onCertificateResponse() IN");
                if (!c9202a3.m12965g()) {
                    C0550x.m1057b("onCertificateResponse() This event is stale");
                    return;
                }
                if (obj2 instanceof Exception) {
                    Exception exc = (Exception) obj2;
                    C0550x.m1059d("onCertificateResponse() ERROR " + exc.getMessage());
                    c9202a3.m12967i(exc, false);
                    return;
                }
                try {
                    byte[] bArr = ((InterfaceC9225x.a) obj2).f32444a;
                    C0550x.m1057b("onCertificateResponse() certificateData: " + bArr.length);
                    c9202a3.f32323c.mo12995a(bArr);
                    if (c9202a3.m12968j()) {
                        c9202a3.m12964f(true);
                    }
                } catch (Exception e11) {
                    C0550x.m1059d("onCertificateResponse() ERROR " + e11.getMessage());
                    c9202a3.m12967i(e11, false);
                }
                C0550x.m1057b("onCertificateResponse() OUT");
                return;
            }
            C0550x.m1057b("ResponseHandler::handleMessage() MSG_KEYS");
            C9202a c9202a4 = C9202a.this;
            if (obj != c9202a4.f32345y || !c9202a4.m12965g()) {
                C0550x.m1057b("onKeyResponse() This event is stale");
                if (obj2 instanceof Exception) {
                    C0550x.m1057b("onKeyResponse() stale response is an Exception");
                    c9202a4.m12967i((Exception) obj2, false);
                    return;
                }
                return;
            }
            synchronized (c9202a4.f32336p) {
                C9223v.a aVar2 = c9202a4.f32346z;
                aVar2.getClass();
                c9223v = new C9223v();
                aVar2.f32443a.m9128g();
                c9202a4.f32346z = null;
            }
            if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                C0550x.m1057b("onKeyResponse() response is an Exception");
                c9202a4.m12967i((Throwable) obj2, false);
                return;
            }
            try {
                C9206e c9206e = ((InterfaceC9225x.a) obj2).f32446c;
                byte[] bArr2 = c9206e.f32393c;
                C0550x.m1057b("onKeyResponse() mode: 0, status: 0");
                C0550x.m1057b("onKeyResponse() pushing keys sessionId: " + C0519d0.m983a0(c9202a4.f32343w) + " key: " + C0519d0.m983a0(bArr2));
                byte[] bArrProvideKeyResponse = c9202a4.f32323c.provideKeyResponse(c9202a4.f32343w, bArr2);
                StringBuilder sb2 = new StringBuilder("onKeyResponse() keySetIdLen: ");
                sb2.append(bArrProvideKeyResponse != null ? bArrProvideKeyResponse.length : -1);
                C0550x.m1057b(sb2.toString());
                if (c9202a4.f32344x != null && bArrProvideKeyResponse != null && bArrProvideKeyResponse.length != 0) {
                    c9202a4.f32344x = bArrProvideKeyResponse;
                    C9206e.a aVarM12987a = c9206e.m12987a();
                    aVarM12987a.f32401c = bArrProvideKeyResponse;
                    new C9206e(aVarM12987a);
                }
                if (c9206e.f32391a != C16311C.TIME_UNSET || c9206e.f32394d != C16311C.TIME_UNSET) {
                    System.currentTimeMillis();
                }
                c9202a4.f32337q = 4;
                C0550x.m1057b("onKeyResponse() state: " + c9202a4.f32337q + " drmKeysLoaded");
                C0542p<InterfaceC9211j.a> c0542p = c9202a4.f32329i;
                synchronized (c0542p.f1792a) {
                    set = c0542p.f1794c;
                }
                Iterator<InterfaceC9211j.a> it = set.iterator();
                while (it.hasNext()) {
                    it.next().m12988a(c9223v);
                }
            } catch (Exception | NoSuchMethodError e12) {
                C0550x.m1059d("onKeyResponse() ERROR " + e12.getMessage());
                c9202a4.m12967i(e12, true);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.drm.a$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends IOException {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C9202a(UUID uuid, InterfaceC9217p interfaceC9217p, a aVar, b bVar, List list, boolean z10, boolean z11, byte[] bArr, HashMap map, InterfaceC9225x interfaceC9225x, Looper looper, InterfaceC7035i interfaceC7035i, C2478R0 c2478r0) {
        this.f32333m = uuid;
        this.f32324d = aVar;
        this.f32325e = bVar;
        this.f32323c = interfaceC9217p;
        this.f32326f = z10;
        this.f32327g = z11;
        if (bArr != null) {
            StringBuilder sb2 = new StringBuilder("DefaultDrmSession() offlineLicenseKeySetId: ");
            int i10 = C0519d0.f1713a;
            sb2.append(Base64.encodeToString(bArr, 2));
            sb2.append(" hasSchemaData: ");
            sb2.append(list != 0);
            C0550x.m1057b(sb2.toString());
            this.f32344x = bArr;
            this.f32322b = (AbstractCollection) list;
            this.f32321a = null;
        } else {
            this.f32322b = null;
            C0550x.m1057b("DefaultDrmSession() numOfSchemeDatas: " + list.size());
            this.f32321a = Collections.unmodifiableList(list);
        }
        this.f32328h = map;
        this.f32332l = interfaceC9225x;
        this.f32329i = new C0542p<>();
        this.f32330j = interfaceC7035i;
        this.f32331k = c2478r0;
        this.f32337q = 2;
        this.f32334n = looper;
        this.f32335o = new e(looper);
        this.f32336p = new Object();
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9207f
    /* JADX INFO: renamed from: a */
    public final UUID mo12959a() {
        m12970l();
        return this.f32333m;
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9207f
    /* JADX INFO: renamed from: b */
    public final InterfaceC1886b mo12960b() {
        m12970l();
        return this.f32341u;
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9207f
    /* JADX INFO: renamed from: c */
    public final void mo12961c(InterfaceC9211j.a aVar) {
        m12970l();
        C0550x.m1057b("acquire() IN currReferenceCount: " + this.f32338r);
        if (this.f32338r < 0) {
            C0550x.m1059d("acquire() Session reference count less than zero: " + this.f32338r);
            this.f32338r = 0;
        }
        if (aVar != null) {
            C0542p<InterfaceC9211j.a> c0542p = this.f32329i;
            synchronized (c0542p.f1792a) {
                try {
                    ArrayList arrayList = new ArrayList(c0542p.f1795d);
                    arrayList.add(aVar);
                    c0542p.f1795d = Collections.unmodifiableList(arrayList);
                    Integer num = (Integer) c0542p.f1793b.get(aVar);
                    if (num == null) {
                        HashSet hashSet = new HashSet(c0542p.f1794c);
                        hashSet.add(aVar);
                        c0542p.f1794c = Collections.unmodifiableSet(hashSet);
                    }
                    c0542p.f1793b.put(aVar, Integer.valueOf(num != null ? num.intValue() + 1 : 1));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        int i10 = this.f32338r + 1;
        this.f32338r = i10;
        if (i10 == 1) {
            C1255m.m2211y(this.f32337q == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.f32339s = handlerThread;
            handlerThread.start();
            this.f32340t = new c(this.f32339s.getLooper());
            if (m12968j()) {
                m12964f(true);
            }
        } else if (aVar != null && m12965g() && this.f32329i.m1045d(aVar) == 1) {
            aVar.m12990c(this.f32337q);
        }
        C9203b c9203b = C9203b.this;
        if (c9203b.f32365l != C16311C.TIME_UNSET) {
            c9203b.f32368o.remove(this);
            Handler handler = c9203b.f32374u;
            handler.getClass();
            handler.removeCallbacksAndMessages(this);
        }
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9207f
    /* JADX INFO: renamed from: d */
    public final void mo12962d(InterfaceC9211j.a aVar) {
        m12970l();
        C0550x.m1057b("release() IN sessionId: " + C0519d0.m983a0(this.f32343w) + " referenceCount: " + this.f32338r);
        int i10 = this.f32338r;
        if (i10 <= 0) {
            C0550x.m1059d("release() called on a session that's already fully released.");
            return;
        }
        int i11 = i10 - 1;
        this.f32338r = i11;
        if (i11 == 0) {
            this.f32337q = 0;
            this.f32335o.removeCallbacksAndMessages(null);
            c cVar = this.f32340t;
            synchronized (cVar) {
                cVar.removeCallbacksAndMessages(null);
                cVar.f32347a = true;
            }
            this.f32340t = null;
            this.f32339s.quit();
            this.f32339s = null;
            this.f32341u = null;
            this.f32342v = null;
            this.f32345y = null;
            synchronized (this.f32336p) {
                this.f32346z = null;
            }
            this.f32320A = null;
            byte[] bArr = this.f32343w;
            if (bArr != null) {
                this.f32323c.closeSession(bArr);
                this.f32343w = null;
            }
        }
        if (aVar != null) {
            C0542p<InterfaceC9211j.a> c0542p = this.f32329i;
            synchronized (c0542p.f1792a) {
                try {
                    Integer num = (Integer) c0542p.f1793b.get(aVar);
                    if (num != null) {
                        ArrayList arrayList = new ArrayList(c0542p.f1795d);
                        arrayList.remove(aVar);
                        c0542p.f1795d = Collections.unmodifiableList(arrayList);
                        if (num.intValue() == 1) {
                            c0542p.f1793b.remove(aVar);
                            HashSet hashSet = new HashSet(c0542p.f1794c);
                            hashSet.remove(aVar);
                            c0542p.f1794c = Collections.unmodifiableSet(hashSet);
                        } else {
                            c0542p.f1793b.put(aVar, Integer.valueOf(num.intValue() - 1));
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (this.f32329i.m1045d(aVar) == 0) {
                aVar.m12992e();
            }
        }
        b bVar = this.f32325e;
        int i12 = this.f32338r;
        C9203b.f fVar = (C9203b.f) bVar;
        fVar.getClass();
        C0550x.m1057b("onReferenceCountDecremented() session: " + this);
        C9203b c9203b = C9203b.this;
        if (i12 == 1 && c9203b.f32369p > 0 && c9203b.f32365l != C16311C.TIME_UNSET) {
            c9203b.f32368o.add(this);
            Handler handler = c9203b.f32374u;
            handler.getClass();
            handler.postAtTime(new RunnableC7657x(this, 1), this, SystemClock.uptimeMillis() + c9203b.f32365l);
        } else if (i12 == 0) {
            c9203b.f32366m.remove(this);
            if (c9203b.f32371r == this) {
                c9203b.f32371r = null;
            }
            if (c9203b.f32372s == this) {
                c9203b.f32372s = null;
            }
            C9203b.e eVar = c9203b.f32362i;
            HashSet hashSet2 = eVar.f32384a;
            hashSet2.remove(this);
            if (eVar.f32385b == this) {
                eVar.f32385b = null;
                if (!hashSet2.isEmpty()) {
                    C9202a c9202a = (C9202a) hashSet2.iterator().next();
                    eVar.f32385b = c9202a;
                    c9202a.getClass();
                    C0550x.m1057b("provision()");
                    InterfaceC9217p.b provisionRequest = c9202a.f32323c.getProvisionRequest();
                    c9202a.f32320A = provisionRequest;
                    c cVar2 = c9202a.f32340t;
                    provisionRequest.getClass();
                    cVar2.m12971a(1, provisionRequest, true);
                }
            }
            if (c9203b.f32365l != C16311C.TIME_UNSET) {
                Handler handler2 = c9203b.f32374u;
                handler2.getClass();
                handler2.removeCallbacksAndMessages(this);
                c9203b.f32368o.remove(this);
            }
        }
        c9203b.m12982k();
        C0550x.m1057b("release() OUT referenceCount: " + this.f32338r);
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9207f
    /* JADX INFO: renamed from: e */
    public final boolean mo12963e(String str) {
        m12970l();
        byte[] bArr = this.f32343w;
        bArr.getClass();
        return this.f32323c.mo13000j(str, bArr);
    }

    /* JADX INFO: renamed from: f */
    public final void m12964f(boolean z10) {
        long jMin;
        long j10;
        Set<InterfaceC9211j.a> set;
        byte[] bArrMo12996d;
        boolean z11 = true;
        C0550x.m1057b("doLicense() isPlaceholderSession: " + this.f32327g + " allowRetry: " + z10);
        if (this.f32327g) {
            return;
        }
        Pair pair = null;
        if (m12965g() && ((bArrMo12996d = this.f32323c.mo12996d()) == null || bArrMo12996d.length == 0)) {
            try {
                c cVar = this.f32340t;
                int i10 = C0519d0.f1713a;
                cVar.m12971a(3, null, true);
                return;
            } catch (Exception | NoSuchMethodError e10) {
                m12967i(e10, true);
                return;
            }
        }
        byte[] bArr = this.f32343w;
        int i11 = C0519d0.f1713a;
        C0550x.m1057b("doLicense() mode: 0 sessionId: " + C0519d0.m983a0(bArr) + " state: " + this.f32337q);
        C0550x.m1057b("doLicense() MODE_PLAYBACK | MODE_QUERY");
        if (this.f32344x == null) {
            C0550x.m1057b("doLicense() posting keyRequest type KEY_TYPE_STREAMING");
            m12969k(bArr, 1, z10);
            return;
        }
        if (this.f32337q != 4) {
            C0550x.m1057b("restoreKeys() sessionId: " + C0519d0.m983a0(this.f32343w) + " offlineLicenseKeySetId: " + C0519d0.m983a0(this.f32344x));
            try {
                this.f32323c.restoreKeys(this.f32343w, this.f32344x);
            } catch (Exception | NoSuchMethodError e11) {
                C0550x.m1059d("restoreKeys() error: " + e11.getMessage());
                m12966h(1, e11);
                z11 = false;
            }
            if (!z11) {
                return;
            }
        }
        if (C25732k.f88697e.equals(this.f32333m)) {
            m12970l();
            byte[] bArr2 = this.f32343w;
            Map<String, String> mapQueryKeyStatus = bArr2 == null ? null : this.f32323c.queryKeyStatus(bArr2);
            if (mapQueryKeyStatus != null) {
                long j11 = C16311C.TIME_UNSET;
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
        C0550x.m1057b("doLicense() state: " + this.f32337q + " licenseDurationRemainingSec: " + jMin);
        if (jMin <= 60) {
            C0550x.m1057b("Offline license has expired or will expire soon. Remaining seconds: " + jMin);
            C0550x.m1057b("doLicense() posting keyRequest type KEY_TYPE_OFFLINE");
            m12969k(bArr, 2, z10);
            return;
        }
        if (jMin <= 0) {
            C0550x.m1057b("doLicense() KeysExpiredException ERROR_SOURCE_LICENSE_ACQUISITION");
            m12966h(2, new C9224w());
            return;
        }
        this.f32337q = 4;
        C0542p<InterfaceC9211j.a> c0542p = this.f32329i;
        synchronized (c0542p.f1792a) {
            set = c0542p.f1794c;
        }
        Iterator<InterfaceC9211j.a> it = set.iterator();
        while (it.hasNext()) {
            it.next().m12989b();
        }
    }

    /* JADX INFO: renamed from: g */
    public final boolean m12965g() {
        int i10 = this.f32337q;
        return i10 == 3 || i10 == 4;
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9207f
    public final InterfaceC9207f.a getError() {
        m12970l();
        if (this.f32337q == 1) {
            return this.f32342v;
        }
        return null;
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9207f
    public final int getState() {
        m12970l();
        return this.f32337q;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX INFO: renamed from: h */
    public final void m12966h(int i10, Throwable th2) {
        int iM1009w;
        Set<InterfaceC9211j.a> set;
        if (th2 instanceof MediaDrm.MediaDrmStateException) {
            iM1009w = C0519d0.m1009w(C0519d0.m1010x(((MediaDrm.MediaDrmStateException) th2).getDiagnosticInfo()));
        } else if (th2 instanceof MediaDrmResetException) {
            iM1009w = 6006;
        } else if ((th2 instanceof NotProvisionedException) || C9214m.m12993a(th2)) {
            iM1009w = 6002;
        } else if (th2 instanceof DeniedByServerException) {
            iM1009w = 6007;
        } else if (th2 instanceof C9227z) {
            iM1009w = 6001;
        } else if (th2 instanceof C9203b.c) {
            iM1009w = 6003;
        } else if (th2 instanceof C9224w) {
            iM1009w = 6008;
        } else if (i10 == 1) {
            iM1009w = 6006;
        } else if (i10 == 2) {
            iM1009w = 6004;
        } else {
            if (i10 != 3) {
                throw new IllegalArgumentException();
            }
            iM1009w = 6002;
        }
        this.f32342v = new InterfaceC9207f.a(iM1009w, th2);
        C0550x.m1060e("DRM session error", th2);
        if (th2 instanceof Exception) {
            C0542p<InterfaceC9211j.a> c0542p = this.f32329i;
            synchronized (c0542p.f1792a) {
                set = c0542p.f1794c;
            }
            Iterator<InterfaceC9211j.a> it = set.iterator();
            while (it.hasNext()) {
                it.next().m12991d((Exception) th2);
            }
        } else {
            if (!(th2 instanceof Error)) {
                throw new IllegalStateException("Unexpected Throwable subclass", th2);
            }
            if (!C9214m.m12994b(th2) && !C9214m.m12993a(th2)) {
                throw ((Error) th2);
            }
        }
        if (this.f32337q != 4) {
            this.f32337q = 1;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m12967i(Throwable th2, boolean z10) {
        C0550x.m1059d("onKeysError() msg: " + th2.getMessage() + " thrownByExoMediaDrm: " + z10);
        if ((th2 instanceof NotProvisionedException) || C9214m.m12993a(th2)) {
            ((C9203b.e) this.f32324d).m12986b(this);
        } else {
            m12966h(z10 ? 1 : 2, th2);
        }
    }

    /* JADX INFO: renamed from: j */
    public final boolean m12968j() {
        Set<InterfaceC9211j.a> set;
        C0550x.m1057b("openInternal() IN");
        if (m12965g()) {
            C0550x.m1057b("openInternal() already opened");
            return true;
        }
        try {
            try {
                byte[] bArrOpenSession = this.f32323c.openSession();
                this.f32343w = bArrOpenSession;
                this.f32323c.mo13002c(bArrOpenSession, this.f32331k);
                this.f32341u = this.f32323c.mo12999h(this.f32343w);
                this.f32337q = 3;
                C0542p<InterfaceC9211j.a> c0542p = this.f32329i;
                synchronized (c0542p.f1792a) {
                    set = c0542p.f1794c;
                }
                Iterator<InterfaceC9211j.a> it = set.iterator();
                while (it.hasNext()) {
                    it.next().m12990c(3);
                }
                C0550x.m1057b("openInternal() OUT sessionId: " + C0519d0.m983a0(this.f32343w) + "we good STATE_OPENED");
                this.f32343w.getClass();
                return true;
            } catch (NotProvisionedException e10) {
                C0550x.m1059d("openInternal() NotProvisionedException msg: " + e10.getMessage());
                ((C9203b.e) this.f32324d).m12986b(this);
                C0550x.m1057b("openInternal() OUT not good");
                return false;
            }
        } catch (Exception | NoSuchMethodError e11) {
            C0550x.m1059d("openInternal() Exception msg: " + e11.getMessage());
            if (C9214m.m12993a(e11)) {
                ((C9203b.e) this.f32324d).m12986b(this);
            } else {
                m12966h(1, e11);
            }
            C0550x.m1057b("openInternal() OUT not good");
            return false;
        }
    }

    /* JADX WARN: Type inference failed for: r12v2, types: [java.util.AbstractCollection, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.AbstractCollection, java.util.List] */
    /* JADX INFO: renamed from: k */
    public final void m12969k(byte[] bArr, int i10, boolean z10) {
        try {
            C0550x.m1057b("postKeyRequest() sessionId: " + C0519d0.m983a0(this.f32343w) + " type: " + i10 + " mode: 0");
            c cVar = this.f32340t;
            if (cVar.hasMessages(2)) {
                C0550x.m1057b("postKeyRequest() sessionId: " + C0519d0.m983a0(this.f32343w) + " already have MSG_KEYS request in progress");
                return;
            }
            if (this.f32335o.hasMessages(2)) {
                C0550x.m1057b("postKeyRequest() sessionId: " + C0519d0.m983a0(this.f32343w) + " already have MSG_KEYS response in progress");
                return;
            }
            synchronized (this.f32336p) {
                this.f32346z = new C9223v.a();
                AbstractCollection abstractCollection = this.f32322b;
                if (abstractCollection != null) {
                    AbstractC6765E.m9125y(abstractCollection);
                } else {
                    List<C25737p.b> list = this.f32321a;
                    if (list != null) {
                        AbstractC6765E.m9125y(list);
                    }
                }
            }
            this.f32345y = this.f32323c.mo13001b(this.f32343w, bArr, this.f32321a, i10, this.f32328h);
            if (this.f32322b != null) {
                C0550x.m1057b("postKeyRequest() decorating with offlineSchemeData");
                C9221t.m13005k(this.f32333m, this.f32322b);
                InterfaceC9217p.a aVar = this.f32345y;
                this.f32345y = new InterfaceC9217p.a(aVar.f32428c, aVar.f32427b, this.f32322b, aVar.f32426a);
            }
            InterfaceC9217p.a aVar2 = this.f32345y;
            aVar2.getClass();
            cVar.m12971a(2, aVar2, z10);
        } catch (Exception | NoSuchMethodError e10) {
            m12967i(e10, true);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m12970l() {
        Thread threadCurrentThread = Thread.currentThread();
        Looper looper = this.f32334n;
        if (threadCurrentThread != looper.getThread()) {
            C0550x.m1063h("DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + looper.getThread().getName(), new IllegalStateException());
        }
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9207f
    public final boolean playClearSamplesWithoutKeys() {
        m12970l();
        return this.f32326f;
    }
}
