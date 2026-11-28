package be;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.exoplayer2.C16311C;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.cast.C16717c0;
import com.google.android.gms.internal.cast.C16863s2;
import com.google.android.gms.internal.cast.HandlerC16861s0;
import ge.C18723D;
import ge.C18730K;
import ge.C18731a;
import ge.C18732b;
import ge.C18740j;
import ge.C18744n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import ke.AbstractC19925f;
import ke.C19920a;
import ke.C19922c;
import ne.C20856m;
import p296O2.C4315j;
import p452Ve.C7190F;
import p452Ve.C7202l;
import p582ce.C10306W;
import p750le.AbstractC20376p;
import p750le.InterfaceC20374n;

/* JADX INFO: renamed from: be.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"UseSparseArrays"})
public final class C9969Q extends AbstractC19925f {

    /* JADX INFO: renamed from: H */
    public static final C18732b f36485H = new C18732b("CastClient", null);

    /* JADX INFO: renamed from: I */
    public static final C19920a f36486I = new C19920a("Cast.API_CXLESS", new C9954B(), C18744n.f60349a);

    /* JADX INFO: renamed from: A */
    public C10015y f36487A;

    /* JADX INFO: renamed from: B */
    public final CastDevice f36488B;

    /* JADX INFO: renamed from: C */
    public final HashMap f36489C;

    /* JADX INFO: renamed from: D */
    public final HashMap f36490D;

    /* JADX INFO: renamed from: E */
    public final C10306W f36491E;

    /* JADX INFO: renamed from: F */
    public final List f36492F;

    /* JADX INFO: renamed from: G */
    public int f36493G;

    /* JADX INFO: renamed from: l */
    public final BinderC9968P f36494l;

    /* JADX INFO: renamed from: m */
    public HandlerC16861s0 f36495m;

    /* JADX INFO: renamed from: n */
    public boolean f36496n;

    /* JADX INFO: renamed from: o */
    public boolean f36497o;

    /* JADX INFO: renamed from: p */
    public C7202l f36498p;

    /* JADX INFO: renamed from: q */
    public C7202l f36499q;

    /* JADX INFO: renamed from: r */
    public final AtomicLong f36500r;

    /* JADX INFO: renamed from: s */
    public final Object f36501s;

    /* JADX INFO: renamed from: t */
    public final Object f36502t;

    /* JADX INFO: renamed from: u */
    public C9984d f36503u;

    /* JADX INFO: renamed from: v */
    public String f36504v;

    /* JADX INFO: renamed from: w */
    public double f36505w;

    /* JADX INFO: renamed from: x */
    public boolean f36506x;

    /* JADX INFO: renamed from: y */
    public int f36507y;

    /* JADX INFO: renamed from: z */
    public int f36508z;

    public C9969Q(Context context, C9986e.b bVar) {
        super(context, null, f36486I, bVar, AbstractC19925f.a.f64494c);
        this.f36494l = new BinderC9968P(this);
        this.f36501s = new Object();
        this.f36502t = new Object();
        this.f36492F = Collections.synchronizedList(new ArrayList());
        this.f36491E = bVar.f36547b;
        this.f36488B = bVar.f36546a;
        this.f36489C = new HashMap();
        this.f36490D = new HashMap();
        this.f36500r = new AtomicLong(0L);
        this.f36493G = 1;
        m14227n();
    }

    /* JADX INFO: renamed from: e */
    public final void m14218e(int i10) {
        synchronized (this.f36502t) {
            try {
                C7202l c7202l = this.f36499q;
                if (c7202l == null) {
                    return;
                }
                if (i10 == 0) {
                    c7202l.m9686b(new Status(0, null, null, null));
                } else {
                    c7202l.m9685a(C4315j.m6552g(new Status(i10, null, null, null)));
                }
                this.f36499q = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m14219f(int i10, long j10) {
        C7202l c7202l;
        HashMap map = this.f36489C;
        synchronized (map) {
            Long lValueOf = Long.valueOf(j10);
            c7202l = (C7202l) map.get(lValueOf);
            map.remove(lValueOf);
        }
        if (c7202l != null) {
            if (i10 == 0) {
                c7202l.m9686b(null);
            } else {
                c7202l.m9685a(C4315j.m6552g(new Status(i10, null, null, null)));
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final Handler m14220g() {
        if (this.f36495m == null) {
            this.f36495m = new HandlerC16861s0(this.f64489g);
        }
        return this.f36495m;
    }

    /* JADX INFO: renamed from: h */
    public final void m14221h() {
        f36485H.m24856a("removing all MessageReceivedCallbacks", new Object[0]);
        HashMap map = this.f36490D;
        synchronized (map) {
            map.clear();
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m14222i() {
        C20856m.m27429j("Not connected to device", m14223j());
    }

    /* JADX INFO: renamed from: j */
    public final boolean m14223j() {
        return this.f36493G == 3;
    }

    /* JADX INFO: renamed from: k */
    public final void m14224k(int i10) {
        synchronized (this.f36501s) {
            try {
                C7202l c7202l = this.f36498p;
                if (c7202l != null) {
                    c7202l.m9685a(C4315j.m6552g(new Status(i10, null, null, null)));
                }
                this.f36498p = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final C7190F m14225l(String str, String str2) {
        C18731a.m24852c(str);
        if (TextUtils.isEmpty(str2)) {
            throw new IllegalArgumentException("The message payload cannot be null or empty");
        }
        if (str2.length() > 524288) {
            f36485H.m24858c("Message send failed. Message exceeds maximum size", new Object[0]);
            throw new IllegalArgumentException("Message exceeds maximum size524288");
        }
        AbstractC20376p.a aVarM26842a = AbstractC20376p.m26842a();
        aVarM26842a.f66090a = new C9955C(this, str, str2);
        aVarM26842a.f66093d = 8405;
        return m26404d(1, aVarM26842a.m26843a());
    }

    /* JADX INFO: renamed from: m */
    public final C7190F m14226m(final String str, final C9986e.d dVar) {
        C18731a.m24852c(str);
        HashMap map = this.f36490D;
        synchronized (map) {
            map.put(str, dVar);
        }
        AbstractC20376p.a aVarM26842a = AbstractC20376p.m26842a();
        aVarM26842a.f66090a = new InterfaceC20374n() { // from class: be.J
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p750le.InterfaceC20374n
            public final void accept(Object obj, Object obj2) throws RemoteException {
                C7202l c7202l = (C7202l) obj2;
                C18730K c18730k = (C18730K) obj;
                C20856m.m27429j("Not active connection", this.f36470a.f36493G != 1);
                Context context = c18730k.f67607c;
                C19922c c19922cM20649a = C16863s2.m20649a();
                C18740j c18740j = (C18740j) c18730k.m27411z();
                Parcel parcelM20487s = c18740j.m20487s();
                String str2 = str;
                parcelM20487s.writeString(str2);
                C16717c0.m20495b(parcelM20487s, c19922cM20649a);
                c18740j.m20485M3(parcelM20487s, 12);
                C18740j c18740j2 = (C18740j) c18730k.m27411z();
                Parcel parcelM20487s2 = c18740j2.m20487s();
                parcelM20487s2.writeString(str2);
                C16717c0.m20495b(parcelM20487s2, c19922cM20649a);
                c18740j2.m20485M3(parcelM20487s2, 11);
                c7202l.m9686b(null);
            }
        };
        aVarM26842a.f66093d = 8413;
        return m26404d(1, aVarM26842a.m26843a());
    }

    /* JADX INFO: renamed from: n */
    public final void m14227n() {
        CastDevice castDevice = this.f36488B;
        if (castDevice.f54189j.m24841a(C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY)) {
            return;
        }
        C18723D c18723d = castDevice.f54189j;
        if (!c18723d.m24841a(4) || c18723d.m24841a(1)) {
            return;
        }
        "Chromecast Audio".equals(castDevice.f54185e);
    }
}
