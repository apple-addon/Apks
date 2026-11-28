package com.apple.android.music.utils;

import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import androidx.lifecycle.AbstractC2922u;
import com.apple.android.music.common.fragment.C3464a;
import com.apple.android.music.common.viewmodel.FamilyViewModel;
import com.apple.android.music.playback.BR;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.utils.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.utils.ExtensionsKt$collectFamilyErrors$1", f = "Extensions.kt", l = {BR.horizontalPaddingOverride}, m = "invokeSuspend")
public final class C4150g0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3464a f51269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FamilyViewModel f51270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<com.apple.android.music.common.viewmodel.a, Unit> f51271d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<com.apple.android.music.common.viewmodel.a, Unit> f51272e;

    /* JADX INFO: renamed from: com.apple.android.music.utils.g0$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.utils.ExtensionsKt$collectFamilyErrors$1$1", f = "Extensions.kt", l = {BR.icon}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f51273a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ FamilyViewModel f51274b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<com.apple.android.music.common.viewmodel.a, Unit> f51275c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<com.apple.android.music.common.viewmodel.a, Unit> f51276d;

        /* JADX INFO: renamed from: com.apple.android.music.utils.g0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0615a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ p308oi.l<com.apple.android.music.common.viewmodel.a, Unit> f51277a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p308oi.l<com.apple.android.music.common.viewmodel.a, Unit> f51278b;

            /* JADX WARN: Multi-variable type inference failed */
            public C0615a(p308oi.l<? super com.apple.android.music.common.viewmodel.a, Unit> lVar, p308oi.l<? super com.apple.android.music.common.viewmodel.a, Unit> lVar2) {
                this.f51277a = lVar;
                this.f51278b = lVar2;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                com.apple.android.music.common.viewmodel.a aVar = (com.apple.android.music.common.viewmodel.a) obj;
                Objects.toString(aVar);
                if ((aVar instanceof com.apple.android.music.common.viewmodel.a.h) || (aVar instanceof com.apple.android.music.common.viewmodel.a.C0508a)) {
                    p308oi.l<com.apple.android.music.common.viewmodel.a, Unit> lVar = this.f51277a;
                    if (lVar != null) {
                        lVar.invoke(aVar);
                    }
                } else {
                    p308oi.l<com.apple.android.music.common.viewmodel.a, Unit> lVar2 = this.f51278b;
                    if (lVar2 != null) {
                        lVar2.invoke(aVar);
                    }
                }
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(FamilyViewModel familyViewModel, p308oi.l<? super com.apple.android.music.common.viewmodel.a, Unit> lVar, p308oi.l<? super com.apple.android.music.common.viewmodel.a, Unit> lVar2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f51274b = familyViewModel;
            this.f51275c = lVar;
            this.f51276d = lVar2;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f51274b, this.f51275c, this.f51276d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f51273a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                InterfaceC1832g<com.apple.android.music.common.viewmodel.a> icloudUIError = this.f51274b.getIcloudUIError();
                C0615a c0615a = new C0615a(this.f51275c, this.f51276d);
                this.f51273a = 1;
                if (icloudUIError.collect(c0615a, this) == aVar) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C4150g0(C3464a c3464a, FamilyViewModel familyViewModel, p308oi.l<? super com.apple.android.music.common.viewmodel.a, Unit> lVar, p308oi.l<? super com.apple.android.music.common.viewmodel.a, Unit> lVar2, Continuation<? super C4150g0> continuation) {
        super(2, continuation);
        this.f51269b = c3464a;
        this.f51270c = familyViewModel;
        this.f51271d = lVar;
        this.f51272e = lVar2;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C4150g0(this.f51269b, this.f51270c, this.f51271d, this.f51272e, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C4150g0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f51268a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            AbstractC2922u.b bVar = AbstractC2922u.b.STARTED;
            a aVar2 = new a(this.f51270c, this.f51271d, this.f51272e, null);
            this.f51268a = 1;
            if (androidx.lifecycle.P.b(this.f51269b, bVar, aVar2, this) == aVar) {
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
