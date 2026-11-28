package R1;

import android.content.Context;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import kotlin.Unit;
import p291o1.q0;
import p312p1.AbstractC5643a;
import p506z0.AbstractC7007x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s<T extends View> extends R1.b {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final T f16424g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final p154h1.b f16425h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final L0.n f16426i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public L0.n.a f16427j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public p308oi.l<? super T, Unit> f16428k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public p308oi.l<? super T, Unit> f16429l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public p308oi.l<? super T, Unit> f16430m0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ s<T> f16431a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(s<T> sVar) {
            super(0);
            this.f16431a = sVar;
        }

        @Override // p308oi.a
        public final Unit invoke() {
            s<T> sVar = this.f16431a;
            sVar.getReleaseBlock().invoke(sVar.f16424g0);
            s.l(sVar);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ s<T> f16432a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(s<T> sVar) {
            super(0);
            this.f16432a = sVar;
        }

        @Override // p308oi.a
        public final Unit invoke() {
            s<T> sVar = this.f16432a;
            sVar.getResetBlock().invoke(sVar.f16424g0);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ s<T> f16433a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(s<T> sVar) {
            super(0);
            this.f16433a = sVar;
        }

        @Override // p308oi.a
        public final Unit invoke() {
            s<T> sVar = this.f16433a;
            sVar.getUpdateBlock().invoke(sVar.f16424g0);
            return Unit.f62964a;
        }
    }

    public s(Context context, p308oi.l<? super Context, ? extends T> lVar, AbstractC7007x abstractC7007x, L0.n nVar, int i10, q0 q0Var) {
        T tInvoke = lVar.invoke(context);
        p154h1.b bVar = new p154h1.b();
        super(context, abstractC7007x, i10, bVar, tInvoke, q0Var);
        this.f16424g0 = tInvoke;
        this.f16425h0 = bVar;
        this.f16426i0 = nVar;
        setClipChildren(false);
        String strValueOf = String.valueOf(i10);
        Object objD = nVar != null ? nVar.d(strValueOf) : null;
        SparseArray<Parcelable> sparseArray = objD instanceof SparseArray ? (SparseArray) objD : null;
        if (sparseArray != null) {
            tInvoke.restoreHierarchyState(sparseArray);
        }
        if (nVar != null) {
            setSavableRegistryEntry(nVar.b(strValueOf, new r(this, 0)));
        }
        e.h hVar = e.f16370a;
        this.f16428k0 = hVar;
        this.f16429l0 = hVar;
        this.f16430m0 = hVar;
    }

    public static final void l(s sVar) {
        sVar.setSavableRegistryEntry(null);
    }

    private final void setSavableRegistryEntry(L0.n.a aVar) {
        L0.n.a aVar2 = this.f16427j0;
        if (aVar2 != null) {
            aVar2.a();
        }
        this.f16427j0 = aVar;
    }

    public final p154h1.b getDispatcher() {
        return this.f16425h0;
    }

    public final p308oi.l<T, Unit> getReleaseBlock() {
        return this.f16430m0;
    }

    public final p308oi.l<T, Unit> getResetBlock() {
        return this.f16429l0;
    }

    public /* bridge */ /* synthetic */ AbstractC5643a getSubCompositionView() {
        return null;
    }

    public final p308oi.l<T, Unit> getUpdateBlock() {
        return this.f16428k0;
    }

    public final void setReleaseBlock(p308oi.l<? super T, Unit> lVar) {
        this.f16430m0 = lVar;
        setRelease(new a(this));
    }

    public final void setResetBlock(p308oi.l<? super T, Unit> lVar) {
        this.f16429l0 = lVar;
        setReset(new b(this));
    }

    public final void setUpdateBlock(p308oi.l<? super T, Unit> lVar) {
        this.f16428k0 = lVar;
        setUpdate(new c(this));
    }

    public View getViewRoot() {
        return this;
    }
}
