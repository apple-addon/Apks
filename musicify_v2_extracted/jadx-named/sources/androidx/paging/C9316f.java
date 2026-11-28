package androidx.paging;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: androidx.paging.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.paging.ContiguousPagedList$deferBoundaryCallbacks$1", m24904f = "ContiguousPagedList.jvm.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C9316f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f33218a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9318g<Object, Object> f33219b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f33220c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f33221d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9316f(boolean z10, C9318g<Object, Object> c9318g, boolean z11, boolean z12, Continuation<? super C9316f> continuation) {
        super(2, continuation);
        this.f33218a = z10;
        this.f33219b = c9318g;
        this.f33220c = z11;
        this.f33221d = z12;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C9316f(this.f33218a, this.f33219b, this.f33220c, this.f33221d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C9316f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        boolean z10 = this.f33218a;
        C9318g<Object, Object> c9318g = this.f33219b;
        if (z10) {
            c9318g.f33236x.mo13173c();
        }
        if (this.f33220c) {
            c9318g.f33228M = true;
        }
        if (this.f33221d) {
            c9318g.f33229Q = true;
        }
        int i10 = C9318g.f33225Y;
        c9318g.m13202I(false);
        return Unit.f64582a;
    }
}
