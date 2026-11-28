package p033b9;

import Ba.k0;
import E1.M;
import Nj.G;
import Qj.C1846v;
import Qj.InterfaceC1833h;
import com.apple.android.music.R;
import com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment;
import com.apple.android.music.storeapi.model.responses.icloud.AppleIdAvailabilityResponse;
import com.apple.android.music.storeapi.model.responses.icloud.ChildAccount;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p308oi.q;

/* JADX INFO: renamed from: b9.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment$checkAvailability$1", f = "ChildAccountCreationEmailFragment.kt", l = {103}, m = "invokeSuspend")
public final class C3097k extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ChildAccountCreationEmailFragment f35535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ChildAccount f35536c;

    /* JADX INFO: renamed from: b9.k$a */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment$checkAvailability$1$1", f = "ChildAccountCreationEmailFragment.kt", l = {}, m = "invokeSuspend")
    public static final class a extends i implements q<InterfaceC1833h<? super AppleIdAvailabilityResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ChildAccountCreationEmailFragment f35537a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ChildAccountCreationEmailFragment childAccountCreationEmailFragment, Continuation<? super a> continuation) {
            super(3, continuation);
            this.f35537a = childAccountCreationEmailFragment;
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super AppleIdAvailabilityResponse> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
            return new a(this.f35537a, continuation).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            int i10 = ChildAccountCreationEmailFragment.f43321f;
            this.f35537a.f43322e.setValue(Boolean.FALSE);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: b9.k$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ChildAccountCreationEmailFragment f35538a;

        public b(ChildAccountCreationEmailFragment childAccountCreationEmailFragment) {
            this.f35538a = childAccountCreationEmailFragment;
        }

        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) {
            AppleIdAvailabilityResponse appleIdAvailabilityResponse = (AppleIdAvailabilityResponse) obj;
            boolean zC = appleIdAvailabilityResponse != null ? l.c(appleIdAvailabilityResponse.getSuccess(), Boolean.TRUE) : false;
            ChildAccountCreationEmailFragment childAccountCreationEmailFragment = this.f35538a;
            if (zC) {
                M9.p.p(M.g(childAccountCreationEmailFragment), R.id.family_child_account_password_fragment, null, null, null, 14);
            } else {
                childAccountCreationEmailFragment.w1(childAccountCreationEmailFragment.getString(R.string.error_appleid_exists_title), childAccountCreationEmailFragment.getString(R.string.error_appleid_exists_body), new k0(1));
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3097k(ChildAccountCreationEmailFragment childAccountCreationEmailFragment, ChildAccount childAccount, Continuation<? super C3097k> continuation) {
        super(2, continuation);
        this.f35535b = childAccountCreationEmailFragment;
        this.f35536c = childAccount;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3097k(this.f35535b, this.f35536c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((C3097k) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f35534a;
        if (i10 == 0) {
            r.b(obj);
            ChildAccountCreationEmailFragment childAccountCreationEmailFragment = this.f35535b;
            C1846v c1846v = new C1846v(childAccountCreationEmailFragment.t1().checkAppleIDAvailability(this.f35536c), new a(childAccountCreationEmailFragment, null));
            b bVar = new b(childAccountCreationEmailFragment);
            this.f35534a = 1;
            if (c1846v.collect(bVar, this) == aVar) {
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
