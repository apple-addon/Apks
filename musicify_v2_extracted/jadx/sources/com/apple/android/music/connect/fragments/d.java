package com.apple.android.music.connect.fragments;

import Nj.G;
import Qj.InterfaceC1833h;
import Qj.x0;
import com.apple.android.music.collection.fragment.DialogHostFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.h;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.connect.fragments.ReportConcernFragment$setupListeners$1$1", f = "ReportConcernFragment.kt", l = {115}, m = "invokeSuspend")
public final class d extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ReportConcernFragment f42959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ DialogHostFragment f42960c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ DialogHostFragment f42961a;

        public a(DialogHostFragment dialogHostFragment) {
            this.f42961a = dialogHostFragment;
        }

        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) {
            this.f42961a.d1().notifyPositiveOptionEnabled(((String) obj) != null);
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(ReportConcernFragment reportConcernFragment, DialogHostFragment dialogHostFragment, Continuation<? super d> continuation) {
        super(2, continuation);
        this.f42959b = reportConcernFragment;
        this.f42960c = dialogHostFragment;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new d(this.f42959b, this.f42960c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f42958a;
        if (i10 == 0) {
            r.b(obj);
            int i11 = ReportConcernFragment.f42932c;
            x0<String> selectedConcernFlow = this.f42959b.t1().getSelectedConcernFlow();
            a aVar2 = new a(this.f42960c);
            this.f42958a = 1;
            if (selectedConcernFlow.collect(aVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        throw new h();
    }
}
