package p033b9;

import Nj.G;
import Qj.C1822a0;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.C;
import androidx.lifecycle.P;
import com.apple.android.music.icloud2.fragment.FamilyInfoFragment;
import com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.icloud2.fragment.FamilyInfoFragment$observeFamilyData$2", f = "FamilyInfoFragment.kt", l = {114}, m = "invokeSuspend")
public final class H extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FamilyInfoFragment f35422b;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.icloud2.fragment.FamilyInfoFragment$observeFamilyData$2$1", f = "FamilyInfoFragment.kt", l = {115}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f35423a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ FamilyInfoFragment f35424b;

        /* JADX INFO: renamed from: b9.H$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0421a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ FamilyInfoFragment f35425a;

            public C0421a(FamilyInfoFragment familyInfoFragment) {
                this.f35425a = familyInfoFragment;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                int i10 = FamilyInfoFragment.f43360e;
                this.f35425a.z1().onSharedPaymentDetails((ITunesAccountPaymentInfoResponse) obj);
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(FamilyInfoFragment familyInfoFragment, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f35424b = familyInfoFragment;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f35424b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Object obj2 = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f35423a;
            if (i10 == 0) {
                r.b(obj);
                FamilyInfoFragment familyInfoFragment = this.f35424b;
                InterfaceC1832g<ITunesAccountPaymentInfoResponse> sharedPaymentDetailsFlow = familyInfoFragment.t1().getSharedPaymentDetailsFlow();
                C0421a c0421a = new C0421a(familyInfoFragment);
                this.f35423a = 1;
                Object objCollect = sharedPaymentDetailsFlow.collect(new C1822a0.a(c0421a), this);
                if (objCollect != obj2) {
                    objCollect = Unit.f62964a;
                }
                if (objCollect == obj2) {
                    return obj2;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(FamilyInfoFragment familyInfoFragment, Continuation<? super H> continuation) {
        super(2, continuation);
        this.f35422b = familyInfoFragment;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new H(this.f35422b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((H) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f35421a;
        if (i10 == 0) {
            r.b(obj);
            FamilyInfoFragment familyInfoFragment = this.f35422b;
            C viewLifecycleOwner = familyInfoFragment.getViewLifecycleOwner();
            l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            AbstractC2922u.b bVar = AbstractC2922u.b.STARTED;
            a aVar2 = new a(familyInfoFragment, null);
            this.f35421a = 1;
            if (P.b(viewLifecycleOwner, bVar, aVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        return Unit.f62964a;
    }
}
