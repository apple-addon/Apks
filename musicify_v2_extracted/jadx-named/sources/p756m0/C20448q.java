package p756m0;

import ai.C8537n;
import ai.C8541r;
import android.content.ClipData;
import android.content.ClipDescription;
import androidx.work.impl.utils.C9578v;
import com.apple.android.music.library3.C12941N0;
import com.google.android.gms.internal.measurement.C17167h0;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19963E;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p116F7.C1324g;
import p214K1.EnumC3075g;
import p252M.AbstractC3563a;
import p252M.C3565c;
import p253M0.AbstractC3574g;
import p292Nj.C4054H;
import p292Nj.C4101g;
import p292Nj.C4130u0;
import p292Nj.EnumC4056I;
import p292Nj.InterfaceC4052G;
import p293O.C4178S;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p296O2.C4315j;
import p335Q.InterfaceC4711m;
import p345Q9.C4762f;
import p356R.C4904a;
import p419U0.C6543c;
import p419U0.C6544d;
import p558b0.C9622N1;
import p558b0.C9712q1;
import p558b0.EnumC9597F0;
import p558b0.InterfaceC9700m1;
import p567b9.C9888i;
import p567b9.C9891l;
import p592d1.InterfaceC18030a;
import p662h0.C18860q;
import p679hi.InterfaceC18961a;
import p683i1.C19081x;
import p683i1.InterfaceC19043E;
import p723k0.C19632b;
import p740l0.C20003D0;
import p740l0.C20009G0;
import p740l0.C20052b1;
import p740l0.C20082l1;
import p740l0.C20085m1;
import p740l0.EnumC20094p1;
import p740l0.EnumC20100s0;
import p757m1.InterfaceC20458A;
import p769n0.EnumC20716c;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p807p0.C21300D;
import p807p0.C21314S;
import p807p0.C21315T;
import p807p0.C21320Y;
import p807p0.C21329d0;
import p807p0.InterfaceC21301E;
import p807p0.InterfaceC21354q;
import p807p0.InterfaceC21358s;
import p808p1.C21456j0;
import p808p1.InterfaceC21462l0;
import p984z0.C25512C0;
import p984z0.C25538M;
import p985z1.C25659Q;
import p985z1.C25664W;
import p985z1.C25672c;
import p985z1.C25688s;

