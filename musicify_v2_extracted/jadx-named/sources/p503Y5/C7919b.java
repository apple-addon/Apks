package p503Y5;

import ai.C8537n;
import ai.C8541r;
import ai.InterfaceC8529f;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19970a;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.InterfaceC19977h;
import p048C4.C0558f;
import p057Cd.C0621a;
import p149Gj.C1725p;
import p292Nj.C4054H;
import p292Nj.C4063L0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4866h;
import p376Rj.C5496k;
import p419U0.C6546f;
import p436Uj.C6877d;
import p436Uj.C6890q;
import p438V0.C6992g;
import p438V0.C7018z;
import p478X0.InterfaceC7568e;
import p483X5.InterfaceC7668g;
import p496Xj.C7858c;
import p518Z0.AbstractC8041c;
import p518Z0.C8040b;
import p625ei.InterfaceC18310e;
import p688i6.AbstractC19103h;
import p688i6.C19099d;
import p688i6.C19100e;
import p688i6.C19102g;
import p688i6.C19110o;
import p708j6.C19318d;
import p708j6.EnumC19317c;
import p708j6.EnumC19320f;
import p757m1.InterfaceC20527k;
import p762m6.C20578a;
import p762m6.InterfaceC20580c;
import p775n6.C20757f;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25512C0;
import p984z0.C25641z0;
import p984z0.InterfaceC25573c1;

