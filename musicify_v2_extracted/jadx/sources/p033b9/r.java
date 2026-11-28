package p033b9;

import Ba.k0;
import E1.M;
import Nj.G;
import Qj.C1846v;
import Qj.InterfaceC1833h;
import com.apple.android.music.R;
import com.apple.android.music.icloud2.fragment.ChildAccountCreationPasswordFragment;
import com.apple.android.music.storeapi.model.responses.icloud.AppleIdAvailabilityResponse;
import com.apple.android.music.storeapi.model.responses.icloud.ChildAccount;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p308oi.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.icloud2.fragment.ChildAccountCreationPasswordFragment$checkAvailability$1", f = "ChildAccountCreationPasswordFragment.kt", l = {135}, m = "invokeSuspend")
public final class r extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ChildAccountCreationPasswordFragment f35554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ChildAccount f35555c;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.icloud2.fragment.ChildAccountCreationPasswordFragment$checkAvailability$1$1", f = "ChildAccountCreationPasswordFragment.kt", l = {}, m = "invokeSuspend")
    public static final class a extends i implements q<InterfaceC1833h<? super AppleIdAvailabilityResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ChildAccountCreationPasswordFragment f35556a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ChildAccountCreationPasswordFragment childAccountCreationPasswordFragment, Continuation<? super a> continuation) {
            super(3, continuation);
            this.f35556a = childAccountCreationPasswordFragment;
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super AppleIdAvailabilityResponse> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
            return new a(this.f35556a, continuation).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            int i10 = ChildAccountCreationPasswordFragment.f43342f;
            this.f35556a.f43343e.setValue(Boolean.FALSE);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ChildAccountCreationPasswordFragment f35557a;

        public b(ChildAccountCreationPasswordFragment childAccountCreationPasswordFragment) {
            this.f35557a = childAccountCreationPasswordFragment;
        }

        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) {
            AppleIdAvailabilityResponse appleIdAvailabilityResponse = (AppleIdAvailabilityResponse) obj;
            boolean zC = appleIdAvailabilityResponse != null ? l.c(appleIdAvailabilityResponse.getSuccess(), Boolean.TRUE) : false;
            ChildAccountCreationPasswordFragment childAccountCreationPasswordFragment = this.f35557a;
            if (zC) {
                M9.p.p(M.g(childAccountCreationPasswordFragment), R.id.family_child_account_questions_fragment, null, null, null, 14);
            } else {
                childAccountCreationPasswordFragment.w1(childAccountCreationPasswordFragment.getString(R.string.error_weak_password_title), childAccountCreationPasswordFragment.getString(R.string.error_weak_password_short_body), new k0(1));
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(ChildAccountCreationPasswordFragment childAccountCreationPasswordFragment, ChildAccount childAccount, Continuation<? super r> continuation) {
        super(2, continuation);
        this.f35554b = childAccountCreationPasswordFragment;
        this.f35555c = childAccount;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new r(this.f35554b, this.f35555c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((r) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f35553a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            ChildAccountCreationPasswordFragment childAccountCreationPasswordFragment = this.f35554b;
            C1846v c1846v = new C1846v(childAccountCreationPasswordFragment.t1().checkAppleIDAvailability(this.f35555c), new a(childAccountCreationPasswordFragment, null));
            b bVar = new b(childAccountCreationPasswordFragment);
            this.f35553a = 1;
            if (c1846v.collect(bVar, this) == aVar) {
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
