package p038be;

import O2.j;
import Ve.F;
import Ve.l;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.exoplayer2.C;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.cast.C4369c0;
import com.google.android.gms.internal.cast.C4498s2;
import com.google.android.gms.internal.cast.HandlerC4496s0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import p060ce.W;
import p146ge.C4992a;
import p146ge.C4993b;
import p146ge.C5001j;
import p146ge.D;
import p146ge.K;
import p146ge.n;
import p227ke.a;
import p227ke.c;
import p227ke.f;
import p245le.AbstractC5411p;
import p245le.InterfaceC5409n;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"UseSparseArrays"})
public final class Q extends f {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final C4993b f35930H = new C4993b("CastClient", null);

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final a f35931I = new a("Cast.API_CXLESS", new B(), n.f58791a);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public C3135y f35932A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final CastDevice f35933B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final HashMap f35934C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final HashMap f35935D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final W f35936E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final List f35937F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public int f35938G;
    public final P l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public HandlerC4496s0 f35939m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f35940n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f35941o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public l f35942p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public l f35943q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final AtomicLong f35944r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Object f35945s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Object f35946t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public C3115d f35947u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f35948v;
    public double w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f35949x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f35950y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f35951z;

    public Q(Context context, C3116e.b bVar) {
        super(context, null, f35931I, bVar, f.a.f62878c);
        this.l = new P(this);
        this.f35945s = new Object();
        this.f35946t = new Object();
        this.f35937F = Collections.synchronizedList(new ArrayList());
        this.f35936E = bVar.f35989b;
        this.f35933B = bVar.f35988a;
        this.f35934C = new HashMap();
        this.f35935D = new HashMap();
        this.f35944r = new AtomicLong(0L);
        this.f35938G = 1;
        n();
    }

    public final void e(int i10) {
        synchronized (this.f35946t) {
            try {
                l lVar = this.f35943q;
                if (lVar == null) {
                    return;
                }
                if (i10 == 0) {
                    lVar.b(new Status(0, null, null, null));
                } else {
                    lVar.a(j.g(new Status(i10, null, null, null)));
                }
                this.f35943q = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void f(int i10, long j10) {
        l lVar;
        HashMap map = this.f35934C;
        synchronized (map) {
            Long lValueOf = Long.valueOf(j10);
            lVar = (l) map.get(lValueOf);
            map.remove(lValueOf);
        }
        if (lVar != null) {
            if (i10 == 0) {
                lVar.b(null);
            } else {
                lVar.a(j.g(new Status(i10, null, null, null)));
            }
        }
    }

    public final Handler g() {
        if (this.f35939m == null) {
            this.f35939m = new HandlerC4496s0(this.f62873g);
        }
        return this.f35939m;
    }

    public final void h() {
        f35930H.a("removing all MessageReceivedCallbacks", new Object[0]);
        HashMap map = this.f35935D;
        synchronized (map) {
            map.clear();
        }
    }

    public final void i() {
        C5538m.j("Not connected to device", j());
    }

    public final boolean j() {
        return this.f35938G == 3;
    }

    public final void k(int i10) {
        synchronized (this.f35945s) {
            try {
                l lVar = this.f35942p;
                if (lVar != null) {
                    lVar.a(j.g(new Status(i10, null, null, null)));
                }
                this.f35942p = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final F l(String str, String str2) {
        C4992a.c(str);
        if (TextUtils.isEmpty(str2)) {
            throw new IllegalArgumentException("The message payload cannot be null or empty");
        }
        if (str2.length() > 524288) {
            f35930H.c("Message send failed. Message exceeds maximum size", new Object[0]);
            throw new IllegalArgumentException("Message exceeds maximum size524288");
        }
        AbstractC5411p.a aVarA = AbstractC5411p.a();
        aVarA.f64446a = new C(this, str, str2);
        aVarA.f64449d = 8405;
        return d(1, aVarA.a());
    }

    public final F m(final String str, final C3116e.d dVar) {
        C4992a.c(str);
        HashMap map = this.f35935D;
        synchronized (map) {
            map.put(str, dVar);
        }
        AbstractC5411p.a aVarA = AbstractC5411p.a();
        aVarA.f64446a = new InterfaceC5409n() { // from class: be.J
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p245le.InterfaceC5409n
            public final void accept(Object obj, Object obj2) throws RemoteException {
                l lVar = (l) obj2;
                K k10 = (K) obj;
                C5538m.j("Not active connection", this.f35915a.f35938G != 1);
                Context context = k10.f65951c;
                c cVarA = C4498s2.a();
                C5001j c5001j = (C5001j) k10.z();
                Parcel parcelS = c5001j.s();
                String str2 = str;
                parcelS.writeString(str2);
                C4369c0.b(parcelS, cVarA);
                c5001j.M3(parcelS, 12);
                C5001j c5001j2 = (C5001j) k10.z();
                Parcel parcelS2 = c5001j2.s();
                parcelS2.writeString(str2);
                C4369c0.b(parcelS2, cVarA);
                c5001j2.M3(parcelS2, 11);
                lVar.b(null);
            }
        };
        aVarA.f64449d = 8413;
        return d(1, aVarA.a());
    }

    public final void n() {
        CastDevice castDevice = this.f35933B;
        if (castDevice.f52757j.a(C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY)) {
            return;
        }
        D d10 = castDevice.f52757j;
        if (!d10.a(4) || d10.a(1)) {
            return;
        }
        "Chromecast Audio".equals(castDevice.f52753e);
    }
}