/* JADX INFO: renamed from: Y5.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7919b extends AbstractC8041c implements InterfaceC25573c1 {

    /* JADX INFO: renamed from: W */
    public static final a f27073W = a.f27089a;

    /* JADX INFO: renamed from: H */
    public InterfaceC21233l<? super b, Unit> f27074H;

    /* JADX INFO: renamed from: L */
    public InterfaceC20527k f27075L;

    /* JADX INFO: renamed from: M */
    public int f27076M;

    /* JADX INFO: renamed from: Q */
    public boolean f27077Q;

    /* JADX INFO: renamed from: T */
    public final C25512C0 f27078T;

    /* JADX INFO: renamed from: U */
    public final C25512C0 f27079U;

    /* JADX INFO: renamed from: V */
    public final C25512C0 f27080V;

    /* JADX INFO: renamed from: f */
    public C6877d f27081f;

    /* JADX INFO: renamed from: g */
    public final C4901y0 f27082g = C4903z0.m7132a(new C6546f(0));

    /* JADX INFO: renamed from: h */
    public final C25512C0 f27083h = C0558f.m1093h(null);

    /* JADX INFO: renamed from: j */
    public final C25641z0 f27084j = new C25641z0(1.0f);

    /* JADX INFO: renamed from: k */
    public final C25512C0 f27085k = C0558f.m1093h(null);

    /* JADX INFO: renamed from: l */
    public b f27086l;

    /* JADX INFO: renamed from: x */
    public AbstractC8041c f27087x;

    /* JADX INFO: renamed from: y */
    public InterfaceC21233l<? super b, ? extends b> f27088y;

    /* JADX INFO: renamed from: Y5.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21233l<b, b> {

        /* JADX INFO: renamed from: a */
        public static final a f27089a = new a(1);

        @Override // p803oi.InterfaceC21233l
        public final b invoke(b bVar) {
            return bVar;
        }
    }

    /* JADX INFO: renamed from: Y5.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {

        /* JADX INFO: renamed from: Y5.b$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends b {

            /* JADX INFO: renamed from: a */
            public static final a f27090a = new a();

            @Override // p503Y5.C7919b.b
            /* JADX INFO: renamed from: a */
            public final AbstractC8041c mo10385a() {
                return null;
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof a);
            }

            public final int hashCode() {
                return -1515560141;
            }

            public final String toString() {
                return "Empty";
            }
        }

        /* JADX INFO: renamed from: Y5.b$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26068b extends b {

            /* JADX INFO: renamed from: a */
            public final AbstractC8041c f27091a;

            /* JADX INFO: renamed from: b */
            public final C19100e f27092b;

            public C26068b(AbstractC8041c abstractC8041c, C19100e c19100e) {
                this.f27091a = abstractC8041c;
                this.f27092b = c19100e;
            }

            @Override // p503Y5.C7919b.b
            /* JADX INFO: renamed from: a */
            public final AbstractC8041c mo10385a() {
                return this.f27091a;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C26068b)) {
                    return false;
                }
                C26068b c26068b = (C26068b) obj;
                return C19981l.m26521c(this.f27091a, c26068b.f27091a) && C19981l.m26521c(this.f27092b, c26068b.f27092b);
            }

            public final int hashCode() {
                AbstractC8041c abstractC8041c = this.f27091a;
                return this.f27092b.hashCode() + ((abstractC8041c == null ? 0 : abstractC8041c.hashCode()) * 31);
            }

            public final String toString() {
                return "Error(painter=" + this.f27091a + ", result=" + this.f27092b + ')';
            }
        }

        /* JADX INFO: renamed from: Y5.b$b$c */
        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends b {

            /* JADX INFO: renamed from: a */
            public final AbstractC8041c f27093a;

            public c(AbstractC8041c abstractC8041c) {
                this.f27093a = abstractC8041c;
            }

            @Override // p503Y5.C7919b.b
            /* JADX INFO: renamed from: a */
            public final AbstractC8041c mo10385a() {
                return this.f27093a;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof c) && C19981l.m26521c(this.f27093a, ((c) obj).f27093a);
            }

            public final int hashCode() {
                AbstractC8041c abstractC8041c = this.f27093a;
                if (abstractC8041c == null) {
                    return 0;
                }
                return abstractC8041c.hashCode();
            }

            public final String toString() {
                return "Loading(painter=" + this.f27093a + ')';
            }
        }

        /* JADX INFO: renamed from: Y5.b$b$d */
        /* JADX INFO: compiled from: MusicApp */
        public static final class d extends b {

            /* JADX INFO: renamed from: a */
            public final AbstractC8041c f27094a;

            /* JADX INFO: renamed from: b */
            public final C19110o f27095b;

            public d(AbstractC8041c abstractC8041c, C19110o c19110o) {
                this.f27094a = abstractC8041c;
                this.f27095b = c19110o;
            }

            @Override // p503Y5.C7919b.b
            /* JADX INFO: renamed from: a */
            public final AbstractC8041c mo10385a() {
                return this.f27094a;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof d)) {
                    return false;
                }
                d dVar = (d) obj;
                return C19981l.m26521c(this.f27094a, dVar.f27094a) && C19981l.m26521c(this.f27095b, dVar.f27095b);
            }

            public final int hashCode() {
                return this.f27095b.hashCode() + (this.f27094a.hashCode() * 31);
            }

            public final String toString() {
                return "Success(painter=" + this.f27094a + ", result=" + this.f27095b + ')';
            }
        }

        /* JADX INFO: renamed from: a */
        public abstract AbstractC8041c mo10385a();
    }

    /* JADX INFO: renamed from: Y5.b$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "coil.compose.AsyncImagePainter$onRemembered$1", m24904f = "AsyncImagePainter.kt", m24905l = {C13449BR.nrPlayShareParticipantsText}, m24906m = "invokeSuspend")
    public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f27096a;

        /* JADX INFO: renamed from: Y5.b$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends AbstractC19983n implements InterfaceC21222a<C19102g> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C7919b f27098a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C7919b c7919b) {
                super(0);
                this.f27098a = c7919b;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p803oi.InterfaceC21222a
            public final C19102g invoke() {
                return (C19102g) this.f27098a.f27079U.getValue();
            }
        }

        /* JADX INFO: renamed from: Y5.b$c$b */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "coil.compose.AsyncImagePainter$onRemembered$1$2", m24904f = "AsyncImagePainter.kt", m24905l = {C13449BR.nrPlayShareParticipants}, m24906m = "invokeSuspend")
        public static final class b extends AbstractC18781i implements InterfaceC21237p<C19102g, Continuation<? super b>, Object> {

            /* JADX INFO: renamed from: a */
            public int f27099a;

            /* JADX INFO: renamed from: b */
            public /* synthetic */ Object f27100b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ C7919b f27101c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C7919b c7919b, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f27101c = c7919b;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                b bVar = new b(this.f27101c, continuation);
                bVar.f27100b = obj;
                return bVar;
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(C19102g c19102g, Continuation<? super b> continuation) {
                return ((b) create(c19102g, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                C7919b c7919b;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f27099a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    C19102g c19102g = (C19102g) this.f27100b;
                    C7919b c7919b2 = this.f27101c;
                    InterfaceC7668g interfaceC7668g = (InterfaceC7668g) c7919b2.f27080V.getValue();
                    C19102g.a aVarM25309a = C19102g.m25309a(c19102g);
                    aVarM25309a.f61182d = new C7920c(c7919b2);
                    aVarM25309a.m25313c();
                    C19099d c19099d = c19102g.f61151D;
                    if (c19099d.f61138a == null) {
                        aVarM25309a.f61197s = new C7922e(c7919b2);
                        aVarM25309a.m25313c();
                    }
                    if (c19099d.f61139b == null) {
                        InterfaceC20527k interfaceC20527k = c7919b2.f27075L;
                        C19318d c19318d = C7940w.f27152b;
                        aVarM25309a.f61198t = C19981l.m26521c(interfaceC20527k, InterfaceC20527k.a.f66631b) ? true : C19981l.m26521c(interfaceC20527k, InterfaceC20527k.a.f66634e) ? EnumC19320f.FIT : EnumC19320f.FILL;
                    }
                    if (c19099d.f61141d != EnumC19317c.EXACT) {
                        aVarM25309a.f61184f = EnumC19317c.INEXACT;
                    }
                    C19102g c19102gM25311a = aVarM25309a.m25311a();
                    this.f27100b = c7919b2;
                    this.f27099a = 1;
                    obj = interfaceC7668g.mo10205b(c19102gM25311a, this);
                    if (obj == enumC18475a) {
                        return enumC18475a;
                    }
                    c7919b = c7919b2;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c7919b = (C7919b) this.f27100b;
                    C8541r.m11034b(obj);
                }
                AbstractC19103h abstractC19103h = (AbstractC19103h) obj;
                a aVar = C7919b.f27073W;
                c7919b.getClass();
                if (abstractC19103h instanceof C19110o) {
                    C19110o c19110o = (C19110o) abstractC19103h;
                    return new b.d(c7919b.m10383j(c19110o.f61225a), c19110o);
                }
                if (!(abstractC19103h instanceof C19100e)) {
                    throw new C8537n();
                }
                Drawable drawable = ((C19100e) abstractC19103h).f61143a;
                return new b.C26068b(drawable != null ? c7919b.m10383j(drawable) : null, (C19100e) abstractC19103h);
            }
        }

        /* JADX INFO: renamed from: Y5.b$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C26069c implements InterfaceC4866h, InterfaceC19977h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C7919b f27102a;

            public C26069c(C7919b c7919b) {
                this.f27102a = c7919b;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                a aVar = C7919b.f27073W;
                this.f27102a.m10384k((b) obj);
                Unit unit = Unit.f64582a;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                return unit;
            }

            public final boolean equals(Object obj) {
                if ((obj instanceof InterfaceC4866h) && (obj instanceof InterfaceC19977h)) {
                    return getFunctionDelegate().equals(((InterfaceC19977h) obj).getFunctionDelegate());
                }
                return false;
            }

            @Override // kotlin.jvm.internal.InterfaceC19977h
            public final InterfaceC8529f<?> getFunctionDelegate() {
                return new C19970a(2, this.f27102a, C7919b.class, "updateState", "updateState(Lcoil/compose/AsyncImagePainter$State;)V", 4);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }
        }

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C7919b.this.new c(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f27096a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C7919b c7919b = C7919b.this;
                C5496k c5496kM16665C = C12947Q0.m16665C(C0558f.m1097l(new a(c7919b)), new b(c7919b, null));
                C26069c c26069c = new C26069c(c7919b);
                this.f27096a = 1;
                if (c5496kM16665C.collect(c26069c, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    public C7919b(C19102g c19102g, InterfaceC7668g interfaceC7668g) {
        b.a aVar = b.a.f27090a;
        this.f27086l = aVar;
        this.f27088y = f27073W;
        this.f27075L = InterfaceC20527k.a.f66631b;
        this.f27076M = 1;
        this.f27078T = C0558f.m1093h(aVar);
        this.f27079U = C0558f.m1093h(c19102g);
        this.f27080V = C0558f.m1093h(interfaceC7668g);
    }

    @Override // p518Z0.AbstractC8041c
    /* JADX INFO: renamed from: a */
    public final boolean mo1179a(float f10) {
        this.f27084j.mo31896o(f10);
        return true;
    }

    @Override // p518Z0.AbstractC8041c
    /* JADX INFO: renamed from: b */
    public final boolean mo1180b(C7018z c7018z) {
        this.f27085k.setValue(c7018z);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p984z0.InterfaceC25573c1
    /* JADX INFO: renamed from: d */
    public final void mo1182d() {
        if (this.f27081f != null) {
            return;
        }
        C4063L0 c4063l0M2943c = C1725p.m2943c();
        C7858c c7858c = C4087Y.f13770a;
        C6877d c6877dM6142a = C4054H.m6142a(InterfaceC18310e.a.C26213a.m24332c(c4063l0M2943c, C6890q.f23247a.mo6852z0()));
        this.f27081f = c6877dM6142a;
        Object obj = this.f27087x;
        InterfaceC25573c1 interfaceC25573c1 = obj instanceof InterfaceC25573c1 ? (InterfaceC25573c1) obj : null;
        if (interfaceC25573c1 != null) {
            interfaceC25573c1.mo1182d();
        }
        if (!this.f27077Q) {
            C4101g.m6221c(c6877dM6142a, null, null, new c(null), 3);
            return;
        }
        C19102g.a aVarM25309a = C19102g.m25309a((C19102g) this.f27079U.getValue());
        aVarM25309a.f61180b = ((InterfaceC7668g) this.f27080V.getValue()).mo10204a();
        aVarM25309a.f61201w = null;
        C19102g c19102gM25311a = aVarM25309a.m25311a();
        c19102gM25311a.f61152E.getClass();
        Drawable drawableM27348b = C20757f.m27348b(c19102gM25311a, c19102gM25311a.f61148A, c19102gM25311a.f61178z);
        m10384k(new b.c(drawableM27348b != null ? m10383j(drawableM27348b) : null));
    }

    @Override // p984z0.InterfaceC25573c1
    /* JADX INFO: renamed from: e */
    public final void mo1183e() {
        C6877d c6877d = this.f27081f;
        if (c6877d != null) {
            C4054H.m6145d(c6877d, null);
        }
        this.f27081f = null;
        Object obj = this.f27087x;
        InterfaceC25573c1 interfaceC25573c1 = obj instanceof InterfaceC25573c1 ? (InterfaceC25573c1) obj : null;
        if (interfaceC25573c1 != null) {
            interfaceC25573c1.mo1183e();
        }
    }

    @Override // p984z0.InterfaceC25573c1
    /* JADX INFO: renamed from: f */
    public final void mo1184f() {
        C6877d c6877d = this.f27081f;
        if (c6877d != null) {
            C4054H.m6145d(c6877d, null);
        }
        this.f27081f = null;
        Object obj = this.f27087x;
        InterfaceC25573c1 interfaceC25573c1 = obj instanceof InterfaceC25573c1 ? (InterfaceC25573c1) obj : null;
        if (interfaceC25573c1 != null) {
            interfaceC25573c1.mo1184f();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p518Z0.AbstractC8041c
    /* JADX INFO: renamed from: h */
    public final long mo1185h() {
        AbstractC8041c abstractC8041c = (AbstractC8041c) this.f27083h.getValue();
        if (abstractC8041c != null) {
            return abstractC8041c.mo1185h();
        }
        return 9205357640488583168L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p518Z0.AbstractC8041c
    /* JADX INFO: renamed from: i */
    public final void mo1186i(InterfaceC7568e interfaceC7568e) {
        C6546f c6546f = new C6546f(interfaceC7568e.mo10050c());
        C4901y0 c4901y0 = this.f27082g;
        c4901y0.getClass();
        c4901y0.m7131j(null, c6546f);
        AbstractC8041c abstractC8041c = (AbstractC8041c) this.f27083h.getValue();
        if (abstractC8041c != null) {
            abstractC8041c.m10564g(interfaceC7568e, interfaceC7568e.mo10050c(), this.f27084j.mo31756a(), (C7018z) this.f27085k.getValue());
        }
    }

    /* JADX INFO: renamed from: j */
    public final AbstractC8041c m10383j(Drawable drawable) {
        return drawable instanceof BitmapDrawable ? C8040b.m10563a(new C6992g(((BitmapDrawable) drawable).getBitmap()), this.f27076M) : new C0621a(drawable.mutate());
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0060  */
    /* JADX WARN: Code duplicated, block: B:26:0x0064  */
    /* JADX WARN: Code duplicated, block: B:33:0x0085  */
    /* JADX WARN: Code duplicated, block: B:34:0x0088  */
    /* JADX WARN: Code duplicated, block: B:36:0x008b  */
    /* JADX WARN: Code duplicated, block: B:39:0x0096  */
    /* JADX WARN: Code duplicated, block: B:41:0x009b  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: k */
    public final void m10384k(b bVar) {
        AbstractC19103h abstractC19103h;
        AbstractC8041c abstractC8041cMo10385a;
        InterfaceC21233l<? super b, Unit> interfaceC21233l;
        Object objMo10385a;
        InterfaceC25573c1 interfaceC25573c1;
        InterfaceC25573c1 interfaceC25573c2;
        b bVar2 = this.f27086l;
        b bVarInvoke = this.f27088y.invoke(bVar);
        this.f27086l = bVarInvoke;
        this.f27078T.setValue(bVarInvoke);
        if (!(bVarInvoke instanceof b.d)) {
            if (bVarInvoke instanceof b.C26068b) {
                abstractC19103h = ((b.C26068b) bVarInvoke).f27092b;
            } else {
                abstractC8041cMo10385a = null;
            }
            if (abstractC8041cMo10385a == null) {
                abstractC8041cMo10385a = bVarInvoke.mo10385a();
            }
            this.f27087x = abstractC8041cMo10385a;
            this.f27083h.setValue(abstractC8041cMo10385a);
            if (this.f27081f != null && bVar2.mo10385a() != bVarInvoke.mo10385a()) {
                objMo10385a = bVar2.mo10385a();
                if (objMo10385a instanceof InterfaceC25573c1) {
                    interfaceC25573c1 = (InterfaceC25573c1) objMo10385a;
                } else {
                    interfaceC25573c1 = null;
                }
                if (interfaceC25573c1 != null) {
                    interfaceC25573c1.mo1184f();
                }
                Object objMo10385a2 = bVarInvoke.mo10385a();
                interfaceC25573c2 = objMo10385a2 instanceof InterfaceC25573c1 ? (InterfaceC25573c1) objMo10385a2 : null;
                if (interfaceC25573c2 != null) {
                    interfaceC25573c2.mo1182d();
                }
            }
            interfaceC21233l = this.f27074H;
            if (interfaceC21233l != null) {
                interfaceC21233l.invoke(bVarInvoke);
            }
        }
        abstractC19103h = ((b.d) bVarInvoke).f27095b;
        InterfaceC20580c interfaceC20580cMo27125a = abstractC19103h.mo25308b().f61160h.mo27125a(C7923f.f27110a, abstractC19103h);
        if (interfaceC20580cMo27125a instanceof C20578a) {
            abstractC8041cMo10385a = new C7929l(bVar2 instanceof b.c ? bVar2.mo10385a() : null, bVarInvoke.mo10385a(), this.f27075L, ((C20578a) interfaceC20580cMo27125a).f66758c, ((abstractC19103h instanceof C19110o) && ((C19110o) abstractC19103h).f61231g) ? false : true);
        } else {
            abstractC8041cMo10385a = null;
        }
        if (abstractC8041cMo10385a == null) {
            abstractC8041cMo10385a = bVarInvoke.mo10385a();
        }
        this.f27087x = abstractC8041cMo10385a;
        this.f27083h.setValue(abstractC8041cMo10385a);
        if (this.f27081f != null) {
            objMo10385a = bVar2.mo10385a();
            if (objMo10385a instanceof InterfaceC25573c1) {
                interfaceC25573c1 = (InterfaceC25573c1) objMo10385a;
            } else {
                interfaceC25573c1 = null;
            }
            if (interfaceC25573c1 != null) {
                interfaceC25573c1.mo1184f();
            }
            Object objMo10385a3 = bVarInvoke.mo10385a();
            if (objMo10385a3 instanceof InterfaceC25573c1) {
            }
            if (interfaceC25573c2 != null) {
                interfaceC25573c2.mo1182d();
            }
        }
        interfaceC21233l = this.f27074H;
        if (interfaceC21233l != null) {
            interfaceC21233l.invoke(bVarInvoke);
        }
    }
}
