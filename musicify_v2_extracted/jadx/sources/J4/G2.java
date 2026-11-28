package J4;

import C3.C1005x;
import C3.InterfaceC0989g;
import C3.RunnableC0985c;
import C3.RunnableC0986d;
import C3.RunnableC0987e;
import J3.C1358q;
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
import p509z3.C7043f;
import p509z3.C7052o;
import p509z3.C7054q;
import p509z3.C7059w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class G2 {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final v4 f8071E = new v4(1);

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final Tf.r<Integer> f8072F = Tf.s.a(new D2());

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f8073A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final Uf.l0 f8074B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final Uf.l0 f8075C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public Bundle f8076D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8077a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f8078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f8079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f8080d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C1452q2.b f8081e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Context f8082f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i4 f8083g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C1373a3 f8084h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f8085i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final w4 f8086j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C1452q2 f8087k;
    public final Handler l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final InterfaceC0989g f8088m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final B2 f8089n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Handler f8090o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f8091p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f8092q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Uf.l0 f8093r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public m4 f8094s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public n4 f8095t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final PendingIntent f8096u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public d f8097v;
    public AbstractServiceC1423k3.a w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ServiceC1438n3 f8098x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f8099y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final long f8100z;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Zf.l<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C1452q2.e f8101a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f8102b;

        public a(C1452q2.e eVar, boolean z10) {
            this.f8101a = eVar;
            this.f8102b = z10;
        }

        @Override // Zf.l
        public final void a(Throwable th2) {
            C1005x.e("Failed calling onPlayRequested", th2);
        }

        @Override // Zf.l
        public final void onSuccess(Boolean bool) {
            if (bool.booleanValue()) {
                G2 g10 = G2.this;
                boolean z10 = g10.f8095t.h(16) && g10.f8095t.c() != null;
                boolean z11 = g10.f8095t.h(31) || g10.f8095t.h(20);
                C1452q2.e eVarZ = g10.z(this.f8101a);
                SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
                sparseBooleanArray.append(1, true);
                z3.F.a aVar = new z3.F.a(new C7054q(sparseBooleanArray));
                boolean z12 = this.f8102b;
                if (!z10 && z11) {
                    Zf.q qVarM5b = g10.f8081e.m5b(g10.f8087k, eVarZ);
                    F3.m.u(qVarM5b, "Callback.onPlaybackResumption must return a non-null future");
                    qVarM5b.o(new Zf.m.a(qVarM5b, new H2(g10, eVarZ, z12, aVar)), new ExecutorC1491y2(g10));
                    return;
                }
                if (!z10) {
                    C1005x.g("Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                }
                C3.d0.E(g10.f8095t);
                if (z12) {
                    g10.w(eVarZ, aVar);
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public I2 f8104a;

        public b(Looper looper) {
            super(looper);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f8106a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f8107b;

        public c(Looper looper) {
            super(looper);
            this.f8106a = true;
            this.f8107b = true;
        }

        public final void a(boolean z10, boolean z11) {
            boolean z12 = false;
            this.f8106a = this.f8106a && z10;
            if (this.f8107b && z11) {
                z12 = true;
            }
            this.f8107b = z12;
            if (hasMessages(1)) {
                return;
            }
            sendEmptyMessage(1);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            C1452q2.e eVar;
            int iB;
            if (message.what != 1) {
                throw new IllegalStateException("Invalid message what=" + message.what);
            }
            G2 g10 = G2.this;
            m4 m4VarN = g10.f8094s.n(g10.f8095t.n0(), g10.f8095t.g(), g10.f8094s.f8807k);
            g10.f8094s = m4VarN;
            boolean z10 = this.f8106a;
            boolean z11 = this.f8107b;
            i4 i4Var = g10.f8083g;
            m4 m4VarS3 = i4Var.S3(m4VarN);
            C1419k<IBinder> c1419k = i4Var.f8626h;
            Uf.E<C1452q2.e> eF = c1419k.f();
            for (int i10 = 0; i10 < eF.size(); i10++) {
                C1452q2.e eVar2 = eF.get(i10);
                try {
                    q4 q4VarJ = c1419k.j(eVar2);
                    if (q4VarJ != null) {
                        iB = q4VarJ.b();
                    } else if (!g10.n(eVar2)) {
                        break;
                    } else {
                        iB = 0;
                    }
                    m4 m4VarI = c1419k.i(eVar2);
                    if (m4VarI == null) {
                        c1419k.h(eVar2);
                        z3.F.a aVarD = k4.d(c1419k.e(eVar2), g10.f8095t.L());
                        eVar = eVar2;
                        try {
                            C1452q2.d dVar = eVar.f8960d;
                            dVar.getClass();
                            try {
                                dVar.j(iB, m4VarI == null ? m4VarS3 : m4VarI, aVarD, z10, z11);
                            } catch (DeadObjectException unused) {
                                i4Var.f8626h.o(eVar);
                            } catch (RemoteException e10) {
                                e = e10;
                                C1005x.h("Exception in " + eVar, e);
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
            this.f8106a = true;
            this.f8107b = true;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d implements z3.F.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<G2> f8109a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final WeakReference<n4> f8110b;

        public d(G2 g10, n4 n4Var) {
            this.f8109a = new WeakReference<>(g10);
            this.f8110b = new WeakReference<>(n4Var);
        }

        public final G2 i() {
            return this.f8109a.get();
        }

        @Override // z3.F.c
        public final void onAudioAttributesChanged(C7043f c7043f) {
            G2 g2I = i();
            if (g2I == null) {
                return;
            }
            g2I.B();
            if (this.f8110b.get() == null) {
                return;
            }
            g2I.f8094s = g2I.f8094s.a(c7043f);
            g2I.f8079c.a(true, true);
            try {
                C1373a3 c1373a3 = C1373a3.this;
                if (c1373a3.f8389f.f8095t.Q().f86812a == 0) {
                    c1373a3.l.f10471a.f10479a.setPlaybackToLocal(c7043f.c());
                }
            } catch (RemoteException e10) {
                C1005x.e("Exception in using media1 API", e10);
            }
        }

        @Override // z3.F.c
        public final void onAudioSessionIdChanged(int i10) {
            G2 g2I = i();
            if (g2I == null) {
                return;
            }
            g2I.B();
            if (this.f8110b.get() == null) {
                return;
            }
            m4 m4Var = g2I.f8094s;
            p509z3.M m10 = m4Var.f8806j;
            boolean zP = m10.p();
            u4 u4Var = m4Var.f8799c;
            F3.m.y(zP || u4Var.f9050a.f86470b < m10.o());
            g2I.f8094s = new m4(m4Var.f8797a, m4Var.f8798b, u4Var, m4Var.f8800d, m4Var.f8801e, m4Var.f8802f, m4Var.f8803g, m4Var.f8804h, m4Var.f8805i, m4Var.l, m10, m4Var.f8807k, m4Var.f8808m, m4Var.f8809n, m4Var.f8810o, m4Var.f8812q, i10, m4Var.f8813r, m4Var.f8814s, m4Var.f8815t, m4Var.f8816u, m4Var.f8817v, m4Var.w, m4Var.f8820z, m4Var.f8790A, m4Var.f8818x, m4Var.f8819y, m4Var.f8791B, m4Var.f8792C, m4Var.f8793D, m4Var.f8794E, m4Var.f8795F, m4Var.f8796G);
            g2I.f8079c.a(true, true);
            try {
                g2I.f8084h.f8391h.getClass();
            } catch (RemoteException e10) {
                C1005x.e("Exception in using media1 API", e10);
            }
        }

        @Override // z3.F.c
        public final void onAvailableCommandsChanged(z3.F.a aVar) {
            G2 g2I = i();
            if (g2I == null) {
                return;
            }
            g2I.B();
            if (this.f8110b.get() == null) {
                return;
            }
            g2I.l(aVar);
        }

        @Override // z3.F.c
        public final void onCues(B3.c cVar) {
            G2 g2I = i();
            if (g2I == null) {
                return;
            }
            g2I.B();
            if (this.f8110b.get() == null) {
                return;
            }
            m4 m4Var = g2I.f8094s;
            p509z3.D d10 = m4Var.f8797a;
            p509z3.M m10 = m4Var.f8806j;
            boolean zP = m10.p();
            u4 u4Var = m4Var.f8799c;
            F3.m.y(zP || u4Var.f9050a.f86470b < m10.o());
            g2I.f8094s = new m4(d10, m4Var.f8798b, u4Var, m4Var.f8800d, m4Var.f8801e, m4Var.f8802f, m4Var.f8803g, m4Var.f8804h, m4Var.f8805i, m4Var.l, m10, m4Var.f8807k, m4Var.f8808m, m4Var.f8809n, m4Var.f8810o, m4Var.f8812q, m4Var.f8811p, cVar, m4Var.f8814s, m4Var.f8815t, m4Var.f8816u, m4Var.f8817v, m4Var.w, m4Var.f8820z, m4Var.f8790A, m4Var.f8818x, m4Var.f8819y, m4Var.f8791B, m4Var.f8792C, m4Var.f8793D, m4Var.f8794E, m4Var.f8795F, m4Var.f8796G);
            g2I.f8079c.a(true, true);
        }

        @Override // z3.F.c
        public final void onDeviceInfoChanged(C7052o c7052o) {
            G2 g2I = i();
            if (g2I == null) {
                return;
            }
            g2I.B();
            if (this.f8110b.get() == null) {
                return;
            }
            m4 m4Var = g2I.f8094s;
            p509z3.M m10 = m4Var.f8806j;
            boolean zP = m10.p();
            u4 u4Var = m4Var.f8799c;
            F3.m.y(zP || u4Var.f9050a.f86470b < m10.o());
            g2I.f8094s = new m4(m4Var.f8797a, m4Var.f8798b, u4Var, m4Var.f8800d, m4Var.f8801e, m4Var.f8802f, m4Var.f8803g, m4Var.f8804h, m4Var.f8805i, m4Var.l, m10, m4Var.f8807k, m4Var.f8808m, m4Var.f8809n, m4Var.f8810o, m4Var.f8812q, m4Var.f8811p, m4Var.f8813r, c7052o, m4Var.f8815t, m4Var.f8816u, m4Var.f8817v, m4Var.w, m4Var.f8820z, m4Var.f8790A, m4Var.f8818x, m4Var.f8819y, m4Var.f8791B, m4Var.f8792C, m4Var.f8793D, m4Var.f8794E, m4Var.f8795F, m4Var.f8796G);
            g2I.f8079c.a(true, true);
            try {
                g2I.f8084h.f8391h.l();
            } catch (RemoteException e10) {
                C1005x.e("Exception in using media1 API", e10);
            }
        }

        @Override // z3.F.c
        public final void onDeviceVolumeChanged(int i10, boolean z10) {
            G2 g2I = i();
            if (g2I == null) {
                return;
            }
            g2I.B();
            if (this.f8110b.get() == null) {
                return;
            }
            g2I.f8094s = g2I.f8094s.c(i10, z10);
            g2I.f8079c.a(true, true);
            try {
                C1398f3 c1398f3 = C1373a3.this.f8397o;
                if (c1398f3 != null) {
                    if (z10) {
                        i10 = 0;
                    }
                    c1398f3.f10531d = i10;
                    if (c1398f3.f10532e == null) {
                        int i11 = c1398f3.f10531d;
                        c1398f3.f10532e = new K4.E(c1398f3, c1398f3.f10528a, c1398f3.f10529b, i11, c1398f3.f10530c, 0);
                    }
                    c1398f3.f10532e.setCurrentVolume(i10);
                }
            } catch (RemoteException e10) {
                C1005x.e("Exception in using media1 API", e10);
            }
        }

        @Override // z3.F.c
        public final void onIsLoadingChanged(boolean z10) {
            G2 g2I = i();
            if (g2I == null) {
                return;
            }
            g2I.B();
            if (this.f8110b.get() == null) {
                return;
            }
            m4 m4Var = g2I.f8094s;
            p509z3.M m10 = m4Var.f8806j;
            boolean zP = m10.p();
            u4 u4Var = m4Var.f8799c;
            F3.m.y(zP || u4Var.f9050a.f86470b < m10.o());
            g2I.f8094s = new m4(m4Var.f8797a, m4Var.f8798b, u4Var, m4Var.f8800d, m4Var.f8801e, m4Var.f8802f, m4Var.f8803g, m4Var.f8804h, m4Var.f8805i, m4Var.l, m10, m4Var.f8807k, m4Var.f8808m, m4Var.f8809n, m4Var.f8810o, m4Var.f8812q, m4Var.f8811p, m4Var.f8813r, m4Var.f8814s, m4Var.f8815t, m4Var.f8816u, m4Var.f8817v, m4Var.w, m4Var.f8820z, m4Var.f8790A, m4Var.f8818x, z10, m4Var.f8791B, m4Var.f8792C, m4Var.f8793D, m4Var.f8794E, m4Var.f8795F, m4Var.f8796G);
            g2I.f8079c.a(true, true);
            try {
                g2I.f8084h.f8391h.getClass();
            } catch (RemoteException e10) {
                C1005x.e("Exception in using media1 API", e10);
            }
            g2I.A();
        }

        @Override // z3.F.c
        public final void onIsPlayingChanged(boolean z10) {
            G2 g2I = i();
            if (g2I == null) {
                return;
            }
            g2I.B();
            if (this.f8110b.get() == null) {
                return;
            }
            m4 m4Var = g2I.f8094s;
            p509z3.M m10 = m4Var.f8806j;
            boolean zP = m10.p();
            u4 u4Var = m4Var.f8799c;
            F3.m.y(zP || u4Var.f9050a.f86470b < m10.o());
            g2I.f8094s = new m4(m4Var.f8797a, m4Var.f8798b, u4Var, m4Var.f8800d, m4Var.f8801e, m4Var.f8802f, m4Var.f8803g, m4Var.f8804h, m4Var.f8805i, m4Var.l, m10, m4Var.f8807k, m4Var.f8808m, m4Var.f8809n, m4Var.f8810o, m4Var.f8812q, m4Var.f8811p, m4Var.f8813r, m4Var.f8814s, m4Var.f8815t, m4Var.f8816u, m4Var.f8817v, m4Var.w, m4Var.f8820z, m4Var.f8790A, z10, m4Var.f8819y, m4Var.f8791B, m4Var.f8792C, m4Var.f8793D, m4Var.f8794E, m4Var.f8795F, m4Var.f8796G);
            g2I.f8079c.a(true, true);
            try {
                C1373a3.d dVar = g2I.f8084h.f8391h;
                dVar.t();
                C1373a3 c1373a3 = C1373a3.this;
                c1373a3.N(c1373a3.f8389f.f8095t);
            } catch (RemoteException e10) {
                C1005x.e("Exception in using media1 API", e10);
            }
            g2I.A();
        }

        @Override // z3.F.c
        public final void onMaxSeekToPreviousPositionChanged(long j10) {
            G2 g2I = i();
            if (g2I == null) {
                return;
            }
            g2I.B();
            if (this.f8110b.get() == null) {
                return;
            }
            m4 m4Var = g2I.f8094s;
            p509z3.M m10 = m4Var.f8806j;
            boolean zP = m10.p();
            u4 u4Var = m4Var.f8799c;
            F3.m.y(zP || u4Var.f9050a.f86470b < m10.o());
            g2I.f8094s = new m4(m4Var.f8797a, m4Var.f8798b, u4Var, m4Var.f8800d, m4Var.f8801e, m4Var.f8802f, m4Var.f8803g, m4Var.f8804h, m4Var.f8805i, m4Var.l, m10, m4Var.f8807k, m4Var.f8808m, m4Var.f8809n, m4Var.f8810o, m4Var.f8812q, m4Var.f8811p, m4Var.f8813r, m4Var.f8814s, m4Var.f8815t, m4Var.f8816u, m4Var.f8817v, m4Var.w, m4Var.f8820z, m4Var.f8790A, m4Var.f8818x, m4Var.f8819y, m4Var.f8791B, m4Var.f8792C, m4Var.f8793D, j10, m4Var.f8795F, m4Var.f8796G);
            g2I.f8079c.a(true, true);
        }

        @Override // z3.F.c
        public final void onMediaItemTransition(C7059w c7059w, int i10) {
            G2 g2I = i();
            if (g2I == null) {
                return;
            }
            g2I.B();
            if (this.f8110b.get() == null) {
                return;
            }
            m4 m4Var = g2I.f8094s;
            p509z3.M m10 = m4Var.f8806j;
            boolean zP = m10.p();
            u4 u4Var = m4Var.f8799c;
            F3.m.y(zP || u4Var.f9050a.f86470b < m10.o());
            g2I.f8094s = new m4(m4Var.f8797a, i10, u4Var, m4Var.f8800d, m4Var.f8801e, m4Var.f8802f, m4Var.f8803g, m4Var.f8804h, m4Var.f8805i, m4Var.l, m10, m4Var.f8807k, m4Var.f8808m, m4Var.f8809n, m4Var.f8810o, m4Var.f8812q, m4Var.f8811p, m4Var.f8813r, m4Var.f8814s, m4Var.f8815t, m4Var.f8816u, m4Var.f8817v, m4Var.w, m4Var.f8820z, m4Var.f8790A, m4Var.f8818x, m4Var.f8819y, m4Var.f8791B, m4Var.f8792C, m4Var.f8793D, m4Var.f8794E, m4Var.f8795F, m4Var.f8796G);
            g2I.f8079c.a(true, true);
            try {
                g2I.f8084h.f8391h.m(c7059w);
            } catch (RemoteException e10) {
                C1005x.e("Exception in using media1 API", e10);
            }
        }

        @Override // z3.F.c
        public final void onMediaMetadataChanged(p509z3.y yVar) {
            G2 g2I = i();
            if (g2I == null) {
                return;
            }
            g2I.B();
            if (this.f8110b.get() == null) {
                return;
            }
            m4 m4Var = g2I.f8094s;
            p509z3.M m10 = m4Var.f8806j;
            boolean zP = m10.p();
            u4 u4Var = m4Var.f8799c;
            F3.m.y(zP || u4Var.f9050a.f86470b < m10.o());
            g2I.f8094s = new m4(m4Var.f8797a, m4Var.f8798b, u4Var, m4Var.f8800d, m4Var.f8801e, m4Var.f8802f, m4Var.f8803g, m4Var.f8804h, m4Var.f8805i, m4Var.l, m10, m4Var.f8807k, m4Var.f8808m, m4Var.f8809n, m4Var.f8810o, m4Var.f8812q, m4Var.f8811p, m4Var.f8813r, m4Var.f8814s, m4Var.f8815t, m4Var.f8816u, m4Var.f8817v, m4Var.w, m4Var.f8820z, m4Var.f8790A, m4Var.f8818x, m4Var.f8819y, yVar, m4Var.f8792C, m4Var.f8793D, m4Var.f8794E, m4Var.f8795F, m4Var.f8796G);
            g2I.f8079c.a(true, true);
            try {
                g2I.f8084h.f8391h.n();
            } catch (RemoteException e10) {
                C1005x.e("Exception in using media1 API", e10);
            }
        }

        @Override // z3.F.c
        public final void onPlayWhenReadyChanged(boolean z10, int i10) {
            G2 g2I = i();
            if (g2I == null) {
                return;
            }
            g2I.B();
            if (this.f8110b.get() == null) {
                return;
            }
            m4 m4Var = g2I.f8094s;
            g2I.f8094s = m4Var.d(i10, m4Var.f8820z, z10);
            g2I.f8079c.a(true, true);
            try {
                C1373a3.d dVar = g2I.f8084h.f8391h;
                dVar.t();
                C1373a3 c1373a3 = C1373a3.this;
                c1373a3.N(c1373a3.f8389f.f8095t);
            } catch (RemoteException e10) {
                C1005x.e("Exception in using media1 API", e10);
            }
        }

        @Override // z3.F.c
        public final void onPlaybackParametersChanged(p509z3.E e10) {
            G2 g2I = i();
            if (g2I == null) {
                return;
            }
            g2I.B();
            if (this.f8110b.get() == null) {
                return;
            }
            g2I.f8094s = g2I.f8094s.e(e10);
            g2I.f8079c.a(true, true);
            try {
                C1373a3.d dVar = g2I.f8084h.f8391h;
                dVar.t();
                C1373a3 c1373a3 = C1373a3.this;
                c1373a3.N(c1373a3.f8389f.f8095t);
            } catch (RemoteException e11) {
                C1005x.e("Exception in using media1 API", e11);
            }
        }

        @Override // z3.F.c
        public final void onPlaybackStateChanged(int i10) {
            G2 g2I = i();
            if (g2I == null) {
                return;
            }
            g2I.B();
            n4 n4Var = this.f8110b.get();
            if (n4Var == null) {
                return;
            }
            g2I.f8094s = g2I.f8094s.f(i10, n4Var.a());
            g2I.f8079c.a(true, true);
            try {
                C1373a3.d dVar = g2I.f8084h.f8391h;
                n4Var.a();
                dVar.t();
                C1373a3 c1373a3 = C1373a3.this;
                c1373a3.N(c1373a3.f8389f.f8095t);
            } catch (RemoteException e10) {
                C1005x.e("Exception in using media1 API", e10);
            }
        }

        @Override // z3.F.c
        public final void onPlaybackSuppressionReasonChanged(int i10) {
            G2 g2I = i();
            if (g2I == null) {
                return;
            }
            g2I.B();
            if (this.f8110b.get() == null) {
                return;
            }
            m4 m4Var = g2I.f8094s;
            g2I.f8094s = m4Var.d(m4Var.w, i10, m4Var.f8817v);
            g2I.f8079c.a(true, true);
            try {
                C1373a3.d dVar = g2I.f8084h.f8391h;
                dVar.t();
                C1373a3 c1373a3 = C1373a3.this;
                c1373a3.N(c1373a3.f8389f.f8095t);
            } catch (RemoteException e10) {
                C1005x.e("Exception in using media1 API", e10);
            }
        }

        @Override // z3.F.c
        public final void onPlayerError(p509z3.D d10) {
            G2 g2I = i();
            if (g2I == null) {
                return;
            }
            g2I.B();
            if (this.f8110b.get() == null) {
                return;
            }
            m4 m4Var = g2I.f8094s;
            p509z3.M m10 = m4Var.f8806j;
            boolean zP = m10.p();
            u4 u4Var = m4Var.f8799c;
            F3.m.y(zP || u4Var.f9050a.f86470b < m10.o());
            g2I.f8094s = new m4(d10, m4Var.f8798b, u4Var, m4Var.f8800d, m4Var.f8801e, m4Var.f8802f, m4Var.f8803g, m4Var.f8804h, m4Var.f8805i, m4Var.l, m10, m4Var.f8807k, m4Var.f8808m, m4Var.f8809n, m4Var.f8810o, m4Var.f8812q, m4Var.f8811p, m4Var.f8813r, m4Var.f8814s, m4Var.f8815t, m4Var.f8816u, m4Var.f8817v, m4Var.w, m4Var.f8820z, m4Var.f8790A, m4Var.f8818x, m4Var.f8819y, m4Var.f8791B, m4Var.f8792C, m4Var.f8793D, m4Var.f8794E, m4Var.f8795F, m4Var.f8796G);
            g2I.f8079c.a(true, true);
            try {
                C1373a3.d dVar = g2I.f8084h.f8391h;
                dVar.t();
                C1373a3 c1373a3 = C1373a3.this;
                c1373a3.N(c1373a3.f8389f.f8095t);
            } catch (RemoteException e10) {
                C1005x.e("Exception in using media1 API", e10);
            }
        }

        @Override // z3.F.c
        public final void onPlaylistMetadataChanged(p509z3.y yVar) {
            G2 g2I = i();
            if (g2I == null) {
                return;
            }
            g2I.B();
            g2I.f8094s = g2I.f8094s.g(yVar);
            g2I.f8079c.a(true, true);
            try {
                g2I.f8084h.f8391h.p(yVar);
            } catch (RemoteException e10) {
                C1005x.e("Exception in using media1 API", e10);
            }
        }

        @Override // z3.F.c
        public final void onPositionDiscontinuity(z3.F.d dVar, z3.F.d dVar2, int i10) {
            G2 g2I = i();
            if (g2I == null) {
                return;
            }
            g2I.B();
            if (this.f8110b.get() == null) {
                return;
            }
            g2I.f8094s = g2I.f8094s.h(dVar, dVar2, i10);
            g2I.f8079c.a(true, true);
            try {
                C1373a3.d dVar3 = g2I.f8084h.f8391h;
                dVar3.t();
                C1373a3 c1373a3 = C1373a3.this;
                c1373a3.N(c1373a3.f8389f.f8095t);
            } catch (RemoteException e10) {
                C1005x.e("Exception in using media1 API", e10);
            }
        }

        @Override // z3.F.c
        public final void onRenderedFirstFrame() {
            G2 g2I = i();
            if (g2I == null) {
                return;
            }
            g2I.B();
            C1419k<IBinder> c1419k = g2I.f8083g.f8626h;
            Uf.E<C1452q2.e> eF = c1419k.f();
            for (int i10 = 0; i10 < eF.size(); i10++) {
                C1452q2.e eVar = eF.get(i10);
                c1419k.h(eVar);
                g2I.f(eVar, new G8.m());
            }
        }

        @Override // z3.F.c
        public final void onRepeatModeChanged(int i10) {
            G2 g2I = i();
            if (g2I == null) {
                return;
            }
            g2I.B();
            if (this.f8110b.get() == null) {
                return;
            }
            g2I.f8094s = g2I.f8094s.i(i10);
            g2I.f8079c.a(true, true);
            try {
                g2I.f8084h.f8391h.q(i10);
            } catch (RemoteException e10) {
                C1005x.e("Exception in using media1 API", e10);
            }
        }

        @Override // z3.F.c
        public final void onSeekBackIncrementChanged(long j10) {
            G2 g2I = i();
            if (g2I == null) {
                return;
            }
            g2I.B();
            if (this.f8110b.get() == null) {
                return;
            }
            m4 m4Var = g2I.f8094s;
            p509z3.M m10 = m4Var.f8806j;
            boolean zP = m10.p();
            u4 u4Var = m4Var.f8799c;
            F3.m.y(zP || u4Var.f9050a.f86470b < m10.o());
            g2I.f8094s = new m4(m4Var.f8797a, m4Var.f8798b, u4Var, m4Var.f8800d, m4Var.f8801e, m4Var.f8802f, m4Var.f8803g, m4Var.f8804h, m4Var.f8805i, m4Var.l, m10, m4Var.f8807k, m4Var.f8808m, m4Var.f8809n, m4Var.f8810o, m4Var.f8812q, m4Var.f8811p, m4Var.f8813r, m4Var.f8814s, m4Var.f8815t, m4Var.f8816u, m4Var.f8817v, m4Var.w, m4Var.f8820z, m4Var.f8790A, m4Var.f8818x, m4Var.f8819y, m4Var.f8791B, j10, m4Var.f8793D, m4Var.f8794E, m4Var.f8795F, m4Var.f8796G);
            g2I.f8079c.a(true, true);
            try {
                g2I.f8084h.f8391h.getClass();
            } catch (RemoteException e10) {
                C1005x.e("Exception in using media1 API", e10);
            }
        }

        @Override // z3.F.c
        public final void onSeekForwardIncrementChanged(long j10) {
            G2 g2I = i();
            if (g2I == null) {
                return;
            }
            g2I.B();
            if (this.f8110b.get() == null) {
                return;
            }
            m4 m4Var = g2I.f8094s;
            p509z3.M m10 = m4Var.f8806j;
            boolean zP = m10.p();
            u4 u4Var = m4Var.f8799c;
            F3.m.y(zP || u4Var.f9050a.f86470b < m10.o());
            g2I.f8094s = new m4(m4Var.f8797a, m4Var.f8798b, u4Var, m4Var.f8800d, m4Var.f8801e, m4Var.f8802f, m4Var.f8803g, m4Var.f8804h, m4Var.f8805i, m4Var.l, m10, m4Var.f8807k, m4Var.f8808m, m4Var.f8809n, m4Var.f8810o, m4Var.f8812q, m4Var.f8811p, m4Var.f8813r, m4Var.f8814s, m4Var.f8815t, m4Var.f8816u, m4Var.f8817v, m4Var.w, m4Var.f8820z, m4Var.f8790A, m4Var.f8818x, m4Var.f8819y, m4Var.f8791B, m4Var.f8792C, j10, m4Var.f8794E, m4Var.f8795F, m4Var.f8796G);
            g2I.f8079c.a(true, true);
            try {
                g2I.f8084h.f8391h.getClass();
            } catch (RemoteException e10) {
                C1005x.e("Exception in using media1 API", e10);
            }
        }

        @Override // z3.F.c
        public final void onShuffleModeEnabledChanged(boolean z10) {
            G2 g2I = i();
            if (g2I == null) {
                return;
            }
            g2I.B();
            if (this.f8110b.get() == null) {
                return;
            }
            g2I.f8094s = g2I.f8094s.k(z10);
            g2I.f8079c.a(true, true);
            try {
                g2I.f8084h.f8391h.r(z10);
            } catch (RemoteException e10) {
                C1005x.e("Exception in using media1 API", e10);
            }
        }

        @Override // z3.F.c
        public final void onSurfaceSizeChanged(final int i10, final int i11) {
            G2 g2I = i();
            if (g2I == null) {
                return;
            }
            g2I.B();
            if (this.f8110b.get() == null) {
                return;
            }
            g2I.g(new e() { // from class: J4.J2
                @Override // J4.G2.e
                public final void c(C1452q2.d dVar, int i12) throws RemoteException {
                    dVar.y(i12, i10, i11);
                }
            });
        }

        @Override // z3.F.c
        public final void onTimelineChanged(p509z3.M m10, int i10) {
            G2 g2I = i();
            if (g2I == null) {
                return;
            }
            g2I.B();
            n4 n4Var = this.f8110b.get();
            if (n4Var == null) {
                return;
            }
            g2I.f8094s = g2I.f8094s.n(m10, n4Var.g(), i10);
            g2I.f8079c.a(false, true);
            try {
                g2I.f8084h.f8391h.s(m10);
            } catch (RemoteException e10) {
                C1005x.e("Exception in using media1 API", e10);
            }
        }

        @Override // z3.F.c
        public final void onTrackSelectionParametersChanged(p509z3.P p8) {
            G2 g2I = i();
            if (g2I == null) {
                return;
            }
            g2I.B();
            if (this.f8110b.get() == null) {
                return;
            }
            g2I.f8094s = g2I.f8094s.o(p8);
            g2I.f8079c.a(true, true);
            g2I.g(new C1358q());
        }

        @Override // z3.F.c
        public final void onTracksChanged(p509z3.Q q2) {
            G2 g2I = i();
            if (g2I == null) {
                return;
            }
            g2I.B();
            if (this.f8110b.get() == null) {
                return;
            }
            g2I.f8094s = g2I.f8094s.b(q2);
            g2I.f8079c.a(true, false);
            g2I.g(new J3.r());
        }

        @Override // z3.F.c
        public final void onVideoSizeChanged(p509z3.W w) {
            G2 g2I = i();
            if (g2I == null) {
                return;
            }
            g2I.B();
            m4 m4Var = g2I.f8094s;
            p509z3.M m10 = m4Var.f8806j;
            boolean zP = m10.p();
            u4 u4Var = m4Var.f8799c;
            F3.m.y(zP || u4Var.f9050a.f86470b < m10.o());
            g2I.f8094s = new m4(m4Var.f8797a, m4Var.f8798b, u4Var, m4Var.f8800d, m4Var.f8801e, m4Var.f8802f, m4Var.f8803g, m4Var.f8804h, m4Var.f8805i, w, m10, m4Var.f8807k, m4Var.f8808m, m4Var.f8809n, m4Var.f8810o, m4Var.f8812q, m4Var.f8811p, m4Var.f8813r, m4Var.f8814s, m4Var.f8815t, m4Var.f8816u, m4Var.f8817v, m4Var.w, m4Var.f8820z, m4Var.f8790A, m4Var.f8818x, m4Var.f8819y, m4Var.f8791B, m4Var.f8792C, m4Var.f8793D, m4Var.f8794E, m4Var.f8795F, m4Var.f8796G);
            g2I.f8079c.a(true, true);
            try {
                g2I.f8084h.f8391h.getClass();
            } catch (RemoteException e10) {
                C1005x.e("Exception in using media1 API", e10);
            }
        }

        @Override // z3.F.c
        public final void onVolumeChanged(float f10) {
            G2 g2I = i();
            if (g2I == null) {
                return;
            }
            g2I.B();
            g2I.f8094s = g2I.f8094s.p(f10);
            g2I.f8079c.a(true, true);
            try {
                g2I.f8084h.f8391h.getClass();
            } catch (RemoteException e10) {
                C1005x.e("Exception in using media1 API", e10);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface e {
        void c(C1452q2.d dVar, int i10) throws RemoteException;
    }

    public G2(C1452q2 c1452q2, Context context, String str, p509z3.F f10, PendingIntent pendingIntent, Uf.l0 l0Var, Uf.l0 l0Var2, Uf.l0 l0Var3, C1452q2.b bVar, Bundle bundle, Bundle bundle2, InterfaceC0989g interfaceC0989g, boolean z10, boolean z11) {
        C1005x.f("Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.10.1] [" + C3.d0.f1724e + "]");
        this.f8087k = c1452q2;
        this.f8082f = context;
        this.f8085i = str;
        this.f8096u = pendingIntent;
        this.f8074B = l0Var;
        this.f8075C = l0Var2;
        this.f8093r = l0Var3;
        this.f8081e = bVar;
        this.f8076D = bundle2;
        this.f8088m = interfaceC0989g;
        this.f8091p = z10;
        this.f8092q = z11;
        i4 i4Var = new i4(this);
        this.f8083g = i4Var;
        this.f8090o = new Handler(Looper.getMainLooper());
        Looper applicationLooper = f10.getApplicationLooper();
        Handler handler = new Handler(applicationLooper);
        this.l = handler;
        this.f8094s = m4.f8755H;
        this.f8079c = new c(applicationLooper);
        this.f8080d = new b(applicationLooper);
        Uri uriD = d(str);
        this.f8078b = uriD;
        C1373a3 c1373a3 = new C1373a3(this, uriD, handler, bundle, z10, l0Var, l0Var2, c1452q2 instanceof A1.b ? C1452q2.c.f8951f : C1452q2.c.f8950e, C1452q2.c.f8952g, bundle2);
        this.f8084h = c1373a3;
        this.f8086j = new w4(Process.myUid(), 1010001300, 9, context.getPackageName(), i4Var, bundle, c1373a3.l.f10471a.f10481c.f10495b);
        n4 n4Var = new n4(f10);
        this.f8095t = n4Var;
        C3.d0.S(handler, new C3.B(this, 1, n4Var));
        this.f8100z = 3000L;
        this.f8089n = new B2(this, 0);
        C3.d0.S(handler, new C2(this, 0));
    }

    public static void a(G2 g10) {
        synchronized (g10.f8077a) {
            try {
                if (g10.f8099y) {
                    return;
                }
                final u4 u4VarG = g10.f8095t.g();
                if (!g10.f8079c.hasMessages(1) && k4.a(u4VarG, g10.f8094s.f8799c)) {
                    C1419k<IBinder> c1419k = g10.f8083g.f8626h;
                    Uf.E<C1452q2.e> eF = c1419k.f();
                    for (int i10 = 0; i10 < eF.size(); i10++) {
                        final C1452q2.e eVar = eF.get(i10);
                        c1419k.h(eVar);
                        final boolean zL = c1419k.l(eVar, 16);
                        final boolean zL2 = c1419k.l(eVar, 17);
                        g10.f(eVar, new e() { // from class: J4.w2
                            @Override // J4.G2.e
                            public final void c(C1452q2.d dVar, int i11) throws RemoteException {
                                dVar.b(i11, u4VarG, zL, zL2, eVar.f8959c);
                            }
                        });
                    }
                    try {
                        g10.f8084h.f8391h.b(0, u4VarG, true, true, 0);
                    } catch (RemoteException e10) {
                        C1005x.e("Exception in using media1 API", e10);
                    }
                }
                g10.A();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static Uri d(String str) {
        Uri.Builder builderAuthority = new Uri.Builder().scheme("androidx").authority("media3.session");
        if (str == null) {
            str = "";
        }
        return builderAuthority.appendPath(str).build();
    }

    public static boolean q(C1452q2.e eVar) {
        return eVar != null && Objects.equals(eVar.f8957a.f10503a.f10504a, "com.android.systemui");
    }

    public final void A() {
        Handler handler = this.l;
        B2 b10 = this.f8089n;
        handler.removeCallbacks(b10);
        if (this.f8092q) {
            long j10 = this.f8100z;
            if (j10 > 0) {
                if (this.f8095t.isPlaying() || this.f8095t.isLoading()) {
                    handler.postDelayed(b10, j10);
                }
            }
        }
    }

    public final void B() {
        if (Looper.myLooper() != this.l.getLooper()) {
            throw new IllegalStateException("Player callback method is called from a wrong thread. See javadoc of MediaSession for details.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0047  */
    /* JADX WARN: Code duplicated, block: B:26:0x004e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0063  */
    /* JADX WARN: Code duplicated, block: B:31:0x006b  */
    /* JADX WARN: Code duplicated, block: B:32:0x0072  */
    public final boolean b(KeyEvent keyEvent, boolean z10, final boolean z11) {
        final Runnable f10;
        final C1452q2.e eVarI = this.f8087k.f8937a.i();
        if (eVarI == null) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if ((keyCode == 85 || keyCode == 79) && z10) {
            keyCode = 87;
        }
        if (keyCode == 79) {
            if (!this.f8095t.getPlayWhenReady()) {
                f10 = new E2(this, 0, eVarI);
            } else {
                f10 = new F2(this, 0, eVarI);
            }
        } else if (keyCode == 126) {
            f10 = new RunnableC1466t2(this, 0, eVarI);
        } else if (keyCode == 127) {
            f10 = new RunnableC1473v(this, 1, eVarI);
        } else if (keyCode == 272) {
            f10 = new RunnableC1478w(this, 1, eVarI);
        } else if (keyCode != 273) {
            switch (keyCode) {
                case 85:
                    if (!this.f8095t.getPlayWhenReady()) {
                        f10 = new F2(this, 0, eVarI);
                    } else {
                        f10 = new E2(this, 0, eVarI);
                    }
                    break;
                case 86:
                    f10 = new RunnableC0987e(this, 2, eVarI);
                    break;
                case 87:
                    f10 = new RunnableC1478w(this, 1, eVarI);
                    break;
                case 88:
                    f10 = new RunnableC1471u2(this, 0, eVarI);
                    break;
                case 89:
                    f10 = new RunnableC0986d(this, 1, eVarI);
                    break;
                case 90:
                    f10 = new RunnableC0985c(this, 1, eVarI);
                    break;
                default:
                    return false;
            }
        } else {
            f10 = new RunnableC1471u2(this, 0, eVarI);
        }
        C3.d0.S(this.l, new Runnable() { // from class: J4.v2
            @Override // java.lang.Runnable
            public final void run() {
                G2 g10 = this.f9067a;
                g10.getClass();
                C1452q2.e eVar = eVarI;
                if (z11) {
                    g10.e(eVar, new Fd.b(new r4("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", Bundle.EMPTY)));
                }
                f10.run();
                g10.f8083g.f8626h.d(eVar);
            }
        });
        return true;
    }

    public ServiceC1438n3 c(K4.A.h hVar) {
        ServiceC1438n3 serviceC1438n3 = new ServiceC1438n3(this);
        serviceC1438n3.l(hVar);
        return serviceC1438n3;
    }

    public final Zf.q<v4> e(C1452q2.e eVar, e eVar2) {
        int i10;
        Zf.q<v4> qVarJ1;
        i4 i4Var = this.f8083g;
        try {
            q4 q4VarJ = i4Var.f8626h.j(eVar);
            if (q4VarJ != null) {
                q4.a aVarA = q4VarJ.a(f8071E);
                i10 = aVarA.f8974h;
                qVarJ1 = aVarA;
            } else {
                if (!n(eVar)) {
                    return Zf.m.j1(new v4(-100));
                }
                i10 = 0;
                qVarJ1 = Zf.m.j1(new v4(0));
            }
            C1452q2.d dVar = eVar.f8960d;
            if (dVar != null) {
                eVar2.c(dVar, i10);
            }
            return qVarJ1;
        } catch (DeadObjectException unused) {
            i4Var.f8626h.o(eVar);
            return Zf.m.j1(new v4(-100));
        } catch (RemoteException e10) {
            C1005x.h("Exception in " + eVar, e10);
            return Zf.m.j1(new v4(-1));
        }
    }

    public final void f(C1452q2.e eVar, e eVar2) {
        int iB;
        i4 i4Var = this.f8083g;
        try {
            q4 q4VarJ = i4Var.f8626h.j(eVar);
            if (q4VarJ != null) {
                iB = q4VarJ.b();
            } else if (!n(eVar)) {
                return;
            } else {
                iB = 0;
            }
            C1452q2.d dVar = eVar.f8960d;
            if (dVar != null) {
                eVar2.c(dVar, iB);
            }
        } catch (DeadObjectException unused) {
            i4Var.f8626h.o(eVar);
        } catch (RemoteException e10) {
            C1005x.h("Exception in " + eVar, e10);
        }
    }

    public final void g(e eVar) {
        Uf.E<C1452q2.e> eF = this.f8083g.f8626h.f();
        for (int i10 = 0; i10 < eF.size(); i10++) {
            f(eF.get(i10), eVar);
        }
        try {
            eVar.c(this.f8084h.f8391h, 0);
        } catch (RemoteException e10) {
            C1005x.e("Exception in using media1 API", e10);
        }
    }

    public Uf.l0 h() {
        Uf.E<C1452q2.e> eF = this.f8083g.f8626h.f();
        Uf.E<C1452q2.e> eF2 = this.f8084h.f8388e.f();
        Uf.E.a aVarU = Uf.E.u(eF2.size() + eF.size());
        if (!this.f8073A) {
            aVarU.e(eF);
            aVarU.e(eF2);
            return aVarU.g();
        }
        for (int i10 = 0; i10 < eF.size(); i10++) {
            C1452q2.e eVar = eF.get(i10);
            if (!q(eVar)) {
                aVarU.c(eVar);
            }
        }
        for (int i11 = 0; i11 < eF2.size(); i11++) {
            C1452q2.e eVar2 = eF2.get(i11);
            if (!q(eVar2)) {
                aVarU.c(eVar2);
            }
        }
        return aVarU.g();
    }

    public final C1452q2.e i() {
        Uf.E<C1452q2.e> eF = this.f8083g.f8626h.f();
        for (int i10 = 0; i10 < eF.size(); i10++) {
            C1452q2.e eVar = eF.get(i10);
            if (o(eVar)) {
                return eVar;
            }
        }
        return null;
    }

    public final MediaSession.Token j() {
        return this.f8084h.l.f10471a.f10481c.f10495b;
    }

    public final C1452q2.e k() {
        Uf.E<C1452q2.e> eF = this.f8084h.f8388e.f();
        for (int i10 = 0; i10 < eF.size(); i10++) {
            C1452q2.e eVar = eF.get(i10);
            if (q(eVar)) {
                return eVar;
            }
        }
        Uf.E<C1452q2.e> eF2 = this.f8083g.f8626h.f();
        for (int i11 = 0; i11 < eF2.size(); i11++) {
            C1452q2.e eVar2 = eF2.get(i11);
            if (q(eVar2)) {
                return eVar2;
            }
        }
        return null;
    }

    public final void l(z3.F.a aVar) {
        this.f8079c.a(false, false);
        g(new H0(aVar));
        try {
            C1373a3.d dVar = this.f8084h.f8391h;
            C7052o c7052o = this.f8094s.f8814s;
            dVar.l();
        } catch (RemoteException e10) {
            C1005x.e("Exception in using media1 API", e10);
        }
    }

    public final void m(C1452q2.e eVar, boolean z10) {
        AbstractServiceC1423k3.a aVar = this.w;
        Zf.q<Boolean> qVarA = aVar != null ? aVar.a(this.f8087k) : Zf.m.j1(Boolean.TRUE);
        qVarA.o(new Zf.m.a(qVarA, new a(eVar, z10)), new ExecutorC1491y2(this));
    }

    public boolean n(C1452q2.e eVar) {
        return this.f8083g.f8626h.k(eVar) || this.f8084h.f8388e.k(eVar);
    }

    public final boolean o(C1452q2.e eVar) {
        return Objects.equals(eVar.f8957a.f10503a.f10504a, this.f8082f.getPackageName()) && eVar.f8958b != 0 && new Bundle(eVar.f8961e).getBoolean("androidx.media3.session.MediaNotificationManager", false);
    }

    public final boolean p() {
        boolean z10;
        synchronized (this.f8077a) {
            z10 = this.f8099y;
        }
        return z10;
    }

    public final Zf.q r(C1452q2.e eVar, Uf.l0 l0Var) {
        return this.f8081e.c(this.f8087k, z(eVar), l0Var);
    }

    public final C1452q2.c s(C1452q2.e eVar) {
        Uf.E eY;
        boolean z10 = this.f8073A;
        C1452q2 c1452q2 = this.f8087k;
        C1373a3 c1373a3 = this.f8084h;
        if (z10 && q(eVar)) {
            c1373a3.getClass();
            s4 s4Var = C1452q2.c.f8950e;
            boolean z11 = c1452q2 instanceof A1.b;
            s4 s4Var2 = c1373a3.f8405x;
            s4Var2.getClass();
            z3.F.a aVar = c1373a3.f8406y;
            aVar.getClass();
            Uf.E eY2 = null;
            if (c1373a3.w.isEmpty()) {
                Uf.E<C1394f> e10 = c1373a3.f8404v;
                eY2 = e10 == null ? null : Uf.E.y(e10);
                eY = null;
            } else {
                Uf.E<C1394f> e11 = c1373a3.w;
                eY = e11 == null ? null : Uf.E.y(e11);
            }
            return new C1452q2.c(s4Var2, aVar, eY2, eY);
        }
        C1452q2.c cVarF = this.f8081e.f(c1452q2, eVar);
        if (o(eVar)) {
            this.f8073A = true;
            Uf.E<C1394f> e12 = cVarF.f8956d;
            if (e12 == null) {
                e12 = c1452q2.f8937a.f8075C;
            }
            if (e12.isEmpty()) {
                Uf.E<C1394f> e13 = cVarF.f8955c;
                if (e13 == null) {
                    e13 = c1452q2.f8937a.f8074B;
                }
                c1373a3.f8404v = e13;
            } else {
                c1373a3.w = e12;
                c1373a3.M();
            }
            c1373a3.J(cVarF.f8953a, cVarF.f8954b);
        }
        return cVarF;
    }

    public final Zf.q t(C1452q2.e eVar, r4 r4Var, Bundle bundle) {
        Zf.q qVarM4a = this.f8081e.m4a(this.f8087k, z(eVar), r4Var, bundle);
        F3.m.u(qVarM4a, "Callback.onCustomCommandOnHandler must return non-null future");
        return qVarM4a;
    }

    public void u(C1452q2.e eVar) {
        if (this.f8073A) {
            if (q(eVar)) {
                return;
            }
            if (o(eVar)) {
                this.f8073A = false;
            }
        }
        this.f8081e.j(this.f8087k, eVar);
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
    public final boolean v(C1452q2.e eVar, Intent intent) {
        boolean z10;
        C1373a3 c1373a3;
        Bundle extras = intent.getExtras();
        I2 i10 = null;
        KeyEvent keyEvent = (extras == null || !extras.containsKey("android.intent.extra.KEY_EVENT")) ? null : (KeyEvent) extras.getParcelable("android.intent.extra.KEY_EVENT");
        ComponentName component = intent.getComponent();
        if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON")) {
            Context context = this.f8082f;
            if ((component == null || Objects.equals(component.getPackageName(), context.getPackageName())) && keyEvent != null) {
                B();
                this.f8081e.i(this.f8087k, eVar, intent);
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
                int i11 = eVar.f8958b;
                b bVar = this.f8080d;
                if (keyCode2 == 79 || keyCode2 == 85) {
                    if (!zHasSystemFeature && i11 == 0 && keyEvent.getRepeatCount() == 0) {
                        I2 i12 = bVar.f8104a;
                        if (i12 == null) {
                            I2 i13 = new I2(bVar, eVar, keyEvent, 0);
                            bVar.f8104a = i13;
                            bVar.postDelayed(i13, ViewConfiguration.getDoubleTapTimeout());
                            return true;
                        }
                        if (i12 != null) {
                            bVar.removeCallbacks(i12);
                            bVar.f8104a = null;
                        }
                        z10 = true;
                    } else {
                        I2 i14 = bVar.f8104a;
                        if (i14 != null) {
                            bVar.removeCallbacks(i14);
                            I2 i15 = bVar.f8104a;
                            bVar.f8104a = null;
                            i10 = i15;
                        }
                        if (i10 != null) {
                            C3.d0.S(bVar, i10);
                        }
                    }
                    if (!this.f8073A) {
                        boolean booleanExtra = intent.getBooleanExtra("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", false);
                        if (keyEvent.getRepeatCount() <= 0 || b(keyEvent, z10, booleanExtra)) {
                            return true;
                        }
                    } else {
                        c1373a3 = this.f8084h;
                        if ((keyCode2 != 85 || keyCode2 == 79) && z10) {
                            c1373a3.x();
                            return true;
                        }
                        if (i11 != 0) {
                            c1373a3.l.f10472b.f10650a.f10659a.dispatchMediaButtonEvent(keyEvent);
                            return true;
                        }
                    }
                } else {
                    I2 i16 = bVar.f8104a;
                    if (i16 != null) {
                        bVar.removeCallbacks(i16);
                        I2 i17 = bVar.f8104a;
                        bVar.f8104a = null;
                        i10 = i17;
                    }
                    if (i10 != null) {
                        C3.d0.S(bVar, i10);
                    }
                }
                z10 = false;
                if (!this.f8073A) {
                    boolean booleanExtra2 = intent.getBooleanExtra("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", false);
                    if (keyEvent.getRepeatCount() <= 0) {
                    }
                    return true;
                }
                c1373a3 = this.f8084h;
                if (keyCode2 != 85) {
                    c1373a3.x();
                    return true;
                }
                c1373a3.x();
                return true;
                if (i11 != 0) {
                    c1373a3.l.f10472b.f10650a.f10659a.dispatchMediaButtonEvent(keyEvent);
                    return true;
                }
            }
        }
        return false;
    }

    public final void w(C1452q2.e eVar, z3.F.a aVar) {
        this.f8081e.k(this.f8087k, z(eVar), aVar);
    }

    public final Zf.q x(C1452q2.e eVar, Uf.l0 l0Var, int i10, long j10) {
        return this.f8081e.h(this.f8087k, z(eVar), l0Var, i10, j10);
    }

    public final void y() {
        String str;
        StringBuilder sb2 = new StringBuilder("Release ");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" [AndroidXMedia3/1.10.1] [");
        sb2.append(C3.d0.f1724e);
        sb2.append("] [");
        HashSet<String> hashSet = p509z3.x.f87120a;
        synchronized (p509z3.x.class) {
            str = p509z3.x.f87121b;
        }
        sb2.append(str);
        sb2.append("]");
        C1005x.f(sb2.toString());
        synchronized (this.f8077a) {
            try {
                if (this.f8099y) {
                    return;
                }
                this.f8099y = true;
                b bVar = this.f8080d;
                I2 i10 = bVar.f8104a;
                if (i10 != null) {
                    bVar.removeCallbacks(i10);
                    bVar.f8104a = null;
                }
                this.l.removeCallbacksAndMessages(null);
                try {
                    C3.d0.S(this.l, new Runnable() { // from class: J4.s2
                        @Override // java.lang.Runnable
                        public final void run() {
                            G2 g10 = this.f8997a;
                            G2.d dVar = g10.f8097v;
                            if (dVar != null) {
                                g10.f8095t.m(dVar);
                            }
                        }
                    });
                } catch (Exception e10) {
                    C1005x.h("Exception thrown while closing", e10);
                }
                C1373a3 c1373a3 = this.f8084h;
                int i11 = Build.VERSION.SDK_INT;
                G2 g10 = c1373a3.f8389f;
                K4.A a10 = c1373a3.l;
                if (i11 < 31) {
                    ComponentName componentName = c1373a3.f8396n;
                    if (componentName == null) {
                        a10.f10471a.f10479a.setMediaButtonReceiver(null);
                    } else {
                        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", g10.f8078b);
                        intent.setComponent(componentName);
                        a10.f10471a.f10479a.setMediaButtonReceiver(PendingIntent.getBroadcast(g10.f8082f, 0, intent, C1373a3.f8387z));
                    }
                }
                C1373a3.f fVar = c1373a3.f8395m;
                if (fVar != null) {
                    g10.f8082f.unregisterReceiver(fVar);
                }
                C1384d c1384d = c1373a3.f8394k;
                if (c1384d != null && !c1384d.f8472f.getAndSet(true)) {
                    c1384d.f8469c.execute(new RunnableC1369a(c1384d, 0));
                }
                K4.A.f fVar2 = a10.f10471a;
                fVar2.f10484f.kill();
                MediaSession mediaSession = fVar2.f10479a;
                mediaSession.setCallback(null);
                fVar2.f10480b.f10490g.clear();
                mediaSession.release();
                i4 i4Var = this.f8083g;
                C1419k<IBinder> c1419k = i4Var.f8626h;
                for (C1452q2.e eVar : c1419k.f()) {
                    c1419k.o(eVar);
                    C1452q2.d dVar = eVar.f8960d;
                    if (dVar != null) {
                        dVar.B();
                    }
                }
                Set<C1452q2.e> set = i4Var.f8627i;
                Iterator<C1452q2.e> it = set.iterator();
                while (it.hasNext()) {
                    C1452q2.d dVar2 = it.next().f8960d;
                    if (dVar2 != null) {
                        dVar2.B();
                    }
                }
                set.clear();
                i4Var.f8625g.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final C1452q2.e z(C1452q2.e eVar) {
        C1452q2.e eVarI;
        return (this.f8073A && q(eVar) && (eVarI = i()) != null) ? eVarI : eVar;
    }
}
