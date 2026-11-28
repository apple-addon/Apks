package com.apple.android.music.collection.mediaapi.fragment;

import Qj.InterfaceC1833h;
import X.C2677d;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment$CoverContent$2$1", f = "PlaylistEditCoverFragment.kt", l = {404}, m = "invokeSuspend")
public final class C3310p0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f39253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2677d f39254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<Integer, Unit> f39255c;

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.p0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<Integer, Unit> f39256a;

        /* JADX WARN: Multi-variable type inference failed */
        public a(p308oi.l<? super Integer, Unit> lVar) {
            this.f39256a = lVar;
        }

        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) {
            this.f39256a.invoke(new Integer(((Number) obj).intValue()));
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3310p0(C2677d c2677d, p308oi.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f39254b = c2677d;
        this.f39255c = lVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3310p0(this.f39254b, this.f39255c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C3310p0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f39253a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            Qj.m0 m0VarL = C4.f.l(new Ba.N(this.f39254b, 4));
            a aVar2 = new a(this.f39255c);
            this.f39253a = 1;
            if (m0VarL.collect(aVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        return Unit.f62964a;
    }
}
