package p358R1;

import android.content.Context;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p234L0.InterfaceC3421n;
import p663h1.C18862b;
import p786o1.InterfaceC21021q0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p808p1.AbstractC21428a;
import p984z0.AbstractC25634x;

/* JADX INFO: renamed from: R1.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4940s<T extends View> extends C4923b {

    /* JADX INFO: renamed from: g0 */
    public final T f16625g0;

    /* JADX INFO: renamed from: h0 */
    public final C18862b f16626h0;

    /* JADX INFO: renamed from: i0 */
    public final InterfaceC3421n f16627i0;

    /* JADX INFO: renamed from: j0 */
    public InterfaceC3421n.a f16628j0;

    /* JADX INFO: renamed from: k0 */
    public InterfaceC21233l<? super T, Unit> f16629k0;

    /* JADX INFO: renamed from: l0 */
    public InterfaceC21233l<? super T, Unit> f16630l0;

    /* JADX INFO: renamed from: m0 */
    public InterfaceC21233l<? super T, Unit> f16631m0;

    /* JADX INFO: renamed from: R1.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21222a<Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C4940s<T> f16632a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C4940s<T> c4940s) {
            super(0);
            this.f16632a = c4940s;
        }

        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            C4940s<T> c4940s = this.f16632a;
            c4940s.getReleaseBlock().invoke(c4940s.f16625g0);
            C4940s.m7178l(c4940s);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: R1.s$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19983n implements InterfaceC21222a<Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C4940s<T> f16633a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C4940s<T> c4940s) {
            super(0);
            this.f16633a = c4940s;
        }

        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            C4940s<T> c4940s = this.f16633a;
            c4940s.getResetBlock().invoke(c4940s.f16625g0);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: R1.s$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC19983n implements InterfaceC21222a<Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C4940s<T> f16634a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C4940s<T> c4940s) {
            super(0);
            this.f16634a = c4940s;
        }

        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            C4940s<T> c4940s = this.f16634a;
            c4940s.getUpdateBlock().invoke(c4940s.f16625g0);
            return Unit.f64582a;
        }
    }

    public C4940s(Context context, InterfaceC21233l<? super Context, ? extends T> interfaceC21233l, AbstractC25634x abstractC25634x, InterfaceC3421n interfaceC3421n, int i10, InterfaceC21021q0 interfaceC21021q0) {
        T tInvoke = interfaceC21233l.invoke(context);
        C18862b c18862b = new C18862b();
        super(context, abstractC25634x, i10, c18862b, tInvoke, interfaceC21021q0);
        this.f16625g0 = tInvoke;
        this.f16626h0 = c18862b;
        this.f16627i0 = interfaceC3421n;
        setClipChildren(false);
        String strValueOf = String.valueOf(i10);
        Object objMo5330d = interfaceC3421n != null ? interfaceC3421n.mo5330d(strValueOf) : null;
        SparseArray<Parcelable> sparseArray = objMo5330d instanceof SparseArray ? (SparseArray) objMo5330d : null;
        if (sparseArray != null) {
            tInvoke.restoreHierarchyState(sparseArray);
        }
        if (interfaceC3421n != null) {
            setSavableRegistryEntry(interfaceC3421n.mo5328b(strValueOf, new C4939r(this, 0)));
        }
        C4926e.h hVar = C4926e.f16571a;
        this.f16629k0 = hVar;
        this.f16630l0 = hVar;
        this.f16631m0 = hVar;
    }

    /* JADX INFO: renamed from: l */
    public static final void m7178l(C4940s c4940s) {
        c4940s.setSavableRegistryEntry(null);
    }

    private final void setSavableRegistryEntry(InterfaceC3421n.a aVar) {
        InterfaceC3421n.a aVar2 = this.f16628j0;
        if (aVar2 != null) {
            aVar2.mo5331a();
        }
        this.f16628j0 = aVar;
    }

    public final C18862b getDispatcher() {
        return this.f16626h0;
    }

    public final InterfaceC21233l<T, Unit> getReleaseBlock() {
        return this.f16631m0;
    }

    public final InterfaceC21233l<T, Unit> getResetBlock() {
        return this.f16630l0;
    }

    public /* bridge */ /* synthetic */ AbstractC21428a getSubCompositionView() {
        return null;
    }

    public final InterfaceC21233l<T, Unit> getUpdateBlock() {
        return this.f16629k0;
    }

    public final void setReleaseBlock(InterfaceC21233l<? super T, Unit> interfaceC21233l) {
        this.f16631m0 = interfaceC21233l;
        setRelease(new a(this));
    }

    public final void setResetBlock(InterfaceC21233l<? super T, Unit> interfaceC21233l) {
        this.f16630l0 = interfaceC21233l;
        setReset(new b(this));
    }

    public final void setUpdateBlock(InterfaceC21233l<? super T, Unit> interfaceC21233l) {
        this.f16629k0 = interfaceC21233l;
        setUpdate(new c(this));
    }

    public View getViewRoot() {
        return this;
    }
}
