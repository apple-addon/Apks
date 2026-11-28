package androidx.paging;

import ai.C8541r;
import bi.C10083v;
import com.google.android.exoplayer2.util.Log;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.AbstractC4044C;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p402T4.C6310b0;
import p402T4.EnumC6285D;
import p402T4.InterfaceC6320g0;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: androidx.paging.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C9318g<K, V> extends AbstractC9299T<V> {

    /* JADX INFO: renamed from: Y */
    public static final /* synthetic */ int f33225Y = 0;

    /* JADX INFO: renamed from: H */
    public int f33226H;

    /* JADX INFO: renamed from: L */
    public int f33227L;

    /* JADX INFO: renamed from: M */
    public boolean f33228M;

    /* JADX INFO: renamed from: Q */
    public boolean f33229Q;

    /* JADX INFO: renamed from: T */
    public int f33230T;

    /* JADX INFO: renamed from: U */
    public int f33231U;

    /* JADX INFO: renamed from: V */
    public boolean f33232V;

    /* JADX INFO: renamed from: W */
    public final boolean f33233W;

    /* JADX INFO: renamed from: X */
    public final C9339r<K, V> f33234X;

    /* JADX INFO: renamed from: l */
    public final AbstractC9309b0<K, V> f33235l;

    /* JADX INFO: renamed from: x */
    public final AbstractC9299T.a<V> f33236x;

    /* JADX INFO: renamed from: y */
    public final K f33237y;

    /* JADX INFO: renamed from: androidx.paging.g$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.paging.ContiguousPagedList$tryDispatchBoundaryCallbacks$1", m24904f = "ContiguousPagedList.jvm.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C9318g<K, V> f33238a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f33239b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f33240c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C9318g<K, V> c9318g, boolean z10, boolean z11, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f33238a = c9318g;
            this.f33239b = z10;
            this.f33240c = z11;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f33238a, this.f33239b, this.f33240c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            int i10 = C9318g.f33225Y;
            this.f33238a.m13199E(this.f33239b, this.f33240c);
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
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
    public C9318g(AbstractC4044C notifyDispatcher, AbstractC4044C backgroundDispatcher, InterfaceC4052G coroutineScope, AbstractC9299T.a aVar, AbstractC9299T.d config, AbstractC9309b0.b.C26106b initialPage, AbstractC9309b0 pagingSource, Object obj) {
        AbstractC9309b0.b.C26106b c26106b;
        super(pagingSource, coroutineScope, notifyDispatcher, new C9301V(), config);
        C19981l.m26525g(pagingSource, "pagingSource");
        C19981l.m26525g(coroutineScope, "coroutineScope");
        C19981l.m26525g(notifyDispatcher, "notifyDispatcher");
        C19981l.m26525g(backgroundDispatcher, "backgroundDispatcher");
        C19981l.m26525g(config, "config");
        C19981l.m26525g(initialPage, "initialPage");
        this.f33235l = pagingSource;
        this.f33236x = aVar;
        this.f33237y = obj;
        this.f33230T = Log.LOG_LEVEL_OFF;
        this.f33231U = Integer.MIN_VALUE;
        boolean z10 = false;
        this.f33233W = false;
        C9339r.a aVar2 = this.f33104d;
        C19981l.m26523e(aVar2, "null cannot be cast to non-null type androidx.paging.LegacyPageFetcher.KeyProvider<K of androidx.paging.ContiguousPagedList>");
        this.f33234X = new C9339r<>(coroutineScope, config, pagingSource, notifyDispatcher, backgroundDispatcher, this, aVar2);
        boolean z11 = config.f33112c;
        int i10 = initialPage.f33197d;
        if (z11) {
            C9301V<T> c9301v = this.f33104d;
            int i11 = i10 != Integer.MIN_VALUE ? i10 : 0;
            int i12 = initialPage.f33198e;
            int i13 = i12 != Integer.MIN_VALUE ? i12 : 0;
            if (i10 != Integer.MIN_VALUE && i12 != Integer.MIN_VALUE) {
                z10 = true;
            }
            c9301v.m13184q(i11, initialPage, i13, 0, this, z10);
            c26106b = initialPage;
        } else {
            c26106b = initialPage;
            this.f33104d.m13184q(0, c26106b, 0, i10 != Integer.MIN_VALUE ? i10 : 0, this, false);
        }
        m13201H(EnumC6285D.REFRESH, c26106b.f33194a);
    }

    @Override // androidx.paging.AbstractC9299T
    /* JADX INFO: renamed from: D */
    public final void mo13160D(EnumC6285D loadType, AbstractC9345x.b loadState) {
        C19981l.m26525g(loadType, "loadType");
        C19981l.m26525g(loadState, "loadState");
        this.f33234X.f33352i.m13181b(loadType, loadState);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /* JADX INFO: renamed from: E */
    public final void m13199E(boolean z10, boolean z11) {
        C9301V<T> c9301v = this.f33104d;
        AbstractC9299T.a<V> aVar = this.f33236x;
        if (z10) {
            C19981l.m26522d(aVar);
            aVar.mo13172b((V) C10083v.m14446b0(((AbstractC9309b0.b.C26106b) C10083v.m14446b0(c9301v.f33127a)).f33194a));
        }
        if (z11) {
            C19981l.m26522d(aVar);
            aVar.mo13171a((V) C10083v.m14456l0(((AbstractC9309b0.b.C26106b) C10083v.m14456l0(c9301v.f33127a)).f33194a));
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m13200F(int i10, int i11) {
        if (i11 == 0) {
            return;
        }
        Iterator it = C10083v.m14468x0(this.f33108h).iterator();
        while (it.hasNext()) {
            AbstractC9299T.b bVar = (AbstractC9299T.b) ((WeakReference) it.next()).get();
            if (bVar != null) {
                bVar.mo13176c(i10, i11);
            }
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m13201H(EnumC6285D enumC6285D, List<? extends V> list) {
        if (this.f33236x != null) {
            InterfaceC6320g0 interfaceC6320g0 = this.f33104d;
            boolean z10 = interfaceC6320g0.getSize() == 0;
            boolean z11 = !z10 && enumC6285D == EnumC6285D.PREPEND && list.isEmpty();
            boolean z12 = !z10 && enumC6285D == EnumC6285D.APPEND && list.isEmpty();
            if (this.f33230T == Integer.MAX_VALUE) {
                this.f33230T = interfaceC6320g0.getSize();
            }
            if (this.f33231U == Integer.MIN_VALUE) {
                this.f33231U = 0;
            }
            if (z10 || z11 || z12) {
                C4101g.m6221c(this.f33102b, this.f33103c, null, new C9316f(z10, this, z11, z12, null), 2);
            }
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m13202I(boolean z10) {
        boolean z11 = this.f33228M;
        AbstractC9299T.d dVar = this.f33105e;
        boolean z12 = z11 && this.f33230T <= dVar.f33111b;
        boolean z13 = this.f33229Q && this.f33231U >= (this.f33104d.getSize() - 1) - dVar.f33111b;
        if (z12 || z13) {
            if (z12) {
                this.f33228M = false;
            }
            if (z13) {
                this.f33229Q = false;
            }
            if (z10) {
                C4101g.m6221c(this.f33102b, this.f33103c, null, new a(this, z12, z13, null), 2);
            } else {
                m13199E(z12, z13);
            }
        }
    }

    @Override // androidx.paging.AbstractC9299T
    /* JADX INFO: renamed from: e */
    public final void mo13162e(C9308b callback) {
        C19981l.m26525g(callback, "callback");
        C9340s c9340s = this.f33234X.f33352i;
        c9340s.getClass();
        callback.invoke(EnumC6285D.REFRESH, c9340s.f33118a);
        callback.invoke(EnumC6285D.PREPEND, c9340s.f33119b);
        callback.invoke(EnumC6285D.APPEND, c9340s.f33120c);
    }

    @Override // androidx.paging.AbstractC9299T
    /* JADX INFO: renamed from: g */
    public final K mo13164g() {
        C9313d0<K, V> c9313d0;
        K kMo1457b;
        C9301V<T> c9301v = this.f33104d;
        c9301v.getClass();
        AbstractC9299T.d config = this.f33105e;
        C19981l.m26525g(config, "config");
        ArrayList arrayList = c9301v.f33127a;
        if (arrayList.isEmpty()) {
            c9313d0 = null;
        } else {
            c9313d0 = new C9313d0<>(C10083v.m14426M0(arrayList), Integer.valueOf(c9301v.f33128b + c9301v.f33133g), new C6310b0(config.f33112c, config.f33110a, config.f33111b, config.f33113d, 32), c9301v.f33128b);
        }
        return (c9313d0 == null || (kMo1457b = this.f33235l.mo1457b(c9313d0)) == null) ? this.f33237y : kMo1457b;
    }

    @Override // androidx.paging.AbstractC9299T
    /* JADX INFO: renamed from: n */
    public final AbstractC9309b0<K, V> mo13165n() {
        return this.f33235l;
    }

    @Override // androidx.paging.AbstractC9299T
    /* JADX INFO: renamed from: q */
    public final boolean mo13166q() {
        return this.f33234X.f33351h.get();
    }

    @Override // androidx.paging.AbstractC9299T
    /* JADX INFO: renamed from: u */
    public final void mo13169u(int i10) {
        int i11 = this.f33105e.f33111b;
        C9301V<T> c9301v = this.f33104d;
        int i12 = c9301v.f33128b;
        int i13 = i11 - (i10 - i12);
        int i14 = ((i11 + i10) + 1) - (i12 + c9301v.f33132f);
        int iMax = Math.max(i13, this.f33226H);
        this.f33226H = iMax;
        C9339r<K, V> c9339r = this.f33234X;
        if (iMax > 0) {
            AbstractC9345x abstractC9345x = c9339r.f33352i.f33119b;
            if ((abstractC9345x instanceof AbstractC9345x.c) && !abstractC9345x.f33374a) {
                c9339r.m13220c();
            }
        }
        int iMax2 = Math.max(i14, this.f33227L);
        this.f33227L = iMax2;
        if (iMax2 > 0) {
            AbstractC9345x abstractC9345x2 = c9339r.f33352i.f33120c;
            if ((abstractC9345x2 instanceof AbstractC9345x.c) && !abstractC9345x2.f33374a) {
                c9339r.m13219b();
            }
        }
        this.f33230T = Math.min(this.f33230T, i10);
        this.f33231U = Math.max(this.f33231U, i10);
        m13202I(true);
    }
}
