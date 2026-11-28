package p481X3;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import com.google.android.exoplayer2.C16311C;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import p047C3.C0498L;
import p047C3.C0503Q;
import p047C3.C0504S;
import p047C3.C0505T;
import p047C3.C0519d0;
import p047C3.C0545s;
import p047C3.C0550x;
import p047C3.InterfaceC0530j;
import p047C3.InterfaceC0546t;
import p112F3.C1255m;
import p174I3.ExecutorC2199T;
import p174I3.RunnableC2254y;
import p196J4.RunnableC2659Y0;
import p196J4.RunnableC2664Z0;
import p413Tf.C6477s;
import p413Tf.InterfaceC6476r;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;
import p533Zf.EnumC8288h;
import p987z3.C25721W;
import p987z3.C25733l;
import p987z3.C25739r;
import p987z3.InterfaceC25719U;
import p987z3.InterfaceC25720V;

/* JADX INFO: renamed from: X3.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7644k implements InterfaceC25720V.b {

    /* JADX INFO: renamed from: u */
    public static final ExecutorC7635b f26023u = new ExecutorC7635b();

    /* JADX INFO: renamed from: a */
    public final Context f26024a;

    /* JADX INFO: renamed from: b */
    public final f f26025b;

    /* JADX INFO: renamed from: c */
    public final SparseArray<c> f26026c;

    /* JADX INFO: renamed from: d */
    public final boolean f26027d;

    /* JADX INFO: renamed from: e */
    public final C7638e f26028e;

    /* JADX INFO: renamed from: f */
    public final C0503Q f26029f;

    /* JADX INFO: renamed from: g */
    public final CopyOnWriteArraySet<d> f26030g;

    /* JADX INFO: renamed from: h */
    public final long f26031h;

    /* JADX INFO: renamed from: i */
    public final C7649p f26032i;

    /* JADX INFO: renamed from: j */
    public C0505T<g> f26033j = new C0505T<>();

    /* JADX INFO: renamed from: k */
    public final C25739r f26034k;

    /* JADX INFO: renamed from: l */
    public InterfaceC0546t f26035l;

    /* JADX INFO: renamed from: m */
    public InterfaceC7647n f26036m;

    /* JADX INFO: renamed from: n */
    public Pair<Surface, C0498L> f26037n;

    /* JADX INFO: renamed from: o */
    public int f26038o;

    /* JADX INFO: renamed from: p */
    public int f26039p;

    /* JADX INFO: renamed from: q */
    public long f26040q;

    /* JADX INFO: renamed from: r */
    public boolean f26041r;

    /* JADX INFO: renamed from: s */
    public int f26042s;

    /* JADX INFO: renamed from: t */
    public int f26043t;

    /* JADX INFO: renamed from: X3.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Context f26044a;

        /* JADX INFO: renamed from: b */
        public final C7648o f26045b;

        /* JADX INFO: renamed from: c */
        public f f26046c;

        /* JADX INFO: renamed from: d */
        public boolean f26047d;

        /* JADX INFO: renamed from: f */
        public boolean f26049f;

        /* JADX INFO: renamed from: g */
        public long f26050g = 15000;

        /* JADX INFO: renamed from: h */
        public final C7649p f26051h = new C7649p();

        /* JADX INFO: renamed from: e */
        public C0503Q f26048e = InterfaceC0530j.f1762a;

        public a(Context context, C7648o c7648o) {
            this.f26044a = context.getApplicationContext();
            this.f26045b = c7648o;
        }
    }

    /* JADX INFO: renamed from: X3.k$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b implements InterfaceC7633J.a {
        public b() {
        }

        @Override // p481X3.InterfaceC7633J.a
        /* JADX INFO: renamed from: a */
        public final void mo10132a() {
            Iterator<d> it = C7644k.this.f26030g.iterator();
            while (it.hasNext()) {
                it.next().mo10168a();
            }
        }

        @Override // p481X3.InterfaceC7633J.a
        /* JADX INFO: renamed from: d */
        public final void mo10134d() {
            Iterator<d> it = C7644k.this.f26030g.iterator();
            while (it.hasNext()) {
                it.next().mo10169d();
            }
        }

        @Override // p481X3.InterfaceC7633J.a
        public final void onVideoSizeChanged(C25721W c25721w) {
            Iterator<d> it = C7644k.this.f26030g.iterator();
            while (it.hasNext()) {
                it.next().onVideoSizeChanged(c25721w);
            }
        }
    }

    /* JADX INFO: renamed from: X3.k$c */
    /* JADX INFO: compiled from: MusicApp */
    public final class c implements InterfaceC7633J, d {

        /* JADX INFO: renamed from: a */
        public final int f26053a;

        /* JADX INFO: renamed from: b */
        public AbstractC6765E<Object> f26054b;

        /* JADX INFO: renamed from: c */
        public C25739r f26055c;

        /* JADX INFO: renamed from: d */
        public long f26056d;

        /* JADX INFO: renamed from: e */
        public long f26057e;

        /* JADX INFO: renamed from: f */
        public int f26058f;

        /* JADX INFO: renamed from: g */
        public InterfaceC7633J.a f26059g;

        /* JADX INFO: renamed from: h */
        public Executor f26060h;

        /* JADX INFO: renamed from: i */
        public boolean f26061i;

        public c(Context context) {
            this.f26053a = C0519d0.m965J(context) ? 1 : 5;
            AbstractC6765E.b bVar = AbstractC6765E.f22962b;
            this.f26054b = C6809l0.f23112e;
            this.f26057e = C16311C.TIME_UNSET;
            this.f26059g = InterfaceC7633J.a.f25919a;
            this.f26060h = C7644k.f26023u;
        }

        @Override // p481X3.C7644k.d
        /* JADX INFO: renamed from: a */
        public final void mo10168a() {
            InterfaceC7633J.a aVar = this.f26059g;
            Executor executor = this.f26060h;
            Objects.requireNonNull(aVar);
            executor.execute(new RunnableC2664Z0(aVar, 2));
        }

        @Override // p481X3.InterfaceC7633J
        /* JADX INFO: renamed from: b */
        public final void mo10112b() {
            if (this.f26061i) {
                C7644k.m10166a(C7644k.this, false);
                throw null;
            }
        }

        @Override // p481X3.InterfaceC7633J
        /* JADX INFO: renamed from: c */
        public final Surface mo10113c() {
            C1255m.m2211y(this.f26061i);
            throw null;
        }

        @Override // p481X3.C7644k.d
        /* JADX INFO: renamed from: d */
        public final void mo10169d() {
            InterfaceC7633J.a aVar = this.f26059g;
            Executor executor = this.f26060h;
            Objects.requireNonNull(aVar);
            executor.execute(new RunnableC2659Y0(aVar, 1));
        }

        @Override // p481X3.InterfaceC7633J
        /* JADX INFO: renamed from: e */
        public final void mo10114e(long j10) {
            this.f26056d = j10;
        }

        @Override // p481X3.InterfaceC7633J
        /* JADX INFO: renamed from: f */
        public final void mo10115f() {
            long j10 = this.f26057e;
            C7644k c7644k = C7644k.this;
            if (c7644k.f26040q >= j10) {
                c7644k.f26028e.mo10115f();
                c7644k.f26041r = true;
            }
        }

        @Override // p481X3.InterfaceC7633J
        /* JADX INFO: renamed from: g */
        public final void mo10116g(List<Object> list) {
            if (this.f26054b.equals(list)) {
                return;
            }
            this.f26054b = AbstractC6765E.m9125y(list);
            C25739r c25739r = this.f26055c;
            if (c25739r != null) {
                m10170w(c25739r);
            }
        }

        @Override // p481X3.InterfaceC7633J
        /* JADX INFO: renamed from: h */
        public final boolean mo10117h(boolean z10) {
            boolean z11 = false;
            boolean z12 = z10 && this.f26061i;
            C7644k c7644k = C7644k.this;
            if (z12 && c7644k.f26038o == 0) {
                z11 = true;
            }
            return c7644k.f26028e.f25925a.m10173b(z11);
        }

        @Override // p481X3.InterfaceC7633J
        /* JADX INFO: renamed from: i */
        public final void mo10118i() {
            C7644k c7644k = C7644k.this;
            int iM928h = c7644k.f26033j.m928h();
            C7638e c7638e = c7644k.f26028e;
            if (iM928h == 0) {
                c7638e.mo10118i();
                return;
            }
            C0505T<g> c0505t = new C0505T<>();
            boolean z10 = true;
            while (c7644k.f26033j.m928h() > 0) {
                g gVarM925e = c7644k.f26033j.m925e();
                gVarM925e.getClass();
                if (z10) {
                    int i10 = gVarM925e.f26066b;
                    if (i10 == 0 || i10 == 1) {
                        gVarM925e = new g(gVarM925e.f26065a, 0, gVarM925e.f26067c);
                    } else {
                        c7638e.mo10118i();
                    }
                    z10 = false;
                }
                c0505t.m921a(gVarM925e.f26067c, gVarM925e);
            }
            c7644k.f26033j = c0505t;
        }

        @Override // p481X3.InterfaceC7633J
        public final boolean isEnded() {
            if (!this.f26061i) {
                return false;
            }
            C7644k c7644k = C7644k.this;
            return c7644k.f26038o == 0 && c7644k.f26041r && c7644k.f26028e.isEnded();
        }

        @Override // p481X3.InterfaceC7633J
        public final boolean isInitialized() {
            return this.f26061i;
        }

        @Override // p481X3.InterfaceC7633J
        /* JADX INFO: renamed from: j */
        public final void mo10119j(float f10) {
            C7644k c7644k = C7644k.this;
            c7644k.f26032i.m10182c(f10);
            c7644k.f26028e.mo10119j(f10);
        }

        @Override // p481X3.InterfaceC7633J
        /* JADX INFO: renamed from: k */
        public final void mo10120k(C25739r c25739r, long j10, int i10, List list) {
            C1255m.m2211y(this.f26061i);
            this.f26054b = AbstractC6765E.m9125y(list);
            this.f26055c = c25739r;
            C7644k c7644k = C7644k.this;
            c7644k.f26041r = false;
            m10170w(c25739r);
            long j11 = this.f26057e;
            boolean z10 = j11 == C16311C.TIME_UNSET;
            if (c7644k.f26027d || z10) {
                long j12 = z10 ? -4611686018427387904L : j11 + 1;
                c7644k.f26033j.m921a(j12, new g(j10 + this.f26056d, i10, j12));
            }
        }

        @Override // p481X3.InterfaceC7633J
        /* JADX INFO: renamed from: l */
        public final void mo10121l() {
            C7644k c7644k = C7644k.this;
            if (c7644k.f26027d) {
                c7644k.f26028e.mo10121l();
            }
        }

        @Override // p481X3.InterfaceC7633J
        /* JADX INFO: renamed from: m */
        public final void mo10122m() {
            C7644k c7644k = C7644k.this;
            if (c7644k.f26027d) {
                c7644k.f26028e.mo10122m();
            }
        }

        @Override // p481X3.InterfaceC7633J
        /* JADX INFO: renamed from: n */
        public final void mo10123n(int i10) {
            C7644k.this.f26028e.mo10123n(i10);
        }

        @Override // p481X3.InterfaceC7633J
        /* JADX INFO: renamed from: o */
        public final void mo10124o() {
            C7644k c7644k = C7644k.this;
            c7644k.getClass();
            C0498L c0498l = C0498L.f1634c;
            c7644k.m10167b(null, c0498l.f1635a, c0498l.f1636b);
            c7644k.f26037n = null;
        }

        @Override // p481X3.C7644k.d
        public final void onVideoSizeChanged(C25721W c25721w) {
            this.f26060h.execute(new RunnableC7645l(this.f26059g, 0, c25721w));
        }

        @Override // p481X3.InterfaceC7633J
        /* JADX INFO: renamed from: p */
        public final void mo10125p(Surface surface, C0498L c0498l) {
            C7644k c7644k = C7644k.this;
            Pair<Surface, C0498L> pair = c7644k.f26037n;
            if (pair != null && ((Surface) pair.first).equals(surface) && ((C0498L) c7644k.f26037n.second).equals(c0498l)) {
                return;
            }
            c7644k.f26037n = Pair.create(surface, c0498l);
            c7644k.m10167b(surface, c0498l.f1635a, c0498l.f1636b);
        }

        @Override // p481X3.InterfaceC7633J
        /* JADX INFO: renamed from: q */
        public final void mo10126q(boolean z10) {
            boolean z11 = this.f26061i;
            C7644k c7644k = C7644k.this;
            if (z11) {
                throw null;
            }
            this.f26057e = C16311C.TIME_UNSET;
            C7644k.m10166a(c7644k, z10);
        }

        @Override // p481X3.InterfaceC7633J
        /* JADX INFO: renamed from: r */
        public final boolean mo10127r(long j10, C7642i.a aVar) {
            int i10;
            C1255m.m2211y(this.f26061i);
            long j11 = j10 + this.f26056d;
            C7644k c7644k = C7644k.this;
            C7649p c7649p = c7644k.f26032i;
            long j12 = c7649p.f26088a;
            long j13 = j12 == C16311C.TIME_UNSET ? -9223372036854775807L : (long) (((j11 - j12) * c7649p.f26090c) + c7649p.f26089b);
            if (j13 != C16311C.TIME_UNSET) {
                long j14 = c7644k.f26031h;
                if (j14 != C16311C.TIME_UNSET && j13 < j14 && (i10 = this.f26058f) < 2) {
                    this.f26058f = i10 + 1;
                    aVar.mo10136b();
                    return true;
                }
            }
            int i11 = c7644k.f26042s;
            if (i11 == -1 || i11 != c7644k.f26043t) {
                return false;
            }
            throw null;
        }

        @Override // p481X3.InterfaceC7633J
        public final void release() {
            C7644k c7644k = C7644k.this;
            if (c7644k.f26039p == 2) {
                return;
            }
            InterfaceC0546t interfaceC0546t = c7644k.f26035l;
            if (interfaceC0546t != null) {
                interfaceC0546t.mo914b();
            }
            c7644k.f26037n = null;
            c7644k.f26039p = 2;
        }

        @Override // p481X3.InterfaceC7633J
        public final void render(long j10, long j11) throws InterfaceC7633J.c {
            C7644k.this.f26028e.render(j10 + this.f26056d, j11);
        }

        @Override // p481X3.InterfaceC7633J
        /* JADX INFO: renamed from: s */
        public final void mo10128s(C7641h c7641h, EnumC8288h enumC8288h) {
            this.f26059g = c7641h;
            this.f26060h = enumC8288h;
        }

        @Override // p481X3.InterfaceC7633J
        /* JADX INFO: renamed from: t */
        public final void mo10129t(InterfaceC7647n interfaceC7647n) {
            C7644k c7644k = C7644k.this;
            c7644k.f26036m = interfaceC7647n;
            c7644k.f26028e.f25934j = interfaceC7647n;
        }

        /* JADX WARN: Code duplicated, block: B:26:0x005c  */
        /* JADX WARN: Code duplicated, block: B:28:0x005f A[Catch: a -> 0x005a, TryCatch #0 {a -> 0x005a, blocks: (B:14:0x0030, B:17:0x0038, B:23:0x0044, B:28:0x005f, B:30:0x0063, B:41:0x007d, B:42:0x0080, B:35:0x006e), top: B:47:0x0030 }] */
        /* JADX WARN: Code duplicated, block: B:30:0x0063 A[Catch: a -> 0x005a, TryCatch #0 {a -> 0x005a, blocks: (B:14:0x0030, B:17:0x0038, B:23:0x0044, B:28:0x005f, B:30:0x0063, B:41:0x007d, B:42:0x0080, B:35:0x006e), top: B:47:0x0030 }] */
        /* JADX WARN: Code duplicated, block: B:33:0x006a  */
        /* JADX WARN: Code duplicated, block: B:34:0x006c A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:35:0x006e A[Catch: a -> 0x005a, TryCatch #0 {a -> 0x005a, blocks: (B:14:0x0030, B:17:0x0038, B:23:0x0044, B:28:0x005f, B:30:0x0063, B:41:0x007d, B:42:0x0080, B:35:0x006e), top: B:47:0x0030 }] */
        /* JADX WARN: Code duplicated, block: B:37:0x0076  */
        /* JADX WARN: Code duplicated, block: B:39:0x0079  */
        /* JADX WARN: Code duplicated, block: B:41:0x007d A[Catch: a -> 0x005a, TryCatch #0 {a -> 0x005a, blocks: (B:14:0x0030, B:17:0x0038, B:23:0x0044, B:28:0x005f, B:30:0x0063, B:41:0x007d, B:42:0x0080, B:35:0x006e), top: B:47:0x0030 }] */
        /* JADX WARN: Code duplicated, block: B:42:0x0080 A[Catch: a -> 0x005a, TRY_LEAVE, TryCatch #0 {a -> 0x005a, blocks: (B:14:0x0030, B:17:0x0038, B:23:0x0044, B:28:0x005f, B:30:0x0063, B:41:0x007d, B:42:0x0080, B:35:0x006e), top: B:47:0x0030 }] */
        /* JADX WARN: Instruction removed from duplicated block: B:42:0x0080, please report this as an issue */
        @Override // p481X3.InterfaceC7633J
        /* JADX INFO: renamed from: u */
        public final boolean mo10130u(C25739r c25739r) throws InterfaceC7633J.c {
            boolean zM1049c = true;
            C1255m.m2211y(!this.f26061i);
            C7644k c7644k = C7644k.this;
            C1255m.m2211y(c7644k.f26039p == 0);
            C25733l c25733l = c25739r.f88814E;
            if (c25733l == null || !c25733l.m32144d()) {
                c25733l = C25733l.f88700h;
            }
            int i10 = c25733l.f88709c;
            if (i10 == 7) {
                try {
                    int i11 = Build.VERSION.SDK_INT;
                    if (i11 >= 34) {
                        if (i10 == 6) {
                            if (Build.VERSION.SDK_INT >= 33 || !C0545s.m1049c("EGL_EXT_gl_colorspace_bt2020_pq")) {
                                zM1049c = false;
                            }
                        } else if (i10 == 7) {
                            zM1049c = C0545s.m1049c("EGL_EXT_gl_colorspace_bt2020_hlg");
                        }
                        if (!zM1049c) {
                            Locale locale = Locale.US;
                            C0550x.m1062g("Color transfer " + i10 + " is not supported. Falling back to OpenGl tone mapping.");
                            c25733l = C25733l.f88700h;
                        } else if (i10 != 2 || i10 == 10) {
                            c25733l = C25733l.f88700h;
                        }
                    } else {
                        if (i11 >= 33 && C0545s.m1049c("EGL_EXT_gl_colorspace_bt2020_pq")) {
                            c25733l = new C25733l(c25733l.f88707a, c25733l.f88708b, 6, c25733l.f88711e, c25733l.f88712f, c25733l.f88710d);
                        } else {
                            if (i10 == 6) {
                                if (Build.VERSION.SDK_INT >= 33) {
                                    zM1049c = false;
                                } else {
                                    zM1049c = false;
                                }
                            } else if (i10 == 7) {
                                zM1049c = C0545s.m1049c("EGL_EXT_gl_colorspace_bt2020_hlg");
                            }
                            if (!zM1049c) {
                                Locale locale2 = Locale.US;
                                C0550x.m1062g("Color transfer " + i10 + " is not supported. Falling back to OpenGl tone mapping.");
                                c25733l = C25733l.f88700h;
                            } else if (i10 != 2) {
                                c25733l = C25733l.f88700h;
                            } else {
                                c25733l = C25733l.f88700h;
                            }
                        }
                    }
                } catch (C0545s.a e10) {
                    throw new InterfaceC7633J.c(e10, c25739r);
                }
            } else {
                if (i10 == 6) {
                    if (Build.VERSION.SDK_INT >= 33) {
                        zM1049c = false;
                    } else {
                        zM1049c = false;
                    }
                } else if (i10 == 7) {
                    zM1049c = C0545s.m1049c("EGL_EXT_gl_colorspace_bt2020_hlg");
                }
                if (!zM1049c) {
                    Locale locale3 = Locale.US;
                    C0550x.m1062g("Color transfer " + i10 + " is not supported. Falling back to OpenGl tone mapping.");
                    c25733l = C25733l.f88700h;
                } else if (i10 != 2) {
                    c25733l = C25733l.f88700h;
                } else {
                    c25733l = C25733l.f88700h;
                }
            }
            Looper looperMyLooper = Looper.myLooper();
            looperMyLooper.getClass();
            C0504S c0504sCreateHandler = c7644k.f26029f.createHandler(looperMyLooper, null);
            c7644k.f26035l = c0504sCreateHandler;
            c7644k.f26025b.mo10171a(c7644k.f26024a, c25733l, c7644k, new ExecutorC2199T(c0504sCreateHandler)).m32117f();
            throw null;
        }

        @Override // p481X3.InterfaceC7633J
        /* JADX INFO: renamed from: v */
        public final void mo10131v(boolean z10) {
            C7644k c7644k = C7644k.this;
            if (c7644k.f26027d) {
                c7644k.f26028e.mo10131v(z10);
            }
        }

        /* JADX INFO: renamed from: w */
        public final void m10170w(C25739r c25739r) {
            C25739r.a aVarM32155a = c25739r.m32155a();
            C25733l c25733l = c25739r.f88814E;
            if (c25733l == null || !c25733l.m32144d()) {
                c25733l = C25733l.f88700h;
            }
            aVarM32155a.f88862D = c25733l;
            aVarM32155a.m32158a();
            throw null;
        }
    }

    /* JADX INFO: renamed from: X3.k$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements InterfaceC25719U.b {

        /* JADX INFO: renamed from: a */
        public static final InterfaceC6476r<Class<?>> f26063a = C6477s.m8705a(new C7646m());
    }

    /* JADX INFO: renamed from: X3.k$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements InterfaceC25720V.a {

        /* JADX INFO: renamed from: a */
        public final e f26064a = new e();

        @Override // p987z3.InterfaceC25720V.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC25720V mo10171a(Context context, C25733l c25733l, InterfaceC25720V.b bVar, ExecutorC2199T executorC2199T) {
            try {
                return ((InterfaceC25720V.a) Class.forName("androidx.media3.effect.SingleInputVideoGraph$Factory").getConstructor(InterfaceC25719U.b.class).newInstance(this.f26064a)).mo10171a(context, c25733l, bVar, executorC2199T);
            } catch (Exception e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    /* JADX INFO: renamed from: X3.k$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g {

        /* JADX INFO: renamed from: a */
        public final long f26065a;

        /* JADX INFO: renamed from: b */
        public final int f26066b;

        /* JADX INFO: renamed from: c */
        public final long f26067c;

        public g(long j10, int i10, long j11) {
            this.f26065a = j10;
            this.f26066b = i10;
            this.f26067c = j11;
        }
    }

    public C7644k(a aVar) {
        this.f26024a = aVar.f26044a;
        f fVar = aVar.f26046c;
        fVar.getClass();
        this.f26025b = fVar;
        this.f26026c = new SparseArray<>();
        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
        C6809l0 c6809l0 = C6809l0.f23112e;
        this.f26027d = aVar.f26047d;
        C0503Q c0503q = aVar.f26048e;
        this.f26029f = c0503q;
        long j10 = aVar.f26050g;
        this.f26031h = j10 != C16311C.TIME_UNSET ? -j10 : -9223372036854775807L;
        C7649p c7649p = aVar.f26051h;
        this.f26032i = c7649p;
        this.f26028e = new C7638e(aVar.f26045b, c7649p, c0503q);
        this.f26030g = new CopyOnWriteArraySet<>();
        this.f26034k = new C25739r(new C25739r.a());
        this.f26040q = C16311C.TIME_UNSET;
        this.f26042s = -1;
        this.f26039p = 0;
    }

    /* JADX INFO: renamed from: a */
    public static void m10166a(C7644k c7644k, boolean z10) {
        int i10 = 1;
        if (c7644k.f26039p == 1) {
            c7644k.f26038o++;
            C7638e c7638e = c7644k.f26028e;
            c7638e.mo10126q(z10);
            while (c7644k.f26033j.m928h() > 1) {
                c7644k.f26033j.m925e();
            }
            if (c7644k.f26033j.m928h() == 1) {
                g gVarM925e = c7644k.f26033j.m925e();
                gVarM925e.getClass();
                AbstractC6765E.b bVar = AbstractC6765E.f22962b;
                c7638e.mo10120k(c7644k.f26034k, gVarM925e.f26065a, gVarM925e.f26066b, C6809l0.f23112e);
            }
            c7644k.f26040q = C16311C.TIME_UNSET;
            if (z10) {
                c7644k.f26041r = false;
            }
            InterfaceC0546t interfaceC0546t = c7644k.f26035l;
            interfaceC0546t.getClass();
            interfaceC0546t.post(new RunnableC2254y(c7644k, i10));
        }
    }

    /* JADX INFO: renamed from: X3.k$d */
    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        /* JADX INFO: renamed from: a */
        default void mo10168a() {
        }

        /* JADX INFO: renamed from: d */
        default void mo10169d() {
        }

        default void onVideoSizeChanged(C25721W c25721w) {
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m10167b(Surface surface, int i10, int i11) {
    }
}
