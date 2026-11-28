package p251m0;

import F7.C1128g;
import M0.g;
import Nj.C1699g;
import Nj.C1727u0;
import Nj.G;
import Nj.H;
import Nj.I;
import O1.n;
import O2.j;
import Q.m;
import Q9.f;
import U0.c;
import android.content.ClipDescription;
import androidx.work.impl.utils.v;
import com.apple.android.music.library3.N0;
import com.google.android.gms.internal.measurement.C4609h0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p024b0.C3036q1;
import p024b0.F0;
import p024b0.InterfaceC3024m1;
import p024b0.N1;
import p033b9.C3095i;
import p033b9.C3098l;
import p069d1.a;
import p150gi.i;
import p173i1.x;
import p233l0.D0;
import p233l0.EnumC5304s0;
import p233l0.G0;
import p233l0.l1;
import p233l0.m1;
import p233l0.p1;
import p252m1.A;
import p308oi.p;
import p311p0.D;
import p311p0.E;
import p311p0.InterfaceC5634q;
import p311p0.InterfaceC5635s;
import p311p0.S;
import p311p0.T;
import p311p0.Y;
import p311p0.d0;
import p312p1.InterfaceC5669l0;
import p506z0.C0;
import p506z0.M;
import p507z1.C7015c;
import p507z1.C7030s;
import p507z1.Q;
import p507z1.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m1 f64740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l1 f64741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public O1.c f64742c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f64743d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f64744e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p153h0.q f64745f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final G f64746g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final InterfaceC5635s f64747h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public InterfaceC5669l0 f64748i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f64749j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p069d1.a f64750k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public p308oi.a<Unit> f64751m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public f f64752n;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final C0 f64757s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final C0 f64758t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final C0 f64759u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public d0 f64760v;
    public int w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public m.b f64761x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final M f64762y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final C5421a f64763z;
    public final C0 l = C4.f.h(Boolean.TRUE);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C0 f64753o = C4.f.h(new U0.c(9205357640488583168L));

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C0 f64754p = C4.f.h(new U0.c(9205357640488583168L));

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C0 f64755q = C4.f.h(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final C0 f64756r = C4.f.h(a.None);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a Mouse;
        public static final a None;
        public static final a Touch;

        static {
            a aVar = new a("None", 0);
            None = aVar;
            a aVar2 = new a("Touch", 1);
            Touch = aVar2;
            a aVar3 = new a("Mouse", 2);
            Mouse = aVar3;
            a[] aVarArr = {aVar, aVar2, aVar3};
            $VALUES = aVarArr;
            $ENTRIES = C4609h0.e(aVarArr);
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b implements InterfaceC5634q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C3095i f64764a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f64765b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f64766c = 9205357640488583168L;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f64767d = true;

        public b(C3095i c3095i) {
            this.f64764a = c3095i;
        }

        @Override // p311p0.InterfaceC5634q
        public final void a() {
            a aVar = a.None;
            q qVar = q.this;
            qVar.f64756r.setValue(aVar);
            if (this.f64767d) {
                qVar.r();
            }
        }

        @Override // p311p0.InterfaceC5634q
        public final boolean b(long j10) {
            return true;
        }

        @Override // p311p0.InterfaceC5634q
        public final boolean c(long j10, E e10, int i10) {
            q qVar = q.this;
            Q qC = qVar.f64741b.c();
            if (!qVar.f64749j || qC == null || qVar.f64740a.d().f61738c.length() == 0) {
                return false;
            }
            this.f64767d = i10 >= 2;
            qVar.f64756r.setValue(a.Mouse);
            this.f64764a.invoke();
            qVar.w = -1;
            this.f64765b = -1;
            this.f64766c = j10;
            this.f64765b = (int) (f(j10, e10, qC, true) >> 32);
            return true;
        }

        @Override // p311p0.InterfaceC5634q
        public final boolean d(long j10, E e10) {
            q qVar = q.this;
            Q qC = qVar.f64741b.c();
            if (qVar.f64749j && qC != null) {
                m1 m1Var = qVar.f64740a;
                if (m1Var.d().f61738c.length() != 0) {
                    if (W.c(m1Var.d().f61739d, f(j10, e10, qC, false))) {
                        return true;
                    }
                    this.f64767d = false;
                    return true;
                }
            }
            return false;
        }

        @Override // p311p0.InterfaceC5634q
        public final boolean e(long j10) {
            q qVar = q.this;
            Q qC = qVar.f64741b.c();
            if (!qVar.f64749j || qC == null || qVar.f64740a.d().f61738c.length() == 0) {
                return false;
            }
            this.f64767d = false;
            this.f64764a.invoke();
            f(j10, E.a.f67503a, qC, false);
            return true;
        }

        public final long f(long j10, E e10, Q q2, boolean z10) {
            int length = q2.f86313a.f86303a.f86347b.length();
            int iD = this.f64765b;
            q qVar = q.this;
            if (iD < 0 || iD > length) {
                iD = qVar.f64741b.d(this.f64766c, false);
            }
            int i10 = iD;
            long jA = qVar.A(qVar.f64740a.d(), i10, qVar.f64741b.d(j10, false), false, e10, false, z10);
            if (this.f64765b == -1 && !W.d(jA)) {
                this.f64765b = (int) (jA >> 32);
            }
            if (W.h(jA)) {
                jA = C1727u0.d((int) (4294967295L & jA), (int) (jA >> 32));
            }
            qVar.f64740a.j(jA);
            qVar.w(L.Selection);
            return jA;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f64777a;

        static {
            int[] iArr = new int[EnumC5304s0.values().length];
            try {
                iArr[EnumC5304s0.Untransformed.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC5304s0.Deletion.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC5304s0.Insertion.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC5304s0.Replacement.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f64777a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$maybeSuggestSelectionRange$1", f = "TextFieldSelectionState.kt", l = {1095}, m = "invokeSuspend", v = 1)
    public static final class e extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f64778a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC5635s f64779b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ CharSequence f64780c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ long f64781d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ q f64782e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC5635s interfaceC5635s, CharSequence charSequence, long j10, q qVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f64779b = interfaceC5635s;
            this.f64780c = charSequence;
            this.f64781d = j10;
            this.f64782e = qVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f64779b, this.f64780c, this.f64781d, this.f64782e, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f64778a;
            long j10 = this.f64781d;
            CharSequence charSequence = this.f64780c;
            if (i10 == 0) {
                r.b(obj);
                this.f64778a = 1;
                obj = this.f64779b.b(charSequence, j10, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            W w = (W) obj;
            q qVar = this.f64782e;
            if (!qVar.f64744e && w != null) {
                m1 m1Var = qVar.f64740a;
                if (l.c(m1Var.d().f61738c, charSequence) && W.c(m1Var.d().f61739d, j10)) {
                    long j11 = m1Var.d().f61739d;
                    long j12 = w.f86329a;
                    if (!W.c(j12, j11)) {
                        m1Var.j(j12);
                    }
                }
            }
            return Unit.f62964a;
        }
    }

    public q(m1 m1Var, l1 l1Var, O1.c cVar, boolean z10, boolean z11, boolean z12, p153h0.q qVar, G g10, InterfaceC5635s interfaceC5635s, InterfaceC5669l0 interfaceC5669l0) {
        this.f64740a = m1Var;
        this.f64741b = l1Var;
        this.f64742c = cVar;
        this.f64743d = z11;
        this.f64744e = z12;
        this.f64745f = qVar;
        this.f64746g = g10;
        this.f64747h = interfaceC5635s;
        this.f64748i = interfaceC5669l0;
        this.f64749j = z10;
        Boolean bool = Boolean.FALSE;
        this.f64757s = C4.f.h(bool);
        this.f64758t = C4.f.h(L.None);
        this.f64759u = C4.f.h(bool);
        this.w = -1;
        this.f64762y = C4.f.f(new C1128g(this, 11));
        this.f64763z = new C5421a(this.f64748i);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    public static final Object a(final q qVar, p173i1.E e10, p150gi.c cVar) throws Throwable {
        s sVar;
        kotlin.jvm.internal.E e11;
        Throwable th2;
        kotlin.jvm.internal.E e12;
        qVar.getClass();
        if (cVar instanceof s) {
            sVar = (s) cVar;
            int i10 = sVar.f64799e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                sVar.f64799e = i10 - Integer.MIN_VALUE;
            } else {
                sVar = new s(qVar, cVar);
            }
        } else {
            sVar = new s(qVar, cVar);
        }
        s sVar2 = sVar;
        Object obj = sVar2.f64797c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = sVar2.f64799e;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e12 = sVar2.f64796b;
            e11 = sVar2.f64795a;
            try {
                r.b(obj);
                g(e11, e12, qVar);
                return Unit.f62964a;
            } catch (Throwable th3) {
                th2 = th3;
                g(e11, e12, qVar);
                throw th2;
            }
        }
        r.b(obj);
        final kotlin.jvm.internal.E e13 = new kotlin.jvm.internal.E();
        e13.f62968a = 9205357640488583168L;
        final kotlin.jvm.internal.E e14 = new kotlin.jvm.internal.E();
        e14.f62968a = 9205357640488583168L;
        try {
            p308oi.l lVar = new p308oi.l() { // from class: m0.l
                @Override // p308oi.l
                public final Object invoke(Object obj2) {
                    q qVar2 = qVar;
                    long jA = S.a(qVar2.k().c());
                    kotlin.jvm.internal.E e15 = e13;
                    e15.f62968a = jA;
                    e14.f62968a = 0L;
                    qVar2.l.setValue(Boolean.TRUE);
                    A aQ = qVar2.q();
                    qVar2.f64753o.setValue(new c(aQ != null ? aQ.p(0L) : 9205357640488583168L));
                    qVar2.z(F0.Cursor, e15.f62968a);
                    return Unit.f62964a;
                }
            };
            p308oi.a aVar2 = new p308oi.a() { // from class: m0.m
                @Override // p308oi.a
                public final Object invoke() {
                    q.g(e13, e14, qVar);
                    return Unit.f62964a;
                }
            };
            C3098l c3098l = new C3098l(e13, e14, qVar, 2);
            p pVar = new p() { // from class: m0.n
                @Override // p308oi.p
                public final Object invoke(Object obj2, Object obj3) {
                    x xVar = (x) obj2;
                    kotlin.jvm.internal.E e15 = e14;
                    long jF = c.f(e15.f62968a, ((c) obj3).f21743a);
                    e15.f62968a = jF;
                    F0 f10 = F0.Cursor;
                    long jF2 = c.f(e13.f62968a, jF);
                    q qVar2 = qVar;
                    qVar2.z(f10, jF2);
                    if (qVar2.u(qVar2.n())) {
                        xVar.a();
                        a aVar3 = qVar2.f64750k;
                        if (aVar3 != null) {
                            aVar3.a(9);
                        }
                    }
                    return Unit.f62964a;
                }
            };
            sVar2.f64795a = e13;
            sVar2.f64796b = e14;
            sVar2.f64799e = 1;
            if (O.S.e(e10, lVar, aVar2, c3098l, pVar, sVar2) == aVar) {
                return aVar;
            }
            e11 = e13;
            e12 = e14;
            g(e11, e12, qVar);
            return Unit.f62964a;
        } catch (Throwable th4) {
            e11 = e13;
            th2 = th4;
            e12 = e14;
            g(e11, e12, qVar);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009e  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:8:0x0019  */
    public static final Object b(final q qVar, p173i1.E e10, final boolean z10, p150gi.c cVar) throws Throwable {
        t tVar;
        final F0 f10;
        kotlin.jvm.internal.E e11;
        kotlin.jvm.internal.E e12;
        final kotlin.jvm.internal.E e13;
        final kotlin.jvm.internal.E e14;
        qVar.getClass();
        if (cVar instanceof t) {
            tVar = (t) cVar;
            int i10 = tVar.f64805f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                tVar.f64805f = i10 - Integer.MIN_VALUE;
            } else {
                tVar = new t(qVar, cVar);
            }
        } else {
            tVar = new t(qVar, cVar);
        }
        t tVar2 = tVar;
        Object obj = tVar2.f64803d;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = tVar2.f64805f;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f10 = tVar2.f64802c;
            e13 = tVar2.f64801b;
            e14 = tVar2.f64800a;
            try {
                r.b(obj);
                if (qVar.l() == f10) {
                    h(e14, e13, qVar);
                }
                return Unit.f62964a;
            } catch (Throwable th2) {
                th = th2;
                if (qVar.l() == f10) {
                    h(e14, e13, qVar);
                }
                throw th;
            }
        }
        r.b(obj);
        final kotlin.jvm.internal.E e15 = new kotlin.jvm.internal.E();
        e15.f62968a = 9205357640488583168L;
        final kotlin.jvm.internal.E e16 = new kotlin.jvm.internal.E();
        e16.f62968a = 0L;
        f10 = z10 ? F0.SelectionStart : F0.SelectionEnd;
        try {
            p308oi.l lVar = new p308oi.l() { // from class: m0.o
                @Override // p308oi.l
                public final Object invoke(Object obj2) {
                    boolean z11 = z10;
                    q qVar2 = qVar;
                    long jA = S.a(qVar2.o(z11));
                    e15.f62968a = jA;
                    qVar2.z(f10, jA);
                    e16.f62968a = 0L;
                    qVar2.w = -1;
                    return Unit.f62964a;
                }
            };
            p308oi.a aVar2 = new p308oi.a() { // from class: m0.p
                @Override // p308oi.a
                public final Object invoke() {
                    q.h(e15, e16, qVar);
                    return Unit.f62964a;
                }
            };
            v vVar = new v(e15, qVar, e16, 2);
            e14 = e15;
            e13 = e16;
            try {
                p pVar = new p() { // from class: m0.k
                    @Override // p308oi.p
                    public final Object invoke(Object obj2, Object obj3) {
                        int iG;
                        int iG2;
                        kotlin.jvm.internal.E e17 = e13;
                        e17.f62968a = c.f(e17.f62968a, ((c) obj3).f21743a);
                        q qVar2 = qVar;
                        Q qC = qVar2.f64741b.c();
                        if (qC == null) {
                            return Unit.f62964a;
                        }
                        qVar2.z(f10, c.f(e14.f62968a, e17.f62968a));
                        C7030s c7030s = qC.f86314b;
                        boolean z11 = z10;
                        m1 m1Var = qVar2.f64740a;
                        if (z11) {
                            iG = c7030s.g(qVar2.n());
                        } else {
                            long j10 = m1Var.d().f61739d;
                            int i12 = W.f86328c;
                            iG = (int) (j10 >> 32);
                        }
                        int i13 = iG;
                        if (z11) {
                            long j11 = m1Var.d().f61739d;
                            int i14 = W.f86328c;
                            iG2 = (int) (j11 & 4294967295L);
                        } else {
                            iG2 = c7030s.g(qVar2.n());
                        }
                        int i15 = iG2;
                        long j12 = m1Var.d().f61739d;
                        long jA = qVar2.A(m1Var.d(), i13, i15, z11, E.a.f67507e, false, false);
                        if (W.d(j12) || !W.d(jA)) {
                            m1Var.j(jA);
                        }
                        return Unit.f62964a;
                    }
                };
                e12 = e13;
                e11 = e14;
                try {
                    tVar2.f64800a = e11;
                    tVar2.f64801b = e12;
                    tVar2.f64802c = f10;
                    tVar2.f64805f = 1;
                    if (O.S.e(e10, lVar, aVar2, vVar, pVar, tVar2) == aVar) {
                        return aVar;
                    }
                    e13 = e12;
                    e14 = e11;
                    if (qVar.l() == f10) {
                        h(e14, e13, qVar);
                    }
                    return Unit.f62964a;
                } catch (Throwable th3) {
                    th = th3;
                    e13 = e12;
                    e14 = e11;
                    if (qVar.l() == f10) {
                        h(e14, e13, qVar);
                    }
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                if (qVar.l() == f10) {
                    h(e14, e13, qVar);
                }
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            e11 = e15;
            e12 = e16;
        }
    }

    public static final void g(kotlin.jvm.internal.E e10, kotlin.jvm.internal.E e11, q qVar) {
        if ((e10.f62968a & 9223372034707292159L) != 9205357640488583168L) {
            e10.f62968a = 9205357640488583168L;
            e11.f62968a = 9205357640488583168L;
            qVar.d();
        }
    }

    public static final void h(kotlin.jvm.internal.E e10, kotlin.jvm.internal.E e11, q qVar) {
        if ((e10.f62968a & 9223372034707292159L) != 9205357640488583168L) {
            qVar.d();
            e10.f62968a = 9205357640488583168L;
            e11.f62968a = 0L;
            qVar.w = -1;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long A(p213k0.b bVar, int i10, int i11, boolean z10, E e10, boolean z11, boolean z12) {
        long jD;
        p069d1.a aVar;
        long j10 = bVar.f61739d;
        W w = new W(j10);
        if (z12 || (!z11 && W.d(j10))) {
            w = null;
        }
        Q qC = this.f64741b.c();
        boolean z13 = false;
        if (qC == null) {
            jD = W.f86327b;
        } else if (w == null && l.c(e10, E.a.f67504b)) {
            jD = C1727u0.d(i10, i11);
        } else {
            d0 d0VarA = T.a(qC, i10, i11, this.w, w != null ? w.f86329a : W.f86327b, w == null, z10);
            if (w == null || d0VarA.b(this.f64760v)) {
                D dC = e10.c(d0VarA);
                long jD2 = C1727u0.d(dC.f67497a.f67501b, dC.f67498b.f67501b);
                this.f64760v = d0VarA;
                this.w = z10 ? i10 : i11;
                jD = jD2;
            } else {
                jD = w.f86329a;
            }
        }
        long j11 = bVar.f61739d;
        if (!W.c(jD, j11)) {
            if (W.h(jD) != W.h(j11) && W.c(C1727u0.d((int) (4294967295L & jD), (int) (jD >> 32)), j11)) {
                z13 = true;
            }
            if (((Boolean) this.l.getValue()).booleanValue() && !z13 && (aVar = this.f64750k) != null) {
                aVar.a(9);
            }
        }
        return jD;
    }

    public final U0.d c(Q q2, p213k0.b bVar) {
        float f10;
        if (!W.d(bVar.f61739d)) {
            return U0.d.f21744e;
        }
        U0.d dVarC = q2.c((int) (bVar.f61739d >> 32));
        float fFloor = (float) Math.floor(this.f64742c.A1(C3036q1.f34639a));
        if (fFloor < 1.0f) {
            fFloor = 1.0f;
        }
        if (q2.f86313a.f86310h == n.Ltr) {
            f10 = (fFloor / 2) + dVarC.f21745a;
        } else {
            f10 = dVarC.f21747c - (fFloor / 2);
        }
        float f11 = fFloor / 2;
        float f12 = ((int) (q2.f86315c >> 32)) - f11;
        if (f10 > f12) {
            f10 = f12;
        }
        if (f10 < f11) {
            f10 = f11;
        }
        float fFloor2 = ((int) fFloor) % 2 == 1 ? ((float) Math.floor(f10)) + 0.5f : (float) Math.rint(f10);
        return new U0.d(fFloor2 - f11, dVarC.f21746b, fFloor2 + f11, dVarC.f21748d);
    }

    public final void d() {
        this.f64755q.setValue(null);
        this.f64754p.setValue(new U0.c(9205357640488583168L));
        this.f64753o.setValue(new U0.c(9205357640488583168L));
    }

    public final Object e(boolean z10, i iVar) {
        C7015c c7015c;
        m1 m1Var = this.f64740a;
        if (W.d(m1Var.d().f61739d) || this.f64744e) {
            c7015c = null;
        } else {
            p213k0.b bVarD = m1Var.d();
            c7015c = new C7015c(bVarD.f61738c.subSequence(W.g(bVarD.f61739d), W.f(bVarD.f61739d)).toString());
            if (z10) {
                m1Var.a();
            }
        }
        if (c7015c == null) {
            return Unit.f62964a;
        }
        Unit unitA = this.f64748i.a(R.a.a(c7015c));
        return unitA == p129fi.a.COROUTINE_SUSPENDED ? unitA : Unit.f62964a;
    }

    public final Object f(i iVar) {
        C7015c c7015c;
        m1 m1Var = this.f64740a;
        if (W.d(m1Var.d().f61739d) || !m() || this.f64744e) {
            c7015c = null;
        } else {
            p213k0.b bVarD = m1Var.d();
            c7015c = new C7015c(bVarD.f61738c.subSequence(W.g(bVarD.f61739d), W.f(bVarD.f61739d)).toString());
            m1Var.c();
        }
        if (c7015c == null) {
            return Unit.f62964a;
        }
        Unit unitA = this.f64748i.a(R.a.a(c7015c));
        return unitA == p129fi.a.COROUTINE_SUSPENDED ? unitA : Unit.f62964a;
    }

    public final Object i(p173i1.E e10, i iVar) {
        Object objF0 = e10.F0(new u(this, null), iVar);
        return objF0 == p129fi.a.COROUTINE_SUSPENDED ? objF0 : Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0079  */
    /* JADX WARN: Multi-variable type inference failed */
    public final C5425e j(boolean z10) {
        p213k0.b bVarD = this.f64740a.d();
        boolean zBooleanValue = ((Boolean) this.f64757s.getValue()).booleanValue();
        boolean z11 = true;
        boolean z12 = ((a) this.f64756r.getValue()) == a.None;
        F0 f0L = l();
        if (!zBooleanValue || !z12 || !W.d(bVarD.f61739d) || bVarD.f61741f != null || bVarD.f61738c.length() <= 0) {
            z11 = false;
        } else if (f0L != F0.Cursor) {
            g gVarA = g.a.a();
            p308oi.l<Object, Unit> lVarE = gVarA != null ? gVarA.e() : null;
            g gVarB = g.a.b(gVarA);
            try {
                long jC = k().c();
                g.a.d(gVarA, gVarB, lVarE);
                A aQ = q();
                if (!(aQ != null ? Y.a(jC, Y.b(aQ)) : false)) {
                    z11 = false;
                }
            } catch (Throwable th2) {
                g.a.d(gVarA, gVarB, lVarE);
                throw th2;
            }
        }
        if (z11) {
            return new C5425e(true, z10 ? k().c() : 9205357640488583168L, 0.0f, K1.g.Ltr, false);
        }
        return C5425e.f64694f;
    }

    public final U0.d k() {
        Q qC = this.f64741b.c();
        return qC == null ? U0.d.f21744e : c(qC, this.f64740a.d());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final F0 l() {
        return (F0) this.f64755q.getValue();
    }

    public final boolean m() {
        return this.f64749j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long n() {
        C0 c10 = this.f64754p;
        if ((((U0.c) c10.getValue()).f21743a & 9223372034707292159L) == 9205357640488583168L) {
            return 9205357640488583168L;
        }
        C0 c11 = this.f64753o;
        if ((((U0.c) c11.getValue()).f21743a & 9223372034707292159L) == 9205357640488583168L) {
            return N0.f(this.f64741b, ((U0.c) c10.getValue()).f21743a);
        }
        long j10 = ((U0.c) c10.getValue()).f21743a;
        long j11 = ((U0.c) c11.getValue()).f21743a;
        A aQ = q();
        return U0.c.f(j10, U0.c.e(j11, aQ != null ? aQ.p(0L) : 9205357640488583168L));
    }

    public final long o(boolean z10) {
        long j10;
        Q qC = this.f64741b.c();
        if (qC == null) {
            return 0L;
        }
        long j11 = this.f64740a.d().f61739d;
        if (z10) {
            int i10 = W.f86328c;
            j10 = j11 >> 32;
        } else {
            int i11 = W.f86328c;
            j10 = 4294967295L & j11;
        }
        return N0.h(qC, (int) j10, z10, W.h(j11));
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0051  */
    /* JADX WARN: Multi-variable type inference failed */
    public final C5425e p(boolean z10, boolean z11) {
        boolean z12;
        F0 f10 = z10 ? F0.SelectionStart : F0.SelectionEnd;
        Q qC = this.f64741b.c();
        if (qC == null) {
            return C5425e.f64694f;
        }
        m1 m1Var = this.f64740a;
        long j10 = m1Var.d().f61739d;
        if (W.d(j10)) {
            return C5425e.f64694f;
        }
        long jO = o(z10);
        if (((a) this.f64756r.getValue()) != a.None) {
            z12 = false;
        } else {
            if (l() != f10) {
                A aQ = q();
                if (!(aQ != null ? Y.a(jO, Y.b(aQ)) : false)) {
                    z12 = false;
                }
            }
            z12 = true;
        }
        if (!z12) {
            return C5425e.f64694f;
        }
        if (!(m1Var.d().f61741f == null)) {
            return C5425e.f64694f;
        }
        K1.g gVarA = qC.a(z10 ? (int) (j10 >> 32) : Math.max(((int) (j10 & 4294967295L)) - 1, 0));
        boolean zH = W.h(j10);
        if (z11) {
            A aQ2 = q();
            if (aQ2 != null) {
                jO = N0.e(jO, Y.b(aQ2));
            }
        } else {
            jO = 9205357640488583168L;
        }
        return new C5425e(true, jO, N1.a(qC, (int) (z10 ? j10 >> 32 : j10 & 4294967295L)), gVarA, zH);
    }

    public final A q() {
        A aE = this.f64741b.e();
        if (aE == null || !aE.b()) {
            return null;
        }
        return aE;
    }

    public final void r() {
        InterfaceC5635s interfaceC5635s = this.f64747h;
        if (interfaceC5635s == null) {
            return;
        }
        m1 m1Var = this.f64740a;
        CharSequence charSequence = m1Var.d().f61738c;
        long j10 = m1Var.d().f61739d;
        if (charSequence.length() <= 0 || W.d(j10)) {
            return;
        }
        C1699g.c(this.f64746g, null, I.UNDISPATCHED, new e(interfaceC5635s, charSequence, j10, this, null), 1);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0063  */
    /* JADX WARN: Code duplicated, block: B:33:0x0071  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006b, code lost:
    
        if (t(r0) == r1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0080, code lost:
    
        if (t(r0) == r1) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s(p150gi.c r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof p251m0.y
            if (r0 == 0) goto L13
            r0 = r7
            m0.y r0 = (p251m0.y) r0
            int r1 = r0.f64815d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f64815d = r1
            goto L18
        L13:
            m0.y r0 = new m0.y
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f64813b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f64815d
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3f
            if (r2 == r5) goto L3b
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            p020ai.r.b(r7)
            goto L6e
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            M.a r2 = r0.f64812a
            p020ai.r.b(r7)
            goto L5e
        L3b:
            p020ai.r.b(r7)
            goto L83
        L3f:
            p020ai.r.b(r7)
            Q9.f r7 = r6.f64752n
            if (r7 == 0) goto L7a
            java.lang.Object r7 = r7.f15749b
            l0.b1 r7 = (p233l0.b1) r7
            M.a r2 = M.c.a(r7)
            if (r2 != 0) goto L51
            goto L7a
        L51:
            p1.l0 r7 = r6.f64748i
            r0.f64812a = r2
            r0.f64815d = r4
            p1.j0 r7 = r7.b()
            if (r7 != r1) goto L5e
            goto L82
        L5e:
            p1.j0 r7 = (p312p1.C5665j0) r7
            r4 = 0
            if (r7 != 0) goto L71
            r0.f64812a = r4
            r0.f64815d = r3
            java.lang.Object r6 = r6.t(r0)
            if (r6 != r1) goto L6e
            goto L82
        L6e:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L71:
            android.content.ClipData r6 = r7.f67942a
            r6.getDescription()
            r2.a()
            throw r4
        L7a:
            r0.f64815d = r5
            java.lang.Object r6 = r6.t(r0)
            if (r6 != r1) goto L83
        L82:
            return r1
        L83:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p251m0.q.s(gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005f, code lost:
    
        if (r7 == r1) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(p150gi.c r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof p251m0.z
            if (r0 == 0) goto L13
            r0 = r7
            m0.z r0 = (p251m0.z) r0
            int r1 = r0.f64818c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f64818c = r1
            goto L18
        L13:
            m0.z r0 = new m0.z
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f64816a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f64818c
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L37
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2b
            p020ai.r.b(r7)
            goto L62
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            p020ai.r.b(r7)
            goto L45
        L37:
            p020ai.r.b(r7)
            p1.l0 r7 = r6.f64748i
            r0.f64818c = r5
            p1.j0 r7 = r7.b()
            if (r7 != r1) goto L45
            goto L61
        L45:
            p1.j0 r7 = (p312p1.C5665j0) r7
            if (r7 == 0) goto L73
            r0.f64818c = r4
            android.content.ClipData r7 = r7.f67942a
            android.content.ClipData$Item r7 = r7.getItemAt(r3)
            if (r7 == 0) goto L5e
            java.lang.CharSequence r7 = r7.getText()
            if (r7 == 0) goto L5e
            java.lang.String r7 = r7.toString()
            goto L5f
        L5e:
            r7 = 0
        L5f:
            if (r7 != r1) goto L62
        L61:
            return r1
        L62:
            java.lang.String r7 = (java.lang.String) r7
            if (r7 != 0) goto L67
            goto L73
        L67:
            n0.c r0 = p270n0.c.NeverMerge
            r1 = 10
            l0.m1 r6 = r6.f64740a
            p233l0.m1.h(r6, r7, r0, r3, r1)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L73:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p251m0.q.t(gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0110  */
    public final boolean u(long j10) {
        int iG;
        EnumC5304s0 enumC5304s0;
        boolean z10;
        long j11;
        long j12;
        boolean zC;
        C0 c10;
        G0 g10;
        m1.b bVar;
        Q qC = this.f64741b.c();
        if (qC == null || (iG = qC.f86314b.g(j10)) == -1) {
            return false;
        }
        m1 m1Var = this.f64740a;
        M m10 = m1Var.f63328d;
        G0 g11 = null;
        D0 d10 = (m10 == null || (bVar = (m1.b) m10.getValue()) == null) ? null : bVar.f63332b;
        long jA = d10 != null ? d10.a(iG, false) : C1727u0.d(iG, iG);
        long jF = m1Var.f(jA);
        if (W.d(jA) && W.d(jF)) {
            enumC5304s0 = EnumC5304s0.Untransformed;
        } else if (W.d(jA) || W.d(jF)) {
            enumC5304s0 = (!W.d(jA) || W.d(jF)) ? EnumC5304s0.Deletion : EnumC5304s0.Insertion;
        } else {
            enumC5304s0 = EnumC5304s0.Replacement;
        }
        int i10 = d.f64777a[enumC5304s0.ordinal()];
        if (i10 == 1 || i10 == 2) {
            z10 = false;
            j11 = jA;
        } else {
            if (i10 != 3) {
                if (i10 != 4) {
                    throw new p020ai.n();
                }
                z10 = false;
                j11 = jA;
                U0.d dVarC = qC.c((int) (jF >> 32));
                U0.d dVarC2 = qC.c((int) (jF & 4294967295L));
                float fE = j.e(j10, dVarC);
                float fE2 = j.e(j10, dVarC2);
                if (fE == fE2 || fE >= fE2) {
                    j12 = j11 & 4294967295L;
                }
                int i11 = (int) j12;
                long jD = C1727u0.d(i11, i11);
                zC = W.c(jD, m1Var.f63325a.b().f61739d);
                c10 = m1Var.f63329e;
                if (!zC && (g11 == null || g11.equals((G0) c10.getValue()))) {
                    return z10;
                }
                m1Var.k(jD);
                if (g11 != null) {
                    c10.setValue(g11);
                }
                return true;
            }
            z10 = false;
            j11 = jA;
            U0.d dVarC3 = qC.c((int) (jF >> 32));
            U0.d dVarC4 = qC.c((int) (jF & 4294967295L));
            float fE3 = j.e(j10, dVarC3);
            float fE4 = j.e(j10, dVarC4);
            if (fE3 != fE4 && fE3 < fE4) {
                p1 p1Var = p1.Start;
                g10 = new G0(p1Var, p1Var);
            } else {
                p1 p1Var2 = p1.End;
                g10 = new G0(p1Var2, p1Var2);
            }
            g11 = g10;
        }
        j12 = j11 >> 32;
        int i12 = (int) j12;
        long jD2 = C1727u0.d(i12, i12);
        zC = W.c(jD2, m1Var.f63325a.b().f61739d);
        c10 = m1Var.f63329e;
        if (!zC) {
        }
        m1Var.k(jD2);
        if (g11 != null) {
            c10.setValue(g11);
        }
        return true;
    }

    public final void v(boolean z10) {
        this.f64757s.setValue(Boolean.valueOf(z10));
    }

    public final void w(L l) {
        this.f64758t.setValue(l);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object x(p150gi.c cVar) {
        B b10;
        if (cVar instanceof B) {
            b10 = (B) cVar;
            int i10 = b10.f64637c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                b10.f64637c = i10 - Integer.MIN_VALUE;
            } else {
                b10 = new B(this, cVar);
            }
        } else {
            b10 = new B(this, cVar);
        }
        Object objE = b10.f64635a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = b10.f64637c;
        p153h0.q qVar = this.f64745f;
        C0 c10 = this.f64758t;
        try {
            if (i11 == 0) {
                r.b(objE);
                C c11 = new C(this, null);
                b10.f64637c = 1;
                objE = H.e(c11, b10);
                if (objE == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(objE);
            }
            v(false);
            if (((L) c10.getValue()) != L.None) {
                qVar.a();
            }
            return Unit.f62964a;
        } catch (Throwable th2) {
            v(false);
            if (((L) c10.getValue()) != L.None) {
                qVar.a();
            }
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    public final Unit y() {
        boolean z10;
        ClipDescription primaryClipDescription;
        C5421a c5421a = this.f64763z;
        InterfaceC5669l0 interfaceC5669l0 = c5421a.f64675a;
        boolean zHasPrimaryClip = interfaceC5669l0.c().hasPrimaryClip();
        c5421a.f64676b = zHasPrimaryClip;
        if (zHasPrimaryClip && (primaryClipDescription = interfaceC5669l0.c().getPrimaryClipDescription()) != null) {
            z10 = primaryClipDescription.hasMimeType("text/*");
        }
        c5421a.f64677c = z10;
        Unit unit = Unit.f62964a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        return unit;
    }

    public final void z(F0 f10, long j10) {
        this.f64755q.setValue(f10);
        this.f64754p.setValue(new U0.c(j10));
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c implements InterfaceC3024m1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C3095i f64769a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f64770b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f64771c = 9205357640488583168L;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f64772d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public F0 f64773e = F0.SelectionEnd;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f64774f = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public E f64775g = E.a.f67503a;

        public c(C3095i c3095i) {
            this.f64769a = c3095i;
        }

        @Override // p024b0.InterfaceC3024m1
        public final void a() {
            f();
        }

        @Override // p024b0.InterfaceC3024m1
        public final void c(long j10, E e10) {
            q qVar = q.this;
            if (qVar.f64749j) {
                qVar.z(this.f64773e, j10);
                qVar.v(false);
                qVar.f64756r.setValue(a.Touch);
                this.f64771c = j10;
                this.f64772d = 0L;
                qVar.w = -1;
                this.f64774f = true;
                this.f64775g = e10;
                l1 l1Var = qVar.f64741b;
                if (l1Var.c() == null) {
                    return;
                }
                boolean zF = l1Var.f(j10);
                m1 m1Var = qVar.f64740a;
                if (zF) {
                    if (m1Var.d().f61738c.length() == 0) {
                        return;
                    }
                    int iD = l1Var.d(j10, true);
                    long jA = qVar.A(new p213k0.b(qVar.f64740a.d(), W.f86327b, null, null, null, null, 60), iD, iD, false, this.f64775g, false, false);
                    m1Var.j(jA);
                    qVar.w(L.Selection);
                    this.f64770b = (int) (jA >> 32);
                    return;
                }
                int iD2 = l1Var.d(j10, true);
                p069d1.a aVar = qVar.f64750k;
                if (aVar != null) {
                    aVar.a(9);
                }
                m1Var.getClass();
                m1Var.j(C1727u0.d(iD2, iD2));
                qVar.v(true);
                this.f64774f = false;
                qVar.w(L.Cursor);
            }
        }

        @Override // p024b0.InterfaceC3024m1
        public final void e(long j10) {
            int iIntValue;
            int iD;
            E e10;
            F0 f10;
            q qVar = q.this;
            if (qVar.f64749j) {
                l1 l1Var = qVar.f64741b;
                if (l1Var.c() != null) {
                    m1 m1Var = qVar.f64740a;
                    if (m1Var.d().f61738c.length() == 0) {
                        return;
                    }
                    long jF = U0.c.f(this.f64772d, j10);
                    this.f64772d = jF;
                    long jF2 = U0.c.f(this.f64771c, jF);
                    if (this.f64770b >= 0 || l1Var.f(jF2)) {
                        int i10 = this.f64770b;
                        Integer numValueOf = Integer.valueOf(i10);
                        if (i10 < 0) {
                            numValueOf = null;
                        }
                        iIntValue = numValueOf != null ? numValueOf.intValue() : l1Var.d(this.f64771c, false);
                        iD = l1Var.d(jF2, false);
                        if (this.f64770b < 0 && iIntValue == iD) {
                            return;
                        }
                        e10 = this.f64775g;
                        qVar.w(L.Selection);
                    } else {
                        iIntValue = l1Var.d(this.f64771c, true);
                        iD = l1Var.d(jF2, true);
                        e10 = iIntValue == iD ? E.a.f67503a : this.f64775g;
                    }
                    E e11 = e10;
                    int i11 = iD;
                    long j11 = m1Var.d().f61739d;
                    long jA = qVar.A(qVar.f64740a.d(), iIntValue, i11, false, e11, false, false);
                    if (this.f64770b == -1 && !W.d(jA)) {
                        this.f64770b = (int) (jA >> 32);
                    }
                    if (W.h(jA)) {
                        jA = C1727u0.d((int) (jA & 4294967295L), (int) (jA >> 32));
                    }
                    if (!W.c(jA, j11)) {
                        int i12 = (int) (jA >> 32);
                        int i13 = (int) (j11 >> 32);
                        if (i12 == i13 || ((int) (jA & 4294967295L)) != ((int) (j11 & 4294967295L))) {
                            f10 = ((i12 != i13 || ((int) (jA & 4294967295L)) == ((int) (j11 & 4294967295L))) && ((float) (i12 + ((int) (jA & 4294967295L)))) / 2.0f <= ((float) (i13 + ((int) (j11 & 4294967295L)))) / 2.0f) ? F0.SelectionStart : F0.SelectionEnd;
                        } else {
                            f10 = F0.SelectionStart;
                        }
                        this.f64773e = f10;
                        this.f64774f = false;
                    }
                    if (W.d(j11) || !W.d(jA)) {
                        m1Var.j(jA);
                    }
                    qVar.z(this.f64773e, jF2);
                }
            }
        }

        public final void f() {
            if ((this.f64771c & 9223372034707292159L) != 9205357640488583168L) {
                q qVar = q.this;
                qVar.d();
                this.f64770b = -1;
                this.f64771c = 9205357640488583168L;
                this.f64772d = 0L;
                qVar.w = -1;
                this.f64775g = E.a.f67503a;
                qVar.f64756r.setValue(a.None);
                this.f64769a.invoke();
                if (this.f64774f) {
                    qVar.r();
                }
            }
        }

        @Override // p024b0.InterfaceC3024m1
        public final void onCancel() {
            f();
        }

        @Override // p024b0.InterfaceC3024m1
        public final void b() {
        }

        @Override // p024b0.InterfaceC3024m1
        public final void d() {
        }
    }
}
