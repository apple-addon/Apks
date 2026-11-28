package androidx.media3.exoplayer.drm;

import android.annotation.SuppressLint;
import android.media.ResourceBusyException;
import android.media.UnsupportedSchemeException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Base64;
import com.google.android.exoplayer2.C16311C;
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
import p047C3.C0519d0;
import p047C3.C0550x;
import p112F3.C1255m;
import p118F9.C1361g;
import p195J3.C2478R0;
import p360R3.RunnableC4960D;
import p434Uf.AbstractC6765E;
import p434Uf.AbstractC6772L;
import p434Uf.C6809l0;
import p441V3.InterfaceC7035i;
import p987z3.C25700A;
import p987z3.C25732k;
import p987z3.C25737p;
import p987z3.C25739r;

/* JADX INFO: renamed from: androidx.media3.exoplayer.drm.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9203b implements InterfaceC9212k {

    /* JADX INFO: renamed from: b */
    public final UUID f32355b;

    /* JADX INFO: renamed from: c */
    public final C1361g f32356c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC9225x f32357d;

    /* JADX INFO: renamed from: e */
    public final HashMap<String, String> f32358e;

    /* JADX INFO: renamed from: f */
    public final boolean f32359f;

    /* JADX INFO: renamed from: g */
    public final int[] f32360g;

    /* JADX INFO: renamed from: h */
    public final boolean f32361h;

    /* JADX INFO: renamed from: i */
    public final e f32362i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC7035i f32363j;

    /* JADX INFO: renamed from: k */
    public final f f32364k;

    /* JADX INFO: renamed from: l */
    public final long f32365l;

    /* JADX INFO: renamed from: m */
    public final ArrayList f32366m;

    /* JADX INFO: renamed from: n */
    public final Set<d> f32367n;

    /* JADX INFO: renamed from: o */
    public final Set<C9202a> f32368o;

    /* JADX INFO: renamed from: p */
    public int f32369p;

    /* JADX INFO: renamed from: q */
    public InterfaceC9217p f32370q;

    /* JADX INFO: renamed from: r */
    public C9202a f32371r;

    /* JADX INFO: renamed from: s */
    public C9202a f32372s;

    /* JADX INFO: renamed from: t */
    public Looper f32373t;

    /* JADX INFO: renamed from: u */
    public Handler f32374u;

    /* JADX INFO: renamed from: v */
    public byte[] f32375v;

    /* JADX INFO: renamed from: w */
    public C2478R0 f32376w;

    /* JADX INFO: renamed from: x */
    public volatile b f32377x;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.drm.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a {
        public a() {
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.drm.b$b */
    /* JADX INFO: compiled from: MusicApp */
    @SuppressLint({"HandlerLeak"})
    public class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            byte[] bArr = (byte[]) message.obj;
            if (bArr == null) {
                return;
            }
            C0550x.m1057b("handleMessage() sessionId: " + Base64.encodeToString(bArr, 2));
            for (C9202a c9202a : C9203b.this.f32366m) {
                c9202a.m12970l();
                if (Arrays.equals(c9202a.f32343w, bArr)) {
                    int i10 = message.what;
                    C0550x.m1057b("onMediaDrmEvent() what: " + i10);
                    if (i10 != 2) {
                        return;
                    }
                    C0550x.m1057b("onKeysRequired() mode: 0 state: " + c9202a.f32337q);
                    if (c9202a.f32337q == 4) {
                        int i11 = C0519d0.f1713a;
                        c9202a.m12964f(false);
                        return;
                    }
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.drm.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends Exception {
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.drm.b$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d implements InterfaceC9212k.b {

        /* JADX INFO: renamed from: a */
        public final InterfaceC9211j.a f32380a;

        /* JADX INFO: renamed from: b */
        public InterfaceC9207f f32381b;

        /* JADX INFO: renamed from: c */
        public boolean f32382c;

        public d(InterfaceC9211j.a aVar) {
            this.f32380a = aVar;
        }

        @Override // androidx.media3.exoplayer.drm.InterfaceC9212k.b
        public final void release() {
            C0550x.m1057b("release()");
            Handler handler = C9203b.this.f32374u;
            handler.getClass();
            C0519d0.m974S(handler, new RunnableC4960D(this, 1));
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.drm.b$e */
    /* JADX INFO: compiled from: MusicApp */
    public class e implements C9202a.a {

        /* JADX INFO: renamed from: a */
        public final HashSet f32384a = new HashSet();

        /* JADX INFO: renamed from: b */
        public C9202a f32385b;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m12985a(Exception exc, boolean z10) {
            this.f32385b = null;
            HashSet hashSet = this.f32384a;
            AbstractC6765E abstractC6765EM9125y = AbstractC6765E.m9125y(hashSet);
            hashSet.clear();
            AbstractC6765E.b bVarListIterator = abstractC6765EM9125y.listIterator(0);
            while (bVarListIterator.hasNext()) {
                C9202a c9202a = (C9202a) bVarListIterator.next();
                c9202a.getClass();
                C0550x.m1057b("onProvisionError() error: " + exc.getMessage() + " thrownByExoMediaDrm: " + z10);
                c9202a.m12966h(z10 ? 1 : 3, exc);
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m12986b(C9202a c9202a) {
            this.f32384a.add(c9202a);
            if (this.f32385b != null) {
                return;
            }
            this.f32385b = c9202a;
            c9202a.getClass();
            C0550x.m1057b("provision()");
            InterfaceC9217p.b provisionRequest = c9202a.f32323c.getProvisionRequest();
            c9202a.f32320A = provisionRequest;
            C9202a.c cVar = c9202a.f32340t;
            int i10 = C0519d0.f1713a;
            provisionRequest.getClass();
            cVar.m12971a(1, provisionRequest, true);
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.drm.b$f */
    /* JADX INFO: compiled from: MusicApp */
    public class f implements C9202a.b {
        public f() {
        }
    }

    public C9203b(UUID uuid, InterfaceC9225x interfaceC9225x, HashMap map, boolean z10, int[] iArr, boolean z11, InterfaceC7035i interfaceC7035i) {
        C1361g c1361g = C9221t.f32437d;
        uuid.getClass();
        C1255m.m2199m("Use C.CLEARKEY_UUID instead", !C25732k.f88695c.equals(uuid));
        this.f32355b = uuid;
        this.f32356c = c1361g;
        this.f32357d = interfaceC9225x;
        this.f32358e = map;
        this.f32359f = z10;
        this.f32360g = iArr;
        this.f32361h = z11;
        this.f32363j = interfaceC7035i;
        this.f32362i = new e();
        this.f32364k = new f();
        this.f32366m = new ArrayList();
        this.f32367n = Collections.newSetFromMap(new IdentityHashMap());
        this.f32368o = Collections.newSetFromMap(new IdentityHashMap());
        this.f32365l = 300000L;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m12972f(C9202a c9202a) {
        c9202a.m12970l();
        if (c9202a.f32337q != 1) {
            return false;
        }
        InterfaceC9207f.a error = c9202a.getError();
        error.getClass();
        Throwable cause = error.getCause();
        return (cause instanceof ResourceBusyException) || C9214m.m12994b(cause);
    }

    /* JADX INFO: renamed from: j */
    public static ArrayList m12973j(C25737p c25737p, UUID uuid, boolean z10) {
        ArrayList arrayList = new ArrayList(c25737p.f88754d);
        for (int i10 = 0; i10 < c25737p.f88754d; i10++) {
            C25737p.b bVar = c25737p.f88751a[i10];
            if ((bVar.m32147a(uuid) || (C25732k.f88696d.equals(uuid) && bVar.m32147a(C25732k.f88695c))) && (bVar.f88759e != null || z10)) {
                arrayList.add(bVar);
            }
            if (C25732k.f88699g.equals(bVar.f88756b)) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9212k
    /* JADX INFO: renamed from: a */
    public final int mo12974a(C25739r c25739r) {
        m12984m(false);
        InterfaceC9217p interfaceC9217p = this.f32370q;
        interfaceC9217p.getClass();
        int iMo12998f = interfaceC9217p.mo12998f();
        C25737p c25737p = c25739r.f88851s;
        if (c25737p == null) {
            int iM32063h = C25700A.m32063h(c25739r.f88847o);
            int i10 = 0;
            while (true) {
                int[] iArr = this.f32360g;
                if (i10 >= iArr.length) {
                    i10 = -1;
                    break;
                }
                if (iArr[i10] == iM32063h) {
                    break;
                }
                i10++;
            }
            if (i10 == -1) {
                return 0;
            }
        } else if (this.f32375v == null) {
            UUID uuid = this.f32355b;
            if (m12973j(c25737p, uuid, true).isEmpty()) {
                if (c25737p.f88754d == 1 && c25737p.f88751a[0].m32147a(C25732k.f88695c)) {
                    C0550x.m1062g("DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uuid);
                }
                return 1;
            }
            String str = c25737p.f88753c;
            if (str != null && !C16311C.CENC_TYPE_cenc.equals(str) && !C16311C.CENC_TYPE_cbcs.equals(str) && (C16311C.CENC_TYPE_cbc1.equals(str) || C16311C.CENC_TYPE_cens.equals(str))) {
                return 1;
            }
        }
        return iMo12998f;
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9212k
    /* JADX INFO: renamed from: b */
    public final InterfaceC9207f mo12975b(InterfaceC9211j.a aVar, C25739r c25739r) {
        byte[] bArr = this.f32375v;
        C0550x.m1057b("acquireSession() prepareCallsCount: " + this.f32369p + " format: " + c25739r + " nonce: null");
        m12984m(false);
        C1255m.m2211y(this.f32369p > 0);
        this.f32373t.getClass();
        return m12978e(this.f32373t, aVar, c25739r, true, bArr);
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9212k
    /* JADX INFO: renamed from: c */
    public final InterfaceC9212k.b mo12976c(InterfaceC9211j.a aVar, final C25739r c25739r) {
        final byte[] bArr = this.f32375v;
        C0550x.m1057b("preacquireSession() prepareCallsCount: " + this.f32369p + " format: " + c25739r);
        C1255m.m2211y(this.f32369p > 0);
        this.f32373t.getClass();
        final d dVar = new d(aVar);
        Handler handler = this.f32374u;
        handler.getClass();
        handler.post(new Runnable() { // from class: androidx.media3.exoplayer.drm.c
            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder sb2 = new StringBuilder("acquire() IN prepareCallsCount: ");
                C9203b.d dVar2 = dVar;
                C9203b c9203b = C9203b.this;
                sb2.append(c9203b.f32369p);
                sb2.append(" isReleased: ");
                sb2.append(dVar2.f32382c);
                C0550x.m1057b(sb2.toString());
                if (c9203b.f32369p == 0 || dVar2.f32382c) {
                    return;
                }
                Looper looper = c9203b.f32373t;
                looper.getClass();
                dVar2.f32381b = c9203b.m12978e(looper, dVar2.f32380a, c25739r, false, bArr);
                c9203b.f32367n.add(dVar2);
                C0550x.m1057b("acquire() OUT");
            }
        });
        return dVar;
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9212k
    /* JADX INFO: renamed from: d */
    public final void mo12977d(Looper looper, C2478R0 c2478r0) {
        synchronized (this) {
            try {
                Looper looper2 = this.f32373t;
                if (looper2 == null) {
                    this.f32373t = looper;
                    this.f32374u = new Handler(looper);
                } else {
                    C1255m.m2211y(looper2 == looper);
                    this.f32374u.getClass();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f32376w = c2478r0;
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC9207f m12978e(Looper looper, InterfaceC9211j.a aVar, C25739r c25739r, boolean z10, byte[] bArr) {
        ArrayList arrayListM12981i;
        C9203b c9203b;
        if (this.f32377x == null) {
            this.f32377x = new b(looper);
        }
        StringBuilder sb2 = new StringBuilder("acquireSession() IN format: ");
        sb2.append(c25739r);
        sb2.append(" offlineLicenseKeySetId: ");
        sb2.append(bArr != null ? Base64.encodeToString(bArr, 2) : "null");
        C0550x.m1057b(sb2.toString());
        C9202a c9202a = null;
        if (c25739r.f88851s == null) {
            int iM32063h = C25700A.m32063h(c25739r.f88847o);
            InterfaceC9217p interfaceC9217p = this.f32370q;
            interfaceC9217p.getClass();
            if (interfaceC9217p.mo12998f() != 2 || !C9218q.f32432c) {
                int[] iArr = this.f32360g;
                int i10 = 0;
                while (true) {
                    if (i10 >= iArr.length) {
                        i10 = -1;
                        break;
                    }
                    if (iArr[i10] == iM32063h) {
                        break;
                    }
                    i10++;
                }
                if (i10 != -1 && interfaceC9217p.mo12998f() != 1) {
                    C9202a c9202a2 = this.f32371r;
                    if (c9202a2 == null) {
                        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
                        c9203b = this;
                        C9202a c9202aM12980h = c9203b.m12980h(C6809l0.f23112e, true, null, z10, this.f32375v);
                        c9203b.f32366m.add(c9202aM12980h);
                        c9203b.f32371r = c9202aM12980h;
                    } else {
                        c9203b = this;
                        c9202a2.mo12961c(null);
                    }
                    c9202a = c9203b.f32371r;
                }
            }
            C0550x.m1057b("acquireSession() OUT Content is not encrypted");
            return c9202a;
        }
        if (bArr == null) {
            try {
                arrayListM12981i = m12981i(c25739r);
            } catch (c e10) {
                if (aVar != null) {
                    aVar.m12991d(e10);
                }
                return new C9216o(new InterfaceC9207f.a(6003, e10));
            }
        } else {
            arrayListM12981i = null;
        }
        C0550x.m1057b("acquireSession() multiSession: " + this.f32359f);
        if (this.f32359f) {
            C0550x.m1057b("acquireSession() Only use an existing session if it has matching init data");
            for (C9202a c9202a3 : this.f32366m) {
                if (Objects.equals(c9202a3.f32321a, arrayListM12981i)) {
                    c9202a3.m12970l();
                    byte[] bArr2 = c9202a3.f32344x;
                    if (bArr2 == null || bArr == null) {
                        C0550x.m1057b("acquireSession() found session!");
                    } else if (Arrays.equals(bArr, bArr2)) {
                        C0550x.m1057b("acquireSession() FOUND with same offlineLicenseKeySetId: " + Base64.encodeToString(bArr, 2));
                    }
                    c9202a = c9202a3;
                    break;
                }
            }
        } else {
            c9202a = this.f32372s;
        }
        if (c9202a != null) {
            c9202a.mo12961c(aVar);
            return c9202a;
        }
        if (bArr != null) {
            try {
                arrayListM12981i = m12981i(c25739r);
            } catch (c e11) {
                if (aVar != null) {
                    aVar.m12991d(e11);
                }
                return new C9216o(new InterfaceC9207f.a(6003, e11));
            }
        }
        ArrayList arrayList = arrayListM12981i;
        C0550x.m1057b("acquireSession() create a new session");
        C9202a c9202aM12980h2 = m12980h(arrayList, false, aVar, z10, bArr);
        if (!this.f32359f) {
            this.f32372s = c9202aM12980h2;
        }
        this.f32366m.add(c9202aM12980h2);
        return c9202aM12980h2;
    }

    /* JADX INFO: renamed from: g */
    public final C9202a m12979g(List list, boolean z10, InterfaceC9211j.a aVar, byte[] bArr) {
        this.f32370q.getClass();
        boolean z11 = this.f32361h | z10;
        StringBuilder sb2 = new StringBuilder("createAndAcquireSession() IN isPlaceholderSession: ");
        sb2.append(z10);
        sb2.append("sessionKeepaliveMs: ");
        long j10 = this.f32365l;
        sb2.append(j10);
        C0550x.m1057b(sb2.toString());
        InterfaceC9217p interfaceC9217p = this.f32370q;
        Looper looper = this.f32373t;
        looper.getClass();
        C2478R0 c2478r0 = this.f32376w;
        c2478r0.getClass();
        C9202a c9202a = new C9202a(this.f32355b, interfaceC9217p, this.f32362i, this.f32364k, list, z11, z10, bArr, this.f32358e, this.f32357d, looper, this.f32363j, c2478r0);
        C0550x.m1057b("createAndAcquireSession() acquire the session...");
        c9202a.mo12961c(aVar);
        if (j10 != C16311C.TIME_UNSET) {
            C0550x.m1057b("createAndAcquireSession() aquire the session more than once to keep it alive");
            c9202a.mo12961c(null);
        }
        C0550x.m1057b("createAndAcquireSession() OUT");
        return c9202a;
    }

    /* JADX INFO: renamed from: h */
    public final C9202a m12980h(List list, boolean z10, InterfaceC9211j.a aVar, boolean z11, byte[] bArr) {
        C0550x.m1057b("createAndAcquireSessionWithRetry() IN");
        C9202a c9202aM12979g = m12979g(list, z10, aVar, bArr);
        boolean zM12972f = m12972f(c9202aM12979g);
        long j10 = this.f32365l;
        Set<C9202a> set = this.f32368o;
        if (zM12972f && !set.isEmpty()) {
            Iterator it = AbstractC6772L.m9153y(set).iterator();
            while (it.hasNext()) {
                ((InterfaceC9207f) it.next()).mo12962d(null);
            }
            c9202aM12979g.mo12962d(aVar);
            if (j10 != C16311C.TIME_UNSET) {
                c9202aM12979g.mo12962d(null);
            }
            c9202aM12979g = m12979g(list, z10, aVar, bArr);
        }
        if (m12972f(c9202aM12979g) && z11 && !this.f32367n.isEmpty()) {
            m12983l();
            if (!set.isEmpty()) {
                Iterator it2 = AbstractC6772L.m9153y(set).iterator();
                while (it2.hasNext()) {
                    ((InterfaceC9207f) it2.next()).mo12962d(null);
                }
            }
            c9202aM12979g.mo12962d(aVar);
            if (j10 != C16311C.TIME_UNSET) {
                c9202aM12979g.mo12962d(null);
            }
            c9202aM12979g = m12979g(list, z10, aVar, bArr);
        }
        C0550x.m1057b("createAndAcquireSessionWithRetry() OUT");
        return c9202aM12979g;
    }

    /* JADX INFO: renamed from: i */
    public final ArrayList m12981i(C25739r c25739r) throws c {
        C25737p c25737p = c25739r.f88851s;
        c25737p.getClass();
        UUID uuid = this.f32355b;
        ArrayList arrayListM12973j = m12973j(c25737p, uuid, false);
        C0550x.m1057b("acquireSession() numOfSchemeDatas: " + arrayListM12973j.size());
        if (!arrayListM12973j.isEmpty()) {
            return arrayListM12973j;
        }
        C0550x.m1057b("acquireSession() OUT MissingSchemeDataException");
        throw new c("Media does not support uuid: " + uuid);
    }

    /* JADX INFO: renamed from: k */
    public final void m12982k() {
        C0550x.m1057b("maybeReleaseMediaDrm()");
        if (this.f32370q != null && this.f32369p == 0 && this.f32366m.isEmpty() && this.f32367n.isEmpty()) {
            InterfaceC9217p interfaceC9217p = this.f32370q;
            interfaceC9217p.getClass();
            interfaceC9217p.release();
            this.f32370q = null;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m12983l() {
        C0550x.m1057b("releaseAllPreacquiredSessions()");
        Iterator it = AbstractC6772L.m9153y(this.f32367n).iterator();
        while (it.hasNext()) {
            ((d) it.next()).release();
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m12984m(boolean z10) {
        if (z10 && this.f32373t == null) {
            C0550x.m1063h("DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        Thread threadCurrentThread = Thread.currentThread();
        Looper looper = this.f32373t;
        looper.getClass();
        if (threadCurrentThread != looper.getThread()) {
            C0550x.m1063h("DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.f32373t.getThread().getName(), new IllegalStateException());
        }
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9212k
    public final void prepare() {
        InterfaceC9217p c9215n;
        StringBuilder sb2 = new StringBuilder("prepare() prepareCallsCount: ");
        sb2.append(this.f32369p);
        sb2.append(" sessionKeepaliveMs: ");
        long j10 = this.f32365l;
        sb2.append(j10);
        C0550x.m1057b(sb2.toString());
        m12984m(true);
        int i10 = this.f32369p;
        this.f32369p = i10 + 1;
        if (i10 != 0) {
            return;
        }
        if (this.f32370q == null) {
            StringBuilder sb3 = new StringBuilder("prepare() aquireExoMediaDrm uuid: ");
            UUID uuid = this.f32355b;
            sb3.append(uuid);
            C0550x.m1057b(sb3.toString());
            this.f32356c.getClass();
            try {
                try {
                    c9215n = new C9221t(uuid);
                } catch (C9227z unused) {
                    C0550x.m1059d("Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
                    c9215n = new C9215n();
                }
                this.f32370q = c9215n;
                c9215n.mo12997e(new a());
                return;
            } catch (UnsupportedSchemeException e10) {
                throw new C9227z(e10);
            } catch (Exception e11) {
                throw new C9227z(e11);
            }
        }
        if (j10 == C16311C.TIME_UNSET) {
            return;
        }
        C0550x.m1057b("prepare() reacquire the keepalive for any active session");
        int i11 = 0;
        while (true) {
            ArrayList arrayList = this.f32366m;
            if (i11 >= arrayList.size()) {
                return;
            }
            ((C9202a) arrayList.get(i11)).mo12961c(null);
            i11++;
        }
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9212k
    public final void release() {
        StringBuilder sb2 = new StringBuilder("release() prepareCallsCount: ");
        sb2.append(this.f32369p);
        sb2.append(" sessionKeepaliveMs: ");
        long j10 = this.f32365l;
        sb2.append(j10);
        C0550x.m1057b(sb2.toString());
        m12984m(true);
        int i10 = this.f32369p - 1;
        this.f32369p = i10;
        if (i10 != 0) {
            return;
        }
        if (j10 != C16311C.TIME_UNSET) {
            ArrayList arrayList = new ArrayList(this.f32366m);
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                ((C9202a) arrayList.get(i11)).mo12962d(null);
            }
        }
        m12983l();
        m12982k();
    }
}
