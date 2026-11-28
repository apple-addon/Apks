package p196J4;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.RemoteException;
import android.util.SparseBooleanArray;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import p025B3.C0231c;
import p047C3.C0519d0;
import p047C3.C0550x;
import p047C3.InterfaceC0524g;
import p047C3.RunnableC0488B;
import p047C3.RunnableC0516c;
import p047C3.RunnableC0518d;
import p047C3.RunnableC0520e;
import p112F3.C1255m;
import p122Fd.C1415b;
import p138G8.C1592m;
import p195J3.C2519q;
import p195J3.C2521r;
import p217K4.C3202A;
import p217K4.C3206E;
import p413Tf.C6477s;
import p413Tf.InterfaceC6476r;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;
import p533Zf.C8293m;
import p533Zf.InterfaceC8292l;
import p533Zf.InterfaceFutureC8297q;
import p987z3.AbstractC25712M;
import p987z3.C25703D;
import p987z3.C25704E;
import p987z3.C25715P;
import p987z3.C25716Q;
import p987z3.C25721W;
import p987z3.C25727f;
import p987z3.C25736o;
import p987z3.C25738q;
import p987z3.C25744w;
import p987z3.C25745x;
import p987z3.C25746y;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: J4.G2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C2572G2 {

    /* JADX INFO: renamed from: E */
    public static final C2799v4 f8162E = new C2799v4(1);

    /* JADX INFO: renamed from: F */
    public static final InterfaceC6476r<Integer> f8163F = C6477s.m8705a(new C2557D2());

    /* JADX INFO: renamed from: A */
    public boolean f8164A;

    /* JADX INFO: renamed from: B */
    public final C6809l0 f8165B;

    /* JADX INFO: renamed from: C */
    public final C6809l0 f8166C;

    /* JADX INFO: renamed from: D */
    public Bundle f8167D;

    /* JADX INFO: renamed from: a */
    public final Object f8168a = new Object();

    /* JADX INFO: renamed from: b */
    public final Uri f8169b;

    /* JADX INFO: renamed from: c */
    public final c f8170c;

    /* JADX INFO: renamed from: d */
    public final b f8171d;

    /* JADX INFO: renamed from: e */
    public final C2767q2.b f8172e;

    /* JADX INFO: renamed from: f */
    public final Context f8173f;

    /* JADX INFO: renamed from: g */
    public final BinderC2721i4 f8174g;

    /* JADX INFO: renamed from: h */
    public final C2672a3 f8175h;

    /* JADX INFO: renamed from: i */
    public final String f8176i;

    /* JADX INFO: renamed from: j */
    public final C2805w4 f8177j;

    /* JADX INFO: renamed from: k */
    public final C2767q2 f8178k;

    /* JADX INFO: renamed from: l */
    public final Handler f8179l;

    /* JADX INFO: renamed from: m */
    public final InterfaceC0524g f8180m;

    /* JADX INFO: renamed from: n */
    public final RunnableC2547B2 f8181n;

    /* JADX INFO: renamed from: o */
    public final Handler f8182o;

    /* JADX INFO: renamed from: p */
    public final boolean f8183p;

    /* JADX INFO: renamed from: q */
    public final boolean f8184q;

    /* JADX INFO: renamed from: r */
    public final C6809l0 f8185r;

    /* JADX INFO: renamed from: s */
    public C2745m4 f8186s;

    /* JADX INFO: renamed from: t */
    public C2751n4 f8187t;

    /* JADX INFO: renamed from: u */
    public final PendingIntent f8188u;

    /* JADX INFO: renamed from: v */
    public d f8189v;

    /* JADX INFO: renamed from: w */
    public AbstractServiceC2732k3.a f8190w;

    /* JADX INFO: renamed from: x */
    public ServiceC2750n3 f8191x;

    /* JADX INFO: renamed from: y */
    public boolean f8192y;

    /* JADX INFO: renamed from: z */
    public final long f8193z;

    /* JADX INFO: renamed from: J4.G2$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC8292l<Boolean> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C2767q2.e f8194a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f8195b;

        public a(C2767q2.e eVar, boolean z10) {
            this.f8194a = eVar;
            this.f8195b = z10;
        }

        @Override // p533Zf.InterfaceC8292l
        /* JADX INFO: renamed from: a */
        public final void mo4236a(Throwable th2) {
            C0550x.m1060e("Failed calling onPlayRequested", th2);
        }

        @Override // p533Zf.InterfaceC8292l
        public final void onSuccess(Boolean bool) {
            if (bool.booleanValue()) {
                C2572G2 c2572g2 = C2572G2.this;
                boolean z10 = c2572g2.f8187t.mo4110h(16) && c2572g2.f8187t.mo4100c() != null;
                boolean z11 = c2572g2.f8187t.mo4110h(31) || c2572g2.f8187t.mo4110h(20);
                C2767q2.e eVarM4235z = c2572g2.m4235z(this.f8194a);
                SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
                sparseBooleanArray.append(1, true);
                InterfaceC25705F.a aVar = new InterfaceC25705F.a(new C25738q(sparseBooleanArray));
                boolean z12 = this.f8195b;
                if (!z10 && z11) {
                    InterfaceFutureC8297q interfaceFutureC8297qM4596b = c2572g2.f8172e.m4596b(c2572g2.f8178k, eVarM4235z);
                    C1255m.m2207u(interfaceFutureC8297qM4596b, "Callback.onPlaybackResumption must return a non-null future");
                    interfaceFutureC8297qM4596b.mo8594o(new C8293m.a(interfaceFutureC8297qM4596b, new C2577H2(c2572g2, eVarM4235z, z12, aVar)), new ExecutorC2815y2(c2572g2));
                    return;
                }
                if (!z10) {
                    C0550x.m1062g("Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                }
                C0519d0.m960E(c2572g2.f8187t);
                if (z12) {
                    c2572g2.m4232w(eVarM4235z, aVar);
                }
            }
        }
    }

    /* JADX INFO: renamed from: J4.G2$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b extends Handler {

        /* JADX INFO: renamed from: a */
        public RunnableC2582I2 f8197a;

        public b(Looper looper) {
            super(looper);
        }
    }

    /* JADX INFO: renamed from: J4.G2$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c extends Handler {

        /* JADX INFO: renamed from: a */
        public boolean f8199a;

        /* JADX INFO: renamed from: b */
        public boolean f8200b;

        public c(Looper looper) {
            super(looper);
            this.f8199a = true;
            this.f8200b = true;
        }

        /* JADX INFO: renamed from: a */
        public final void m4237a(boolean z10, boolean z11) {
            boolean z12 = false;
            this.f8199a = this.f8199a && z10;
            if (this.f8200b && z11) {
                z12 = true;
            }
            this.f8200b = z12;
            if (hasMessages(1)) {
                return;
            }
            sendEmptyMessage(1);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            C2767q2.e eVar;
            int iM4607b;
            if (message.what != 1) {
                throw new IllegalStateException("Invalid message what=" + message.what);
            }
            C2572G2 c2572g2 = C2572G2.this;
            C2745m4 c2745m4M4513n = c2572g2.f8186s.m4513n(c2572g2.f8187t.m4526n0(), c2572g2.f8187t.m4524g(), c2572g2.f8186s.f8909k);
            c2572g2.f8186s = c2745m4M4513n;
            boolean z10 = this.f8199a;
            boolean z11 = this.f8200b;
            BinderC2721i4 binderC2721i4 = c2572g2.f8174g;
            C2745m4 c2745m4M4414S3 = binderC2721i4.m4414S3(c2745m4M4513n);
            C2728k<IBinder> c2728k = binderC2721i4.f8724h;
            AbstractC6765E<C2767q2.e> abstractC6765EM4464f = c2728k.m4464f();
            for (int i10 = 0; i10 < abstractC6765EM4464f.size(); i10++) {
                C2767q2.e eVar2 = abstractC6765EM4464f.get(i10);
                try {
                    C2769q4 c2769q4M4468j = c2728k.m4468j(eVar2);
                    if (c2769q4M4468j != null) {
                        iM4607b = c2769q4M4468j.m4607b();
                    } else if (!c2572g2.mo4224n(eVar2)) {
                        break;
                    } else {
                        iM4607b = 0;
                    }
                    C2745m4 c2745m4M4467i = c2728k.m4467i(eVar2);
                    if (c2745m4M4467i == null) {
                        c2728k.m4466h(eVar2);
                        InterfaceC25705F.a aVarM4488d = C2733k4.m4488d(c2728k.m4463e(eVar2), c2572g2.f8187t.mo4081L());
                        eVar = eVar2;
                        try {
                            C2767q2.d dVar = eVar.f9068d;
                            dVar.getClass();
                            try {
                                dVar.mo4454j(iM4607b, c2745m4M4467i == null ? c2745m4M4414S3 : c2745m4M4467i, aVarM4488d, z10, z11);
                            } catch (DeadObjectException unused) {
                                binderC2721i4.f8724h.m4473o(eVar);
                            } catch (RemoteException e10) {
                                e = e10;
                                C0550x.m1063h("Exception in " + eVar, e);
                            }
                        } catch (DeadObjectException unused2) {
                            eVar = eVar;
                        } catch (RemoteException e11) {
                            e = e11;
                            eVar = eVar;
                        }
                    }
                } catch (DeadObjectException unused3) {
                    eVar = eVar2;
                } catch (RemoteException e12) {
                    e = e12;
                    eVar = eVar2;
                }
            }
            this.f8199a = true;
            this.f8200b = true;
        }
    }

    /* JADX INFO: renamed from: J4.G2$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d implements InterfaceC25705F.c {

        /* JADX INFO: renamed from: a */
        public final WeakReference<C2572G2> f8202a;

        /* JADX INFO: renamed from: b */
        public final WeakReference<C2751n4> f8203b;

        public d(C2572G2 c2572g2, C2751n4 c2751n4) {
            this.f8202a = new WeakReference<>(c2572g2);
            this.f8203b = new WeakReference<>(c2751n4);
        }

        /* JADX INFO: renamed from: i */
        public final C2572G2 m4238i() {
            return this.f8202a.get();
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onAudioAttributesChanged(C25727f c25727f) {
            C2572G2 c2572g2M4238i = m4238i();
            if (c2572g2M4238i == null) {
                return;
            }
            c2572g2M4238i.m4212B();
            if (this.f8203b.get() == null) {
                return;
            }
            c2572g2M4238i.f8186s = c2572g2M4238i.f8186s.m4500a(c25727f);
            c2572g2M4238i.f8170c.m4237a(true, true);
            try {
                C2672a3 c2672a3 = C2672a3.this;
                if (c2672a3.f8482f.f8187t.mo4086Q().f88743a == 0) {
                    c2672a3.f8488l.f10591a.f10599a.setPlaybackToLocal(c25727f.m32130c());
                }
            } catch (RemoteException e10) {
                C0550x.m1060e("Exception in using media1 API", e10);
            }
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onAudioSessionIdChanged(int i10) {
            C2572G2 c2572g2M4238i = m4238i();
            if (c2572g2M4238i == null) {
                return;
            }
            c2572g2M4238i.m4212B();
            if (this.f8203b.get() == null) {
                return;
            }
            C2745m4 c2745m4 = c2572g2M4238i.f8186s;
            AbstractC25712M abstractC25712M = c2745m4.f8908j;
            boolean zM32091p = abstractC25712M.m32091p();
            C2793u4 c2793u4 = c2745m4.f8901c;
            C1255m.m2211y(zM32091p || c2793u4.f9160a.f88389b < abstractC25712M.mo3618o());
            c2572g2M4238i.f8186s = new C2745m4(c2745m4.f8899a, c2745m4.f8900b, c2793u4, c2745m4.f8902d, c2745m4.f8903e, c2745m4.f8904f, c2745m4.f8905g, c2745m4.f8906h, c2745m4.f8907i, c2745m4.f8910l, abstractC25712M, c2745m4.f8909k, c2745m4.f8911m, c2745m4.f8912n, c2745m4.f8913o, c2745m4.f8915q, i10, c2745m4.f8916r, c2745m4.f8917s, c2745m4.f8918t, c2745m4.f8919u, c2745m4.f8920v, c2745m4.f8921w, c2745m4.f8924z, c2745m4.f8892A, c2745m4.f8922x, c2745m4.f8923y, c2745m4.f8893B, c2745m4.f8894C, c2745m4.f8895D, c2745m4.f8896E, c2745m4.f8897F, c2745m4.f8898G);
            c2572g2M4238i.f8170c.m4237a(true, true);
            try {
                c2572g2M4238i.f8175h.f8484h.getClass();
            } catch (RemoteException e10) {
                C0550x.m1060e("Exception in using media1 API", e10);
            }
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onAvailableCommandsChanged(InterfaceC25705F.a aVar) {
            C2572G2 c2572g2M4238i = m4238i();
            if (c2572g2M4238i == null) {
                return;
            }
            c2572g2M4238i.m4212B();
            if (this.f8203b.get() == null) {
                return;
            }
            c2572g2M4238i.m4222l(aVar);
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onCues(C0231c c0231c) {
            C2572G2 c2572g2M4238i = m4238i();
            if (c2572g2M4238i == null) {
                return;
            }
            c2572g2M4238i.m4212B();
            if (this.f8203b.get() == null) {
                return;
            }
            C2745m4 c2745m4 = c2572g2M4238i.f8186s;
            C25703D c25703d = c2745m4.f8899a;
            AbstractC25712M abstractC25712M = c2745m4.f8908j;
            boolean zM32091p = abstractC25712M.m32091p();
            C2793u4 c2793u4 = c2745m4.f8901c;
            C1255m.m2211y(zM32091p || c2793u4.f9160a.f88389b < abstractC25712M.mo3618o());
            c2572g2M4238i.f8186s = new C2745m4(c25703d, c2745m4.f8900b, c2793u4, c2745m4.f8902d, c2745m4.f8903e, c2745m4.f8904f, c2745m4.f8905g, c2745m4.f8906h, c2745m4.f8907i, c2745m4.f8910l, abstractC25712M, c2745m4.f8909k, c2745m4.f8911m, c2745m4.f8912n, c2745m4.f8913o, c2745m4.f8915q, c2745m4.f8914p, c0231c, c2745m4.f8917s, c2745m4.f8918t, c2745m4.f8919u, c2745m4.f8920v, c2745m4.f8921w, c2745m4.f8924z, c2745m4.f8892A, c2745m4.f8922x, c2745m4.f8923y, c2745m4.f8893B, c2745m4.f8894C, c2745m4.f8895D, c2745m4.f8896E, c2745m4.f8897F, c2745m4.f8898G);
            c2572g2M4238i.f8170c.m4237a(true, true);
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onDeviceInfoChanged(C25736o c25736o) {
            C2572G2 c2572g2M4238i = m4238i();
            if (c2572g2M4238i == null) {
                return;
            }
            c2572g2M4238i.m4212B();
            if (this.f8203b.get() == null) {
                return;
            }
            C2745m4 c2745m4 = c2572g2M4238i.f8186s;
            AbstractC25712M abstractC25712M = c2745m4.f8908j;
            boolean zM32091p = abstractC25712M.m32091p();
            C2793u4 c2793u4 = c2745m4.f8901c;
            C1255m.m2211y(zM32091p || c2793u4.f9160a.f88389b < abstractC25712M.mo3618o());
            c2572g2M4238i.f8186s = new C2745m4(c2745m4.f8899a, c2745m4.f8900b, c2793u4, c2745m4.f8902d, c2745m4.f8903e, c2745m4.f8904f, c2745m4.f8905g, c2745m4.f8906h, c2745m4.f8907i, c2745m4.f8910l, abstractC25712M, c2745m4.f8909k, c2745m4.f8911m, c2745m4.f8912n, c2745m4.f8913o, c2745m4.f8915q, c2745m4.f8914p, c2745m4.f8916r, c25736o, c2745m4.f8918t, c2745m4.f8919u, c2745m4.f8920v, c2745m4.f8921w, c2745m4.f8924z, c2745m4.f8892A, c2745m4.f8922x, c2745m4.f8923y, c2745m4.f8893B, c2745m4.f8894C, c2745m4.f8895D, c2745m4.f8896E, c2745m4.f8897F, c2745m4.f8898G);
            c2572g2M4238i.f8170c.m4237a(true, true);
            try {
                c2572g2M4238i.f8175h.f8484h.m4300l();
            } catch (RemoteException e10) {
                C0550x.m1060e("Exception in using media1 API", e10);
            }
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onDeviceVolumeChanged(int i10, boolean z10) {
            C2572G2 c2572g2M4238i = m4238i();
            if (c2572g2M4238i == null) {
                return;
            }
            c2572g2M4238i.m4212B();
            if (this.f8203b.get() == null) {
                return;
            }
            c2572g2M4238i.f8186s = c2572g2M4238i.f8186s.m4502c(i10, z10);
            c2572g2M4238i.f8170c.m4237a(true, true);
            try {
                C2702f3 c2702f3 = C2672a3.this.f8491o;
                if (c2702f3 != null) {
                    if (z10) {
                        i10 = 0;
                    }
                    c2702f3.f10653d = i10;
                    if (c2702f3.f10654e == null) {
                        int i11 = c2702f3.f10653d;
                        c2702f3.f10654e = new C3206E(c2702f3, c2702f3.f10650a, c2702f3.f10651b, i11, c2702f3.f10652c, 0);
                    }
                    c2702f3.f10654e.setCurrentVolume(i10);
                }
            } catch (RemoteException e10) {
                C0550x.m1060e("Exception in using media1 API", e10);
            }
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onIsLoadingChanged(boolean z10) {
            C2572G2 c2572g2M4238i = m4238i();
            if (c2572g2M4238i == null) {
                return;
            }
            c2572g2M4238i.m4212B();
            if (this.f8203b.get() == null) {
                return;
            }
            C2745m4 c2745m4 = c2572g2M4238i.f8186s;
            AbstractC25712M abstractC25712M = c2745m4.f8908j;
            boolean zM32091p = abstractC25712M.m32091p();
            C2793u4 c2793u4 = c2745m4.f8901c;
            C1255m.m2211y(zM32091p || c2793u4.f9160a.f88389b < abstractC25712M.mo3618o());
            c2572g2M4238i.f8186s = new C2745m4(c2745m4.f8899a, c2745m4.f8900b, c2793u4, c2745m4.f8902d, c2745m4.f8903e, c2745m4.f8904f, c2745m4.f8905g, c2745m4.f8906h, c2745m4.f8907i, c2745m4.f8910l, abstractC25712M, c2745m4.f8909k, c2745m4.f8911m, c2745m4.f8912n, c2745m4.f8913o, c2745m4.f8915q, c2745m4.f8914p, c2745m4.f8916r, c2745m4.f8917s, c2745m4.f8918t, c2745m4.f8919u, c2745m4.f8920v, c2745m4.f8921w, c2745m4.f8924z, c2745m4.f8892A, c2745m4.f8922x, z10, c2745m4.f8893B, c2745m4.f8894C, c2745m4.f8895D, c2745m4.f8896E, c2745m4.f8897F, c2745m4.f8898G);
            c2572g2M4238i.f8170c.m4237a(true, true);
            try {
                c2572g2M4238i.f8175h.f8484h.getClass();
            } catch (RemoteException e10) {
                C0550x.m1060e("Exception in using media1 API", e10);
            }
            c2572g2M4238i.m4211A();
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onIsPlayingChanged(boolean z10) {
            C2572G2 c2572g2M4238i = m4238i();
            if (c2572g2M4238i == null) {
                return;
            }
            c2572g2M4238i.m4212B();
            if (this.f8203b.get() == null) {
                return;
            }
            C2745m4 c2745m4 = c2572g2M4238i.f8186s;
            AbstractC25712M abstractC25712M = c2745m4.f8908j;
            boolean zM32091p = abstractC25712M.m32091p();
            C2793u4 c2793u4 = c2745m4.f8901c;
            C1255m.m2211y(zM32091p || c2793u4.f9160a.f88389b < abstractC25712M.mo3618o());
            c2572g2M4238i.f8186s = new C2745m4(c2745m4.f8899a, c2745m4.f8900b, c2793u4, c2745m4.f8902d, c2745m4.f8903e, c2745m4.f8904f, c2745m4.f8905g, c2745m4.f8906h, c2745m4.f8907i, c2745m4.f8910l, abstractC25712M, c2745m4.f8909k, c2745m4.f8911m, c2745m4.f8912n, c2745m4.f8913o, c2745m4.f8915q, c2745m4.f8914p, c2745m4.f8916r, c2745m4.f8917s, c2745m4.f8918t, c2745m4.f8919u, c2745m4.f8920v, c2745m4.f8921w, c2745m4.f8924z, c2745m4.f8892A, z10, c2745m4.f8923y, c2745m4.f8893B, c2745m4.f8894C, c2745m4.f8895D, c2745m4.f8896E, c2745m4.f8897F, c2745m4.f8898G);
            c2572g2M4238i.f8170c.m4237a(true, true);
            try {
                C2672a3.d dVar = c2572g2M4238i.f8175h.f8484h;
                dVar.m4308t();
                C2672a3 c2672a3 = C2672a3.this;
                c2672a3.m4267N(c2672a3.f8482f.f8187t);
            } catch (RemoteException e10) {
                C0550x.m1060e("Exception in using media1 API", e10);
            }
            c2572g2M4238i.m4211A();
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onMaxSeekToPreviousPositionChanged(long j10) {
            C2572G2 c2572g2M4238i = m4238i();
            if (c2572g2M4238i == null) {
                return;
            }
            c2572g2M4238i.m4212B();
            if (this.f8203b.get() == null) {
                return;
            }
            C2745m4 c2745m4 = c2572g2M4238i.f8186s;
            AbstractC25712M abstractC25712M = c2745m4.f8908j;
            boolean zM32091p = abstractC25712M.m32091p();
            C2793u4 c2793u4 = c2745m4.f8901c;
            C1255m.m2211y(zM32091p || c2793u4.f9160a.f88389b < abstractC25712M.mo3618o());
            c2572g2M4238i.f8186s = new C2745m4(c2745m4.f8899a, c2745m4.f8900b, c2793u4, c2745m4.f8902d, c2745m4.f8903e, c2745m4.f8904f, c2745m4.f8905g, c2745m4.f8906h, c2745m4.f8907i, c2745m4.f8910l, abstractC25712M, c2745m4.f8909k, c2745m4.f8911m, c2745m4.f8912n, c2745m4.f8913o, c2745m4.f8915q, c2745m4.f8914p, c2745m4.f8916r, c2745m4.f8917s, c2745m4.f8918t, c2745m4.f8919u, c2745m4.f8920v, c2745m4.f8921w, c2745m4.f8924z, c2745m4.f8892A, c2745m4.f8922x, c2745m4.f8923y, c2745m4.f8893B, c2745m4.f8894C, c2745m4.f8895D, j10, c2745m4.f8897F, c2745m4.f8898G);
            c2572g2M4238i.f8170c.m4237a(true, true);
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onMediaItemTransition(C25744w c25744w, int i10) {
            C2572G2 c2572g2M4238i = m4238i();
            if (c2572g2M4238i == null) {
                return;
            }
            c2572g2M4238i.m4212B();
            if (this.f8203b.get() == null) {
                return;
            }
            C2745m4 c2745m4 = c2572g2M4238i.f8186s;
            AbstractC25712M abstractC25712M = c2745m4.f8908j;
            boolean zM32091p = abstractC25712M.m32091p();
            C2793u4 c2793u4 = c2745m4.f8901c;
            C1255m.m2211y(zM32091p || c2793u4.f9160a.f88389b < abstractC25712M.mo3618o());
            c2572g2M4238i.f8186s = new C2745m4(c2745m4.f8899a, i10, c2793u4, c2745m4.f8902d, c2745m4.f8903e, c2745m4.f8904f, c2745m4.f8905g, c2745m4.f8906h, c2745m4.f8907i, c2745m4.f8910l, abstractC25712M, c2745m4.f8909k, c2745m4.f8911m, c2745m4.f8912n, c2745m4.f8913o, c2745m4.f8915q, c2745m4.f8914p, c2745m4.f8916r, c2745m4.f8917s, c2745m4.f8918t, c2745m4.f8919u, c2745m4.f8920v, c2745m4.f8921w, c2745m4.f8924z, c2745m4.f8892A, c2745m4.f8922x, c2745m4.f8923y, c2745m4.f8893B, c2745m4.f8894C, c2745m4.f8895D, c2745m4.f8896E, c2745m4.f8897F, c2745m4.f8898G);
            c2572g2M4238i.f8170c.m4237a(true, true);
            try {
                c2572g2M4238i.f8175h.f8484h.m4301m(c25744w);
            } catch (RemoteException e10) {
                C0550x.m1060e("Exception in using media1 API", e10);
            }
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onMediaMetadataChanged(C25746y c25746y) {
            C2572G2 c2572g2M4238i = m4238i();
            if (c2572g2M4238i == null) {
                return;
            }
            c2572g2M4238i.m4212B();
            if (this.f8203b.get() == null) {
                return;
            }
            C2745m4 c2745m4 = c2572g2M4238i.f8186s;
            AbstractC25712M abstractC25712M = c2745m4.f8908j;
            boolean zM32091p = abstractC25712M.m32091p();
            C2793u4 c2793u4 = c2745m4.f8901c;
            C1255m.m2211y(zM32091p || c2793u4.f9160a.f88389b < abstractC25712M.mo3618o());
            c2572g2M4238i.f8186s = new C2745m4(c2745m4.f8899a, c2745m4.f8900b, c2793u4, c2745m4.f8902d, c2745m4.f8903e, c2745m4.f8904f, c2745m4.f8905g, c2745m4.f8906h, c2745m4.f8907i, c2745m4.f8910l, abstractC25712M, c2745m4.f8909k, c2745m4.f8911m, c2745m4.f8912n, c2745m4.f8913o, c2745m4.f8915q, c2745m4.f8914p, c2745m4.f8916r, c2745m4.f8917s, c2745m4.f8918t, c2745m4.f8919u, c2745m4.f8920v, c2745m4.f8921w, c2745m4.f8924z, c2745m4.f8892A, c2745m4.f8922x, c2745m4.f8923y, c25746y, c2745m4.f8894C, c2745m4.f8895D, c2745m4.f8896E, c2745m4.f8897F, c2745m4.f8898G);
            c2572g2M4238i.f8170c.m4237a(true, true);
            try {
                c2572g2M4238i.f8175h.f8484h.m4302n();
            } catch (RemoteException e10) {
                C0550x.m1060e("Exception in using media1 API", e10);
            }
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onPlayWhenReadyChanged(boolean z10, int i10) {
            C2572G2 c2572g2M4238i = m4238i();
            if (c2572g2M4238i == null) {
                return;
            }
            c2572g2M4238i.m4212B();
            if (this.f8203b.get() == null) {
                return;
            }
            C2745m4 c2745m4 = c2572g2M4238i.f8186s;
            c2572g2M4238i.f8186s = c2745m4.m4503d(i10, c2745m4.f8924z, z10);
            c2572g2M4238i.f8170c.m4237a(true, true);
            try {
                C2672a3.d dVar = c2572g2M4238i.f8175h.f8484h;
                dVar.m4308t();
                C2672a3 c2672a3 = C2672a3.this;
                c2672a3.m4267N(c2672a3.f8482f.f8187t);
            } catch (RemoteException e10) {
                C0550x.m1060e("Exception in using media1 API", e10);
            }
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onPlaybackParametersChanged(C25704E c25704e) {
            C2572G2 c2572g2M4238i = m4238i();
            if (c2572g2M4238i == null) {
                return;
            }
            c2572g2M4238i.m4212B();
            if (this.f8203b.get() == null) {
                return;
            }
            c2572g2M4238i.f8186s = c2572g2M4238i.f8186s.m4504e(c25704e);
            c2572g2M4238i.f8170c.m4237a(true, true);
            try {
                C2672a3.d dVar = c2572g2M4238i.f8175h.f8484h;
                dVar.m4308t();
                C2672a3 c2672a3 = C2672a3.this;
                c2672a3.m4267N(c2672a3.f8482f.f8187t);
            } catch (RemoteException e10) {
                C0550x.m1060e("Exception in using media1 API", e10);
            }
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onPlaybackStateChanged(int i10) {
            C2572G2 c2572g2M4238i = m4238i();
            if (c2572g2M4238i == null) {
                return;
            }
            c2572g2M4238i.m4212B();
            C2751n4 c2751n4 = this.f8203b.get();
            if (c2751n4 == null) {
                return;
            }
            c2572g2M4238i.f8186s = c2572g2M4238i.f8186s.m4505f(i10, c2751n4.mo4096a());
            c2572g2M4238i.f8170c.m4237a(true, true);
            try {
                C2672a3.d dVar = c2572g2M4238i.f8175h.f8484h;
                c2751n4.mo4096a();
                dVar.m4308t();
                C2672a3 c2672a3 = C2672a3.this;
                c2672a3.m4267N(c2672a3.f8482f.f8187t);
            } catch (RemoteException e10) {
                C0550x.m1060e("Exception in using media1 API", e10);
            }
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onPlaybackSuppressionReasonChanged(int i10) {
            C2572G2 c2572g2M4238i = m4238i();
            if (c2572g2M4238i == null) {
                return;
            }
            c2572g2M4238i.m4212B();
            if (this.f8203b.get() == null) {
                return;
            }
            C2745m4 c2745m4 = c2572g2M4238i.f8186s;
            c2572g2M4238i.f8186s = c2745m4.m4503d(c2745m4.f8921w, i10, c2745m4.f8920v);
            c2572g2M4238i.f8170c.m4237a(true, true);
            try {
                C2672a3.d dVar = c2572g2M4238i.f8175h.f8484h;
                dVar.m4308t();
                C2672a3 c2672a3 = C2672a3.this;
                c2672a3.m4267N(c2672a3.f8482f.f8187t);
            } catch (RemoteException e10) {
                C0550x.m1060e("Exception in using media1 API", e10);
            }
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onPlayerError(C25703D c25703d) {
            C2572G2 c2572g2M4238i = m4238i();
            if (c2572g2M4238i == null) {
                return;
            }
            c2572g2M4238i.m4212B();
            if (this.f8203b.get() == null) {
                return;
            }
            C2745m4 c2745m4 = c2572g2M4238i.f8186s;
            AbstractC25712M abstractC25712M = c2745m4.f8908j;
            boolean zM32091p = abstractC25712M.m32091p();
            C2793u4 c2793u4 = c2745m4.f8901c;
            C1255m.m2211y(zM32091p || c2793u4.f9160a.f88389b < abstractC25712M.mo3618o());
            c2572g2M4238i.f8186s = new C2745m4(c25703d, c2745m4.f8900b, c2793u4, c2745m4.f8902d, c2745m4.f8903e, c2745m4.f8904f, c2745m4.f8905g, c2745m4.f8906h, c2745m4.f8907i, c2745m4.f8910l, abstractC25712M, c2745m4.f8909k, c2745m4.f8911m, c2745m4.f8912n, c2745m4.f8913o, c2745m4.f8915q, c2745m4.f8914p, c2745m4.f8916r, c2745m4.f8917s, c2745m4.f8918t, c2745m4.f8919u, c2745m4.f8920v, c2745m4.f8921w, c2745m4.f8924z, c2745m4.f8892A, c2745m4.f8922x, c2745m4.f8923y, c2745m4.f8893B, c2745m4.f8894C, c2745m4.f8895D, c2745m4.f8896E, c2745m4.f8897F, c2745m4.f8898G);
            c2572g2M4238i.f8170c.m4237a(true, true);
            try {
                C2672a3.d dVar = c2572g2M4238i.f8175h.f8484h;
                dVar.m4308t();
                C2672a3 c2672a3 = C2672a3.this;
                c2672a3.m4267N(c2672a3.f8482f.f8187t);
            } catch (RemoteException e10) {
                C0550x.m1060e("Exception in using media1 API", e10);
            }
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onPlaylistMetadataChanged(C25746y c25746y) {
            C2572G2 c2572g2M4238i = m4238i();
            if (c2572g2M4238i == null) {
                return;
            }
            c2572g2M4238i.m4212B();
            c2572g2M4238i.f8186s = c2572g2M4238i.f8186s.m4506g(c25746y);
            c2572g2M4238i.f8170c.m4237a(true, true);
            try {
                c2572g2M4238i.f8175h.f8484h.m4304p(c25746y);
            } catch (RemoteException e10) {
                C0550x.m1060e("Exception in using media1 API", e10);
            }
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onPositionDiscontinuity(InterfaceC25705F.d dVar, InterfaceC25705F.d dVar2, int i10) {
            C2572G2 c2572g2M4238i = m4238i();
            if (c2572g2M4238i == null) {
                return;
            }
            c2572g2M4238i.m4212B();
            if (this.f8203b.get() == null) {
                return;
            }
            c2572g2M4238i.f8186s = c2572g2M4238i.f8186s.m4507h(dVar, dVar2, i10);
            c2572g2M4238i.f8170c.m4237a(true, true);
            try {
                C2672a3.d dVar3 = c2572g2M4238i.f8175h.f8484h;
                dVar3.m4308t();
                C2672a3 c2672a3 = C2672a3.this;
                c2672a3.m4267N(c2672a3.f8482f.f8187t);
            } catch (RemoteException e10) {
                C0550x.m1060e("Exception in using media1 API", e10);
            }
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onRenderedFirstFrame() {
            C2572G2 c2572g2M4238i = m4238i();
            if (c2572g2M4238i == null) {
                return;
            }
            c2572g2M4238i.m4212B();
            C2728k<IBinder> c2728k = c2572g2M4238i.f8174g.f8724h;
            AbstractC6765E<C2767q2.e> abstractC6765EM4464f = c2728k.m4464f();
            for (int i10 = 0; i10 < abstractC6765EM4464f.size(); i10++) {
                C2767q2.e eVar = abstractC6765EM4464f.get(i10);
                c2728k.m4466h(eVar);
                c2572g2M4238i.m4216f(eVar, new C1592m());
            }
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onRepeatModeChanged(int i10) {
            C2572G2 c2572g2M4238i = m4238i();
            if (c2572g2M4238i == null) {
                return;
            }
            c2572g2M4238i.m4212B();
            if (this.f8203b.get() == null) {
                return;
            }
            c2572g2M4238i.f8186s = c2572g2M4238i.f8186s.m4508i(i10);
            c2572g2M4238i.f8170c.m4237a(true, true);
            try {
                c2572g2M4238i.f8175h.f8484h.m4305q(i10);
            } catch (RemoteException e10) {
                C0550x.m1060e("Exception in using media1 API", e10);
            }
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onSeekBackIncrementChanged(long j10) {
            C2572G2 c2572g2M4238i = m4238i();
            if (c2572g2M4238i == null) {
                return;
            }
            c2572g2M4238i.m4212B();
            if (this.f8203b.get() == null) {
                return;
            }
            C2745m4 c2745m4 = c2572g2M4238i.f8186s;
            AbstractC25712M abstractC25712M = c2745m4.f8908j;
            boolean zM32091p = abstractC25712M.m32091p();
            C2793u4 c2793u4 = c2745m4.f8901c;
            C1255m.m2211y(zM32091p || c2793u4.f9160a.f88389b < abstractC25712M.mo3618o());
            c2572g2M4238i.f8186s = new C2745m4(c2745m4.f8899a, c2745m4.f8900b, c2793u4, c2745m4.f8902d, c2745m4.f8903e, c2745m4.f8904f, c2745m4.f8905g, c2745m4.f8906h, c2745m4.f8907i, c2745m4.f8910l, abstractC25712M, c2745m4.f8909k, c2745m4.f8911m, c2745m4.f8912n, c2745m4.f8913o, c2745m4.f8915q, c2745m4.f8914p, c2745m4.f8916r, c2745m4.f8917s, c2745m4.f8918t, c2745m4.f8919u, c2745m4.f8920v, c2745m4.f8921w, c2745m4.f8924z, c2745m4.f8892A, c2745m4.f8922x, c2745m4.f8923y, c2745m4.f8893B, j10, c2745m4.f8895D, c2745m4.f8896E, c2745m4.f8897F, c2745m4.f8898G);
            c2572g2M4238i.f8170c.m4237a(true, true);
            try {
                c2572g2M4238i.f8175h.f8484h.getClass();
            } catch (RemoteException e10) {
                C0550x.m1060e("Exception in using media1 API", e10);
            }
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onSeekForwardIncrementChanged(long j10) {
            C2572G2 c2572g2M4238i = m4238i();
            if (c2572g2M4238i == null) {
                return;
            }
            c2572g2M4238i.m4212B();
            if (this.f8203b.get() == null) {
                return;
            }
            C2745m4 c2745m4 = c2572g2M4238i.f8186s;
            AbstractC25712M abstractC25712M = c2745m4.f8908j;
            boolean zM32091p = abstractC25712M.m32091p();
            C2793u4 c2793u4 = c2745m4.f8901c;
            C1255m.m2211y(zM32091p || c2793u4.f9160a.f88389b < abstractC25712M.mo3618o());
            c2572g2M4238i.f8186s = new C2745m4(c2745m4.f8899a, c2745m4.f8900b, c2793u4, c2745m4.f8902d, c2745m4.f8903e, c2745m4.f8904f, c2745m4.f8905g, c2745m4.f8906h, c2745m4.f8907i, c2745m4.f8910l, abstractC25712M, c2745m4.f8909k, c2745m4.f8911m, c2745m4.f8912n, c2745m4.f8913o, c2745m4.f8915q, c2745m4.f8914p, c2745m4.f8916r, c2745m4.f8917s, c2745m4.f8918t, c2745m4.f8919u, c2745m4.f8920v, c2745m4.f8921w, c2745m4.f8924z, c2745m4.f8892A, c2745m4.f8922x, c2745m4.f8923y, c2745m4.f8893B, c2745m4.f8894C, j10, c2745m4.f8896E, c2745m4.f8897F, c2745m4.f8898G);
            c2572g2M4238i.f8170c.m4237a(true, true);
            try {
                c2572g2M4238i.f8175h.f8484h.getClass();
            } catch (RemoteException e10) {
                C0550x.m1060e("Exception in using media1 API", e10);
            }
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onShuffleModeEnabledChanged(boolean z10) {
            C2572G2 c2572g2M4238i = m4238i();
            if (c2572g2M4238i == null) {
                return;
            }
            c2572g2M4238i.m4212B();
            if (this.f8203b.get() == null) {
                return;
            }
            c2572g2M4238i.f8186s = c2572g2M4238i.f8186s.m4510k(z10);
            c2572g2M4238i.f8170c.m4237a(true, true);
            try {
                c2572g2M4238i.f8175h.f8484h.m4306r(z10);
            } catch (RemoteException e10) {
                C0550x.m1060e("Exception in using media1 API", e10);
            }
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onSurfaceSizeChanged(final int i10, final int i11) {
            C2572G2 c2572g2M4238i = m4238i();
            if (c2572g2M4238i == null) {
                return;
            }
            c2572g2M4238i.m4212B();
            if (this.f8203b.get() == null) {
                return;
            }
            c2572g2M4238i.m4217g(new e() { // from class: J4.J2
                @Override // p196J4.C2572G2.e
                /* JADX INFO: renamed from: c */
                public final void mo2433c(C2767q2.d dVar, int i12) throws RemoteException {
                    dVar.mo4457y(i12, i10, i11);
                }
            });
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onTimelineChanged(AbstractC25712M abstractC25712M, int i10) {
            C2572G2 c2572g2M4238i = m4238i();
            if (c2572g2M4238i == null) {
                return;
            }
            c2572g2M4238i.m4212B();
            C2751n4 c2751n4 = this.f8203b.get();
            if (c2751n4 == null) {
                return;
            }
            c2572g2M4238i.f8186s = c2572g2M4238i.f8186s.m4513n(abstractC25712M, c2751n4.m4524g(), i10);
            c2572g2M4238i.f8170c.m4237a(false, true);
            try {
                c2572g2M4238i.f8175h.f8484h.m4307s(abstractC25712M);
            } catch (RemoteException e10) {
                C0550x.m1060e("Exception in using media1 API", e10);
            }
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onTrackSelectionParametersChanged(C25715P c25715p) {
            C2572G2 c2572g2M4238i = m4238i();
            if (c2572g2M4238i == null) {
                return;
            }
            c2572g2M4238i.m4212B();
            if (this.f8203b.get() == null) {
                return;
            }
            c2572g2M4238i.f8186s = c2572g2M4238i.f8186s.m4514o(c25715p);
            c2572g2M4238i.f8170c.m4237a(true, true);
            c2572g2M4238i.m4217g(new C2519q());
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onTracksChanged(C25716Q c25716q) {
            C2572G2 c2572g2M4238i = m4238i();
            if (c2572g2M4238i == null) {
                return;
            }
            c2572g2M4238i.m4212B();
            if (this.f8203b.get() == null) {
                return;
            }
            c2572g2M4238i.f8186s = c2572g2M4238i.f8186s.m4501b(c25716q);
            c2572g2M4238i.f8170c.m4237a(true, false);
            c2572g2M4238i.m4217g(new C2521r());
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onVideoSizeChanged(C25721W c25721w) {
            C2572G2 c2572g2M4238i = m4238i();
            if (c2572g2M4238i == null) {
                return;
            }
            c2572g2M4238i.m4212B();
            C2745m4 c2745m4 = c2572g2M4238i.f8186s;
            AbstractC25712M abstractC25712M = c2745m4.f8908j;
            boolean zM32091p = abstractC25712M.m32091p();
            C2793u4 c2793u4 = c2745m4.f8901c;
            C1255m.m2211y(zM32091p || c2793u4.f9160a.f88389b < abstractC25712M.mo3618o());
            c2572g2M4238i.f8186s = new C2745m4(c2745m4.f8899a, c2745m4.f8900b, c2793u4, c2745m4.f8902d, c2745m4.f8903e, c2745m4.f8904f, c2745m4.f8905g, c2745m4.f8906h, c2745m4.f8907i, c25721w, abstractC25712M, c2745m4.f8909k, c2745m4.f8911m, c2745m4.f8912n, c2745m4.f8913o, c2745m4.f8915q, c2745m4.f8914p, c2745m4.f8916r, c2745m4.f8917s, c2745m4.f8918t, c2745m4.f8919u, c2745m4.f8920v, c2745m4.f8921w, c2745m4.f8924z, c2745m4.f8892A, c2745m4.f8922x, c2745m4.f8923y, c2745m4.f8893B, c2745m4.f8894C, c2745m4.f8895D, c2745m4.f8896E, c2745m4.f8897F, c2745m4.f8898G);
            c2572g2M4238i.f8170c.m4237a(true, true);
            try {
                c2572g2M4238i.f8175h.f8484h.getClass();
            } catch (RemoteException e10) {
                C0550x.m1060e("Exception in using media1 API", e10);
            }
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onVolumeChanged(float f10) {
            C2572G2 c2572g2M4238i = m4238i();
            if (c2572g2M4238i == null) {
                return;
            }
            c2572g2M4238i.m4212B();
            c2572g2M4238i.f8186s = c2572g2M4238i.f8186s.m4515p(f10);
            c2572g2M4238i.f8170c.m4237a(true, true);
            try {
                c2572g2M4238i.f8175h.f8484h.getClass();
            } catch (RemoteException e10) {
                C0550x.m1060e("Exception in using media1 API", e10);
            }
        }
    }

    /* JADX INFO: renamed from: J4.G2$e */
    /* JADX INFO: compiled from: MusicApp */
    public interface e {
        /* JADX INFO: renamed from: c */
        void mo2433c(C2767q2.d dVar, int i10) throws RemoteException;
    }

    public C2572G2(C2767q2 c2767q2, Context context, String str, InterfaceC25705F interfaceC25705F, PendingIntent pendingIntent, C6809l0 c6809l0, C6809l0 c6809l1, C6809l0 c6809l2, C2767q2.b bVar, Bundle bundle, Bundle bundle2, InterfaceC0524g interfaceC0524g, boolean z10, boolean z11) {
        C0550x.m1061f("Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.10.1] [" + C0519d0.f1717e + "]");
        this.f8178k = c2767q2;
        this.f8173f = context;
        this.f8176i = str;
        this.f8188u = pendingIntent;
        this.f8165B = c6809l0;
        this.f8166C = c6809l1;
        this.f8185r = c6809l2;
        this.f8172e = bVar;
        this.f8167D = bundle2;
        this.f8180m = interfaceC0524g;
        this.f8183p = z10;
        this.f8184q = z11;
        BinderC2721i4 binderC2721i4 = new BinderC2721i4(this);
        this.f8174g = binderC2721i4;
        this.f8182o = new Handler(Looper.getMainLooper());
        Looper applicationLooper = interfaceC25705F.getApplicationLooper();
        Handler handler = new Handler(applicationLooper);
        this.f8179l = handler;
        this.f8186s = C2745m4.f8857H;
        this.f8170c = new c(applicationLooper);
        this.f8171d = new b(applicationLooper);
        Uri uriM4209d = m4209d(str);
        this.f8169b = uriM4209d;
        C2672a3 c2672a3 = new C2672a3(this, uriM4209d, handler, bundle, z10, c6809l0, c6809l1, c2767q2 instanceof AbstractServiceC2541A1.b ? C2767q2.c.f9059f : C2767q2.c.f9058e, C2767q2.c.f9060g, bundle2);
        this.f8175h = c2672a3;
        this.f8177j = new C2805w4(Process.myUid(), 1010001300, 9, context.getPackageName(), binderC2721i4, bundle, c2672a3.f8488l.f10591a.f10601c.f10616b);
        C2751n4 c2751n4 = new C2751n4(interfaceC25705F);
        this.f8187t = c2751n4;
        C0519d0.m974S(handler, new RunnableC0488B(this, 1, c2751n4));
        this.f8193z = 3000L;
        this.f8181n = new RunnableC2547B2(this, 0);
        C0519d0.m974S(handler, new RunnableC2552C2(this, 0));
    }

    /* JADX INFO: renamed from: a */
    public static void m4208a(C2572G2 c2572g2) {
        synchronized (c2572g2.f8168a) {
            try {
                if (c2572g2.f8192y) {
                    return;
                }
                final C2793u4 c2793u4M4524g = c2572g2.f8187t.m4524g();
                if (!c2572g2.f8170c.hasMessages(1) && C2733k4.m4485a(c2793u4M4524g, c2572g2.f8186s.f8901c)) {
                    C2728k<IBinder> c2728k = c2572g2.f8174g.f8724h;
                    AbstractC6765E<C2767q2.e> abstractC6765EM4464f = c2728k.m4464f();
                    for (int i10 = 0; i10 < abstractC6765EM4464f.size(); i10++) {
                        final C2767q2.e eVar = abstractC6765EM4464f.get(i10);
                        c2728k.m4466h(eVar);
                        final boolean zM4470l = c2728k.m4470l(eVar, 16);
                        final boolean zM4470l2 = c2728k.m4470l(eVar, 17);
                        c2572g2.m4216f(eVar, new e() { // from class: J4.w2
                            @Override // p196J4.C2572G2.e
                            /* JADX INFO: renamed from: c */
                            public final void mo2433c(C2767q2.d dVar, int i11) throws RemoteException {
                                dVar.mo4296b(i11, c2793u4M4524g, zM4470l, zM4470l2, eVar.f9067c);
                            }
                        });
                    }
                    try {
                        c2572g2.f8175h.f8484h.mo4296b(0, c2793u4M4524g, true, true, 0);
                    } catch (RemoteException e10) {
                        C0550x.m1060e("Exception in using media1 API", e10);
                    }
                }
                c2572g2.m4211A();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static Uri m4209d(String str) {
        Uri.Builder builderAuthority = new Uri.Builder().scheme("androidx").authority("media3.session");
        if (str == null) {
            str = "";
        }
        return builderAuthority.appendPath(str).build();
    }

    /* JADX INFO: renamed from: q */
    public static boolean m4210q(C2767q2.e eVar) {
        return eVar != null && Objects.equals(eVar.f9065a.f10624a.f10625a, "com.android.systemui");
    }

    /* JADX INFO: renamed from: A */
    public final void m4211A() {
        Handler handler = this.f8179l;
        RunnableC2547B2 runnableC2547B2 = this.f8181n;
        handler.removeCallbacks(runnableC2547B2);
        if (this.f8184q) {
            long j10 = this.f8193z;
            if (j10 > 0) {
                if (this.f8187t.isPlaying() || this.f8187t.isLoading()) {
                    handler.postDelayed(runnableC2547B2, j10);
                }
            }
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m4212B() {
        if (Looper.myLooper() != this.f8179l.getLooper()) {
            throw new IllegalStateException("Player callback method is called from a wrong thread. See javadoc of MediaSession for details.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0047  */
    /* JADX WARN: Code duplicated, block: B:26:0x004e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0063  */
    /* JADX WARN: Code duplicated, block: B:31:0x006b  */
    /* JADX WARN: Code duplicated, block: B:32:0x0072  */
    /* JADX INFO: renamed from: b */
    public final boolean m4213b(KeyEvent keyEvent, boolean z10, final boolean z11) {
        final Runnable runnableC2567F2;
        final C2767q2.e eVarM4219i = this.f8178k.f9044a.m4219i();
        if (eVarM4219i == null) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if ((keyCode == 85 || keyCode == 79) && z10) {
            keyCode = 87;
        }
        if (keyCode == 79) {
            if (!this.f8187t.getPlayWhenReady()) {
                runnableC2567F2 = new RunnableC2562E2(this, 0, eVarM4219i);
            } else {
                runnableC2567F2 = new RunnableC2567F2(this, 0, eVarM4219i);
            }
        } else if (keyCode == 126) {
            runnableC2567F2 = new RunnableC2785t2(this, 0, eVarM4219i);
        } else if (keyCode == 127) {
            runnableC2567F2 = new RunnableC2794v(this, 1, eVarM4219i);
        } else if (keyCode == 272) {
            runnableC2567F2 = new RunnableC2800w(this, 1, eVarM4219i);
        } else if (keyCode != 273) {
            switch (keyCode) {
                case 85:
                    if (!this.f8187t.getPlayWhenReady()) {
                        runnableC2567F2 = new RunnableC2567F2(this, 0, eVarM4219i);
                    } else {
                        runnableC2567F2 = new RunnableC2562E2(this, 0, eVarM4219i);
                    }
                    break;
                case 86:
                    runnableC2567F2 = new RunnableC0520e(this, 2, eVarM4219i);
                    break;
                case 87:
                    runnableC2567F2 = new RunnableC2800w(this, 1, eVarM4219i);
                    break;
                case 88:
                    runnableC2567F2 = new RunnableC2791u2(this, 0, eVarM4219i);
                    break;
                case 89:
                    runnableC2567F2 = new RunnableC0518d(this, 1, eVarM4219i);
                    break;
                case 90:
                    runnableC2567F2 = new RunnableC0516c(this, 1, eVarM4219i);
                    break;
                default:
                    return false;
            }
        } else {
            runnableC2567F2 = new RunnableC2791u2(this, 0, eVarM4219i);
        }
        C0519d0.m974S(this.f8179l, new Runnable() { // from class: J4.v2
            @Override // java.lang.Runnable
            public final void run() {
                C2572G2 c2572g2 = this.f9177a;
                c2572g2.getClass();
                C2767q2.e eVar = eVarM4219i;
                if (z11) {
                    c2572g2.m4215e(eVar, new C1415b(new C2775r4("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", Bundle.EMPTY)));
                }
                runnableC2567F2.run();
                c2572g2.f8174g.f8724h.m4462d(eVar);
            }
        });
        return true;
    }

    /* JADX INFO: renamed from: c */
    public ServiceC2750n3 mo4214c(C3202A.h hVar) {
        ServiceC2750n3 serviceC2750n3 = new ServiceC2750n3(this);
        serviceC2750n3.m4522l(hVar);
        return serviceC2750n3;
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceFutureC8297q<C2799v4> m4215e(C2767q2.e eVar, e eVar2) {
        int i10;
        InterfaceFutureC8297q<C2799v4> interfaceFutureC8297qM10849j1;
        BinderC2721i4 binderC2721i4 = this.f8174g;
        try {
            C2769q4 c2769q4M4468j = binderC2721i4.f8724h.m4468j(eVar);
            if (c2769q4M4468j != null) {
                C2769q4.a aVarM4606a = c2769q4M4468j.m4606a(f8162E);
                i10 = aVarM4606a.f9082h;
                interfaceFutureC8297qM10849j1 = aVarM4606a;
            } else {
                if (!mo4224n(eVar)) {
                    return C8293m.m10849j1(new C2799v4(-100));
                }
                i10 = 0;
                interfaceFutureC8297qM10849j1 = C8293m.m10849j1(new C2799v4(0));
            }
            C2767q2.d dVar = eVar.f9068d;
            if (dVar != null) {
                eVar2.mo2433c(dVar, i10);
            }
            return interfaceFutureC8297qM10849j1;
        } catch (DeadObjectException unused) {
            binderC2721i4.f8724h.m4473o(eVar);
            return C8293m.m10849j1(new C2799v4(-100));
        } catch (RemoteException e10) {
            C0550x.m1063h("Exception in " + eVar, e10);
            return C8293m.m10849j1(new C2799v4(-1));
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m4216f(C2767q2.e eVar, e eVar2) {
        int iM4607b;
        BinderC2721i4 binderC2721i4 = this.f8174g;
        try {
            C2769q4 c2769q4M4468j = binderC2721i4.f8724h.m4468j(eVar);
            if (c2769q4M4468j != null) {
                iM4607b = c2769q4M4468j.m4607b();
            } else if (!mo4224n(eVar)) {
                return;
            } else {
                iM4607b = 0;
            }
            C2767q2.d dVar = eVar.f9068d;
            if (dVar != null) {
                eVar2.mo2433c(dVar, iM4607b);
            }
        } catch (DeadObjectException unused) {
            binderC2721i4.f8724h.m4473o(eVar);
        } catch (RemoteException e10) {
            C0550x.m1063h("Exception in " + eVar, e10);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m4217g(e eVar) {
        AbstractC6765E<C2767q2.e> abstractC6765EM4464f = this.f8174g.f8724h.m4464f();
        for (int i10 = 0; i10 < abstractC6765EM4464f.size(); i10++) {
            m4216f(abstractC6765EM4464f.get(i10), eVar);
        }
        try {
            eVar.mo2433c(this.f8175h.f8484h, 0);
        } catch (RemoteException e10) {
            C0550x.m1060e("Exception in using media1 API", e10);
        }
    }

    /* JADX INFO: renamed from: h */
    public C6809l0 mo4218h() {
        AbstractC6765E<C2767q2.e> abstractC6765EM4464f = this.f8174g.f8724h.m4464f();
        AbstractC6765E<C2767q2.e> abstractC6765EM4464f2 = this.f8175h.f8481e.m4464f();
        AbstractC6765E.a aVarM9124u = AbstractC6765E.m9124u(abstractC6765EM4464f2.size() + abstractC6765EM4464f.size());
        if (!this.f8164A) {
            aVarM9124u.m9113e(abstractC6765EM4464f);
            aVarM9124u.m9113e(abstractC6765EM4464f2);
            return aVarM9124u.m9128g();
        }
        for (int i10 = 0; i10 < abstractC6765EM4464f.size(); i10++) {
            C2767q2.e eVar = abstractC6765EM4464f.get(i10);
            if (!m4210q(eVar)) {
                aVarM9124u.m9111c(eVar);
            }
        }
        for (int i11 = 0; i11 < abstractC6765EM4464f2.size(); i11++) {
            C2767q2.e eVar2 = abstractC6765EM4464f2.get(i11);
            if (!m4210q(eVar2)) {
                aVarM9124u.m9111c(eVar2);
            }
        }
        return aVarM9124u.m9128g();
    }

    /* JADX INFO: renamed from: i */
    public final C2767q2.e m4219i() {
        AbstractC6765E<C2767q2.e> abstractC6765EM4464f = this.f8174g.f8724h.m4464f();
        for (int i10 = 0; i10 < abstractC6765EM4464f.size(); i10++) {
            C2767q2.e eVar = abstractC6765EM4464f.get(i10);
            if (m4225o(eVar)) {
                return eVar;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public final MediaSession.Token m4220j() {
        return this.f8175h.f8488l.f10591a.f10601c.f10616b;
    }

    /* JADX INFO: renamed from: k */
    public final C2767q2.e m4221k() {
        AbstractC6765E<C2767q2.e> abstractC6765EM4464f = this.f8175h.f8481e.m4464f();
        for (int i10 = 0; i10 < abstractC6765EM4464f.size(); i10++) {
            C2767q2.e eVar = abstractC6765EM4464f.get(i10);
            if (m4210q(eVar)) {
                return eVar;
            }
        }
        AbstractC6765E<C2767q2.e> abstractC6765EM4464f2 = this.f8174g.f8724h.m4464f();
        for (int i11 = 0; i11 < abstractC6765EM4464f2.size(); i11++) {
            C2767q2.e eVar2 = abstractC6765EM4464f2.get(i11);
            if (m4210q(eVar2)) {
                return eVar2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public final void m4222l(InterfaceC25705F.a aVar) {
        this.f8170c.m4237a(false, false);
        m4217g(new C2575H0(aVar));
        try {
            C2672a3.d dVar = this.f8175h.f8484h;
            C25736o c25736o = this.f8186s.f8917s;
            dVar.m4300l();
        } catch (RemoteException e10) {
            C0550x.m1060e("Exception in using media1 API", e10);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m4223m(C2767q2.e eVar, boolean z10) {
        AbstractServiceC2732k3.a aVar = this.f8190w;
        InterfaceFutureC8297q<Boolean> interfaceFutureC8297qM4483a = aVar != null ? aVar.m4483a(this.f8178k) : C8293m.m10849j1(Boolean.TRUE);
        interfaceFutureC8297qM4483a.mo8594o(new C8293m.a(interfaceFutureC8297qM4483a, new a(eVar, z10)), new ExecutorC2815y2(this));
    }

    /* JADX INFO: renamed from: n */
    public boolean mo4224n(C2767q2.e eVar) {
        return this.f8174g.f8724h.m4469k(eVar) || this.f8175h.f8481e.m4469k(eVar);
    }

    /* JADX INFO: renamed from: o */
    public final boolean m4225o(C2767q2.e eVar) {
        return Objects.equals(eVar.f9065a.f10624a.f10625a, this.f8173f.getPackageName()) && eVar.f9066b != 0 && new Bundle(eVar.f9069e).getBoolean("androidx.media3.session.MediaNotificationManager", false);
    }

    /* JADX INFO: renamed from: p */
    public final boolean m4226p() {
        boolean z10;
        synchronized (this.f8168a) {
            z10 = this.f8192y;
        }
        return z10;
    }

    /* JADX INFO: renamed from: r */
    public final InterfaceFutureC8297q m4227r(C2767q2.e eVar, C6809l0 c6809l0) {
        return this.f8172e.mo4597c(this.f8178k, m4235z(eVar), c6809l0);
    }

    /* JADX INFO: renamed from: s */
    public final C2767q2.c m4228s(C2767q2.e eVar) {
        AbstractC6765E abstractC6765EM9125y;
        boolean z10 = this.f8164A;
        C2767q2 c2767q2 = this.f8178k;
        C2672a3 c2672a3 = this.f8175h;
        if (z10 && m4210q(eVar)) {
            c2672a3.getClass();
            C2781s4 c2781s4 = C2767q2.c.f9058e;
            boolean z11 = c2767q2 instanceof AbstractServiceC2541A1.b;
            C2781s4 c2781s5 = c2672a3.f8500x;
            c2781s5.getClass();
            InterfaceC25705F.a aVar = c2672a3.f8501y;
            aVar.getClass();
            AbstractC6765E abstractC6765EM9125y2 = null;
            if (c2672a3.f8499w.isEmpty()) {
                AbstractC6765E<C2698f> abstractC6765E = c2672a3.f8498v;
                abstractC6765EM9125y2 = abstractC6765E == null ? null : AbstractC6765E.m9125y(abstractC6765E);
                abstractC6765EM9125y = null;
            } else {
                AbstractC6765E<C2698f> abstractC6765E2 = c2672a3.f8499w;
                abstractC6765EM9125y = abstractC6765E2 == null ? null : AbstractC6765E.m9125y(abstractC6765E2);
            }
            return new C2767q2.c(c2781s5, aVar, abstractC6765EM9125y2, abstractC6765EM9125y);
        }
        C2767q2.c cVarMo4600f = this.f8172e.mo4600f(c2767q2, eVar);
        if (m4225o(eVar)) {
            this.f8164A = true;
            AbstractC6765E<C2698f> abstractC6765E3 = cVarMo4600f.f9064d;
            if (abstractC6765E3 == null) {
                abstractC6765E3 = c2767q2.f9044a.f8166C;
            }
            if (abstractC6765E3.isEmpty()) {
                AbstractC6765E<C2698f> abstractC6765E4 = cVarMo4600f.f9063c;
                if (abstractC6765E4 == null) {
                    abstractC6765E4 = c2767q2.f9044a.f8165B;
                }
                c2672a3.f8498v = abstractC6765E4;
            } else {
                c2672a3.f8499w = abstractC6765E3;
                c2672a3.m4266M();
            }
            c2672a3.m4263J(cVarMo4600f.f9061a, cVarMo4600f.f9062b);
        }
        return cVarMo4600f;
    }

    /* JADX INFO: renamed from: t */
    public final InterfaceFutureC8297q m4229t(C2767q2.e eVar, C2775r4 c2775r4, Bundle bundle) {
        InterfaceFutureC8297q interfaceFutureC8297qM4594a = this.f8172e.m4594a(this.f8178k, m4235z(eVar), c2775r4, bundle);
        C1255m.m2207u(interfaceFutureC8297qM4594a, "Callback.onCustomCommandOnHandler must return non-null future");
        return interfaceFutureC8297qM4594a;
    }

    /* JADX INFO: renamed from: u */
    public void mo4230u(C2767q2.e eVar) {
        if (this.f8164A) {
            if (m4210q(eVar)) {
                return;
            }
            if (m4225o(eVar)) {
                this.f8164A = false;
            }
        }
        this.f8172e.mo4603j(this.f8178k, eVar);
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ef  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: v */
    public final boolean m4231v(C2767q2.e eVar, Intent intent) {
        boolean z10;
        C2672a3 c2672a3;
        Bundle extras = intent.getExtras();
        RunnableC2582I2 runnableC2582I2 = null;
        KeyEvent keyEvent = (extras == null || !extras.containsKey("android.intent.extra.KEY_EVENT")) ? null : (KeyEvent) extras.getParcelable("android.intent.extra.KEY_EVENT");
        ComponentName component = intent.getComponent();
        if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON")) {
            Context context = this.f8173f;
            if ((component == null || Objects.equals(component.getPackageName(), context.getPackageName())) && keyEvent != null) {
                m4212B();
                this.f8172e.mo4602i(this.f8178k, eVar, intent);
                if (keyEvent.getAction() != 0) {
                    int keyCode = keyEvent.getKeyCode();
                    if (keyCode != 79 && keyCode != 126 && keyCode != 127 && keyCode != 272 && keyCode != 273) {
                        switch (keyCode) {
                        }
                    }
                    return true;
                }
                int keyCode2 = keyEvent.getKeyCode();
                boolean zHasSystemFeature = context.getPackageManager().hasSystemFeature("android.software.leanback");
                int i10 = eVar.f9066b;
                b bVar = this.f8171d;
                if (keyCode2 == 79 || keyCode2 == 85) {
                    if (!zHasSystemFeature && i10 == 0 && keyEvent.getRepeatCount() == 0) {
                        RunnableC2582I2 runnableC2582I3 = bVar.f8197a;
                        if (runnableC2582I3 == null) {
                            RunnableC2582I2 runnableC2582I4 = new RunnableC2582I2(bVar, eVar, keyEvent, 0);
                            bVar.f8197a = runnableC2582I4;
                            bVar.postDelayed(runnableC2582I4, ViewConfiguration.getDoubleTapTimeout());
                            return true;
                        }
                        if (runnableC2582I3 != null) {
                            bVar.removeCallbacks(runnableC2582I3);
                            bVar.f8197a = null;
                        }
                        z10 = true;
                    } else {
                        RunnableC2582I2 runnableC2582I5 = bVar.f8197a;
                        if (runnableC2582I5 != null) {
                            bVar.removeCallbacks(runnableC2582I5);
                            RunnableC2582I2 runnableC2582I6 = bVar.f8197a;
                            bVar.f8197a = null;
                            runnableC2582I2 = runnableC2582I6;
                        }
                        if (runnableC2582I2 != null) {
                            C0519d0.m974S(bVar, runnableC2582I2);
                        }
                    }
                    if (!this.f8164A) {
                        boolean booleanExtra = intent.getBooleanExtra("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", false);
                        if (keyEvent.getRepeatCount() <= 0 || m4213b(keyEvent, z10, booleanExtra)) {
                            return true;
                        }
                    } else {
                        c2672a3 = this.f8175h;
                        if ((keyCode2 != 85 || keyCode2 == 79) && z10) {
                            c2672a3.mo4291x();
                            return true;
                        }
                        if (i10 != 0) {
                            c2672a3.f8488l.f10592b.f10772a.f10781a.dispatchMediaButtonEvent(keyEvent);
                            return true;
                        }
                    }
                } else {
                    RunnableC2582I2 runnableC2582I7 = bVar.f8197a;
                    if (runnableC2582I7 != null) {
                        bVar.removeCallbacks(runnableC2582I7);
                        RunnableC2582I2 runnableC2582I8 = bVar.f8197a;
                        bVar.f8197a = null;
                        runnableC2582I2 = runnableC2582I8;
                    }
                    if (runnableC2582I2 != null) {
                        C0519d0.m974S(bVar, runnableC2582I2);
                    }
                }
                z10 = false;
                if (!this.f8164A) {
                    boolean booleanExtra2 = intent.getBooleanExtra("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", false);
                    if (keyEvent.getRepeatCount() <= 0) {
                    }
                    return true;
                }
                c2672a3 = this.f8175h;
                if (keyCode2 != 85) {
                    c2672a3.mo4291x();
                    return true;
                }
                c2672a3.mo4291x();
                return true;
                if (i10 != 0) {
                    c2672a3.f8488l.f10592b.f10772a.f10781a.dispatchMediaButtonEvent(keyEvent);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: w */
    public final void m4232w(C2767q2.e eVar, InterfaceC25705F.a aVar) {
        this.f8172e.mo4604k(this.f8178k, m4235z(eVar), aVar);
    }

    /* JADX INFO: renamed from: x */
    public final InterfaceFutureC8297q m4233x(C2767q2.e eVar, C6809l0 c6809l0, int i10, long j10) {
        return this.f8172e.mo4601h(this.f8178k, m4235z(eVar), c6809l0, i10, j10);
    }

    /* JADX INFO: renamed from: y */
    public final void m4234y() {
        String str;
        StringBuilder sb2 = new StringBuilder("Release ");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" [AndroidXMedia3/1.10.1] [");
        sb2.append(C0519d0.f1717e);
        sb2.append("] [");
        HashSet<String> hashSet = C25745x.f89061a;
        synchronized (C25745x.class) {
            str = C25745x.f89062b;
        }
        sb2.append(str);
        sb2.append("]");
        C0550x.m1061f(sb2.toString());
        synchronized (this.f8168a) {
            try {
                if (this.f8192y) {
                    return;
                }
                this.f8192y = true;
                b bVar = this.f8171d;
                RunnableC2582I2 runnableC2582I2 = bVar.f8197a;
                if (runnableC2582I2 != null) {
                    bVar.removeCallbacks(runnableC2582I2);
                    bVar.f8197a = null;
                }
                this.f8179l.removeCallbacksAndMessages(null);
                try {
                    C0519d0.m974S(this.f8179l, new Runnable() { // from class: J4.s2
                        @Override // java.lang.Runnable
                        public final void run() {
                            C2572G2 c2572g2 = this.f9105a;
                            C2572G2.d dVar = c2572g2.f8189v;
                            if (dVar != null) {
                                c2572g2.f8187t.mo4120m(dVar);
                            }
                        }
                    });
                } catch (Exception e10) {
                    C0550x.m1063h("Exception thrown while closing", e10);
                }
                C2672a3 c2672a3 = this.f8175h;
                int i10 = Build.VERSION.SDK_INT;
                C2572G2 c2572g2 = c2672a3.f8482f;
                C3202A c3202a = c2672a3.f8488l;
                if (i10 < 31) {
                    ComponentName componentName = c2672a3.f8490n;
                    if (componentName == null) {
                        c3202a.f10591a.f10599a.setMediaButtonReceiver(null);
                    } else {
                        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", c2572g2.f8169b);
                        intent.setComponent(componentName);
                        c3202a.f10591a.f10599a.setMediaButtonReceiver(PendingIntent.getBroadcast(c2572g2.f8173f, 0, intent, C2672a3.f8480z));
                    }
                }
                C2672a3.f fVar = c2672a3.f8489m;
                if (fVar != null) {
                    c2572g2.f8173f.unregisterReceiver(fVar);
                }
                C2686d c2686d = c2672a3.f8487k;
                if (c2686d != null && !c2686d.f8567f.getAndSet(true)) {
                    c2686d.f8564c.execute(new RunnableC2668a(c2686d, 0));
                }
                C3202A.f fVar2 = c3202a.f10591a;
                fVar2.f10604f.kill();
                MediaSession mediaSession = fVar2.f10599a;
                mediaSession.setCallback(null);
                fVar2.f10600b.f10611g.clear();
                mediaSession.release();
                BinderC2721i4 binderC2721i4 = this.f8174g;
                C2728k<IBinder> c2728k = binderC2721i4.f8724h;
                for (C2767q2.e eVar : c2728k.m4464f()) {
                    c2728k.m4473o(eVar);
                    C2767q2.d dVar = eVar.f9068d;
                    if (dVar != null) {
                        dVar.mo4294B();
                    }
                }
                Set<C2767q2.e> set = binderC2721i4.f8725i;
                Iterator<C2767q2.e> it = set.iterator();
                while (it.hasNext()) {
                    C2767q2.d dVar2 = it.next().f9068d;
                    if (dVar2 != null) {
                        dVar2.mo4294B();
                    }
                }
                set.clear();
                binderC2721i4.f8723g.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public final C2767q2.e m4235z(C2767q2.e eVar) {
        C2767q2.e eVarM4219i;
        return (this.f8164A && m4210q(eVar) && (eVarM4219i = m4219i()) != null) ? eVarM4219i : eVar;
    }
}
