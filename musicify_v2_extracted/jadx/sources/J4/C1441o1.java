package J4;

import C3.C1004w;
import C3.C1005x;
import C3.InterfaceC0992j;
import F.C1093a;
import K4.C1624d;
import K4.InterfaceC1622b;
import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadata;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import android.view.Surface;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.google.android.exoplayer2.util.Log;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import p509z3.C7043f;
import p509z3.C7052o;
import p509z3.C7054q;
import p509z3.C7059w;

/* JADX INFO: renamed from: J4.o1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C1441o1 implements B.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f8842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f8843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w4 f8844c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C1004w<z3.F.c> f8845d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f8846e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C1389e f8847f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bundle f8848g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public K4.x f8850i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C1624d f8851j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f8852k;
    public boolean l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f8855o;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f8859s;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public d f8853m = new d();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public d f8854n = new d();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public c f8856p = new c();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f8849h = 100;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f8857q = com.google.android.exoplayer2.C.TIME_UNSET;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f8858r = com.google.android.exoplayer2.C.TIME_UNSET;

    /* JADX INFO: renamed from: J4.o1$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends C1624d.b {
        public a() {
        }
    }

    /* JADX INFO: renamed from: J4.o1$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b extends K4.x.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Handler f8861d;

        public b(Looper looper) {
            this.f8861d = new Handler(looper, new Handler.Callback() { // from class: J4.p1
                @Override // android.os.Handler.Callback
                public final boolean handleMessage(Message message) {
                    C1441o1.b bVar = this.f8923a;
                    bVar.getClass();
                    if (message.what == 1) {
                        C1441o1 c1441o1 = C1441o1.this;
                        c1441o1.i(false, c1441o1.f8854n);
                    }
                    return true;
                }
            });
        }

        @Override // K4.x.a
        public final void a(K4.x.d dVar) {
            C1441o1 c1441o1 = C1441o1.this;
            d dVar2 = c1441o1.f8854n;
            int i10 = dVar2.f8875g;
            c1441o1.f8854n = new d(dVar, dVar2.f8870b, dVar2.f8871c, dVar2.f8872d, dVar2.f8873e, dVar2.f8874f, i10, dVar2.f8876h);
            o();
        }

        @Override // K4.x.a
        public final void b(boolean z10) {
            C1441o1 c1441o1 = C1441o1.this;
            B bH = c1441o1.h();
            bH.getClass();
            F3.m.y(Looper.myLooper() == bH.f7998e.getLooper());
            Bundle bundle = new Bundle();
            bundle.putBoolean("androidx.media3.session.ARGUMENT_CAPTIONING_ENABLED", z10);
            bH.f7997d.i(c1441o1.h(), new r4("androidx.media3.session.SESSION_COMMAND_ON_CAPTIONING_ENABLED_CHANGED", Bundle.EMPTY), bundle);
        }

        @Override // K4.x.a
        public final void c(Bundle bundle) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            Bundle bundle2 = bundle;
            C1441o1 c1441o1 = C1441o1.this;
            d dVar = c1441o1.f8854n;
            int i10 = dVar.f8874f;
            c1441o1.f8854n = new d(dVar.f8869a, dVar.f8870b, dVar.f8871c, dVar.f8872d, dVar.f8873e, i10, dVar.f8875g, bundle2);
            c1441o1.f8855o = true;
            o();
        }

        @Override // K4.x.a
        public final void d(K4.z zVar) {
            C1441o1 c1441o1 = C1441o1.this;
            d dVar = c1441o1.f8854n;
            int i10 = dVar.f8875g;
            c1441o1.f8854n = new d(dVar.f8869a, dVar.f8870b, zVar, dVar.f8872d, dVar.f8873e, dVar.f8874f, i10, dVar.f8876h);
            o();
        }

        @Override // K4.x.a
        public final void e(K4.C c10) {
            C1441o1 c1441o1 = C1441o1.this;
            d dVar = c1441o1.f8854n;
            K4.C cF = C1441o1.f(c10);
            int i10 = dVar.f8875g;
            c1441o1.f8854n = new d(dVar.f8869a, cF, dVar.f8871c, dVar.f8872d, dVar.f8873e, dVar.f8874f, i10, dVar.f8876h);
            o();
        }

        @Override // K4.x.a
        public final void f(ArrayList arrayList) {
            C1441o1 c1441o1 = C1441o1.this;
            d dVar = c1441o1.f8854n;
            List listE = C1441o1.e(arrayList);
            int i10 = dVar.f8875g;
            c1441o1.f8854n = new d(dVar.f8869a, dVar.f8870b, dVar.f8871c, listE, dVar.f8873e, dVar.f8874f, i10, dVar.f8876h);
            o();
        }

        @Override // K4.x.a
        public final void g(CharSequence charSequence) {
            C1441o1 c1441o1 = C1441o1.this;
            d dVar = c1441o1.f8854n;
            int i10 = dVar.f8875g;
            c1441o1.f8854n = new d(dVar.f8869a, dVar.f8870b, dVar.f8871c, dVar.f8872d, charSequence, dVar.f8874f, i10, dVar.f8876h);
            o();
        }

        @Override // K4.x.a
        public final void h(int i10) {
            C1441o1 c1441o1 = C1441o1.this;
            d dVar = c1441o1.f8854n;
            int i11 = dVar.f8875g;
            c1441o1.f8854n = new d(dVar.f8869a, dVar.f8870b, dVar.f8871c, dVar.f8872d, dVar.f8873e, i10, i11, dVar.f8876h);
            o();
        }

        @Override // K4.x.a
        public final void i() {
            C1441o1.this.h().release();
        }

        @Override // K4.x.a
        public final void j(String str, Bundle bundle) {
            if (str == null) {
                return;
            }
            if (bundle == null) {
                bundle = Bundle.EMPTY;
            }
            C1441o1 c1441o1 = C1441o1.this;
            B bH = c1441o1.h();
            bH.getClass();
            F3.m.y(Looper.myLooper() == bH.f7998e.getLooper());
            bH.f7997d.i(c1441o1.h(), new r4(str, bundle), bundle);
        }

        @Override // K4.x.a
        public final void k() throws RemoteException {
            int repeatMode;
            boolean zR;
            C1441o1 c1441o1 = C1441o1.this;
            if (!c1441o1.l) {
                c1441o1.s0();
                return;
            }
            d dVar = c1441o1.f8854n;
            K4.C cF = C1441o1.f(c1441o1.f8850i.c());
            InterfaceC1622b interfaceC1622bA = c1441o1.f8850i.f10650a.f10663e.a();
            int shuffleMode = -1;
            if (interfaceC1622bA != null) {
                try {
                    repeatMode = interfaceC1622bA.getRepeatMode();
                } catch (RemoteException | SecurityException e10) {
                    C1005x.e("Dead object in getRepeatMode.", e10);
                    repeatMode = -1;
                }
            } else {
                repeatMode = -1;
            }
            InterfaceC1622b interfaceC1622bA2 = c1441o1.f8850i.f10650a.f10663e.a();
            if (interfaceC1622bA2 != null) {
                try {
                    shuffleMode = interfaceC1622bA2.getShuffleMode();
                } catch (RemoteException | SecurityException e11) {
                    C1005x.e("Dead object in getShuffleMode.", e11);
                }
            }
            int i10 = shuffleMode;
            c1441o1.f8854n = new d(dVar.f8869a, cF, dVar.f8871c, dVar.f8872d, dVar.f8873e, repeatMode, i10, dVar.f8876h);
            InterfaceC1622b interfaceC1622bA3 = c1441o1.f8850i.f10650a.f10663e.a();
            if (interfaceC1622bA3 != null) {
                try {
                    zR = interfaceC1622bA3.r();
                } catch (RemoteException | SecurityException e12) {
                    C1005x.e("Dead object in isCaptioningEnabled.", e12);
                    zR = false;
                }
            } else {
                zR = false;
            }
            b(zR);
            this.f8861d.removeMessages(1);
            c1441o1.i(false, c1441o1.f8854n);
        }

        @Override // K4.x.a
        public final void l(int i10) {
            C1441o1 c1441o1 = C1441o1.this;
            d dVar = c1441o1.f8854n;
            int i11 = dVar.f8874f;
            c1441o1.f8854n = new d(dVar.f8869a, dVar.f8870b, dVar.f8871c, dVar.f8872d, dVar.f8873e, i11, i10, dVar.f8876h);
            o();
        }

        public final void o() {
            Handler handler = this.f8861d;
            if (handler.hasMessages(1)) {
                return;
            }
            handler.sendEmptyMessageDelayed(1, C1441o1.this.f8849h);
        }
    }

    public C1441o1(Context context, B b10, w4 w4Var, Bundle bundle, Looper looper, C1389e c1389e) {
        this.f8845d = new C1004w<>(looper, InterfaceC0992j.f1768a, new C2.e(this, 2));
        this.f8842a = context;
        this.f8843b = b10;
        this.f8846e = new b(looper);
        this.f8844c = w4Var;
        this.f8848g = bundle;
        this.f8847f = c1389e;
        Uf.l0 l0Var = Uf.l0.f22820e;
    }

    public static boolean d(c cVar) {
        m4 m4Var = cVar.f8863a;
        if (m4Var.f8790A == 1 || m4Var.f8806j.p()) {
            return false;
        }
        return cVar.f8865c.a(2) || cVar.f8863a.f8817v;
    }

    public static List e(ArrayList arrayList) {
        if (arrayList == null) {
            return Collections.EMPTY_LIST;
        }
        K4.g.b bVar = k4.f8686a;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj != null) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public static K4.C f(K4.C c10) {
        if (c10 == null) {
            return null;
        }
        if (c10.f10510d > 0.0f) {
            return c10;
        }
        C1005x.g("Adjusting playback speed to 1.0f because negative playback speed isn't supported.");
        ArrayList arrayList = new ArrayList();
        AbstractCollection abstractCollection = c10.f10515j;
        if (abstractCollection != null) {
            arrayList.addAll(abstractCollection);
        }
        return new K4.C(c10.f10507a, c10.f10508b, c10.f10509c, 1.0f, c10.f10511e, c10.f10512f, c10.f10513g, c10.f10514h, arrayList, c10.f10516k, c10.l);
    }

    public static z3.F.d g(int i10, C7059w c7059w, long j10, boolean z10) {
        return new z3.F.d(null, i10, c7059w, null, i10, j10, j10, z10 ? 0 : -1, z10 ? 0 : -1);
    }

    @Override // J4.B.b
    public final p509z3.Q A() {
        return p509z3.Q.f86674b;
    }

    @Override // J4.B.b
    public final boolean B() {
        return this.l;
    }

    @Override // J4.B.b
    public final B3.c C() {
        C1005x.g("Session doesn't support getting Cue");
        return B3.c.f869d;
    }

    @Override // J4.B.b
    @Deprecated
    public final void D(boolean z10) {
        o(1, z10);
    }

    @Override // J4.B.b
    public final void E(p509z3.y yVar) {
        C1005x.g("Session doesn't support setting playlist metadata");
    }

    @Override // J4.B.b
    public final void F() {
        C1005x.g("Session doesn't support muting the player");
    }

    @Override // J4.B.b
    @Deprecated
    public final void G() {
        q(1);
    }

    @Override // J4.B.b
    public final p509z3.P H() {
        return p509z3.P.f86559J;
    }

    @Override // J4.B.b
    public final void I() {
        this.f8850i.d().f10671a.skipToNext();
    }

    @Override // J4.B.b
    public final int J() {
        m4 m4Var = this.f8856p.f8863a;
        if (m4Var.f8814s.f86812a == 1) {
            return m4Var.f8815t;
        }
        K4.x xVar = this.f8850i;
        if (xVar == null) {
            return 0;
        }
        K4.x.d dVarB = xVar.b();
        Uf.L<String> l = C1463t.f9003a;
        if (dVarB == null) {
            return 0;
        }
        return dVarB.f10669e;
    }

    @Override // J4.B.b
    public final long K() {
        return com.google.android.exoplayer2.C.TIME_UNSET;
    }

    @Override // J4.B.b
    public final z3.F.a L() {
        return this.f8856p.f8865c;
    }

    @Override // J4.B.b
    public final long N() {
        return this.f8856p.f8863a.f8794E;
    }

    @Override // J4.B.b
    public final p509z3.W O() {
        C1005x.g("Session doesn't support getting VideoSize");
        return p509z3.W.f86688d;
    }

    @Override // J4.B.b
    public final void P(C7059w c7059w, int i10) {
        s(i10, i10 + 1, Uf.E.E(c7059w));
    }

    @Override // J4.B.b
    public final C7052o Q() {
        return this.f8856p.f8863a.f8814s;
    }

    @Override // J4.B.b
    public final void R(int i10, int i11) {
        int i12;
        C7052o c7052oQ = Q();
        if (c7052oQ.f86813b <= i10 && ((i12 = c7052oQ.f86814c) == 0 || i10 <= i12)) {
            m4 m4VarC = this.f8856p.f8863a.c(i10, d0());
            c cVar = this.f8856p;
            v0(new c(m4VarC, cVar.f8864b, cVar.f8865c, cVar.f8866d, cVar.f8867e, null), null, null);
        }
        this.f8850i.f10650a.f10659a.setVolumeTo(i10, i11);
    }

    @Override // J4.B.b
    public final void S(C7059w c7059w) {
        r(c7059w);
    }

    @Override // J4.B.b
    public final void T(List<C7059w> list, int i10, long j10) {
        if (list.isEmpty()) {
            l();
            return;
        }
        m4 m4VarN = this.f8856p.f8863a.n(o4.f8900g.q(0, list), new u4(g(i10, list.get(i10), j10 == com.google.android.exoplayer2.C.TIME_UNSET ? 0L : j10, false), false, SystemClock.elapsedRealtime(), com.google.android.exoplayer2.C.TIME_UNSET, 0L, 0, 0L, com.google.android.exoplayer2.C.TIME_UNSET, com.google.android.exoplayer2.C.TIME_UNSET, 0L), 0);
        c cVar = this.f8856p;
        v0(new c(m4VarN, cVar.f8864b, cVar.f8865c, cVar.f8866d, cVar.f8867e, null), null, null);
        if (d(this.f8856p)) {
            r0();
        }
    }

    @Override // J4.B.b
    public final long U() {
        return this.f8856p.f8863a.f8793D;
    }

    @Override // J4.B.b
    public final void V(int i10, List<C7059w> list) {
        F3.m.n(i10 >= 0);
        if (list.isEmpty()) {
            return;
        }
        o4 o4Var = (o4) this.f8856p.f8863a.f8806j;
        if (o4Var.p()) {
            T(list, 0, com.google.android.exoplayer2.C.TIME_UNSET);
            return;
        }
        int iMin = Math.min(i10, getCurrentTimeline().o());
        o4 o4VarQ = o4Var.q(iMin, list);
        int iZ = Z();
        int size = list.size();
        if (iZ >= iMin) {
            iZ += size;
        }
        m4 m4VarM = this.f8856p.f8863a.m(o4VarQ, iZ);
        c cVar = this.f8856p;
        v0(new c(m4VarM, cVar.f8864b, cVar.f8865c, cVar.f8866d, cVar.f8867e, null), null, null);
        if (this.f8859s) {
            c(iMin, list);
        }
    }

    @Override // J4.B.b
    public final void W(C7059w c7059w, long j10) {
        T(Uf.E.E(c7059w), 0, j10);
    }

    @Override // J4.B.b
    public final p509z3.y X() {
        return this.f8856p.f8863a.f8808m;
    }

    @Override // J4.B.b
    public final void Y(z3.F.c cVar) {
        this.f8845d.a(cVar);
    }

    @Override // J4.B.b
    public final int Z() {
        return this.f8856p.f8863a.f8799c.f9050a.f86470b;
    }

    @Override // J4.B.b
    public final p509z3.D a() {
        return this.f8856p.f8863a.f8797a;
    }

    @Override // J4.B.b
    public final void a0(int i10, int i11) {
        b0(i10, i10 + 1, i11);
    }

    @Override // J4.B.b
    public final void b(p509z3.E e10) {
        if (!e10.equals(getPlaybackParameters())) {
            m4 m4VarE = this.f8856p.f8863a.e(e10);
            c cVar = this.f8856p;
            v0(new c(m4VarE, cVar.f8864b, cVar.f8865c, cVar.f8866d, cVar.f8867e, null), null, null);
        }
        K4.x.h hVarD = this.f8850i.d();
        float f10 = e10.f86454a;
        if (f10 == 0.0f) {
            throw new IllegalArgumentException("speed must not be zero");
        }
        hVarD.f10671a.setPlaybackSpeed(f10);
    }

    @Override // J4.B.b
    public final void b0(int i10, int i11, int i12) {
        F3.m.n(i10 >= 0 && i10 <= i11 && i12 >= 0);
        o4 o4Var = (o4) this.f8856p.f8863a.f8806j;
        int iO = o4Var.o();
        int iMin = Math.min(i11, iO);
        int i13 = iMin - i10;
        int i14 = iO - i13;
        int i15 = i14 - 1;
        int iMin2 = Math.min(i12, i14);
        if (i10 >= iO || i10 == iMin || i10 == iMin2) {
            return;
        }
        int iZ = Z();
        if (iZ >= i10) {
            iZ = iZ < iMin ? -1 : iZ - i13;
        }
        if (iZ == -1) {
            iZ = C3.d0.j(i10, 0, i15);
            C1005x.g("Currently playing item will be removed and added back to mimic move. Assumes item at " + iZ + " would be the new current item");
        }
        if (iZ >= iMin2) {
            iZ += i13;
        }
        ArrayList arrayList = new ArrayList(o4Var.f8902e);
        C3.d0.M(i10, iMin, iMin2, arrayList);
        m4 m4VarM = this.f8856p.f8863a.m(new o4(Uf.E.y(arrayList), o4Var.f8903f), iZ);
        c cVar = this.f8856p;
        v0(new c(m4VarM, cVar.f8864b, cVar.f8865c, cVar.f8866d, cVar.f8867e, null), null, null);
        if (this.f8859s) {
            ArrayList arrayList2 = new ArrayList();
            for (int i16 = 0; i16 < i13; i16++) {
                arrayList2.add(this.f8853m.f8872d.get(i10));
                this.f8850i.e(this.f8853m.f8872d.get(i10).f10491a);
            }
            for (int i17 = 0; i17 < arrayList2.size(); i17++) {
                this.f8850i.a(((K4.A.g) arrayList2.get(i17)).f10491a, i17 + iMin2);
            }
        }
    }

    public final void c(final int i10, final List list) {
        final ArrayList arrayList = new ArrayList();
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        Runnable runnable = new Runnable() { // from class: J4.l1
            @Override // java.lang.Runnable
            public final void run() {
                Bitmap bitmap;
                C1441o1 c1441o1 = this.f8700a;
                c1441o1.getClass();
                int iIncrementAndGet = atomicInteger.incrementAndGet();
                List list2 = list;
                if (iIncrementAndGet != list2.size() || c1441o1.f8852k || (c1441o1.f8850i.f10650a.f10659a.getFlags() & 4) == 0) {
                    return;
                }
                int i11 = 0;
                while (true) {
                    ArrayList arrayList2 = arrayList;
                    if (i11 >= arrayList2.size()) {
                        return;
                    }
                    Zf.q qVar = (Zf.q) arrayList2.get(i11);
                    if (qVar != null) {
                        try {
                            bitmap = (Bitmap) Zf.m.i1(qVar);
                        } catch (CancellationException | ExecutionException e10) {
                            C1005x.c("Failed to get bitmap", e10);
                            bitmap = null;
                        }
                    } else {
                        bitmap = null;
                    }
                    c1441o1.f8850i.a(C1463t.i((C7059w) list2.get(i11), bitmap), i10 + i11);
                    i11++;
                }
            }
        };
        for (int i11 = 0; i11 < list.size(); i11++) {
            byte[] bArr = ((C7059w) list.get(i11)).f86992d.f87179k;
            if (bArr == null) {
                arrayList.add(null);
                runnable.run();
            } else {
                Zf.q<Bitmap> qVarC = this.f8847f.c(bArr);
                arrayList.add(qVarC);
                Handler handler = h().f7998e;
                Objects.requireNonNull(handler);
                qVarC.o(runnable, new K3.A(handler));
            }
        }
    }

    @Override // J4.B.b
    public final void c0(List<C7059w> list) {
        V(Log.LOG_LEVEL_OFF, list);
    }

    @Override // J4.B.b
    public final boolean d0() {
        m4 m4Var = this.f8856p.f8863a;
        if (m4Var.f8814s.f86812a == 1) {
            return m4Var.f8816u;
        }
        K4.x xVar = this.f8850i;
        if (xVar == null) {
            return false;
        }
        K4.x.d dVarB = xVar.b();
        Uf.L<String> l = C1463t.f9003a;
        return dVarB != null && dVarB.f10669e == 0;
    }

    @Override // J4.B.b
    @Deprecated
    public final void e0(int i10) {
        R(i10, 1);
    }

    @Override // J4.B.b
    public final void f0(i4.g gVar) {
        C1005x.g("Session doesn't support setting SurfaceHolder");
    }

    @Override // J4.B.b
    public final void g0() {
        this.f8850i.d().f10671a.fastForward();
    }

    @Override // J4.B.b
    public final C7043f getAudioAttributes() {
        return this.f8856p.f8863a.f8812q;
    }

    @Override // J4.B.b
    public final int getBufferedPercentage() {
        return this.f8856p.f8863a.f8799c.f9055f;
    }

    @Override // J4.B.b
    public final long getBufferedPosition() {
        return this.f8856p.f8863a.f8799c.f9054e;
    }

    @Override // J4.B.b
    public final long getContentBufferedPosition() {
        return getBufferedPosition();
    }

    @Override // J4.B.b
    public final long getContentDuration() {
        return getDuration();
    }

    @Override // J4.B.b
    public final long getContentPosition() {
        return getCurrentPosition();
    }

    @Override // J4.B.b
    public final int getCurrentAdGroupIndex() {
        return -1;
    }

    @Override // J4.B.b
    public final int getCurrentAdIndexInAdGroup() {
        return -1;
    }

    @Override // J4.B.b
    public final int getCurrentPeriodIndex() {
        return Z();
    }

    @Override // J4.B.b
    public final long getCurrentPosition() {
        long jC = k4.c(this.f8856p.f8863a, this.f8857q, this.f8858r, h().f7999f);
        this.f8857q = jC;
        return jC;
    }

    @Override // J4.B.b
    public final p509z3.M getCurrentTimeline() {
        return this.f8856p.f8863a.f8806j;
    }

    @Override // J4.B.b
    public final long getDuration() {
        return this.f8856p.f8863a.f8799c.f9053d;
    }

    @Override // J4.B.b
    public final boolean getPlayWhenReady() {
        return this.f8856p.f8863a.f8817v;
    }

    @Override // J4.B.b
    public final p509z3.E getPlaybackParameters() {
        return this.f8856p.f8863a.f8803g;
    }

    @Override // J4.B.b
    public final int getPlaybackState() {
        return this.f8856p.f8863a.f8790A;
    }

    @Override // J4.B.b
    public final int getPlaybackSuppressionReason() {
        return 0;
    }

    @Override // J4.B.b
    public final int getRepeatMode() {
        return this.f8856p.f8863a.f8804h;
    }

    @Override // J4.B.b
    public final boolean getShuffleModeEnabled() {
        return this.f8856p.f8863a.f8805i;
    }

    @Override // J4.B.b
    public final long getTotalBufferedDuration() {
        return this.f8856p.f8863a.f8799c.f9056g;
    }

    @Override // J4.B.b
    public final float getVolume() {
        return 1.0f;
    }

    public B h() {
        return this.f8843b;
    }

    @Override // J4.B.b
    public final void h0() {
        this.f8850i.d().f10671a.rewind();
    }

    /* JADX WARN: Code duplicated, block: B:133:0x022f A[PHI: r9
      0x022f: PHI (r9v7 J4.o4) = (r9v2 J4.o4), (r9v9 J4.o4) binds: [B:135:0x0233, B:132:0x0229] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:136:0x0235  */
    /* JADX WARN: Code duplicated, block: B:138:0x023d  */
    /* JADX WARN: Code duplicated, block: B:140:0x0243  */
    /* JADX WARN: Code duplicated, block: B:141:0x0245  */
    /* JADX WARN: Code duplicated, block: B:149:0x0269  */
    /* JADX WARN: Code duplicated, block: B:152:0x0274  */
    /* JADX WARN: Code duplicated, block: B:153:0x0283  */
    /* JADX WARN: Code duplicated, block: B:173:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:178:0x0307 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:179:0x0309  */
    /* JADX WARN: Code duplicated, block: B:185:0x031d  */
    /* JADX WARN: Code duplicated, block: B:189:0x032d  */
    /* JADX WARN: Code duplicated, block: B:192:0x033a  */
    /* JADX WARN: Code duplicated, block: B:198:0x0355  */
    /* JADX WARN: Code duplicated, block: B:201:0x0361  */
    /* JADX WARN: Code duplicated, block: B:204:0x036e  */
    /* JADX WARN: Code duplicated, block: B:207:0x037d  */
    /* JADX WARN: Code duplicated, block: B:210:0x038f  */
    /* JADX WARN: Code duplicated, block: B:213:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:216:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:219:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:222:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:224:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:226:0x03db  */
    /* JADX WARN: Code duplicated, block: B:229:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:232:0x0402  */
    /* JADX WARN: Code duplicated, block: B:234:0x0409  */
    /* JADX WARN: Code duplicated, block: B:236:0x0412  */
    /* JADX WARN: Code duplicated, block: B:239:0x0420  */
    /* JADX WARN: Code duplicated, block: B:242:0x0434  */
    /* JADX WARN: Code duplicated, block: B:244:0x043b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:245:0x043d  */
    /* JADX WARN: Code duplicated, block: B:246:0x0440  */
    /* JADX WARN: Code duplicated, block: B:249:0x045e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:252:0x046b  */
    /* JADX WARN: Code duplicated, block: B:255:0x0479 A[LOOP:4: B:253:0x0473->B:255:0x0479, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:257:0x0492  */
    /* JADX WARN: Code duplicated, block: B:260:0x049c  */
    /* JADX WARN: Code duplicated, block: B:264:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:267:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:269:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:273:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:274:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:277:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:279:0x0504  */
    /* JADX WARN: Code duplicated, block: B:280:0x0510  */
    /* JADX WARN: Code duplicated, block: B:283:0x0522  */
    /* JADX WARN: Code duplicated, block: B:284:0x0525  */
    /* JADX WARN: Code duplicated, block: B:287:0x0535  */
    /* JADX WARN: Code duplicated, block: B:289:0x053e  */
    /* JADX WARN: Code duplicated, block: B:290:0x0545  */
    /* JADX WARN: Code duplicated, block: B:292:0x0548  */
    /* JADX WARN: Code duplicated, block: B:294:0x0558  */
    /* JADX WARN: Code duplicated, block: B:296:0x0560  */
    /* JADX WARN: Code duplicated, block: B:302:0x058d  */
    /* JADX WARN: Code duplicated, block: B:303:0x0595  */
    /* JADX WARN: Code duplicated, block: B:310:0x05a9  */
    /* JADX WARN: Code duplicated, block: B:311:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:315:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:319:0x05ea  */
    /* JADX WARN: Code duplicated, block: B:320:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:324:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:325:0x05fc  */
    /* JADX WARN: Code duplicated, block: B:327:0x0605  */
    /* JADX WARN: Code duplicated, block: B:329:0x060a  */
    /* JADX WARN: Code duplicated, block: B:331:0x060f  */
    /* JADX WARN: Code duplicated, block: B:332:0x0612  */
    /* JADX WARN: Code duplicated, block: B:335:0x0618  */
    /* JADX WARN: Code duplicated, block: B:337:0x061c A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:340:0x062b  */
    /* JADX WARN: Code duplicated, block: B:341:0x062d A[Catch: a -> 0x065e, TryCatch #0 {a -> 0x065e, blocks: (B:338:0x061e, B:344:0x0636, B:345:0x0638, B:346:0x063b, B:347:0x064e, B:341:0x062d), top: B:432:0x061e }] */
    /* JADX WARN: Code duplicated, block: B:346:0x063b A[Catch: a -> 0x065e, TryCatch #0 {a -> 0x065e, blocks: (B:338:0x061e, B:344:0x0636, B:345:0x0638, B:346:0x063b, B:347:0x064e, B:341:0x062d), top: B:432:0x061e }] */
    /* JADX WARN: Code duplicated, block: B:348:0x064f  */
    /* JADX WARN: Code duplicated, block: B:349:0x0651 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:350:0x0653 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:351:0x0655  */
    /* JADX WARN: Code duplicated, block: B:352:0x0658 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:357:0x0685  */
    /* JADX WARN: Code duplicated, block: B:358:0x0688  */
    /* JADX WARN: Code duplicated, block: B:362:0x0691  */
    /* JADX WARN: Code duplicated, block: B:364:0x0696  */
    /* JADX WARN: Code duplicated, block: B:366:0x069d  */
    /* JADX WARN: Code duplicated, block: B:367:0x069f  */
    /* JADX WARN: Code duplicated, block: B:370:0x06ab A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:373:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:376:0x06bd  */
    /* JADX WARN: Code duplicated, block: B:377:0x06c0  */
    /* JADX WARN: Code duplicated, block: B:379:0x06c6  */
    /* JADX WARN: Code duplicated, block: B:380:0x06c9  */
    /* JADX WARN: Code duplicated, block: B:385:0x06db  */
    /* JADX WARN: Code duplicated, block: B:386:0x06df  */
    /* JADX WARN: Code duplicated, block: B:389:0x0767 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:392:0x076f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:393:0x0771 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:395:0x0780  */
    /* JADX WARN: Code duplicated, block: B:397:0x078d  */
    /* JADX WARN: Code duplicated, block: B:400:0x0796  */
    /* JADX WARN: Code duplicated, block: B:403:0x079f  */
    /* JADX WARN: Code duplicated, block: B:406:0x07af A[LOOP:3: B:401:0x0797->B:406:0x07af, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:409:0x07b7  */
    /* JADX WARN: Code duplicated, block: B:410:0x07c2  */
    /* JADX WARN: Code duplicated, block: B:412:0x07cc  */
    /* JADX WARN: Code duplicated, block: B:414:0x07dc  */
    /* JADX WARN: Code duplicated, block: B:417:0x07ec  */
    /* JADX WARN: Code duplicated, block: B:419:0x07f7  */
    /* JADX WARN: Code duplicated, block: B:421:0x07ff  */
    /* JADX WARN: Code duplicated, block: B:423:0x0805  */
    /* JADX WARN: Code duplicated, block: B:426:0x082b  */
    /* JADX WARN: Code duplicated, block: B:428:0x0841  */
    /* JADX WARN: Code duplicated, block: B:429:0x0844  */
    /* JADX WARN: Code duplicated, block: B:432:0x061e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:444:0x07b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:445:0x07ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:448:0x04a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:449:? A[LOOP:5: B:258:0x0496->B:449:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:452:0x04ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:455:0x0563 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:460:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x00e7  */
    /* JADX WARN: Instruction removed from duplicated block: B:346:0x063b, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v29, types: [java.util.AbstractCollection, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v30, types: [java.util.AbstractCollection, java.util.List] */
    public final void i(boolean z10, d dVar) {
        boolean z11;
        long j10;
        o4 o4Var;
        int iO;
        boolean z12;
        p509z3.y yVarL;
        C7059w c7059w;
        C7059w c7059wK;
        Uf.E<o4.a> e10;
        int size;
        o4.a aVar;
        boolean z13;
        p509z3.y yVar;
        int i10;
        boolean z14;
        long j11;
        z3.F.a aVar2;
        CharSequence charSequence;
        CharSequence charSequence2;
        p509z3.y yVar2;
        int iS;
        boolean zU;
        Bundle bundle;
        HashSet<r4> hashSet;
        Uf.l0 l0Var;
        int i11;
        s4 s4Var;
        Uf.E.a aVar3;
        Iterator it;
        int i12;
        boolean z15;
        s4 s4Var2;
        Uf.E<C1394f> eK;
        Bundle bundle2;
        int i13;
        C1394f.a aVar4;
        Bundle bundle3;
        String string;
        Uri uri;
        String scheme;
        s4 s4Var3;
        Bundle bundle4;
        Context context;
        int i14;
        int iT;
        t4 t4Var;
        CharSequence charSequence3;
        String strX;
        Bundle bundle5;
        boolean z16;
        p509z3.E e11;
        C7043f c7043f;
        boolean z17;
        int i15;
        long jD;
        boolean z18;
        int i16;
        boolean z19;
        int i17;
        boolean z20;
        C7052o c7052oA;
        int i18;
        boolean z21;
        int i19;
        o4 o4Var2;
        C7059w c7059w2;
        m4 m4Var;
        d dVar2;
        c cVar;
        long j12;
        boolean zP;
        C7059w c7059wS;
        o4.a aVar5;
        int i20;
        Uf.E<o4.a> e12;
        boolean z22;
        Integer num;
        boolean z23;
        Integer num2;
        long jC;
        long jC2;
        Integer num3;
        B bH;
        boolean z24;
        int i21;
        boolean z25;
        Bitmap bitmap;
        K4.z zVar;
        Bitmap bitmapB;
        Bitmap bitmapB2;
        d dVar3 = dVar;
        if (this.f8852k || !this.l) {
            return;
        }
        d dVar4 = this.f8853m;
        c cVar2 = this.f8856p;
        String packageName = this.f8850i.f10650a.f10659a.getPackageName();
        long flags = this.f8850i.f10650a.f10659a.getFlags();
        boolean z26 = this.f8850i.f10650a.f10663e.a() != null;
        int ratingType = this.f8850i.f10650a.f10659a.getRatingType();
        long j13 = h().f7999f;
        boolean z27 = this.f8855o;
        K4.z zVar2 = dVar4.f8871c;
        if (zVar2 == null || (zVar = dVar3.f8871c) == null) {
            z11 = true;
        } else {
            z11 = true;
            if (zVar2.f10686c != null && (bitmapB = zVar.b()) != null && (bitmapB2 = zVar2.b()) != null && bitmapB.sameAs(bitmapB2)) {
                zVar.f10686c = zVar2.f10686c;
            }
        }
        List<K4.A.g> list = dVar3.f8872d;
        List<K4.A.g> list2 = dVar4.f8872d;
        if (list2 != list) {
            HashMap map = new HashMap();
            int i22 = 0;
            while (i22 < list2.size()) {
                K4.A.g gVar = list2.get(i22);
                long j14 = flags;
                if (gVar.f10491a.f10676e != null) {
                    map.put(Long.valueOf(gVar.f10492b), gVar);
                }
                i22++;
                flags = j14;
            }
            j10 = flags;
            int i23 = 0;
            while (i23 < list.size()) {
                K4.A.g gVar2 = list.get(i23);
                if (gVar2.f10491a.f10676e != null) {
                    z25 = z27;
                    K4.A.g gVar3 = (K4.A.g) map.get(Long.valueOf(gVar2.f10492b));
                    if (gVar3 != null) {
                        K4.y yVar3 = gVar2.f10491a;
                        yVar3.getClass();
                        K4.y yVar4 = gVar3.f10491a;
                        if (yVar4.f10677f == null || (bitmap = yVar3.f10676e) == null) {
                            i21 = i23;
                        } else {
                            i21 = i23;
                            Bitmap bitmap2 = yVar4.f10676e;
                            if (bitmap2 != null && bitmap.sameAs(bitmap2)) {
                                yVar3.f10677f = yVar4.f10677f;
                            }
                        }
                    } else {
                        i21 = i23;
                    }
                } else {
                    i21 = i23;
                    z25 = z27;
                }
                i23 = i21 + 1;
                z27 = z25;
            }
        } else {
            j10 = flags;
        }
        boolean z28 = z27;
        boolean z29 = list2 != list ? z11 : false;
        if (z29) {
            o4 o4Var3 = o4.f8900g;
            Uf.E.a aVar6 = new Uf.E.a();
            for (int i24 = 0; i24 < list.size(); i24++) {
                K4.A.g gVar4 = list.get(i24);
                Uf.L<String> l = C1463t.f9003a;
                aVar6.c(new o4.a(C1463t.j(gVar4.f10491a), gVar4.f10492b, com.google.android.exoplayer2.C.TIME_UNSET));
            }
            o4Var = new o4(aVar6.g(), null);
        } else {
            o4 o4Var4 = (o4) cVar2.f8863a.f8806j;
            o4Var = new o4(o4Var4.f8902e, o4Var4.f8903f);
        }
        K4.z zVar3 = dVar4.f8871c;
        K4.z zVar4 = dVar3.f8871c;
        boolean z30 = (zVar3 != zVar4 || z10) ? z11 : false;
        K4.C c10 = dVar4.f8870b;
        boolean z31 = z30;
        long j15 = c10 == null ? -1L : c10.f10516k;
        boolean z32 = z29;
        K4.C c11 = dVar3.f8870b;
        long j16 = j15;
        long j17 = c11 == null ? -1L : c11.f10516k;
        boolean z33 = (j16 != j17 || z10) ? z11 : false;
        long jD2 = C1463t.d(zVar4);
        if (z31 || z33 || z32) {
            long j18 = j17;
            if (list == null || j18 == -1) {
                iO = -1;
                break;
            }
            int i25 = 0;
            while (true) {
                if (i25 >= list.size()) {
                    iO = -1;
                    break;
                }
                int i26 = i25;
                if (list.get(i25).f10492b == j18) {
                    iO = i26;
                    break;
                }
                i25 = i26 + 1;
            }
            boolean z34 = zVar4 != null ? z11 : false;
            if (z34 && z31) {
                yVarL = C1463t.m(zVar4, ratingType);
                z12 = z34;
            } else if (z34 || !z33) {
                z12 = z34;
                yVarL = cVar2.f8863a.f8791B;
            } else {
                z12 = z34;
                yVarL = iO == -1 ? p509z3.y.f87122L : C1463t.l(list.get(iO).f10491a, ratingType);
            }
            Uf.E<o4.a> e13 = o4Var.f8902e;
            p509z3.y yVar5 = yVarL;
            int i27 = -1;
            if (iO != -1) {
                if (iO != i27) {
                    o4Var = new o4(e13, null);
                    if (z12) {
                        if (iO >= o4Var.o()) {
                            c7059w = null;
                        } else {
                            c7059w = o4Var.s(iO).f8904a;
                        }
                        c7059w.getClass();
                        c7059wK = C1463t.k(c7059w.f86989a, zVar4, ratingType);
                        e10 = o4Var.f8902e;
                        size = e10.size();
                        aVar = o4Var.f8903f;
                        if (iO >= size || (iO == e10.size() && aVar != null)) {
                            z13 = z11;
                        } else {
                            z13 = false;
                        }
                        F3.m.n(z13);
                        if (iO == e10.size()) {
                            o4Var = new o4(e10, new o4.a(c7059wK, -1L, jD2));
                        } else {
                            long j19 = e10.get(iO).f8905b;
                            Uf.E.a aVar7 = new Uf.E.a();
                            aVar7.e(e10.subList(0, iO));
                            aVar7.c(new o4.a(c7059wK, j19, jD2));
                            aVar7.e(e10.subList(iO + 1, e10.size()));
                            o4Var = new o4(aVar7.g(), aVar);
                        }
                    }
                } else {
                    iO = 0;
                }
            } else if (!z31) {
                i27 = -1;
                if (iO != i27) {
                    o4Var = new o4(e13, null);
                    if (z12) {
                        if (iO >= o4Var.o()) {
                            c7059w = null;
                        } else {
                            c7059w = o4Var.s(iO).f8904a;
                        }
                        c7059w.getClass();
                        c7059wK = C1463t.k(c7059w.f86989a, zVar4, ratingType);
                        e10 = o4Var.f8902e;
                        size = e10.size();
                        aVar = o4Var.f8903f;
                        if (iO >= size) {
                            z13 = z11;
                        } else {
                            z13 = z11;
                        }
                        F3.m.n(z13);
                        if (iO == e10.size()) {
                            o4Var = new o4(e10, new o4.a(c7059wK, -1L, jD2));
                        } else {
                            long j110 = e10.get(iO).f8905b;
                            Uf.E.a aVar8 = new Uf.E.a();
                            aVar8.e(e10.subList(0, iO));
                            aVar8.c(new o4.a(c7059wK, j110, jD2));
                            aVar8.e(e10.subList(iO + 1, e10.size()));
                            o4Var = new o4(aVar8.g(), aVar);
                        }
                    }
                } else {
                    iO = 0;
                }
            } else if (z12) {
                C1005x.g("Adding a fake MediaItem at the end of the list because there's no QueueItem with the active queue id and current Timeline should have currently playing MediaItem.");
                CharSequence charSequence4 = zVar4.f10684a.getCharSequence("android.media.metadata.MEDIA_ID");
                o4Var = new o4(e13, new o4.a(C1463t.k(charSequence4 != null ? charSequence4.toString() : null, zVar4, ratingType), -1L, jD2));
                iO = o4Var.o() - 1;
            } else {
                o4Var = new o4(e13, null);
                iO = 0;
            }
            dVar3 = dVar;
            yVar = yVar5;
        } else {
            m4 m4Var2 = cVar2.f8863a;
            iO = m4Var2.f8799c.f9050a.f86470b;
            yVar = m4Var2.f8791B;
        }
        K4.x.d dVar5 = dVar3.f8869a;
        int i28 = dVar5 != null ? dVar5.f10667c : 0;
        C7054q.a aVar9 = new C7054q.a();
        o4 o4Var5 = o4Var;
        long j20 = c11 == null ? 0L : c11.f10511e;
        if (c11 != null) {
            i10 = iO;
            switch (c11.f10507a) {
                case 3:
                case 4:
                case 5:
                case 6:
                case 9:
                case 10:
                case 11:
                    z14 = z11;
                    break;
            }
            if (C1463t.y(j20, 4L) || z14) {
                j11 = 4;
                if ((C1463t.y(j20, 2L) && z14) || C1463t.y(j20, 512L)) {
                }
                if (C1463t.y(j20, 1024L) || C1463t.y(j20, 2048L) || C1463t.y(j20, 8192L)) {
                    aVar9.a(31);
                }
                if (C1463t.y(j20, 16384L) || C1463t.y(j20, 32768L) || C1463t.y(j20, 65536L) || C1463t.y(j20, 131072L)) {
                    aVar9.a(2);
                }
                if (C1463t.y(j20, 8L)) {
                    aVar9.a(11);
                }
                if (C1463t.y(j20, 64L)) {
                    aVar9.a(12);
                }
                if (C1463t.y(j20, 256L)) {
                    aVar9.c(5, 4);
                }
                if (C1463t.y(j20, 32L)) {
                    aVar9.c(9, 8);
                }
                if (C1463t.y(j20, 16L)) {
                    aVar9.c(7, 6);
                }
                if (C1463t.y(j20, 4194304L)) {
                    aVar9.a(13);
                }
                if (C1463t.y(j20, 1L)) {
                    aVar9.a(3);
                }
                if (i28 == 1) {
                    aVar9.c(26, 34);
                } else if (i28 == 2) {
                    aVar9.c(26, 34, 25, 33);
                }
                aVar9.c(23, 17, 18, 16, 21, 32);
                if ((j10 & j11) != 0) {
                    aVar9.a(20);
                }
                if (C1463t.y(j20, 4096L)) {
                    aVar9.a(10);
                }
                if (z26 != 0) {
                    if (C1463t.y(j20, 262144L)) {
                        aVar9.a(15);
                    }
                    if (C1463t.y(j20, 2097152L)) {
                        aVar9.a(14);
                    }
                }
                aVar2 = new z3.F.a(aVar9.d());
                charSequence = dVar4.f8873e;
                charSequence2 = dVar3.f8873e;
                if (charSequence == charSequence2) {
                    yVar2 = cVar2.f8863a.f8808m;
                } else if (charSequence2 == null) {
                    yVar2 = p509z3.y.f87122L;
                } else {
                    z3.y.a aVar10 = new z3.y.a();
                    aVar10.f87203a = charSequence2;
                    yVar2 = new p509z3.y(aVar10);
                }
                p509z3.y yVar6 = yVar2;
                iS = C1463t.s(dVar3.f8874f);
                zU = C1463t.u(dVar3.f8875g);
                bundle = dVar3.f8876h;
                if (c10 == c11 || z28) {
                    hashSet = new HashSet();
                    l0Var = r4.f8984d;
                    for (i11 = 0; i11 < l0Var.size(); i11++) {
                        hashSet.add(new r4(((Integer) l0Var.get(i11)).intValue()));
                    }
                    if (!z26) {
                        for (r4 r4Var : hashSet) {
                            if (r4Var.f8989a == 40010) {
                                hashSet.remove(r4Var);
                            }
                        }
                    }
                    if (c11 != null) {
                        for (K4.C.b bVar : c11.f10515j) {
                            String str = bVar.f10518a;
                            bundle4 = bVar.f10521d;
                            if (bundle4 == null) {
                                bundle4 = Bundle.EMPTY;
                            }
                            hashSet.add(new r4(str, bundle4));
                        }
                    }
                    s4Var = new s4(hashSet);
                    if (c11 == null) {
                        Uf.E.b bVar2 = Uf.E.f22670b;
                        i12 = iS;
                        z15 = zU;
                        s4Var2 = s4Var;
                        eK = Uf.l0.f22820e;
                    } else {
                        ?? r10 = c11.f10515j;
                        aVar3 = new Uf.E.a();
                        it = r10.iterator();
                        while (it.hasNext()) {
                            K4.C.b bVar3 = (K4.C.b) it.next();
                            String str2 = bVar3.f10518a;
                            int i29 = iS;
                            bundle2 = bVar3.f10521d;
                            if (bundle2 != null) {
                                i13 = bundle2.getInt("androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_COMPAT", 0);
                            } else {
                                i13 = 0;
                            }
                            s4 s4Var4 = s4Var;
                            aVar4 = new C1394f.a(i13, bVar3.f10520c);
                            if (bundle2 == null) {
                                bundle3 = Bundle.EMPTY;
                            } else {
                                bundle3 = bundle2;
                            }
                            aVar4.d(new r4(str2, bundle3));
                            aVar4.f8558f = bVar3.f10519b;
                            aVar4.f8560h = true;
                            if (bundle2 != null) {
                                aVar4.f8559g = new Bundle(bundle2);
                            }
                            if (bundle2 != null) {
                                string = bundle2.getString("androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_URI_COMPAT");
                            } else {
                                string = null;
                            }
                            if (string != null) {
                                uri = Uri.parse(string);
                                scheme = uri.getScheme();
                                if (Objects.equals(scheme, GetTracksResponseConstants.RESPONSE_KEY_CONTENT) || Objects.equals(scheme, "android.resource")) {
                                    aVar4.b(uri);
                                }
                            }
                            aVar3.c(aVar4.a());
                            iS = i29;
                            it = it;
                            zU = zU;
                            s4Var = s4Var4;
                        }
                        i12 = iS;
                        z15 = zU;
                        s4Var2 = s4Var;
                        eK = C1394f.k(aVar3.g(), aVar2, bundle);
                    }
                    s4Var3 = s4Var2;
                } else {
                    s4Var3 = cVar2.f8864b;
                    eK = cVar2.f8866d;
                    i12 = iS;
                    z15 = zU;
                }
                context = this.f8842a;
                p509z3.D dO = C1463t.o(c11, context);
                if (c11 != null || c11.f10507a == 7 || (i14 = c11.f10512f) == 0) {
                    t4Var = null;
                } else {
                    iT = C1463t.t(i14);
                    charSequence3 = c11.f10513g;
                    if (charSequence3 != null) {
                        strX = charSequence3.toString();
                    } else {
                        strX = C1463t.x(context, iT);
                    }
                    bundle5 = c11.l;
                    if (bundle5 == null) {
                        bundle5 = Bundle.EMPTY;
                    }
                    t4Var = new t4(strX, iT, bundle5);
                }
                long jC3 = C1463t.c(c11, r12, j13);
                long jB = C1463t.b(c11, r12, j13);
                t4 t4Var2 = t4Var;
                int iB = k4.b(C1463t.b(c11, r12, j13), C1463t.d(r12));
                long jB2 = C1463t.b(c11, r12, j13) - C1463t.c(c11, r12, j13);
                if (r12 == 0 && r12.a("android.media.metadata.ADVERTISEMENT") != 0) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                if (c11 == null) {
                    e11 = p509z3.E.f86451d;
                } else {
                    e11 = new p509z3.E(c11.f10510d);
                }
                if (dVar5 == null) {
                    c7043f = C7043f.f86736i;
                } else {
                    c7043f = dVar5.f10666b;
                }
                C7043f c7043f2 = c7043f;
                if (c11 != null) {
                    switch (c11.f10507a) {
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 9:
                        case 10:
                        case 11:
                            z17 = true;
                            break;
                        case 7:
                        case 8:
                        default:
                            z17 = false;
                            break;
                    }
                } else {
                    z17 = false;
                }
                if (c11 == null) {
                    i15 = 1;
                } else {
                    try {
                        jD = C1463t.d(r12);
                        if (jD == com.google.android.exoplayer2.C.TIME_UNSET && C1463t.c(c11, r12, j13) >= jD) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        i16 = c11.f10507a;
                        switch (i16) {
                            case 1:
                                if (z18) {
                                    i15 = 4;
                                    break;
                                }
                            case 0:
                            case 7:
                            case 8:
                                i15 = 1;
                                break;
                            case 2:
                                if (z18) {
                                    i15 = 4;
                                    break;
                                }
                            case 3:
                                i15 = 3;
                                break;
                            case 4:
                            case 5:
                            case 6:
                            case 9:
                            case 10:
                            case 11:
                                i15 = 2;
                                break;
                            default:
                                throw new C1463t.a("Invalid state of PlaybackStateCompat: " + i16);
                        }
                    } catch (C1463t.a unused) {
                        C1005x.d("Received invalid playback state " + c11.f10507a + " from package " + packageName + ". Keeping the previous state.");
                        i15 = cVar2.f8863a.f8790A;
                    }
                }
                int i30 = i15;
                if (c11 == null && c11.f10507a == 3) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                if (dVar5 == null) {
                    c7052oA = C7052o.f86807e;
                } else {
                    if (dVar5.f10665a == 2) {
                        i17 = 1;
                    } else {
                        i17 = 0;
                    }
                    C7052o.a aVar11 = new C7052o.a(i17);
                    aVar11.f86818c = dVar5.f10668d;
                    String str3 = dVar5.f10670f;
                    if (i17 == 0 || str3 == null) {
                        z20 = true;
                    } else {
                        z20 = false;
                    }
                    F3.m.n(z20);
                    aVar11.f86819d = str3;
                    c7052oA = aVar11.a();
                }
                C7052o c7052o = c7052oA;
                if (dVar5 == null) {
                    i18 = 0;
                } else {
                    i18 = dVar5.f10669e;
                }
                if (dVar5 == null && dVar5.f10669e == 0) {
                    z21 = true;
                } else {
                    z21 = false;
                }
                m4 m4Var3 = cVar2.f8863a;
                long j21 = m4Var3.f8792C;
                i19 = i10;
                if (i19 >= o4Var5.o()) {
                    o4Var2 = o4Var5;
                    c7059w2 = null;
                } else {
                    o4Var2 = o4Var5;
                    c7059w2 = o4Var2.s(i19).f8904a;
                }
                u4 u4Var = new u4(g(i19, c7059w2, jC3, z16), z16, SystemClock.elapsedRealtime(), jD2, jB, iB, jB2, com.google.android.exoplayer2.C.TIME_UNSET, jD2, jB);
                z3.F.d dVar6 = u4.f9039k;
                int i31 = i12;
                m4Var = new m4(dO, 0, u4Var, dVar6, dVar6, 0, e11, i31, z15, p509z3.W.f86688d, o4Var2, 0, yVar6, 1.0f, 1.0f, c7043f2, 0, B3.c.f869d, c7052o, i18, z21, z17, 1, 0, i30, z19, false, yVar, j21, m4Var3.f8793D, m4Var3.f8794E, p509z3.Q.f86674b, p509z3.P.f86559J);
                c cVar3 = new c(m4Var, s4Var3, aVar2, eK, dVar3.f8876h, t4Var2);
                dVar2 = this.f8853m;
                cVar = this.f8856p;
                j12 = h().f7999f;
                zP = cVar.f8863a.f8806j.p();
                boolean zP2 = o4Var2.p();
                if (!zP && zP2) {
                    num2 = null;
                    num = null;
                } else if (zP || zP2) {
                    c7059wS = cVar.f8863a.s();
                    c7059wS.getClass();
                    aVar5 = o4Var2.f8903f;
                    if (aVar5 == null && c7059wS.equals(aVar5.f8904a)) {
                        z22 = true;
                    } else {
                        i20 = 0;
                        while (true) {
                            e12 = o4Var2.f8902e;
                            if (i20 >= e12.size()) {
                                z22 = false;
                            } else if (c7059wS.equals(e12.get(i20).f8904a)) {
                                z22 = true;
                            } else {
                                i20++;
                            }
                        }
                    }
                    if (z22) {
                        if (c7059wS.equals(m4Var.s())) {
                            jC = C1463t.c(dVar2.f8870b, dVar2.f8871c, j12);
                            jC2 = C1463t.c(c11, zVar4, j12);
                            if (jC2 == 0 || i31 != 1) {
                                if (Math.abs(jC - jC2) > 100) {
                                    num = 5;
                                } else {
                                    num = null;
                                }
                                num3 = null;
                            } else {
                                num = 0;
                                num3 = 0;
                            }
                            num2 = num3;
                        } else {
                            num = 0;
                            z23 = true;
                            num2 = 1;
                        }
                        Pair pairCreate = Pair.create(num, num2);
                        u0(z10, dVar3, true, cVar3, (Integer) pairCreate.first, (Integer) pairCreate.second);
                        if (this.f8855o) {
                            this.f8855o = false;
                            bH = h();
                            bH.getClass();
                            if (Looper.myLooper() == bH.f7998e.getLooper()) {
                                z24 = z23;
                            } else {
                                z24 = false;
                            }
                            F3.m.y(z24);
                            bH.f7997d.u(h(), bundle);
                        }
                    }
                    num = 4;
                    num2 = 3;
                } else {
                    num = 0;
                    num2 = 3;
                }
                z23 = true;
                Pair pairCreate2 = Pair.create(num, num2);
                u0(z10, dVar3, true, cVar3, (Integer) pairCreate2.first, (Integer) pairCreate2.second);
                if (this.f8855o) {
                    this.f8855o = false;
                    bH = h();
                    bH.getClass();
                    if (Looper.myLooper() == bH.f7998e.getLooper()) {
                        z24 = z23;
                    } else {
                        z24 = false;
                    }
                    F3.m.y(z24);
                    bH.f7997d.u(h(), bundle);
                }
            }
            j11 = 4;
            aVar9.a(z11 ? 1 : 0);
            if (C1463t.y(j20, 1024L)) {
                aVar9.a(31);
            } else {
                aVar9.a(31);
            }
            if (C1463t.y(j20, 16384L)) {
                aVar9.a(2);
            } else {
                aVar9.a(2);
            }
            if (C1463t.y(j20, 8L)) {
                aVar9.a(11);
            }
            if (C1463t.y(j20, 64L)) {
                aVar9.a(12);
            }
            if (C1463t.y(j20, 256L)) {
                aVar9.c(5, 4);
            }
            if (C1463t.y(j20, 32L)) {
                aVar9.c(9, 8);
            }
            if (C1463t.y(j20, 16L)) {
                aVar9.c(7, 6);
            }
            if (C1463t.y(j20, 4194304L)) {
                aVar9.a(13);
            }
            if (C1463t.y(j20, 1L)) {
                aVar9.a(3);
            }
            if (i28 == 1) {
                aVar9.c(26, 34);
            } else if (i28 == 2) {
                aVar9.c(26, 34, 25, 33);
            }
            aVar9.c(23, 17, 18, 16, 21, 32);
            if ((j10 & j11) != 0) {
                aVar9.a(20);
            }
            if (C1463t.y(j20, 4096L)) {
                aVar9.a(10);
            }
            if (z26 != 0) {
                if (C1463t.y(j20, 262144L)) {
                    aVar9.a(15);
                }
                if (C1463t.y(j20, 2097152L)) {
                    aVar9.a(14);
                }
            }
            aVar2 = new z3.F.a(aVar9.d());
            charSequence = dVar4.f8873e;
            charSequence2 = dVar3.f8873e;
            if (charSequence == charSequence2) {
                yVar2 = cVar2.f8863a.f8808m;
            } else if (charSequence2 == null) {
                yVar2 = p509z3.y.f87122L;
            } else {
                z3.y.a aVar12 = new z3.y.a();
                aVar12.f87203a = charSequence2;
                yVar2 = new p509z3.y(aVar12);
            }
            p509z3.y yVar7 = yVar2;
            iS = C1463t.s(dVar3.f8874f);
            zU = C1463t.u(dVar3.f8875g);
            bundle = dVar3.f8876h;
            if (c10 == c11) {
                hashSet = new HashSet();
                l0Var = r4.f8984d;
                while (i11 < l0Var.size()) {
                    hashSet.add(new r4(((Integer) l0Var.get(i11)).intValue()));
                }
                if (!z26) {
                    while (r11.hasNext()) {
                        if (r4Var.f8989a == 40010) {
                            hashSet.remove(r4Var);
                        }
                    }
                }
                if (c11 != null) {
                    while (r11.hasNext()) {
                        String str4 = bVar.f10518a;
                        bundle4 = bVar.f10521d;
                        if (bundle4 == null) {
                            bundle4 = Bundle.EMPTY;
                        }
                        hashSet.add(new r4(str4, bundle4));
                    }
                }
                s4Var = new s4(hashSet);
                if (c11 == null) {
                    Uf.E.b bVar4 = Uf.E.f22670b;
                    i12 = iS;
                    z15 = zU;
                    s4Var2 = s4Var;
                    eK = Uf.l0.f22820e;
                } else {
                    ?? r11 = c11.f10515j;
                    aVar3 = new Uf.E.a();
                    it = r11.iterator();
                    while (it.hasNext()) {
                        K4.C.b bVar5 = (K4.C.b) it.next();
                        String str5 = bVar5.f10518a;
                        int i210 = iS;
                        bundle2 = bVar5.f10521d;
                        if (bundle2 != null) {
                            i13 = bundle2.getInt("androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_COMPAT", 0);
                        } else {
                            i13 = 0;
                        }
                        s4 s4Var5 = s4Var;
                        aVar4 = new C1394f.a(i13, bVar5.f10520c);
                        if (bundle2 == null) {
                            bundle3 = Bundle.EMPTY;
                        } else {
                            bundle3 = bundle2;
                        }
                        aVar4.d(new r4(str5, bundle3));
                        aVar4.f8558f = bVar5.f10519b;
                        aVar4.f8560h = true;
                        if (bundle2 != null) {
                            aVar4.f8559g = new Bundle(bundle2);
                        }
                        if (bundle2 != null) {
                            string = bundle2.getString("androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_URI_COMPAT");
                        } else {
                            string = null;
                        }
                        if (string != null) {
                            uri = Uri.parse(string);
                            scheme = uri.getScheme();
                            if (Objects.equals(scheme, GetTracksResponseConstants.RESPONSE_KEY_CONTENT)) {
                                aVar4.b(uri);
                            } else {
                                aVar4.b(uri);
                            }
                        }
                        aVar3.c(aVar4.a());
                        iS = i210;
                        it = it;
                        zU = zU;
                        s4Var = s4Var5;
                    }
                    i12 = iS;
                    z15 = zU;
                    s4Var2 = s4Var;
                    eK = C1394f.k(aVar3.g(), aVar2, bundle);
                }
                s4Var3 = s4Var2;
            } else {
                hashSet = new HashSet();
                l0Var = r4.f8984d;
                while (i11 < l0Var.size()) {
                    hashSet.add(new r4(((Integer) l0Var.get(i11)).intValue()));
                }
                if (!z26) {
                    while (r11.hasNext()) {
                        if (r4Var.f8989a == 40010) {
                            hashSet.remove(r4Var);
                        }
                    }
                }
                if (c11 != null) {
                    while (r11.hasNext()) {
                        String str6 = bVar.f10518a;
                        bundle4 = bVar.f10521d;
                        if (bundle4 == null) {
                            bundle4 = Bundle.EMPTY;
                        }
                        hashSet.add(new r4(str6, bundle4));
                    }
                }
                s4Var = new s4(hashSet);
                if (c11 == null) {
                    Uf.E.b bVar6 = Uf.E.f22670b;
                    i12 = iS;
                    z15 = zU;
                    s4Var2 = s4Var;
                    eK = Uf.l0.f22820e;
                } else {
                    ?? r12 = c11.f10515j;
                    aVar3 = new Uf.E.a();
                    it = r12.iterator();
                    while (it.hasNext()) {
                        K4.C.b bVar7 = (K4.C.b) it.next();
                        String str7 = bVar7.f10518a;
                        int i211 = iS;
                        bundle2 = bVar7.f10521d;
                        if (bundle2 != null) {
                            i13 = bundle2.getInt("androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_COMPAT", 0);
                        } else {
                            i13 = 0;
                        }
                        s4 s4Var6 = s4Var;
                        aVar4 = new C1394f.a(i13, bVar7.f10520c);
                        if (bundle2 == null) {
                            bundle3 = Bundle.EMPTY;
                        } else {
                            bundle3 = bundle2;
                        }
                        aVar4.d(new r4(str7, bundle3));
                        aVar4.f8558f = bVar7.f10519b;
                        aVar4.f8560h = true;
                        if (bundle2 != null) {
                            aVar4.f8559g = new Bundle(bundle2);
                        }
                        if (bundle2 != null) {
                            string = bundle2.getString("androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_URI_COMPAT");
                        } else {
                            string = null;
                        }
                        if (string != null) {
                            uri = Uri.parse(string);
                            scheme = uri.getScheme();
                            if (Objects.equals(scheme, GetTracksResponseConstants.RESPONSE_KEY_CONTENT)) {
                                aVar4.b(uri);
                            } else {
                                aVar4.b(uri);
                            }
                        }
                        aVar3.c(aVar4.a());
                        iS = i211;
                        it = it;
                        zU = zU;
                        s4Var = s4Var6;
                    }
                    i12 = iS;
                    z15 = zU;
                    s4Var2 = s4Var;
                    eK = C1394f.k(aVar3.g(), aVar2, bundle);
                }
                s4Var3 = s4Var2;
            }
            context = this.f8842a;
            p509z3.D dO2 = C1463t.o(c11, context);
            if (c11 != null) {
                t4Var = null;
            } else {
                iT = C1463t.t(i14);
                charSequence3 = c11.f10513g;
                if (charSequence3 != null) {
                    strX = charSequence3.toString();
                } else {
                    strX = C1463t.x(context, iT);
                }
                bundle5 = c11.l;
                if (bundle5 == null) {
                    bundle5 = Bundle.EMPTY;
                }
                t4Var = new t4(strX, iT, bundle5);
            }
            long jC4 = C1463t.c(c11, r12, j13);
            long jB3 = C1463t.b(c11, r12, j13);
            t4 t4Var3 = t4Var;
            int iB2 = k4.b(C1463t.b(c11, r12, j13), C1463t.d(r12));
            long jB4 = C1463t.b(c11, r12, j13) - C1463t.c(c11, r12, j13);
            if (r12 == 0) {
                z16 = false;
            } else {
                z16 = true;
            }
            if (c11 == null) {
                e11 = p509z3.E.f86451d;
            } else {
                e11 = new p509z3.E(c11.f10510d);
            }
            if (dVar5 == null) {
                c7043f = C7043f.f86736i;
            } else {
                c7043f = dVar5.f10666b;
            }
            C7043f c7043f3 = c7043f;
            if (c11 != null) {
                switch (c11.f10507a) {
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 9:
                    case 10:
                    case 11:
                        z17 = true;
                        break;
                    case 7:
                    case 8:
                    default:
                        z17 = false;
                        break;
                }
            } else {
                z17 = false;
            }
            if (c11 == null) {
                i15 = 1;
            } else {
                jD = C1463t.d(r12);
                if (jD == com.google.android.exoplayer2.C.TIME_UNSET) {
                    z18 = false;
                } else {
                    z18 = true;
                }
                i16 = c11.f10507a;
                switch (i16) {
                    case 1:
                        if (z18) {
                            i15 = 4;
                            break;
                        }
                    case 0:
                    case 7:
                    case 8:
                        i15 = 1;
                        break;
                    case 2:
                        if (z18) {
                            i15 = 4;
                            break;
                        }
                    case 3:
                        i15 = 3;
                        break;
                    case 4:
                    case 5:
                    case 6:
                    case 9:
                    case 10:
                    case 11:
                        i15 = 2;
                        break;
                    default:
                        throw new C1463t.a("Invalid state of PlaybackStateCompat: " + i16);
                }
            }
            int i32 = i15;
            if (c11 == null) {
                z19 = false;
            } else {
                z19 = true;
            }
            if (dVar5 == null) {
                c7052oA = C7052o.f86807e;
            } else {
                if (dVar5.f10665a == 2) {
                    i17 = 1;
                } else {
                    i17 = 0;
                }
                C7052o.a aVar13 = new C7052o.a(i17);
                aVar13.f86818c = dVar5.f10668d;
                String str8 = dVar5.f10670f;
                if (i17 == 0) {
                    z20 = true;
                } else {
                    z20 = true;
                }
                F3.m.n(z20);
                aVar13.f86819d = str8;
                c7052oA = aVar13.a();
            }
            C7052o c7052o2 = c7052oA;
            if (dVar5 == null) {
                i18 = 0;
            } else {
                i18 = dVar5.f10669e;
            }
            if (dVar5 == null) {
                z21 = false;
            } else {
                z21 = true;
            }
            m4 m4Var4 = cVar2.f8863a;
            long j22 = m4Var4.f8792C;
            i19 = i10;
            if (i19 >= o4Var5.o()) {
                o4Var2 = o4Var5;
                c7059w2 = null;
            } else {
                o4Var2 = o4Var5;
                c7059w2 = o4Var2.s(i19).f8904a;
            }
            u4 u4Var2 = new u4(g(i19, c7059w2, jC4, z16), z16, SystemClock.elapsedRealtime(), jD2, jB3, iB2, jB4, com.google.android.exoplayer2.C.TIME_UNSET, jD2, jB3);
            z3.F.d dVar7 = u4.f9039k;
            int i33 = i12;
            m4Var = new m4(dO2, 0, u4Var2, dVar7, dVar7, 0, e11, i33, z15, p509z3.W.f86688d, o4Var2, 0, yVar7, 1.0f, 1.0f, c7043f3, 0, B3.c.f869d, c7052o2, i18, z21, z17, 1, 0, i32, z19, false, yVar, j22, m4Var4.f8793D, m4Var4.f8794E, p509z3.Q.f86674b, p509z3.P.f86559J);
            c cVar4 = new c(m4Var, s4Var3, aVar2, eK, dVar3.f8876h, t4Var3);
            dVar2 = this.f8853m;
            cVar = this.f8856p;
            j12 = h().f7999f;
            zP = cVar.f8863a.f8806j.p();
            boolean zP3 = o4Var2.p();
            if (!zP) {
                if (zP) {
                    c7059wS = cVar.f8863a.s();
                    c7059wS.getClass();
                    aVar5 = o4Var2.f8903f;
                    if (aVar5 == null) {
                        i20 = 0;
                        while (true) {
                            e12 = o4Var2.f8902e;
                            if (i20 >= e12.size()) {
                                z22 = false;
                            } else if (c7059wS.equals(e12.get(i20).f8904a)) {
                                z22 = true;
                            } else {
                                i20++;
                            }
                        }
                    } else {
                        i20 = 0;
                        while (true) {
                            e12 = o4Var2.f8902e;
                            if (i20 >= e12.size()) {
                                z22 = false;
                            } else if (c7059wS.equals(e12.get(i20).f8904a)) {
                                z22 = true;
                            } else {
                                i20++;
                            }
                        }
                    }
                    if (z22) {
                        num = 4;
                        num2 = 3;
                    } else if (c7059wS.equals(m4Var.s())) {
                        jC = C1463t.c(dVar2.f8870b, dVar2.f8871c, j12);
                        jC2 = C1463t.c(c11, zVar4, j12);
                        if (jC2 == 0) {
                            if (Math.abs(jC - jC2) > 100) {
                                num = 5;
                            } else {
                                num = null;
                            }
                            num3 = null;
                        } else {
                            if (Math.abs(jC - jC2) > 100) {
                                num = 5;
                            } else {
                                num = null;
                            }
                            num3 = null;
                        }
                        num2 = num3;
                    } else {
                        num = 0;
                        z23 = true;
                        num2 = 1;
                    }
                    z23 = true;
                } else {
                    c7059wS = cVar.f8863a.s();
                    c7059wS.getClass();
                    aVar5 = o4Var2.f8903f;
                    if (aVar5 == null) {
                        i20 = 0;
                        while (true) {
                            e12 = o4Var2.f8902e;
                            if (i20 >= e12.size()) {
                                z22 = false;
                            } else if (c7059wS.equals(e12.get(i20).f8904a)) {
                                z22 = true;
                            } else {
                                i20++;
                            }
                        }
                    } else {
                        i20 = 0;
                        while (true) {
                            e12 = o4Var2.f8902e;
                            if (i20 >= e12.size()) {
                                z22 = false;
                            } else if (c7059wS.equals(e12.get(i20).f8904a)) {
                                z22 = true;
                            } else {
                                i20++;
                            }
                        }
                    }
                    if (z22) {
                        num = 4;
                        num2 = 3;
                    } else if (c7059wS.equals(m4Var.s())) {
                        jC = C1463t.c(dVar2.f8870b, dVar2.f8871c, j12);
                        jC2 = C1463t.c(c11, zVar4, j12);
                        if (jC2 == 0) {
                            if (Math.abs(jC - jC2) > 100) {
                                num = 5;
                            } else {
                                num = null;
                            }
                            num3 = null;
                        } else {
                            if (Math.abs(jC - jC2) > 100) {
                                num = 5;
                            } else {
                                num = null;
                            }
                            num3 = null;
                        }
                        num2 = num3;
                    } else {
                        num = 0;
                        z23 = true;
                        num2 = 1;
                    }
                    z23 = true;
                }
            } else if (zP) {
                c7059wS = cVar.f8863a.s();
                c7059wS.getClass();
                aVar5 = o4Var2.f8903f;
                if (aVar5 == null) {
                    i20 = 0;
                    while (true) {
                        e12 = o4Var2.f8902e;
                        if (i20 >= e12.size()) {
                            z22 = false;
                        } else if (c7059wS.equals(e12.get(i20).f8904a)) {
                            z22 = true;
                        } else {
                            i20++;
                        }
                    }
                } else {
                    i20 = 0;
                    while (true) {
                        e12 = o4Var2.f8902e;
                        if (i20 >= e12.size()) {
                            z22 = false;
                        } else if (c7059wS.equals(e12.get(i20).f8904a)) {
                            z22 = true;
                        } else {
                            i20++;
                        }
                    }
                }
                if (z22) {
                    num = 4;
                    num2 = 3;
                } else if (c7059wS.equals(m4Var.s())) {
                    jC = C1463t.c(dVar2.f8870b, dVar2.f8871c, j12);
                    jC2 = C1463t.c(c11, zVar4, j12);
                    if (jC2 == 0) {
                        if (Math.abs(jC - jC2) > 100) {
                            num = 5;
                        } else {
                            num = null;
                        }
                        num3 = null;
                    } else {
                        if (Math.abs(jC - jC2) > 100) {
                            num = 5;
                        } else {
                            num = null;
                        }
                        num3 = null;
                    }
                    num2 = num3;
                } else {
                    num = 0;
                    z23 = true;
                    num2 = 1;
                }
                z23 = true;
            } else {
                c7059wS = cVar.f8863a.s();
                c7059wS.getClass();
                aVar5 = o4Var2.f8903f;
                if (aVar5 == null) {
                    i20 = 0;
                    while (true) {
                        e12 = o4Var2.f8902e;
                        if (i20 >= e12.size()) {
                            z22 = false;
                        } else if (c7059wS.equals(e12.get(i20).f8904a)) {
                            z22 = true;
                        } else {
                            i20++;
                        }
                    }
                } else {
                    i20 = 0;
                    while (true) {
                        e12 = o4Var2.f8902e;
                        if (i20 >= e12.size()) {
                            z22 = false;
                        } else if (c7059wS.equals(e12.get(i20).f8904a)) {
                            z22 = true;
                        } else {
                            i20++;
                        }
                    }
                }
                if (z22) {
                    num = 4;
                    num2 = 3;
                } else if (c7059wS.equals(m4Var.s())) {
                    jC = C1463t.c(dVar2.f8870b, dVar2.f8871c, j12);
                    jC2 = C1463t.c(c11, zVar4, j12);
                    if (jC2 == 0) {
                        if (Math.abs(jC - jC2) > 100) {
                            num = 5;
                        } else {
                            num = null;
                        }
                        num3 = null;
                    } else {
                        if (Math.abs(jC - jC2) > 100) {
                            num = 5;
                        } else {
                            num = null;
                        }
                        num3 = null;
                    }
                    num2 = num3;
                } else {
                    num = 0;
                    z23 = true;
                    num2 = 1;
                }
                z23 = true;
            }
            Pair pairCreate3 = Pair.create(num, num2);
            u0(z10, dVar3, true, cVar4, (Integer) pairCreate3.first, (Integer) pairCreate3.second);
            if (this.f8855o) {
                this.f8855o = false;
                bH = h();
                bH.getClass();
                if (Looper.myLooper() == bH.f7998e.getLooper()) {
                    z24 = z23;
                } else {
                    z24 = false;
                }
                F3.m.y(z24);
                bH.f7997d.u(h(), bundle);
            }
        }
        i10 = iO;
        z14 = false;
        if (C1463t.y(j20, 4L)) {
            j11 = 4;
            if (C1463t.y(j20, 2L)) {
                aVar9.a(z11 ? 1 : 0);
            } else {
                aVar9.a(z11 ? 1 : 0);
            }
        } else {
            j11 = 4;
            if (C1463t.y(j20, 2L)) {
                aVar9.a(z11 ? 1 : 0);
            } else {
                aVar9.a(z11 ? 1 : 0);
            }
        }
        if (C1463t.y(j20, 1024L)) {
            aVar9.a(31);
        } else {
            aVar9.a(31);
        }
        if (C1463t.y(j20, 16384L)) {
            aVar9.a(2);
        } else {
            aVar9.a(2);
        }
        if (C1463t.y(j20, 8L)) {
            aVar9.a(11);
        }
        if (C1463t.y(j20, 64L)) {
            aVar9.a(12);
        }
        if (C1463t.y(j20, 256L)) {
            aVar9.c(5, 4);
        }
        if (C1463t.y(j20, 32L)) {
            aVar9.c(9, 8);
        }
        if (C1463t.y(j20, 16L)) {
            aVar9.c(7, 6);
        }
        if (C1463t.y(j20, 4194304L)) {
            aVar9.a(13);
        }
        if (C1463t.y(j20, 1L)) {
            aVar9.a(3);
        }
        if (i28 == 1) {
            aVar9.c(26, 34);
        } else if (i28 == 2) {
            aVar9.c(26, 34, 25, 33);
        }
        aVar9.c(23, 17, 18, 16, 21, 32);
        if ((j10 & j11) != 0) {
            aVar9.a(20);
        }
        if (C1463t.y(j20, 4096L)) {
            aVar9.a(10);
        }
        if (z26 != 0) {
            if (C1463t.y(j20, 262144L)) {
                aVar9.a(15);
            }
            if (C1463t.y(j20, 2097152L)) {
                aVar9.a(14);
            }
        }
        aVar2 = new z3.F.a(aVar9.d());
        charSequence = dVar4.f8873e;
        charSequence2 = dVar3.f8873e;
        if (charSequence == charSequence2) {
            yVar2 = cVar2.f8863a.f8808m;
        } else if (charSequence2 == null) {
            yVar2 = p509z3.y.f87122L;
        } else {
            z3.y.a aVar14 = new z3.y.a();
            aVar14.f87203a = charSequence2;
            yVar2 = new p509z3.y(aVar14);
        }
        p509z3.y yVar8 = yVar2;
        iS = C1463t.s(dVar3.f8874f);
        zU = C1463t.u(dVar3.f8875g);
        bundle = dVar3.f8876h;
        if (c10 == c11) {
            hashSet = new HashSet();
            l0Var = r4.f8984d;
            while (i11 < l0Var.size()) {
                hashSet.add(new r4(((Integer) l0Var.get(i11)).intValue()));
            }
            if (!z26) {
                while (r11.hasNext()) {
                    if (r4Var.f8989a == 40010) {
                        hashSet.remove(r4Var);
                    }
                }
            }
            if (c11 != null) {
                while (r11.hasNext()) {
                    String str9 = bVar.f10518a;
                    bundle4 = bVar.f10521d;
                    if (bundle4 == null) {
                        bundle4 = Bundle.EMPTY;
                    }
                    hashSet.add(new r4(str9, bundle4));
                }
            }
            s4Var = new s4(hashSet);
            if (c11 == null) {
                Uf.E.b bVar8 = Uf.E.f22670b;
                i12 = iS;
                z15 = zU;
                s4Var2 = s4Var;
                eK = Uf.l0.f22820e;
            } else {
                ?? r13 = c11.f10515j;
                aVar3 = new Uf.E.a();
                it = r13.iterator();
                while (it.hasNext()) {
                    K4.C.b bVar9 = (K4.C.b) it.next();
                    String str10 = bVar9.f10518a;
                    int i212 = iS;
                    bundle2 = bVar9.f10521d;
                    if (bundle2 != null) {
                        i13 = bundle2.getInt("androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_COMPAT", 0);
                    } else {
                        i13 = 0;
                    }
                    s4 s4Var7 = s4Var;
                    aVar4 = new C1394f.a(i13, bVar9.f10520c);
                    if (bundle2 == null) {
                        bundle3 = Bundle.EMPTY;
                    } else {
                        bundle3 = bundle2;
                    }
                    aVar4.d(new r4(str10, bundle3));
                    aVar4.f8558f = bVar9.f10519b;
                    aVar4.f8560h = true;
                    if (bundle2 != null) {
                        aVar4.f8559g = new Bundle(bundle2);
                    }
                    if (bundle2 != null) {
                        string = bundle2.getString("androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_URI_COMPAT");
                    } else {
                        string = null;
                    }
                    if (string != null) {
                        uri = Uri.parse(string);
                        scheme = uri.getScheme();
                        if (Objects.equals(scheme, GetTracksResponseConstants.RESPONSE_KEY_CONTENT)) {
                            aVar4.b(uri);
                        } else {
                            aVar4.b(uri);
                        }
                    }
                    aVar3.c(aVar4.a());
                    iS = i212;
                    it = it;
                    zU = zU;
                    s4Var = s4Var7;
                }
                i12 = iS;
                z15 = zU;
                s4Var2 = s4Var;
                eK = C1394f.k(aVar3.g(), aVar2, bundle);
            }
            s4Var3 = s4Var2;
        } else {
            hashSet = new HashSet();
            l0Var = r4.f8984d;
            while (i11 < l0Var.size()) {
                hashSet.add(new r4(((Integer) l0Var.get(i11)).intValue()));
            }
            if (!z26) {
                while (r11.hasNext()) {
                    if (r4Var.f8989a == 40010) {
                        hashSet.remove(r4Var);
                    }
                }
            }
            if (c11 != null) {
                while (r11.hasNext()) {
                    String str11 = bVar.f10518a;
                    bundle4 = bVar.f10521d;
                    if (bundle4 == null) {
                        bundle4 = Bundle.EMPTY;
                    }
                    hashSet.add(new r4(str11, bundle4));
                }
            }
            s4Var = new s4(hashSet);
            if (c11 == null) {
                Uf.E.b bVar10 = Uf.E.f22670b;
                i12 = iS;
                z15 = zU;
                s4Var2 = s4Var;
                eK = Uf.l0.f22820e;
            } else {
                ?? r14 = c11.f10515j;
                aVar3 = new Uf.E.a();
                it = r14.iterator();
                while (it.hasNext()) {
                    K4.C.b bVar11 = (K4.C.b) it.next();
                    String str12 = bVar11.f10518a;
                    int i213 = iS;
                    bundle2 = bVar11.f10521d;
                    if (bundle2 != null) {
                        i13 = bundle2.getInt("androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_COMPAT", 0);
                    } else {
                        i13 = 0;
                    }
                    s4 s4Var8 = s4Var;
                    aVar4 = new C1394f.a(i13, bVar11.f10520c);
                    if (bundle2 == null) {
                        bundle3 = Bundle.EMPTY;
                    } else {
                        bundle3 = bundle2;
                    }
                    aVar4.d(new r4(str12, bundle3));
                    aVar4.f8558f = bVar11.f10519b;
                    aVar4.f8560h = true;
                    if (bundle2 != null) {
                        aVar4.f8559g = new Bundle(bundle2);
                    }
                    if (bundle2 != null) {
                        string = bundle2.getString("androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_URI_COMPAT");
                    } else {
                        string = null;
                    }
                    if (string != null) {
                        uri = Uri.parse(string);
                        scheme = uri.getScheme();
                        if (Objects.equals(scheme, GetTracksResponseConstants.RESPONSE_KEY_CONTENT)) {
                            aVar4.b(uri);
                        } else {
                            aVar4.b(uri);
                        }
                    }
                    aVar3.c(aVar4.a());
                    iS = i213;
                    it = it;
                    zU = zU;
                    s4Var = s4Var8;
                }
                i12 = iS;
                z15 = zU;
                s4Var2 = s4Var;
                eK = C1394f.k(aVar3.g(), aVar2, bundle);
            }
            s4Var3 = s4Var2;
        }
        context = this.f8842a;
        p509z3.D dO3 = C1463t.o(c11, context);
        if (c11 != null) {
            t4Var = null;
        } else {
            iT = C1463t.t(i14);
            charSequence3 = c11.f10513g;
            if (charSequence3 != null) {
                strX = charSequence3.toString();
            } else {
                strX = C1463t.x(context, iT);
            }
            bundle5 = c11.l;
            if (bundle5 == null) {
                bundle5 = Bundle.EMPTY;
            }
            t4Var = new t4(strX, iT, bundle5);
        }
        long jC5 = C1463t.c(c11, r12, j13);
        long jB5 = C1463t.b(c11, r12, j13);
        t4 t4Var4 = t4Var;
        int iB3 = k4.b(C1463t.b(c11, r12, j13), C1463t.d(r12));
        long jB6 = C1463t.b(c11, r12, j13) - C1463t.c(c11, r12, j13);
        if (r12 == 0) {
            z16 = false;
        } else {
            z16 = true;
        }
        if (c11 == null) {
            e11 = p509z3.E.f86451d;
        } else {
            e11 = new p509z3.E(c11.f10510d);
        }
        if (dVar5 == null) {
            c7043f = C7043f.f86736i;
        } else {
            c7043f = dVar5.f10666b;
        }
        C7043f c7043f4 = c7043f;
        if (c11 != null) {
            switch (c11.f10507a) {
                case 3:
                case 4:
                case 5:
                case 6:
                case 9:
                case 10:
                case 11:
                    z17 = true;
                    break;
                case 7:
                case 8:
                default:
                    z17 = false;
                    break;
            }
        } else {
            z17 = false;
        }
        if (c11 == null) {
            i15 = 1;
        } else {
            jD = C1463t.d(r12);
            if (jD == com.google.android.exoplayer2.C.TIME_UNSET) {
                z18 = false;
            } else {
                z18 = true;
            }
            i16 = c11.f10507a;
            switch (i16) {
                case 1:
                    if (z18) {
                        i15 = 4;
                        break;
                    }
                case 0:
                case 7:
                case 8:
                    i15 = 1;
                    break;
                case 2:
                    if (z18) {
                        i15 = 4;
                        break;
                    }
                case 3:
                    i15 = 3;
                    break;
                case 4:
                case 5:
                case 6:
                case 9:
                case 10:
                case 11:
                    i15 = 2;
                    break;
                default:
                    throw new C1463t.a("Invalid state of PlaybackStateCompat: " + i16);
            }
        }
        int i34 = i15;
        if (c11 == null) {
            z19 = false;
        } else {
            z19 = true;
        }
        if (dVar5 == null) {
            c7052oA = C7052o.f86807e;
        } else {
            if (dVar5.f10665a == 2) {
                i17 = 1;
            } else {
                i17 = 0;
            }
            C7052o.a aVar15 = new C7052o.a(i17);
            aVar15.f86818c = dVar5.f10668d;
            String str13 = dVar5.f10670f;
            if (i17 == 0) {
                z20 = true;
            } else {
                z20 = true;
            }
            F3.m.n(z20);
            aVar15.f86819d = str13;
            c7052oA = aVar15.a();
        }
        C7052o c7052o3 = c7052oA;
        if (dVar5 == null) {
            i18 = 0;
        } else {
            i18 = dVar5.f10669e;
        }
        if (dVar5 == null) {
            z21 = false;
        } else {
            z21 = true;
        }
        m4 m4Var5 = cVar2.f8863a;
        long j23 = m4Var5.f8792C;
        i19 = i10;
        if (i19 >= o4Var5.o()) {
            o4Var2 = o4Var5;
            c7059w2 = null;
        } else {
            o4Var2 = o4Var5;
            c7059w2 = o4Var2.s(i19).f8904a;
        }
        u4 u4Var3 = new u4(g(i19, c7059w2, jC5, z16), z16, SystemClock.elapsedRealtime(), jD2, jB5, iB3, jB6, com.google.android.exoplayer2.C.TIME_UNSET, jD2, jB5);
        z3.F.d dVar8 = u4.f9039k;
        int i35 = i12;
        m4Var = new m4(dO3, 0, u4Var3, dVar8, dVar8, 0, e11, i35, z15, p509z3.W.f86688d, o4Var2, 0, yVar8, 1.0f, 1.0f, c7043f4, 0, B3.c.f869d, c7052o3, i18, z21, z17, 1, 0, i34, z19, false, yVar, j23, m4Var5.f8793D, m4Var5.f8794E, p509z3.Q.f86674b, p509z3.P.f86559J);
        c cVar5 = new c(m4Var, s4Var3, aVar2, eK, dVar3.f8876h, t4Var4);
        dVar2 = this.f8853m;
        cVar = this.f8856p;
        j12 = h().f7999f;
        zP = cVar.f8863a.f8806j.p();
        boolean zP4 = o4Var2.p();
        if (!zP) {
            if (zP) {
                c7059wS = cVar.f8863a.s();
                c7059wS.getClass();
                aVar5 = o4Var2.f8903f;
                if (aVar5 == null) {
                    i20 = 0;
                    while (true) {
                        e12 = o4Var2.f8902e;
                        if (i20 >= e12.size()) {
                            z22 = false;
                        } else if (c7059wS.equals(e12.get(i20).f8904a)) {
                            z22 = true;
                        } else {
                            i20++;
                        }
                    }
                } else {
                    i20 = 0;
                    while (true) {
                        e12 = o4Var2.f8902e;
                        if (i20 >= e12.size()) {
                            z22 = false;
                        } else if (c7059wS.equals(e12.get(i20).f8904a)) {
                            z22 = true;
                        } else {
                            i20++;
                        }
                    }
                }
                if (z22) {
                    num = 4;
                    num2 = 3;
                } else if (c7059wS.equals(m4Var.s())) {
                    jC = C1463t.c(dVar2.f8870b, dVar2.f8871c, j12);
                    jC2 = C1463t.c(c11, zVar4, j12);
                    if (jC2 == 0) {
                        if (Math.abs(jC - jC2) > 100) {
                            num = 5;
                        } else {
                            num = null;
                        }
                        num3 = null;
                    } else {
                        if (Math.abs(jC - jC2) > 100) {
                            num = 5;
                        } else {
                            num = null;
                        }
                        num3 = null;
                    }
                    num2 = num3;
                } else {
                    num = 0;
                    z23 = true;
                    num2 = 1;
                }
                z23 = true;
            } else {
                c7059wS = cVar.f8863a.s();
                c7059wS.getClass();
                aVar5 = o4Var2.f8903f;
                if (aVar5 == null) {
                    i20 = 0;
                    while (true) {
                        e12 = o4Var2.f8902e;
                        if (i20 >= e12.size()) {
                            z22 = false;
                        } else if (c7059wS.equals(e12.get(i20).f8904a)) {
                            z22 = true;
                        } else {
                            i20++;
                        }
                    }
                } else {
                    i20 = 0;
                    while (true) {
                        e12 = o4Var2.f8902e;
                        if (i20 >= e12.size()) {
                            z22 = false;
                        } else if (c7059wS.equals(e12.get(i20).f8904a)) {
                            z22 = true;
                        } else {
                            i20++;
                        }
                    }
                }
                if (z22) {
                    num = 4;
                    num2 = 3;
                } else if (c7059wS.equals(m4Var.s())) {
                    jC = C1463t.c(dVar2.f8870b, dVar2.f8871c, j12);
                    jC2 = C1463t.c(c11, zVar4, j12);
                    if (jC2 == 0) {
                        if (Math.abs(jC - jC2) > 100) {
                            num = 5;
                        } else {
                            num = null;
                        }
                        num3 = null;
                    } else {
                        if (Math.abs(jC - jC2) > 100) {
                            num = 5;
                        } else {
                            num = null;
                        }
                        num3 = null;
                    }
                    num2 = num3;
                } else {
                    num = 0;
                    z23 = true;
                    num2 = 1;
                }
                z23 = true;
            }
        } else if (zP) {
            c7059wS = cVar.f8863a.s();
            c7059wS.getClass();
            aVar5 = o4Var2.f8903f;
            if (aVar5 == null) {
                i20 = 0;
                while (true) {
                    e12 = o4Var2.f8902e;
                    if (i20 >= e12.size()) {
                        z22 = false;
                    } else if (c7059wS.equals(e12.get(i20).f8904a)) {
                        z22 = true;
                    } else {
                        i20++;
                    }
                }
            } else {
                i20 = 0;
                while (true) {
                    e12 = o4Var2.f8902e;
                    if (i20 >= e12.size()) {
                        z22 = false;
                    } else if (c7059wS.equals(e12.get(i20).f8904a)) {
                        z22 = true;
                    } else {
                        i20++;
                    }
                }
            }
            if (z22) {
                num = 4;
                num2 = 3;
            } else if (c7059wS.equals(m4Var.s())) {
                jC = C1463t.c(dVar2.f8870b, dVar2.f8871c, j12);
                jC2 = C1463t.c(c11, zVar4, j12);
                if (jC2 == 0) {
                    if (Math.abs(jC - jC2) > 100) {
                        num = 5;
                    } else {
                        num = null;
                    }
                    num3 = null;
                } else {
                    if (Math.abs(jC - jC2) > 100) {
                        num = 5;
                    } else {
                        num = null;
                    }
                    num3 = null;
                }
                num2 = num3;
            } else {
                num = 0;
                z23 = true;
                num2 = 1;
            }
            z23 = true;
        } else {
            c7059wS = cVar.f8863a.s();
            c7059wS.getClass();
            aVar5 = o4Var2.f8903f;
            if (aVar5 == null) {
                i20 = 0;
                while (true) {
                    e12 = o4Var2.f8902e;
                    if (i20 >= e12.size()) {
                        z22 = false;
                    } else if (c7059wS.equals(e12.get(i20).f8904a)) {
                        z22 = true;
                    } else {
                        i20++;
                    }
                }
            } else {
                i20 = 0;
                while (true) {
                    e12 = o4Var2.f8902e;
                    if (i20 >= e12.size()) {
                        z22 = false;
                    } else if (c7059wS.equals(e12.get(i20).f8904a)) {
                        z22 = true;
                    } else {
                        i20++;
                    }
                }
            }
            if (z22) {
                num = 4;
                num2 = 3;
            } else if (c7059wS.equals(m4Var.s())) {
                jC = C1463t.c(dVar2.f8870b, dVar2.f8871c, j12);
                jC2 = C1463t.c(c11, zVar4, j12);
                if (jC2 == 0) {
                    if (Math.abs(jC - jC2) > 100) {
                        num = 5;
                    } else {
                        num = null;
                    }
                    num3 = null;
                } else {
                    if (Math.abs(jC - jC2) > 100) {
                        num = 5;
                    } else {
                        num = null;
                    }
                    num3 = null;
                }
                num2 = num3;
            } else {
                num = 0;
                z23 = true;
                num2 = 1;
            }
            z23 = true;
        }
        Pair pairCreate4 = Pair.create(num, num2);
        u0(z10, dVar3, true, cVar5, (Integer) pairCreate4.first, (Integer) pairCreate4.second);
        if (this.f8855o) {
            this.f8855o = false;
            bH = h();
            bH.getClass();
            if (Looper.myLooper() == bH.f7998e.getLooper()) {
                z24 = z23;
            } else {
                z24 = false;
            }
            F3.m.y(z24);
            bH.f7997d.u(h(), bundle);
        }
    }

    @Override // J4.B.b
    public final p509z3.y i0() {
        C7059w c7059wS = this.f8856p.f8863a.s();
        return c7059wS == null ? p509z3.y.f87122L : c7059wS.f86992d;
    }

    @Override // J4.B.b
    public final boolean isLoading() {
        return false;
    }

    @Override // J4.B.b
    public final boolean isPlaying() {
        return this.f8856p.f8863a.f8818x;
    }

    @Override // J4.B.b
    public final boolean isPlayingAd() {
        return this.f8856p.f8863a.f8799c.f9051b;
    }

    @Override // J4.B.b
    public final void j(float f10) {
        if (f10 != getPlaybackParameters().f86454a) {
            m4 m4VarE = this.f8856p.f8863a.e(new p509z3.E(f10));
            c cVar = this.f8856p;
            v0(new c(m4VarE, cVar.f8864b, cVar.f8865c, cVar.f8866d, cVar.f8867e, null), null, null);
        }
        K4.x.h hVarD = this.f8850i.d();
        if (f10 == 0.0f) {
            throw new IllegalArgumentException("speed must not be zero");
        }
        hVarD.f10671a.setPlaybackSpeed(f10);
    }

    @Override // J4.B.b
    public final void j0(List list) {
        T(list, 0, com.google.android.exoplayer2.C.TIME_UNSET);
    }

    @Override // J4.B.b
    public final boolean k() {
        return this.l;
    }

    @Override // J4.B.b
    public final long k0() {
        return this.f8856p.f8863a.f8792C;
    }

    @Override // J4.B.b
    public final void l() {
        v(0, Log.LOG_LEVEL_OFF);
    }

    @Override // J4.B.b
    public s4 l0() {
        return this.f8856p.f8864b;
    }

    @Override // J4.B.b
    public final void m(z3.F.c cVar) {
        this.f8845d.e(cVar);
    }

    @Override // J4.B.b
    public final Bundle m0() {
        return this.f8856p.f8867e;
    }

    @Override // J4.B.b
    public final void n() {
        this.f8850i.d().f10671a.skipToPrevious();
    }

    @Override // J4.B.b
    public final void n0() {
        w4 w4Var = this.f8844c;
        if (w4Var.f9097a.getType() != 0) {
            h().p0(new RunnableC1421k1(this, 0));
            return;
        }
        Object objW = w4Var.f9097a.w();
        objW.getClass();
        h().p0(new RunnableC1401g1(this, 0, (K4.A.h) objW));
        h().f7998e.postDelayed(new RunnableC1379c(this, 1), 500L);
    }

    @Override // J4.B.b
    public final void o(int i10, boolean z10) {
        if (z10 != d0()) {
            m4 m4VarC = this.f8856p.f8863a.c(J(), z10);
            c cVar = this.f8856p;
            v0(new c(m4VarC, cVar.f8864b, cVar.f8865c, cVar.f8866d, cVar.f8867e, null), null, null);
        }
        this.f8850i.f10650a.f10659a.adjustVolume(z10 ? -100 : 100, i10);
    }

    @Override // J4.B.b
    public final Uf.E<C1394f> o0() {
        return this.f8856p.f8866d;
    }

    @Override // J4.B.b
    @Deprecated
    public final void p() {
        z(1);
    }

    @Override // J4.B.b
    public Zf.q<v4> p0(r4 r4Var, Bundle bundle) {
        if (this.f8850i == null) {
            return F9.i.e(-100);
        }
        boolean zIsEmpty = bundle.isEmpty();
        Bundle bundle2 = r4Var.f8991c;
        if (zIsEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        this.f8850i.d().a(r4Var.f8990b, bundle);
        return Zf.m.j1(new v4(0));
    }

    @Override // J4.B.b
    public final void pause() {
        setPlayWhenReady(false);
    }

    @Override // J4.B.b
    public final void play() {
        setPlayWhenReady(true);
    }

    @Override // J4.B.b
    public final void prepare() {
        m4 m4Var = this.f8856p.f8863a;
        if (m4Var.f8790A != 1) {
            return;
        }
        m4 m4VarF = m4Var.f(m4Var.f8806j.p() ? 4 : 2, null);
        c cVar = this.f8856p;
        v0(new c(m4VarF, cVar.f8864b, cVar.f8865c, cVar.f8866d, cVar.f8867e, null), null, null);
        if (d(this.f8856p)) {
            r0();
        }
    }

    @Override // J4.B.b
    public final void q(int i10) {
        int iJ = J();
        int i11 = Q().f86814c;
        if (i11 == 0 || iJ + 1 <= i11) {
            m4 m4VarC = this.f8856p.f8863a.c(iJ + 1, d0());
            c cVar = this.f8856p;
            v0(new c(m4VarC, cVar.f8864b, cVar.f8865c, cVar.f8866d, cVar.f8867e, null), null, null);
        }
        this.f8850i.f10650a.f10659a.adjustVolume(1, i10);
    }

    @Override // J4.B.b
    public final Bundle q0() {
        return this.f8848g;
    }

    @Override // J4.B.b
    public final void r(C7059w c7059w) {
        W(c7059w, com.google.android.exoplayer2.C.TIME_UNSET);
    }

    public final void r0() {
        this.f8859s = true;
        z3.M.d dVar = new z3.M.d();
        m4 m4Var = this.f8856p.f8863a;
        o4 o4Var = (o4) m4Var.f8806j;
        int i10 = m4Var.f8799c.f9050a.f86470b;
        o4Var.m(i10, dVar, 0L);
        C7059w c7059w = dVar.f86534c;
        if (o4Var.r(i10) == -1) {
            C7059w.h hVar = c7059w.f86994f;
            if (hVar.f87094a != null) {
                if (this.f8856p.f8863a.f8817v) {
                    K4.x.h hVarD = this.f8850i.d();
                    Uri uri = hVar.f87094a;
                    Bundle bundle = hVar.f87096c;
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    hVarD.f10671a.playFromUri(uri, bundle);
                } else {
                    K4.x.h hVarD2 = this.f8850i.d();
                    Uri uri2 = hVar.f87094a;
                    Bundle bundle2 = hVar.f87096c;
                    if (bundle2 == null) {
                        bundle2 = Bundle.EMPTY;
                    }
                    hVarD2.f10671a.prepareFromUri(uri2, bundle2);
                }
            } else if (hVar.f87095b == null) {
                boolean z10 = this.f8856p.f8863a.f8817v;
                String str = c7059w.f86989a;
                if (z10) {
                    K4.x.h hVarD3 = this.f8850i.d();
                    Bundle bundle3 = hVar.f87096c;
                    if (bundle3 == null) {
                        bundle3 = Bundle.EMPTY;
                    }
                    hVarD3.f10671a.playFromMediaId(str, bundle3);
                } else {
                    K4.x.h hVarD4 = this.f8850i.d();
                    Bundle bundle4 = hVar.f87096c;
                    if (bundle4 == null) {
                        bundle4 = Bundle.EMPTY;
                    }
                    hVarD4.f10671a.prepareFromMediaId(str, bundle4);
                }
            } else if (this.f8856p.f8863a.f8817v) {
                K4.x.h hVarD5 = this.f8850i.d();
                String str2 = hVar.f87095b;
                Bundle bundle5 = hVar.f87096c;
                if (bundle5 == null) {
                    bundle5 = Bundle.EMPTY;
                }
                hVarD5.f10671a.playFromSearch(str2, bundle5);
            } else {
                K4.x.h hVarD6 = this.f8850i.d();
                String str3 = hVar.f87095b;
                Bundle bundle6 = hVar.f87096c;
                if (bundle6 == null) {
                    bundle6 = Bundle.EMPTY;
                }
                hVarD6.f10671a.prepareFromSearch(str3, bundle6);
            }
        } else if (this.f8856p.f8863a.f8817v) {
            this.f8850i.d().f10671a.play();
        } else {
            this.f8850i.d().f10671a.prepare();
        }
        if (this.f8856p.f8863a.f8799c.f9050a.f86474f != 0) {
            this.f8850i.d().f10671a.seekTo(this.f8856p.f8863a.f8799c.f9050a.f86474f);
        }
        if (this.f8856p.f8865c.a(20)) {
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < o4Var.o(); i11++) {
                if (i11 != i10 && o4Var.r(i11) == -1) {
                    o4Var.m(i11, dVar, 0L);
                    arrayList.add(dVar.f86534c);
                }
            }
            c(0, arrayList);
        }
    }

    @Override // J4.B.b
    public void release() {
        if (this.f8852k) {
            return;
        }
        this.f8852k = true;
        C1624d c1624d = this.f8851j;
        if (c1624d != null) {
            c1624d.a();
            this.f8851j = null;
        }
        K4.x xVar = this.f8850i;
        if (xVar != null) {
            Set<K4.x.a> set = xVar.f10651b;
            b bVar = this.f8846e;
            if (set.remove(bVar)) {
                try {
                    xVar.f10650a.b(bVar);
                    bVar.n(null);
                } catch (Throwable th2) {
                    bVar.n(null);
                    throw th2;
                }
            } else {
                C1005x.g("the callback has never been registered");
            }
            bVar.f8861d.removeCallbacksAndMessages(null);
            this.f8850i = null;
        }
        this.l = false;
        this.f8845d.d();
    }

    @Override // J4.B.b
    public final void s(int i10, int i11, List<C7059w> list) {
        F3.m.n(i10 >= 0 && i10 <= i11);
        int iO = ((o4) this.f8856p.f8863a.f8806j).o();
        if (i10 > iO) {
            return;
        }
        int iMin = Math.min(i11, iO);
        V(iMin, list);
        v(i10, iMin);
    }

    public final void s0() {
        K4.z zVarCreateFromParcel;
        if (this.f8852k || this.l) {
            return;
        }
        this.l = true;
        K4.x.d dVarB = this.f8850i.b();
        K4.C cF = f(this.f8850i.c());
        MediaMetadata metadata = this.f8850i.f10650a.f10659a.getMetadata();
        if (metadata != null) {
            C1093a<String, Integer> c1093a = K4.z.f10682d;
            Parcel parcelObtain = Parcel.obtain();
            metadata.writeToParcel(parcelObtain, 0);
            parcelObtain.setDataPosition(0);
            zVarCreateFromParcel = K4.z.CREATOR.createFromParcel(parcelObtain);
            parcelObtain.recycle();
            zVarCreateFromParcel.f10685b = metadata;
        } else {
            zVarCreateFromParcel = null;
        }
        List<MediaSession.QueueItem> queue = this.f8850i.f10650a.f10659a.getQueue();
        List listE = e(queue != null ? K4.A.g.a(queue) : null);
        CharSequence queueTitle = this.f8850i.f10650a.f10659a.getQueueTitle();
        InterfaceC1622b interfaceC1622bA = this.f8850i.f10650a.f10663e.a();
        int repeatMode = -1;
        if (interfaceC1622bA != null) {
            try {
                repeatMode = interfaceC1622bA.getRepeatMode();
            } catch (RemoteException | SecurityException e10) {
                C1005x.e("Dead object in getRepeatMode.", e10);
            }
        }
        InterfaceC1622b interfaceC1622bA2 = this.f8850i.f10650a.f10663e.a();
        if (interfaceC1622bA2 != null) {
            try {
                repeatMode = interfaceC1622bA2.getShuffleMode();
            } catch (RemoteException | SecurityException e11) {
                C1005x.e("Dead object in getShuffleMode.", e11);
            }
        }
        i(true, new d(dVarB, cF, zVarCreateFromParcel, listE, queueTitle, repeatMode, repeatMode, C3.d0.n(this.f8850i.f10650a.f10659a.getExtras())));
    }

    @Override // J4.B.b
    public final void seekTo(long j10) {
        t0(Z(), j10);
    }

    @Override // J4.B.b
    public final void seekToDefaultPosition() {
        t0(Z(), 0L);
    }

    @Override // J4.B.b
    public final void setPlayWhenReady(boolean z10) {
        m4 m4Var = this.f8856p.f8863a;
        if (m4Var.f8817v == z10) {
            return;
        }
        this.f8857q = k4.c(m4Var, this.f8857q, this.f8858r, h().f7999f);
        this.f8858r = SystemClock.elapsedRealtime();
        m4 m4VarD = this.f8856p.f8863a.d(1, 0, z10);
        c cVar = this.f8856p;
        v0(new c(m4VarD, cVar.f8864b, cVar.f8865c, cVar.f8866d, cVar.f8867e, null), null, null);
        if (!this.f8859s) {
            if (d(this.f8856p)) {
                r0();
            }
        } else if (z10) {
            this.f8850i.d().f10671a.play();
        } else {
            this.f8850i.d().f10671a.pause();
        }
    }

    @Override // J4.B.b
    public final void setRepeatMode(int i10) {
        if (i10 != getRepeatMode()) {
            m4 m4VarI = this.f8856p.f8863a.i(i10);
            c cVar = this.f8856p;
            v0(new c(m4VarI, cVar.f8864b, cVar.f8865c, cVar.f8866d, cVar.f8867e, null), null, null);
        }
        K4.x.h hVarD = this.f8850i.d();
        int iP = C1463t.p(i10);
        Bundle bundle = new Bundle();
        bundle.putInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE", iP);
        hVarD.a("android.support.v4.media.session.action.SET_REPEAT_MODE", bundle);
    }

    @Override // J4.B.b
    public final void setShuffleModeEnabled(boolean z10) {
        if (z10 != getShuffleModeEnabled()) {
            m4 m4VarK = this.f8856p.f8863a.k(z10);
            c cVar = this.f8856p;
            v0(new c(m4VarK, cVar.f8864b, cVar.f8865c, cVar.f8866d, cVar.f8867e, null), null, null);
        }
        K4.x.h hVarD = this.f8850i.d();
        Uf.L<String> l = C1463t.f9003a;
        Bundle bundle = new Bundle();
        bundle.putInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE", z10 ? 1 : 0);
        hVarD.a("android.support.v4.media.session.action.SET_SHUFFLE_MODE", bundle);
    }

    @Override // J4.B.b
    public final void setVideoSurface(Surface surface) {
        C1005x.g("Session doesn't support setting Surface");
    }

    @Override // J4.B.b
    public final void setVolume(float f10) {
        C1005x.g("Session doesn't support setting player volume");
    }

    @Override // J4.B.b
    public final void stop() {
        m4 m4Var = this.f8856p.f8863a;
        if (m4Var.f8790A == 1) {
            return;
        }
        u4 u4Var = m4Var.f8799c;
        z3.F.d dVar = u4Var.f9050a;
        long j10 = dVar.f86474f;
        long j11 = u4Var.f9053d;
        int iB = k4.b(j10, j11);
        m4 m4VarJ = m4Var.j(new u4(dVar, u4Var.f9051b, SystemClock.elapsedRealtime(), j11, j10, iB, 0L, com.google.android.exoplayer2.C.TIME_UNSET, j11, j10));
        m4 m4Var2 = this.f8856p.f8863a;
        if (m4Var2.f8790A != 1) {
            m4VarJ = m4VarJ.f(1, m4Var2.f8797a);
        }
        m4 m4Var3 = m4VarJ;
        c cVar = this.f8856p;
        v0(new c(m4Var3, cVar.f8864b, cVar.f8865c, cVar.f8866d, cVar.f8867e, null), null, null);
        this.f8859s = false;
        this.f8850i.d().f10671a.stop();
    }

    @Override // J4.B.b
    public final void t(int i10) {
        v(i10, i10 + 1);
    }

    public final void t0(int i10, long j10) {
        Integer num;
        Integer num2;
        int i11;
        long j11;
        long j12;
        long j13;
        int i12 = i10;
        long j14 = j10;
        F3.m.n(i12 >= 0);
        int iZ = Z();
        p509z3.M m10 = this.f8856p.f8863a.f8806j;
        if ((m10.p() || i12 < m10.o()) && !isPlayingAd()) {
            if (i12 != iZ) {
                long jR = ((o4) this.f8856p.f8863a.f8806j).r(i12);
                if (jR != -1) {
                    this.f8850i.d().f10671a.skipToQueueItem(jR);
                    num = 2;
                } else {
                    A3.f.f(i12, "Cannot seek to new media item due to the missing queue Id at media item, mediaItemIndex=");
                    i12 = iZ;
                    num = null;
                }
            } else {
                i12 = iZ;
                num = null;
            }
            long currentPosition = getCurrentPosition();
            if (j14 == com.google.android.exoplayer2.C.TIME_UNSET) {
                j14 = currentPosition;
                num2 = null;
            } else {
                this.f8850i.d().f10671a.seekTo(j14);
                num2 = 1;
            }
            if (num == null) {
                long bufferedPosition = getBufferedPosition();
                long duration = getDuration();
                long jMax = j14 < currentPosition ? j14 : Math.max(j14, bufferedPosition);
                j11 = jMax;
                i11 = duration == com.google.android.exoplayer2.C.TIME_UNSET ? 0 : (int) ((100 * jMax) / duration);
                j12 = jMax - j14;
                j13 = duration;
            } else {
                i11 = 0;
                j11 = 0;
                j12 = 0;
                j13 = -9223372036854775807L;
            }
            m4 m4VarJ = this.f8856p.f8863a.j(new u4(g(i12, !m10.p() ? m10.m(i12, new z3.M.d(), 0L).f86534c : null, j14, false), false, SystemClock.elapsedRealtime(), j13, j11, i11, j12, com.google.android.exoplayer2.C.TIME_UNSET, j13, j11));
            if (m4VarJ.f8790A != 1) {
                m4VarJ = m4VarJ.f(2, null);
            }
            m4 m4Var = m4VarJ;
            c cVar = this.f8856p;
            v0(new c(m4Var, cVar.f8864b, cVar.f8865c, cVar.f8866d, cVar.f8867e, null), num2, num);
        }
    }

    @Override // J4.B.b
    public final void u(C7043f c7043f, boolean z10) {
        C1005x.g("Legacy session doesn't support setting audio attributes remotely");
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cc  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void u0(boolean z10, d dVar, boolean z11, final c cVar, final Integer num, Integer num2) {
        p509z3.D dO;
        int i10;
        int i11;
        int i12 = 3;
        int i13 = 4;
        int i14 = 2;
        d dVar2 = this.f8853m;
        final c cVar2 = this.f8856p;
        if (z11) {
            this.f8853m = dVar;
            this.f8854n = dVar;
            if (d(cVar)) {
                this.f8859s = true;
            }
        }
        this.f8856p = cVar;
        Uf.E<C1394f> e10 = cVar.f8866d;
        if (z10) {
            h().m0();
            if (cVar2.f8866d.equals(e10)) {
                return;
            }
            h().f7998e.post(new Gf.A(this, cVar));
            return;
        }
        p509z3.M m10 = cVar2.f8863a.f8806j;
        m4 m4Var = cVar.f8863a;
        boolean zEquals = m10.equals(m4Var.f8806j);
        C1004w<z3.F.c> c1004w = this.f8845d;
        if (!zEquals) {
            c1004w.c(0, new A6.k(cVar));
        }
        if (!TextUtils.equals(dVar2.f8873e, dVar.f8873e)) {
            c1004w.c(15, new G4.E(cVar, i14));
        }
        if (num != null) {
            c1004w.c(11, new C1004w.a() { // from class: J4.h1
                @Override // C3.C1004w.a
                public final void invoke(Object obj) {
                    ((z3.F.c) obj).onPositionDiscontinuity(cVar2.f8863a.f8799c.f9050a, cVar.f8863a.f8799c.f9050a, num.intValue());
                }
            });
        }
        if (num2 != null) {
            c1004w.c(1, new C1411i1(num2, cVar));
        }
        K4.g.b bVar = k4.f8686a;
        K4.C c10 = dVar2.f8870b;
        boolean z12 = c10 != null && c10.f10507a == 7;
        K4.C c11 = dVar.f8870b;
        boolean z13 = c11 != null && c11.f10507a == 7;
        if (z12 && z13) {
            int i15 = C3.d0.f1720a;
            if (c10.f10512f != c11.f10512f || !TextUtils.equals(c10.f10513g, c11.f10513g)) {
                dO = C1463t.o(c11, this.f8842a);
                c1004w.c(10, new C1416j1(dO));
                if (dO != null) {
                    c1004w.c(10, new G4.M(dO, i14));
                }
            }
        } else if (z12 != z13) {
            dO = C1463t.o(c11, this.f8842a);
            c1004w.c(10, new C1416j1(dO));
            if (dO != null) {
                c1004w.c(10, new G4.M(dO, i14));
            }
        }
        if (dVar2.f8871c != dVar.f8871c) {
            c1004w.c(14, new C2.a(this, i13));
        }
        m4 m4Var2 = cVar2.f8863a;
        if (m4Var2.f8790A != m4Var.f8790A) {
            c1004w.c(4, new C2.b(cVar, i12));
        }
        if (m4Var2.f8817v != m4Var.f8817v) {
            c1004w.c(5, new C2.c(cVar, i13));
        }
        if (m4Var2.f8818x != m4Var.f8818x) {
            c1004w.c(7, new C2.h(cVar));
        }
        if (!m4Var2.f8803g.equals(m4Var.f8803g)) {
            c1004w.c(12, new D9.k(cVar, i14));
        }
        if (m4Var2.f8804h != m4Var.f8804h) {
            i10 = 0;
            c1004w.c(8, new C1431m1(cVar, i10));
        } else {
            i10 = 0;
        }
        if (m4Var2.f8805i != m4Var.f8805i) {
            c1004w.c(9, new C1436n1(cVar));
        }
        if (!m4Var2.f8812q.equals(m4Var.f8812q)) {
            c1004w.c(20, new D9.o(cVar, i14));
        }
        if (m4Var2.f8811p != m4Var.f8811p) {
            c1004w.c(21, new A6.g(cVar, i12));
        }
        if (m4Var2.f8814s.equals(m4Var.f8814s)) {
            i11 = 1;
        } else {
            i11 = 1;
            c1004w.c(29, new I3.G(cVar, i11));
        }
        if (m4Var2.f8815t != m4Var.f8815t || m4Var2.f8816u != m4Var.f8816u) {
            c1004w.c(30, new A6.i(cVar, i14));
        }
        if (!cVar2.f8865c.equals(cVar.f8865c)) {
            c1004w.c(13, new A6.j(cVar));
        }
        if (!cVar2.f8864b.equals(cVar.f8864b)) {
            B bH = h();
            bH.getClass();
            F3.m.y(Looper.myLooper() == bH.f7998e.getLooper() ? i11 : i10);
            bH.f7997d.y();
        }
        if (!cVar2.f8866d.equals(e10)) {
            B bH2 = h();
            bH2.getClass();
            F3.m.y(Looper.myLooper() == bH2.f7998e.getLooper() ? i11 : i10);
            B.a aVar = bH2.f7997d;
            aVar.getClass();
            B.a.m();
            aVar.j();
        }
        if (cVar.f8868f != null) {
            B bH3 = h();
            bH3.getClass();
            F3.m.y(Looper.myLooper() == bH3.f7998e.getLooper() ? i11 : i10);
            bH3.f7997d.getClass();
        }
        c1004w.b();
    }

    @Override // J4.B.b
    public final void v(int i10, int i11) {
        F3.m.n(i10 >= 0 && i11 >= i10);
        int iO = getCurrentTimeline().o();
        int iMin = Math.min(i11, iO);
        if (i10 >= iO || i10 == iMin) {
            return;
        }
        o4 o4Var = (o4) this.f8856p.f8863a.f8806j;
        o4Var.getClass();
        Uf.E.a aVar = new Uf.E.a();
        Uf.E<o4.a> e10 = o4Var.f8902e;
        aVar.e(e10.subList(0, i10));
        aVar.e(e10.subList(iMin, e10.size()));
        o4 o4Var2 = new o4(aVar.g(), o4Var.f8903f);
        int iZ = Z();
        int i12 = iMin - i10;
        if (iZ >= i10) {
            iZ = iZ < iMin ? -1 : iZ - i12;
        }
        if (iZ == -1) {
            iZ = C3.d0.j(i10, 0, o4Var2.o() - 1);
            C1005x.g("Currently playing item is removed. Assumes item at " + iZ + " is the new current item");
        }
        m4 m4VarM = this.f8856p.f8863a.m(o4Var2, iZ);
        c cVar = this.f8856p;
        v0(new c(m4VarM, cVar.f8864b, cVar.f8865c, cVar.f8866d, cVar.f8867e, null), null, null);
        if (this.f8859s) {
            while (i10 < iMin && i10 < this.f8853m.f8872d.size()) {
                this.f8850i.e(this.f8853m.f8872d.get(i10).f10491a);
                i10++;
            }
        }
    }

    public final void v0(c cVar, Integer num, Integer num2) {
        u0(false, this.f8853m, false, cVar, num, num2);
    }

    @Override // J4.B.b
    public final void w() {
        this.f8850i.d().f10671a.skipToPrevious();
    }

    @Override // J4.B.b
    public final void x() {
        C1005x.g("Session doesn't support unmuting the player");
    }

    @Override // J4.B.b
    public final void y() {
        this.f8850i.d().f10671a.skipToNext();
    }

    @Override // J4.B.b
    public final void z(int i10) {
        int iJ = J() - 1;
        if (iJ >= Q().f86813b) {
            m4 m4VarC = this.f8856p.f8863a.c(iJ, d0());
            c cVar = this.f8856p;
            v0(new c(m4VarC, cVar.f8864b, cVar.f8865c, cVar.f8866d, cVar.f8867e, null), null, null);
        }
        this.f8850i.f10650a.f10659a.adjustVolume(-1, i10);
    }

    @Override // J4.B.b
    public final void seekTo(int i10, long j10) {
        t0(i10, j10);
    }

    @Override // J4.B.b
    public final void seekToDefaultPosition(int i10) {
        t0(i10, 0L);
    }

    /* JADX INFO: renamed from: J4.o1$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final m4 f8863a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final s4 f8864b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final z3.F.a f8865c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Uf.E<C1394f> f8866d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Bundle f8867e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final t4 f8868f;

        public c() {
            this.f8863a = m4.f8755H.l(o4.f8900g);
            this.f8864b = s4.f9000b;
            this.f8865c = z3.F.a.f86457b;
            this.f8866d = Uf.l0.f22820e;
            this.f8867e = Bundle.EMPTY;
            this.f8868f = null;
        }

        public c(m4 m4Var, s4 s4Var, z3.F.a aVar, Uf.E<C1394f> e10, Bundle bundle, t4 t4Var) {
            this.f8863a = m4Var;
            this.f8864b = s4Var;
            this.f8865c = aVar;
            this.f8866d = e10;
            this.f8867e = bundle == null ? Bundle.EMPTY : bundle;
            this.f8868f = t4Var;
        }
    }

    /* JADX INFO: renamed from: J4.o1$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K4.x.d f8869a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final K4.C f8870b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final K4.z f8871c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<K4.A.g> f8872d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final CharSequence f8873e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f8874f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f8875g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Bundle f8876h;

        public d() {
            this.f8869a = null;
            this.f8870b = null;
            this.f8871c = null;
            this.f8872d = Collections.EMPTY_LIST;
            this.f8873e = null;
            this.f8874f = 0;
            this.f8875g = 0;
            this.f8876h = Bundle.EMPTY;
        }

        public d(K4.x.d dVar, K4.C c10, K4.z zVar, List<K4.A.g> list, CharSequence charSequence, int i10, int i11, Bundle bundle) {
            this.f8869a = dVar;
            this.f8870b = c10;
            this.f8871c = zVar;
            list.getClass();
            this.f8872d = list;
            this.f8873e = charSequence;
            this.f8874f = i10;
            this.f8875g = i11;
            this.f8876h = bundle == null ? Bundle.EMPTY : bundle;
        }
    }

    @Override // J4.B.b
    public final void M(p509z3.P p8) {
    }
}