/* JADX INFO: renamed from: m0.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20448q {

    /* JADX INFO: renamed from: a */
    public final C20085m1 f66388a;

    /* JADX INFO: renamed from: b */
    public final C20082l1 f66389b;

    /* JADX INFO: renamed from: c */
    public InterfaceC4289c f66390c;

    /* JADX INFO: renamed from: d */
    public boolean f66391d;

    /* JADX INFO: renamed from: e */
    public boolean f66392e;

    /* JADX INFO: renamed from: f */
    public final C18860q f66393f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC4052G f66394g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC21358s f66395h;

    /* JADX INFO: renamed from: i */
    public InterfaceC21462l0 f66396i;

    /* JADX INFO: renamed from: j */
    public boolean f66397j;

    /* JADX INFO: renamed from: k */
    public InterfaceC18030a f66398k;

    /* JADX INFO: renamed from: m */
    public InterfaceC21222a<Unit> f66400m;

    /* JADX INFO: renamed from: n */
    public C4762f f66401n;

    /* JADX INFO: renamed from: s */
    public final C25512C0 f66406s;

    /* JADX INFO: renamed from: t */
    public final C25512C0 f66407t;

    /* JADX INFO: renamed from: u */
    public final C25512C0 f66408u;

    /* JADX INFO: renamed from: v */
    public C21329d0 f66409v;

    /* JADX INFO: renamed from: w */
    public int f66410w;

    /* JADX INFO: renamed from: x */
    public InterfaceC4711m.b f66411x;

    /* JADX INFO: renamed from: y */
    public final C25538M f66412y;

    /* JADX INFO: renamed from: z */
    public final C20432a f66413z;

    /* JADX INFO: renamed from: l */
    public final C25512C0 f66399l = C0558f.m1093h(Boolean.TRUE);

    /* JADX INFO: renamed from: o */
    public final C25512C0 f66402o = C0558f.m1093h(new C6543c(9205357640488583168L));

    /* JADX INFO: renamed from: p */
    public final C25512C0 f66403p = C0558f.m1093h(new C6543c(9205357640488583168L));

    /* JADX INFO: renamed from: q */
    public final C25512C0 f66404q = C0558f.m1093h(null);

    /* JADX INFO: renamed from: r */
    public final C25512C0 f66405r = C0558f.m1093h(a.None);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: m0.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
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
            $ENTRIES = C17167h0.m21477e(aVarArr);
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

    /* JADX INFO: renamed from: m0.q$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b implements InterfaceC21354q {

        /* JADX INFO: renamed from: a */
        public final C9888i f66414a;

        /* JADX INFO: renamed from: b */
        public int f66415b = -1;

        /* JADX INFO: renamed from: c */
        public long f66416c = 9205357640488583168L;

        /* JADX INFO: renamed from: d */
        public boolean f66417d = true;

        public b(C9888i c9888i) {
            this.f66414a = c9888i;
        }

        @Override // p807p0.InterfaceC21354q
        /* JADX INFO: renamed from: a */
        public final void mo26985a() {
            a aVar = a.None;
            C20448q c20448q = C20448q.this;
            c20448q.f66405r.setValue(aVar);
            if (this.f66417d) {
                c20448q.m26976r();
            }
        }

        @Override // p807p0.InterfaceC21354q
        /* JADX INFO: renamed from: b */
        public final boolean mo26986b(long j10) {
            return true;
        }

        @Override // p807p0.InterfaceC21354q
        /* JADX INFO: renamed from: c */
        public final boolean mo26987c(long j10, InterfaceC21301E interfaceC21301E, int i10) {
            C20448q c20448q = C20448q.this;
            C25659Q c25659qM26617c = c20448q.f66389b.m26617c();
            if (!c20448q.f66397j || c25659qM26617c == null || c20448q.f66388a.m26627d().f63340c.length() == 0) {
                return false;
            }
            this.f66417d = i10 >= 2;
            c20448q.f66405r.setValue(a.Mouse);
            this.f66414a.invoke();
            c20448q.f66410w = -1;
            this.f66415b = -1;
            this.f66416c = j10;
            this.f66415b = (int) (m26990f(j10, interfaceC21301E, c25659qM26617c, true) >> 32);
            return true;
        }

        @Override // p807p0.InterfaceC21354q
        /* JADX INFO: renamed from: d */
        public final boolean mo26988d(long j10, InterfaceC21301E interfaceC21301E) {
            C20448q c20448q = C20448q.this;
            C25659Q c25659qM26617c = c20448q.f66389b.m26617c();
            if (c20448q.f66397j && c25659qM26617c != null) {
                C20085m1 c20085m1 = c20448q.f66388a;
                if (c20085m1.m26627d().f63340c.length() != 0) {
                    if (C25664W.m31987c(c20085m1.m26627d().f63341d, m26990f(j10, interfaceC21301E, c25659qM26617c, false))) {
                        return true;
                    }
                    this.f66417d = false;
                    return true;
                }
            }
            return false;
        }

        @Override // p807p0.InterfaceC21354q
        /* JADX INFO: renamed from: e */
        public final boolean mo26989e(long j10) {
            C20448q c20448q = C20448q.this;
            C25659Q c25659qM26617c = c20448q.f66389b.m26617c();
            if (!c20448q.f66397j || c25659qM26617c == null || c20448q.f66388a.m26627d().f63340c.length() == 0) {
                return false;
            }
            this.f66417d = false;
            this.f66414a.invoke();
            m26990f(j10, InterfaceC21301E.a.f69183a, c25659qM26617c, false);
            return true;
        }

        /* JADX INFO: renamed from: f */
        public final long m26990f(long j10, InterfaceC21301E interfaceC21301E, C25659Q c25659q, boolean z10) {
            int length = c25659q.f88231a.f88221a.f88265b.length();
            int iM26618d = this.f66415b;
            C20448q c20448q = C20448q.this;
            if (iM26618d < 0 || iM26618d > length) {
                iM26618d = c20448q.f66389b.m26618d(this.f66416c, false);
            }
            int i10 = iM26618d;
            long jM26962A = c20448q.m26962A(c20448q.f66388a.m26627d(), i10, c20448q.f66389b.m26618d(j10, false), false, interfaceC21301E, false, z10);
            if (this.f66415b == -1 && !C25664W.m31988d(jM26962A)) {
                this.f66415b = (int) (jM26962A >> 32);
            }
            if (C25664W.m31992h(jM26962A)) {
                jM26962A = C4130u0.m6260d((int) (4294967295L & jM26962A), (int) (jM26962A >> 32));
            }
            c20448q.f66388a.m26631j(jM26962A);
            c20448q.m26981w(EnumC20431L.Selection);
            return jM26962A;
        }
    }

    /* JADX INFO: renamed from: m0.q$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f66427a;

        static {
            int[] iArr = new int[EnumC20100s0.values().length];
            try {
                iArr[EnumC20100s0.Untransformed.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC20100s0.Deletion.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC20100s0.Insertion.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC20100s0.Replacement.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f66427a = iArr;
        }
    }

    /* JADX INFO: renamed from: m0.q$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$maybeSuggestSelectionRange$1", m24904f = "TextFieldSelectionState.kt", m24905l = {1095}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f66428a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC21358s f66429b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ CharSequence f66430c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ long f66431d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C20448q f66432e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC21358s interfaceC21358s, CharSequence charSequence, long j10, C20448q c20448q, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f66429b = interfaceC21358s;
            this.f66430c = charSequence;
            this.f66431d = j10;
            this.f66432e = c20448q;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f66429b, this.f66430c, this.f66431d, this.f66432e, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f66428a;
            long j10 = this.f66431d;
            CharSequence charSequence = this.f66430c;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f66428a = 1;
                obj = this.f66429b.mo28131b(charSequence, j10, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            C25664W c25664w = (C25664W) obj;
            C20448q c20448q = this.f66432e;
            if (!c20448q.f66392e && c25664w != null) {
                C20085m1 c20085m1 = c20448q.f66388a;
                if (C19981l.m26521c(c20085m1.m26627d().f63340c, charSequence) && C25664W.m31987c(c20085m1.m26627d().f63341d, j10)) {
                    long j11 = c20085m1.m26627d().f63341d;
                    long j12 = c25664w.f88247a;
                    if (!C25664W.m31987c(j12, j11)) {
                        c20085m1.m26631j(j12);
                    }
                }
            }
            return Unit.f64582a;
        }
    }

    public C20448q(C20085m1 c20085m1, C20082l1 c20082l1, InterfaceC4289c interfaceC4289c, boolean z10, boolean z11, boolean z12, C18860q c18860q, InterfaceC4052G interfaceC4052G, InterfaceC21358s interfaceC21358s, InterfaceC21462l0 interfaceC21462l0) {
        this.f66388a = c20085m1;
        this.f66389b = c20082l1;
        this.f66390c = interfaceC4289c;
        this.f66391d = z11;
        this.f66392e = z12;
        this.f66393f = c18860q;
        this.f66394g = interfaceC4052G;
        this.f66395h = interfaceC21358s;
        this.f66396i = interfaceC21462l0;
        this.f66397j = z10;
        Boolean bool = Boolean.FALSE;
        this.f66406s = C0558f.m1093h(bool);
        this.f66407t = C0558f.m1093h(EnumC20431L.None);
        this.f66408u = C0558f.m1093h(bool);
        this.f66410w = -1;
        this.f66412y = C0558f.m1091f(new C1324g(this, 11));
        this.f66413z = new C20432a(this.f66396i);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    /* JADX INFO: renamed from: a */
    public static final Object m26958a(final C20448q c20448q, InterfaceC19043E interfaceC19043E, AbstractC18775c abstractC18775c) throws Throwable {
        C20450s c20450s;
        C19963E c19963e;
        Throwable th2;
        C19963E c19963e2;
        c20448q.getClass();
        if (abstractC18775c instanceof C20450s) {
            c20450s = (C20450s) abstractC18775c;
            int i10 = c20450s.f66449e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c20450s.f66449e = i10 - Integer.MIN_VALUE;
            } else {
                c20450s = new C20450s(c20448q, abstractC18775c);
            }
        } else {
            c20450s = new C20450s(c20448q, abstractC18775c);
        }
        C20450s c20450s2 = c20450s;
        Object obj = c20450s2.f66447c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c20450s2.f66449e;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c19963e2 = c20450s2.f66446b;
            c19963e = c20450s2.f66445a;
            try {
                C8541r.m11034b(obj);
                m26960g(c19963e, c19963e2, c20448q);
                return Unit.f64582a;
            } catch (Throwable th3) {
                th2 = th3;
                m26960g(c19963e, c19963e2, c20448q);
                throw th2;
            }
        }
        C8541r.m11034b(obj);
        final C19963E c19963e3 = new C19963E();
        c19963e3.f64586a = 9205357640488583168L;
        final C19963E c19963e4 = new C19963E();
        c19963e4.f64586a = 9205357640488583168L;
        try {
            InterfaceC21233l interfaceC21233l = new InterfaceC21233l() { // from class: m0.l
                @Override // p803oi.InterfaceC21233l
                public final Object invoke(Object obj2) {
                    C20448q c20448q2 = c20448q;
                    long jM28069a = C21314S.m28069a(c20448q2.m26969k().m8821c());
                    C19963E c19963e5 = c19963e3;
                    c19963e5.f64586a = jM28069a;
                    c19963e4.f64586a = 0L;
                    c20448q2.f66399l.setValue(Boolean.TRUE);
                    InterfaceC20458A interfaceC20458AM26975q = c20448q2.m26975q();
                    c20448q2.f66402o.setValue(new C6543c(interfaceC20458AM26975q != null ? interfaceC20458AM26975q.mo27001p(0L) : 9205357640488583168L));
                    c20448q2.m26984z(EnumC9597F0.Cursor, c19963e5.f64586a);
                    return Unit.f64582a;
                }
            };
            InterfaceC21222a interfaceC21222a = new InterfaceC21222a() { // from class: m0.m
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    C20448q.m26960g(c19963e3, c19963e4, c20448q);
                    return Unit.f64582a;
                }
            };
            C9891l c9891l = new C9891l(c19963e3, c19963e4, c20448q, 2);
            InterfaceC21237p interfaceC21237p = new InterfaceC21237p() { // from class: m0.n
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj2, Object obj3) {
                    C19081x c19081x = (C19081x) obj2;
                    C19963E c19963e5 = c19963e4;
                    long jM8816f = C6543c.m8816f(c19963e5.f64586a, ((C6543c) obj3).f22019a);
                    c19963e5.f64586a = jM8816f;
                    EnumC9597F0 enumC9597F0 = EnumC9597F0.Cursor;
                    long jM8816f2 = C6543c.m8816f(c19963e3.f64586a, jM8816f);
                    C20448q c20448q2 = c20448q;
                    c20448q2.m26984z(enumC9597F0, jM8816f2);
                    if (c20448q2.m26979u(c20448q2.m26972n())) {
                        c19081x.m25297a();
                        InterfaceC18030a interfaceC18030a = c20448q2.f66398k;
                        if (interfaceC18030a != null) {
                            interfaceC18030a.mo24018a(9);
                        }
                    }
                    return Unit.f64582a;
                }
            };
            c20450s2.f66445a = c19963e3;
            c20450s2.f66446b = c19963e4;
            c20450s2.f66449e = 1;
            if (C4178S.m6333e(interfaceC19043E, interfaceC21233l, interfaceC21222a, c9891l, interfaceC21237p, c20450s2) == enumC18475a) {
                return enumC18475a;
            }
            c19963e = c19963e3;
            c19963e2 = c19963e4;
            m26960g(c19963e, c19963e2, c20448q);
            return Unit.f64582a;
        } catch (Throwable th4) {
            c19963e = c19963e3;
            th2 = th4;
            c19963e2 = c19963e4;
            m26960g(c19963e, c19963e2, c20448q);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009e  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:8:0x0019  */
    /* JADX INFO: renamed from: b */
    public static final Object m26959b(final C20448q c20448q, InterfaceC19043E interfaceC19043E, final boolean z10, AbstractC18775c abstractC18775c) throws Throwable {
        C20451t c20451t;
        final EnumC9597F0 enumC9597F0;
        C19963E c19963e;
        C19963E c19963e2;
        final C19963E c19963e3;
        final C19963E c19963e4;
        c20448q.getClass();
        if (abstractC18775c instanceof C20451t) {
            c20451t = (C20451t) abstractC18775c;
            int i10 = c20451t.f66455f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c20451t.f66455f = i10 - Integer.MIN_VALUE;
            } else {
                c20451t = new C20451t(c20448q, abstractC18775c);
            }
        } else {
            c20451t = new C20451t(c20448q, abstractC18775c);
        }
        C20451t c20451t2 = c20451t;
        Object obj = c20451t2.f66453d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c20451t2.f66455f;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            enumC9597F0 = c20451t2.f66452c;
            c19963e3 = c20451t2.f66451b;
            c19963e4 = c20451t2.f66450a;
            try {
                C8541r.m11034b(obj);
                if (c20448q.m26970l() == enumC9597F0) {
                    m26961h(c19963e4, c19963e3, c20448q);
                }
                return Unit.f64582a;
            } catch (Throwable th2) {
                th = th2;
                if (c20448q.m26970l() == enumC9597F0) {
                    m26961h(c19963e4, c19963e3, c20448q);
                }
                throw th;
            }
        }
        C8541r.m11034b(obj);
        final C19963E c19963e5 = new C19963E();
        c19963e5.f64586a = 9205357640488583168L;
        final C19963E c19963e6 = new C19963E();
        c19963e6.f64586a = 0L;
        enumC9597F0 = z10 ? EnumC9597F0.SelectionStart : EnumC9597F0.SelectionEnd;
        try {
            InterfaceC21233l interfaceC21233l = new InterfaceC21233l() { // from class: m0.o
                @Override // p803oi.InterfaceC21233l
                public final Object invoke(Object obj2) {
                    boolean z11 = z10;
                    C20448q c20448q2 = c20448q;
                    long jM28069a = C21314S.m28069a(c20448q2.m26973o(z11));
                    c19963e5.f64586a = jM28069a;
                    c20448q2.m26984z(enumC9597F0, jM28069a);
                    c19963e6.f64586a = 0L;
                    c20448q2.f66410w = -1;
                    return Unit.f64582a;
                }
            };
            InterfaceC21222a interfaceC21222a = new InterfaceC21222a() { // from class: m0.p
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    C20448q.m26961h(c19963e5, c19963e6, c20448q);
                    return Unit.f64582a;
                }
            };
            C9578v c9578v = new C9578v(c19963e5, c20448q, c19963e6, 2);
            c19963e4 = c19963e5;
            c19963e3 = c19963e6;
            try {
                InterfaceC21237p interfaceC21237p = new InterfaceC21237p() { // from class: m0.k
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj2, Object obj3) {
                        int iM32042g;
                        int iM32042g2;
                        C19963E c19963e7 = c19963e3;
                        c19963e7.f64586a = C6543c.m8816f(c19963e7.f64586a, ((C6543c) obj3).f22019a);
                        C20448q c20448q2 = c20448q;
                        C25659Q c25659qM26617c = c20448q2.f66389b.m26617c();
                        if (c25659qM26617c == null) {
                            return Unit.f64582a;
                        }
                        c20448q2.m26984z(enumC9597F0, C6543c.m8816f(c19963e4.f64586a, c19963e7.f64586a));
                        C25688s c25688s = c25659qM26617c.f88232b;
                        boolean z11 = z10;
                        C20085m1 c20085m1 = c20448q2.f66388a;
                        if (z11) {
                            iM32042g = c25688s.m32042g(c20448q2.m26972n());
                        } else {
                            long j10 = c20085m1.m26627d().f63341d;
                            int i12 = C25664W.f88246c;
                            iM32042g = (int) (j10 >> 32);
                        }
                        int i13 = iM32042g;
                        if (z11) {
                            long j11 = c20085m1.m26627d().f63341d;
                            int i14 = C25664W.f88246c;
                            iM32042g2 = (int) (j11 & 4294967295L);
                        } else {
                            iM32042g2 = c25688s.m32042g(c20448q2.m26972n());
                        }
                        int i15 = iM32042g2;
                        long j12 = c20085m1.m26627d().f63341d;
                        long jM26962A = c20448q2.m26962A(c20085m1.m26627d(), i13, i15, z11, InterfaceC21301E.a.f69187e, false, false);
                        if (C25664W.m31988d(j12) || !C25664W.m31988d(jM26962A)) {
                            c20085m1.m26631j(jM26962A);
                        }
                        return Unit.f64582a;
                    }
                };
                c19963e2 = c19963e3;
                c19963e = c19963e4;
                try {
                    c20451t2.f66450a = c19963e;
                    c20451t2.f66451b = c19963e2;
                    c20451t2.f66452c = enumC9597F0;
                    c20451t2.f66455f = 1;
                    if (C4178S.m6333e(interfaceC19043E, interfaceC21233l, interfaceC21222a, c9578v, interfaceC21237p, c20451t2) == enumC18475a) {
                        return enumC18475a;
                    }
                    c19963e3 = c19963e2;
                    c19963e4 = c19963e;
                    if (c20448q.m26970l() == enumC9597F0) {
                        m26961h(c19963e4, c19963e3, c20448q);
                    }
                    return Unit.f64582a;
                } catch (Throwable th3) {
                    th = th3;
                    c19963e3 = c19963e2;
                    c19963e4 = c19963e;
                    if (c20448q.m26970l() == enumC9597F0) {
                        m26961h(c19963e4, c19963e3, c20448q);
                    }
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                if (c20448q.m26970l() == enumC9597F0) {
                    m26961h(c19963e4, c19963e3, c20448q);
                }
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            c19963e = c19963e5;
            c19963e2 = c19963e6;
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m26960g(C19963E c19963e, C19963E c19963e2, C20448q c20448q) {
        if ((c19963e.f64586a & 9223372034707292159L) != 9205357640488583168L) {
            c19963e.f64586a = 9205357640488583168L;
            c19963e2.f64586a = 9205357640488583168L;
            c20448q.m26964d();
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m26961h(C19963E c19963e, C19963E c19963e2, C20448q c20448q) {
        if ((c19963e.f64586a & 9223372034707292159L) != 9205357640488583168L) {
            c20448q.m26964d();
            c19963e.f64586a = 9205357640488583168L;
            c19963e2.f64586a = 0L;
            c20448q.f66410w = -1;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: A */
    public final long m26962A(C19632b c19632b, int i10, int i11, boolean z10, InterfaceC21301E interfaceC21301E, boolean z11, boolean z12) {
        long jM6260d;
        InterfaceC18030a interfaceC18030a;
        long j10 = c19632b.f63341d;
        C25664W c25664w = new C25664W(j10);
        if (z12 || (!z11 && C25664W.m31988d(j10))) {
            c25664w = null;
        }
        C25659Q c25659qM26617c = this.f66389b.m26617c();
        boolean z13 = false;
        if (c25659qM26617c == null) {
            jM6260d = C25664W.f88245b;
        } else if (c25664w == null && C19981l.m26521c(interfaceC21301E, InterfaceC21301E.a.f69184b)) {
            jM6260d = C4130u0.m6260d(i10, i11);
        } else {
            C21329d0 c21329d0M28070a = C21315T.m28070a(c25659qM26617c, i10, i11, this.f66410w, c25664w != null ? c25664w.f88247a : C25664W.f88245b, c25664w == null, z10);
            if (c25664w == null || c21329d0M28070a.m28085b(this.f66409v)) {
                C21300D c21300dMo3580c = interfaceC21301E.mo3580c(c21329d0M28070a);
                long jM6260d2 = C4130u0.m6260d(c21300dMo3580c.f69177a.f69181b, c21300dMo3580c.f69178b.f69181b);
                this.f66409v = c21329d0M28070a;
                this.f66410w = z10 ? i10 : i11;
                jM6260d = jM6260d2;
            } else {
                jM6260d = c25664w.f88247a;
            }
        }
        long j11 = c19632b.f63341d;
        if (!C25664W.m31987c(jM6260d, j11)) {
            if (C25664W.m31992h(jM6260d) != C25664W.m31992h(j11) && C25664W.m31987c(C4130u0.m6260d((int) (4294967295L & jM6260d), (int) (jM6260d >> 32)), j11)) {
                z13 = true;
            }
            if (((Boolean) this.f66399l.getValue()).booleanValue() && !z13 && (interfaceC18030a = this.f66398k) != null) {
                interfaceC18030a.mo24018a(9);
            }
        }
        return jM6260d;
    }

    /* JADX INFO: renamed from: c */
    public final C6544d m26963c(C25659Q c25659q, C19632b c19632b) {
        float f10;
        if (!C25664W.m31988d(c19632b.f63341d)) {
            return C6544d.f22020e;
        }
        C6544d c6544dM31972c = c25659q.m31972c((int) (c19632b.f63341d >> 32));
        float fFloor = (float) Math.floor(this.f66390c.mo6312A1(C9712q1.f35171a));
        if (fFloor < 1.0f) {
            fFloor = 1.0f;
        }
        if (c25659q.f88231a.f88228h == EnumC4300n.Ltr) {
            f10 = (fFloor / 2) + c6544dM31972c.f22021a;
        } else {
            f10 = c6544dM31972c.f22023c - (fFloor / 2);
        }
        float f11 = fFloor / 2;
        float f12 = ((int) (c25659q.f88233c >> 32)) - f11;
        if (f10 > f12) {
            f10 = f12;
        }
        if (f10 < f11) {
            f10 = f11;
        }
        float fFloor2 = ((int) fFloor) % 2 == 1 ? ((float) Math.floor(f10)) + 0.5f : (float) Math.rint(f10);
        return new C6544d(fFloor2 - f11, c6544dM31972c.f22022b, fFloor2 + f11, c6544dM31972c.f22024d);
    }

    /* JADX INFO: renamed from: d */
    public final void m26964d() {
        this.f66404q.setValue(null);
        this.f66403p.setValue(new C6543c(9205357640488583168L));
        this.f66402o.setValue(new C6543c(9205357640488583168L));
    }

    /* JADX INFO: renamed from: e */
    public final Object m26965e(boolean z10, AbstractC18781i abstractC18781i) {
        C25672c c25672c;
        C20085m1 c20085m1 = this.f66388a;
        if (C25664W.m31988d(c20085m1.m26627d().f63341d) || this.f66392e) {
            c25672c = null;
        } else {
            C19632b c19632bM26627d = c20085m1.m26627d();
            c25672c = new C25672c(c19632bM26627d.f63340c.subSequence(C25664W.m31991g(c19632bM26627d.f63341d), C25664W.m31990f(c19632bM26627d.f63341d)).toString());
            if (z10) {
                c20085m1.m26624a();
            }
        }
        if (c25672c == null) {
            return Unit.f64582a;
        }
        Unit unitMo28187a = this.f66396i.mo28187a(C4904a.m7133a(c25672c));
        return unitMo28187a == EnumC18475a.COROUTINE_SUSPENDED ? unitMo28187a : Unit.f64582a;
    }

    /* JADX INFO: renamed from: f */
    public final Object m26966f(AbstractC18781i abstractC18781i) {
        C25672c c25672c;
        C20085m1 c20085m1 = this.f66388a;
        if (C25664W.m31988d(c20085m1.m26627d().f63341d) || !m26971m() || this.f66392e) {
            c25672c = null;
        } else {
            C19632b c19632bM26627d = c20085m1.m26627d();
            c25672c = new C25672c(c19632bM26627d.f63340c.subSequence(C25664W.m31991g(c19632bM26627d.f63341d), C25664W.m31990f(c19632bM26627d.f63341d)).toString());
            c20085m1.m26626c();
        }
        if (c25672c == null) {
            return Unit.f64582a;
        }
        Unit unitMo28187a = this.f66396i.mo28187a(C4904a.m7133a(c25672c));
        return unitMo28187a == EnumC18475a.COROUTINE_SUSPENDED ? unitMo28187a : Unit.f64582a;
    }

    /* JADX INFO: renamed from: i */
    public final Object m26967i(InterfaceC19043E interfaceC19043E, AbstractC18781i abstractC18781i) {
        Object objMo25258F0 = interfaceC19043E.mo25258F0(new C20452u(this, null), abstractC18781i);
        return objMo25258F0 == EnumC18475a.COROUTINE_SUSPENDED ? objMo25258F0 : Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0079  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public final C20436e m26968j(boolean z10) {
        C19632b c19632bM26627d = this.f66388a.m26627d();
        boolean zBooleanValue = ((Boolean) this.f66406s.getValue()).booleanValue();
        boolean z11 = true;
        boolean z12 = ((a) this.f66405r.getValue()) == a.None;
        EnumC9597F0 enumC9597F0M26970l = m26970l();
        if (!zBooleanValue || !z12 || !C25664W.m31988d(c19632bM26627d.f63341d) || c19632bM26627d.f63343f != null || c19632bM26627d.f63340c.length() <= 0) {
            z11 = false;
        } else if (enumC9597F0M26970l != EnumC9597F0.Cursor) {
            AbstractC3574g abstractC3574gM5511a = AbstractC3574g.a.m5511a();
            InterfaceC21233l<Object, Unit> interfaceC21233lMo5485e = abstractC3574gM5511a != null ? abstractC3574gM5511a.mo5485e() : null;
            AbstractC3574g abstractC3574gM5512b = AbstractC3574g.a.m5512b(abstractC3574gM5511a);
            try {
                long jM8821c = m26969k().m8821c();
                AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
                InterfaceC20458A interfaceC20458AM26975q = m26975q();
                if (!(interfaceC20458AM26975q != null ? C21320Y.m28071a(jM8821c, C21320Y.m28072b(interfaceC20458AM26975q)) : false)) {
                    z11 = false;
                }
            } catch (Throwable th2) {
                AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
                throw th2;
            }
        }
        if (z11) {
            return new C20436e(true, z10 ? m26969k().m8821c() : 9205357640488583168L, 0.0f, EnumC3075g.Ltr, false);
        }
        return C20436e.f66342f;
    }

    /* JADX INFO: renamed from: k */
    public final C6544d m26969k() {
        C25659Q c25659qM26617c = this.f66389b.m26617c();
        return c25659qM26617c == null ? C6544d.f22020e : m26963c(c25659qM26617c, this.f66388a.m26627d());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: l */
    public final EnumC9597F0 m26970l() {
        return (EnumC9597F0) this.f66404q.getValue();
    }

    /* JADX INFO: renamed from: m */
    public final boolean m26971m() {
        return this.f66397j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: n */
    public final long m26972n() {
        C25512C0 c25512c0 = this.f66403p;
        if ((((C6543c) c25512c0.getValue()).f22019a & 9223372034707292159L) == 9205357640488583168L) {
            return 9205357640488583168L;
        }
        C25512C0 c25512c1 = this.f66402o;
        if ((((C6543c) c25512c1.getValue()).f22019a & 9223372034707292159L) == 9205357640488583168L) {
            return C12941N0.m16658f(this.f66389b, ((C6543c) c25512c0.getValue()).f22019a);
        }
        long j10 = ((C6543c) c25512c0.getValue()).f22019a;
        long j11 = ((C6543c) c25512c1.getValue()).f22019a;
        InterfaceC20458A interfaceC20458AM26975q = m26975q();
        return C6543c.m8816f(j10, C6543c.m8815e(j11, interfaceC20458AM26975q != null ? interfaceC20458AM26975q.mo27001p(0L) : 9205357640488583168L));
    }

    /* JADX INFO: renamed from: o */
    public final long m26973o(boolean z10) {
        long j10;
        C25659Q c25659qM26617c = this.f66389b.m26617c();
        if (c25659qM26617c == null) {
            return 0L;
        }
        long j11 = this.f66388a.m26627d().f63341d;
        if (z10) {
            int i10 = C25664W.f88246c;
            j10 = j11 >> 32;
        } else {
            int i11 = C25664W.f88246c;
            j10 = 4294967295L & j11;
        }
        return C12941N0.m16660h(c25659qM26617c, (int) j10, z10, C25664W.m31992h(j11));
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0051  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: p */
    public final C20436e m26974p(boolean z10, boolean z11) {
        boolean z12;
        EnumC9597F0 enumC9597F0 = z10 ? EnumC9597F0.SelectionStart : EnumC9597F0.SelectionEnd;
        C25659Q c25659qM26617c = this.f66389b.m26617c();
        if (c25659qM26617c == null) {
            return C20436e.f66342f;
        }
        C20085m1 c20085m1 = this.f66388a;
        long j10 = c20085m1.m26627d().f63341d;
        if (C25664W.m31988d(j10)) {
            return C20436e.f66342f;
        }
        long jM26973o = m26973o(z10);
        if (((a) this.f66405r.getValue()) != a.None) {
            z12 = false;
        } else {
            if (m26970l() != enumC9597F0) {
                InterfaceC20458A interfaceC20458AM26975q = m26975q();
                if (!(interfaceC20458AM26975q != null ? C21320Y.m28071a(jM26973o, C21320Y.m28072b(interfaceC20458AM26975q)) : false)) {
                    z12 = false;
                }
            }
            z12 = true;
        }
        if (!z12) {
            return C20436e.f66342f;
        }
        if (!(c20085m1.m26627d().f63343f == null)) {
            return C20436e.f66342f;
        }
        EnumC3075g enumC3075gM31970a = c25659qM26617c.m31970a(z10 ? (int) (j10 >> 32) : Math.max(((int) (j10 & 4294967295L)) - 1, 0));
        boolean zM31992h = C25664W.m31992h(j10);
        if (z11) {
            InterfaceC20458A interfaceC20458AM26975q2 = m26975q();
            if (interfaceC20458AM26975q2 != null) {
                jM26973o = C12941N0.m16657e(jM26973o, C21320Y.m28072b(interfaceC20458AM26975q2));
            }
        } else {
            jM26973o = 9205357640488583168L;
        }
        return new C20436e(true, jM26973o, C9622N1.m13981a(c25659qM26617c, (int) (z10 ? j10 >> 32 : j10 & 4294967295L)), enumC3075gM31970a, zM31992h);
    }

    /* JADX INFO: renamed from: q */
    public final InterfaceC20458A m26975q() {
        InterfaceC20458A interfaceC20458AM26619e = this.f66389b.m26619e();
        if (interfaceC20458AM26619e == null || !interfaceC20458AM26619e.mo26998b()) {
            return null;
        }
        return interfaceC20458AM26619e;
    }

    /* JADX INFO: renamed from: r */
    public final void m26976r() {
        InterfaceC21358s interfaceC21358s = this.f66395h;
        if (interfaceC21358s == null) {
            return;
        }
        C20085m1 c20085m1 = this.f66388a;
        CharSequence charSequence = c20085m1.m26627d().f63340c;
        long j10 = c20085m1.m26627d().f63341d;
        if (charSequence.length() <= 0 || C25664W.m31988d(j10)) {
            return;
        }
        C4101g.m6221c(this.f66394g, null, EnumC4056I.UNDISPATCHED, new e(interfaceC21358s, charSequence, j10, this, null), 1);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0063  */
    /* JADX WARN: Code duplicated, block: B:33:0x0071  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006b, code lost:
    
        if (m26978t(r0) == r1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0080, code lost:
    
        if (m26978t(r0) == r1) goto L37;
     */
    /* JADX INFO: renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m26977s(AbstractC18775c abstractC18775c) {
        C20456y c20456y;
        AbstractC3563a abstractC3563aM5479a;
        C21456j0 c21456j0;
        if (abstractC18775c instanceof C20456y) {
            c20456y = (C20456y) abstractC18775c;
            int i10 = c20456y.f66465d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c20456y.f66465d = i10 - Integer.MIN_VALUE;
            } else {
                c20456y = new C20456y(this, abstractC18775c);
            }
        } else {
            c20456y = new C20456y(this, abstractC18775c);
        }
        Object objMo28188b = c20456y.f66463b;
        Object obj = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c20456y.f66465d;
        if (i11 != 0) {
            if (i11 == 1) {
                C8541r.m11034b(objMo28188b);
                return Unit.f64582a;
            }
            if (i11 == 2) {
                abstractC3563aM5479a = c20456y.f66462a;
                C8541r.m11034b(objMo28188b);
                c21456j0 = (C21456j0) objMo28188b;
                if (c21456j0 == null) {
                    c21456j0.f69627a.getDescription();
                    abstractC3563aM5479a.m5478a();
                    throw null;
                }
                c20456y.f66462a = null;
                c20456y.f66465d = 3;
            } else {
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(objMo28188b);
            }
            return Unit.f64582a;
        }
        C8541r.m11034b(objMo28188b);
        C4762f c4762f = this.f66401n;
        if (c4762f == null || (abstractC3563aM5479a = C3565c.m5479a((C20052b1) c4762f.f15945b)) == null) {
            c20456y.f66465d = 1;
        } else {
            InterfaceC21462l0 interfaceC21462l0 = this.f66396i;
            c20456y.f66462a = abstractC3563aM5479a;
            c20456y.f66465d = 2;
            objMo28188b = interfaceC21462l0.mo28188b();
            if (objMo28188b != obj) {
                c21456j0 = (C21456j0) objMo28188b;
                if (c21456j0 == null) {
                    c21456j0.f69627a.getDescription();
                    abstractC3563aM5479a.m5478a();
                    throw null;
                }
                c20456y.f66462a = null;
                c20456y.f66465d = 3;
            }
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005f, code lost:
    
        if (r7 == r1) goto L28;
     */
    /* JADX INFO: renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m26978t(AbstractC18775c abstractC18775c) {
        C20457z c20457z;
        CharSequence text;
        if (abstractC18775c instanceof C20457z) {
            c20457z = (C20457z) abstractC18775c;
            int i10 = c20457z.f66468c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c20457z.f66468c = i10 - Integer.MIN_VALUE;
            } else {
                c20457z = new C20457z(this, abstractC18775c);
            }
        } else {
            c20457z = new C20457z(this, abstractC18775c);
        }
        Object objMo28188b = c20457z.f66466a;
        Object obj = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c20457z.f66468c;
        if (i11 == 0) {
            C8541r.m11034b(objMo28188b);
            InterfaceC21462l0 interfaceC21462l0 = this.f66396i;
            c20457z.f66468c = 1;
            objMo28188b = interfaceC21462l0.mo28188b();
            if (objMo28188b != obj) {
            }
            return obj;
        }
        if (i11 == 1) {
            C8541r.m11034b(objMo28188b);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objMo28188b);
        }
        String str = (String) objMo28188b;
        if (str != null) {
            C20085m1.m26622h(this.f66388a, str, EnumC20716c.NeverMerge, false, 10);
            return Unit.f64582a;
        }
        return Unit.f64582a;
        C21456j0 c21456j0 = (C21456j0) objMo28188b;
        if (c21456j0 != null) {
            c20457z.f66468c = 2;
            ClipData.Item itemAt = c21456j0.f69627a.getItemAt(0);
            objMo28188b = (itemAt == null || (text = itemAt.getText()) == null) ? null : text.toString();
        }
        return Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0110  */
    /* JADX INFO: renamed from: u */
    public final boolean m26979u(long j10) {
        int iM32042g;
        EnumC20100s0 enumC20100s0;
        boolean z10;
        long j11;
        long j12;
        boolean zM31987c;
        C25512C0 c25512c0;
        C20009G0 c20009g0;
        C20085m1.b bVar;
        C25659Q c25659qM26617c = this.f66389b.m26617c();
        if (c25659qM26617c == null || (iM32042g = c25659qM26617c.f88232b.m32042g(j10)) == -1) {
            return false;
        }
        C20085m1 c20085m1 = this.f66388a;
        C25538M c25538m = c20085m1.f64951d;
        C20009G0 c20009g1 = null;
        C20003D0 c20003d0 = (c25538m == null || (bVar = (C20085m1.b) c25538m.getValue()) == null) ? null : bVar.f64955b;
        long jM26539a = c20003d0 != null ? c20003d0.m26539a(iM32042g, false) : C4130u0.m6260d(iM32042g, iM32042g);
        long jM26629f = c20085m1.m26629f(jM26539a);
        if (C25664W.m31988d(jM26539a) && C25664W.m31988d(jM26629f)) {
            enumC20100s0 = EnumC20100s0.Untransformed;
        } else if (C25664W.m31988d(jM26539a) || C25664W.m31988d(jM26629f)) {
            enumC20100s0 = (!C25664W.m31988d(jM26539a) || C25664W.m31988d(jM26629f)) ? EnumC20100s0.Deletion : EnumC20100s0.Insertion;
        } else {
            enumC20100s0 = EnumC20100s0.Replacement;
        }
        int i10 = d.f66427a[enumC20100s0.ordinal()];
        if (i10 == 1 || i10 == 2) {
            z10 = false;
            j11 = jM26539a;
        } else {
            if (i10 != 3) {
                if (i10 != 4) {
                    throw new C8537n();
                }
                z10 = false;
                j11 = jM26539a;
                C6544d c6544dM31972c = c25659qM26617c.m31972c((int) (jM26629f >> 32));
                C6544d c6544dM31972c2 = c25659qM26617c.m31972c((int) (jM26629f & 4294967295L));
                float fM6550e = C4315j.m6550e(j10, c6544dM31972c);
                float fM6550e2 = C4315j.m6550e(j10, c6544dM31972c2);
                if (fM6550e == fM6550e2 || fM6550e >= fM6550e2) {
                    j12 = j11 & 4294967295L;
                }
                int i11 = (int) j12;
                long jM6260d = C4130u0.m6260d(i11, i11);
                zM31987c = C25664W.m31987c(jM6260d, c20085m1.f64948a.m26202b().f63341d);
                c25512c0 = c20085m1.f64952e;
                if (!zM31987c && (c20009g1 == null || c20009g1.equals((C20009G0) c25512c0.getValue()))) {
                    return z10;
                }
                c20085m1.m26632k(jM6260d);
                if (c20009g1 != null) {
                    c25512c0.setValue(c20009g1);
                }
                return true;
            }
            z10 = false;
            j11 = jM26539a;
            C6544d c6544dM31972c3 = c25659qM26617c.m31972c((int) (jM26629f >> 32));
            C6544d c6544dM31972c4 = c25659qM26617c.m31972c((int) (jM26629f & 4294967295L));
            float fM6550e3 = C4315j.m6550e(j10, c6544dM31972c3);
            float fM6550e4 = C4315j.m6550e(j10, c6544dM31972c4);
            if (fM6550e3 != fM6550e4 && fM6550e3 < fM6550e4) {
                EnumC20094p1 enumC20094p1 = EnumC20094p1.Start;
                c20009g0 = new C20009G0(enumC20094p1, enumC20094p1);
            } else {
                EnumC20094p1 enumC20094p2 = EnumC20094p1.End;
                c20009g0 = new C20009G0(enumC20094p2, enumC20094p2);
            }
            c20009g1 = c20009g0;
        }
        j12 = j11 >> 32;
        int i12 = (int) j12;
        long jM6260d2 = C4130u0.m6260d(i12, i12);
        zM31987c = C25664W.m31987c(jM6260d2, c20085m1.f64948a.m26202b().f63341d);
        c25512c0 = c20085m1.f64952e;
        if (!zM31987c) {
        }
        c20085m1.m26632k(jM6260d2);
        if (c20009g1 != null) {
            c25512c0.setValue(c20009g1);
        }
        return true;
    }

    /* JADX INFO: renamed from: v */
    public final void m26980v(boolean z10) {
        this.f66406s.setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: w */
    public final void m26981w(EnumC20431L enumC20431L) {
        this.f66407t.setValue(enumC20431L);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: x */
    public final Object m26982x(AbstractC18775c abstractC18775c) {
        C20421B c20421b;
        if (abstractC18775c instanceof C20421B) {
            c20421b = (C20421B) abstractC18775c;
            int i10 = c20421b.f66285c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c20421b.f66285c = i10 - Integer.MIN_VALUE;
            } else {
                c20421b = new C20421B(this, abstractC18775c);
            }
        } else {
            c20421b = new C20421B(this, abstractC18775c);
        }
        Object objM6146e = c20421b.f66283a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c20421b.f66285c;
        C18860q c18860q = this.f66393f;
        C25512C0 c25512c0 = this.f66407t;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM6146e);
                C20422C c20422c = new C20422C(this, null);
                c20421b.f66285c = 1;
                objM6146e = C4054H.m6146e(c20422c, c20421b);
                if (objM6146e == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(objM6146e);
            }
            m26980v(false);
            if (((EnumC20431L) c25512c0.getValue()) != EnumC20431L.None) {
                c18860q.m25096a();
            }
            return Unit.f64582a;
        } catch (Throwable th2) {
            m26980v(false);
            if (((EnumC20431L) c25512c0.getValue()) != EnumC20431L.None) {
                c18860q.m25096a();
            }
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    /* JADX INFO: renamed from: y */
    public final Unit m26983y() {
        boolean z10;
        ClipDescription primaryClipDescription;
        C20432a c20432a = this.f66413z;
        InterfaceC21462l0 interfaceC21462l0 = c20432a.f66323a;
        boolean zHasPrimaryClip = interfaceC21462l0.mo28189c().hasPrimaryClip();
        c20432a.f66324b = zHasPrimaryClip;
        if (zHasPrimaryClip && (primaryClipDescription = interfaceC21462l0.mo28189c().getPrimaryClipDescription()) != null) {
            z10 = primaryClipDescription.hasMimeType("text/*");
        }
        c20432a.f66325c = z10;
        Unit unit = Unit.f64582a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        return unit;
    }

    /* JADX INFO: renamed from: z */
    public final void m26984z(EnumC9597F0 enumC9597F0, long j10) {
        this.f66404q.setValue(enumC9597F0);
        this.f66403p.setValue(new C6543c(j10));
    }

    /* JADX INFO: renamed from: m0.q$c */
    /* JADX INFO: compiled from: MusicApp */
    public final class c implements InterfaceC9700m1 {

        /* JADX INFO: renamed from: a */
        public final C9888i f66419a;

        /* JADX INFO: renamed from: b */
        public int f66420b = -1;

        /* JADX INFO: renamed from: c */
        public long f66421c = 9205357640488583168L;

        /* JADX INFO: renamed from: d */
        public long f66422d = 0;

        /* JADX INFO: renamed from: e */
        public EnumC9597F0 f66423e = EnumC9597F0.SelectionEnd;

        /* JADX INFO: renamed from: f */
        public boolean f66424f = true;

        /* JADX INFO: renamed from: g */
        public InterfaceC21301E f66425g = InterfaceC21301E.a.f69183a;

        public c(C9888i c9888i) {
            this.f66419a = c9888i;
        }

        @Override // p558b0.InterfaceC9700m1
        /* JADX INFO: renamed from: a */
        public final void mo14030a() {
            m26991f();
        }

        @Override // p558b0.InterfaceC9700m1
        /* JADX INFO: renamed from: c */
        public final void mo14032c(long j10, InterfaceC21301E interfaceC21301E) {
            C20448q c20448q = C20448q.this;
            if (c20448q.f66397j) {
                c20448q.m26984z(this.f66423e, j10);
                c20448q.m26980v(false);
                c20448q.f66405r.setValue(a.Touch);
                this.f66421c = j10;
                this.f66422d = 0L;
                c20448q.f66410w = -1;
                this.f66424f = true;
                this.f66425g = interfaceC21301E;
                C20082l1 c20082l1 = c20448q.f66389b;
                if (c20082l1.m26617c() == null) {
                    return;
                }
                boolean zM26620f = c20082l1.m26620f(j10);
                C20085m1 c20085m1 = c20448q.f66388a;
                if (zM26620f) {
                    if (c20085m1.m26627d().f63340c.length() == 0) {
                        return;
                    }
                    int iM26618d = c20082l1.m26618d(j10, true);
                    long jM26962A = c20448q.m26962A(new C19632b(c20448q.f66388a.m26627d(), C25664W.f88245b, null, null, null, null, 60), iM26618d, iM26618d, false, this.f66425g, false, false);
                    c20085m1.m26631j(jM26962A);
                    c20448q.m26981w(EnumC20431L.Selection);
                    this.f66420b = (int) (jM26962A >> 32);
                    return;
                }
                int iM26618d2 = c20082l1.m26618d(j10, true);
                InterfaceC18030a interfaceC18030a = c20448q.f66398k;
                if (interfaceC18030a != null) {
                    interfaceC18030a.mo24018a(9);
                }
                c20085m1.getClass();
                c20085m1.m26631j(C4130u0.m6260d(iM26618d2, iM26618d2));
                c20448q.m26980v(true);
                this.f66424f = false;
                c20448q.m26981w(EnumC20431L.Cursor);
            }
        }

        @Override // p558b0.InterfaceC9700m1
        /* JADX INFO: renamed from: e */
        public final void mo14034e(long j10) {
            int iIntValue;
            int iM26618d;
            InterfaceC21301E interfaceC21301E;
            EnumC9597F0 enumC9597F0;
            C20448q c20448q = C20448q.this;
            if (c20448q.f66397j) {
                C20082l1 c20082l1 = c20448q.f66389b;
                if (c20082l1.m26617c() != null) {
                    C20085m1 c20085m1 = c20448q.f66388a;
                    if (c20085m1.m26627d().f63340c.length() == 0) {
                        return;
                    }
                    long jM8816f = C6543c.m8816f(this.f66422d, j10);
                    this.f66422d = jM8816f;
                    long jM8816f2 = C6543c.m8816f(this.f66421c, jM8816f);
                    if (this.f66420b >= 0 || c20082l1.m26620f(jM8816f2)) {
                        int i10 = this.f66420b;
                        Integer numValueOf = Integer.valueOf(i10);
                        if (i10 < 0) {
                            numValueOf = null;
                        }
                        iIntValue = numValueOf != null ? numValueOf.intValue() : c20082l1.m26618d(this.f66421c, false);
                        iM26618d = c20082l1.m26618d(jM8816f2, false);
                        if (this.f66420b < 0 && iIntValue == iM26618d) {
                            return;
                        }
                        interfaceC21301E = this.f66425g;
                        c20448q.m26981w(EnumC20431L.Selection);
                    } else {
                        iIntValue = c20082l1.m26618d(this.f66421c, true);
                        iM26618d = c20082l1.m26618d(jM8816f2, true);
                        interfaceC21301E = iIntValue == iM26618d ? InterfaceC21301E.a.f69183a : this.f66425g;
                    }
                    InterfaceC21301E interfaceC21301E2 = interfaceC21301E;
                    int i11 = iM26618d;
                    long j11 = c20085m1.m26627d().f63341d;
                    long jM26962A = c20448q.m26962A(c20448q.f66388a.m26627d(), iIntValue, i11, false, interfaceC21301E2, false, false);
                    if (this.f66420b == -1 && !C25664W.m31988d(jM26962A)) {
                        this.f66420b = (int) (jM26962A >> 32);
                    }
                    if (C25664W.m31992h(jM26962A)) {
                        jM26962A = C4130u0.m6260d((int) (jM26962A & 4294967295L), (int) (jM26962A >> 32));
                    }
                    if (!C25664W.m31987c(jM26962A, j11)) {
                        int i12 = (int) (jM26962A >> 32);
                        int i13 = (int) (j11 >> 32);
                        if (i12 == i13 || ((int) (jM26962A & 4294967295L)) != ((int) (j11 & 4294967295L))) {
                            enumC9597F0 = ((i12 != i13 || ((int) (jM26962A & 4294967295L)) == ((int) (j11 & 4294967295L))) && ((float) (i12 + ((int) (jM26962A & 4294967295L)))) / 2.0f <= ((float) (i13 + ((int) (j11 & 4294967295L)))) / 2.0f) ? EnumC9597F0.SelectionStart : EnumC9597F0.SelectionEnd;
                        } else {
                            enumC9597F0 = EnumC9597F0.SelectionStart;
                        }
                        this.f66423e = enumC9597F0;
                        this.f66424f = false;
                    }
                    if (C25664W.m31988d(j11) || !C25664W.m31988d(jM26962A)) {
                        c20085m1.m26631j(jM26962A);
                    }
                    c20448q.m26984z(this.f66423e, jM8816f2);
                }
            }
        }

        /* JADX INFO: renamed from: f */
        public final void m26991f() {
            if ((this.f66421c & 9223372034707292159L) != 9205357640488583168L) {
                C20448q c20448q = C20448q.this;
                c20448q.m26964d();
                this.f66420b = -1;
                this.f66421c = 9205357640488583168L;
                this.f66422d = 0L;
                c20448q.f66410w = -1;
                this.f66425g = InterfaceC21301E.a.f69183a;
                c20448q.f66405r.setValue(a.None);
                this.f66419a.invoke();
                if (this.f66424f) {
                    c20448q.m26976r();
                }
            }
        }

        @Override // p558b0.InterfaceC9700m1
        public final void onCancel() {
            m26991f();
        }

        @Override // p558b0.InterfaceC9700m1
        /* JADX INFO: renamed from: b */
        public final void mo14031b() {
        }

        @Override // p558b0.InterfaceC9700m1
        /* JADX INFO: renamed from: d */
        public final void mo14033d() {
        }
    }
}
