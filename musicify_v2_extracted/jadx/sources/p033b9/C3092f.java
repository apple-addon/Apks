package p033b9;

import Nj.G;
import Qj.C1846v;
import Qj.InterfaceC1833h;
import com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.responses.icloud.ChildAccount;
import com.apple.android.music.storeapi.model.responses.icloud.CreateChildAccountResponse;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p308oi.q;

/* JADX INFO: renamed from: b9.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment$createChildAccount$1", f = "ChildAccountCreationAskToBuyFragment.kt", l = {BR.imageUrl}, m = "invokeSuspend")
public final class C3092f extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ChildAccountCreationAskToBuyFragment f35512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ChildAccount f35513c;

    /* JADX INFO: renamed from: b9.f$a */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment$createChildAccount$1$1", f = "ChildAccountCreationAskToBuyFragment.kt", l = {}, m = "invokeSuspend")
    public static final class a extends i implements q<InterfaceC1833h<? super CreateChildAccountResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ChildAccountCreationAskToBuyFragment f35514a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ChildAccountCreationAskToBuyFragment childAccountCreationAskToBuyFragment, Continuation<? super a> continuation) {
            super(3, continuation);
            this.f35514a = childAccountCreationAskToBuyFragment;
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super CreateChildAccountResponse> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
            return new a(this.f35514a, continuation).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            int i10 = ChildAccountCreationAskToBuyFragment.f43313f;
            this.f35514a.z1(false);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: b9.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ChildAccountCreationAskToBuyFragment f35515a;

        public b(ChildAccountCreationAskToBuyFragment childAccountCreationAskToBuyFragment) {
            this.f35515a = childAccountCreationAskToBuyFragment;
        }

        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) {
            int i10 = ChildAccountCreationAskToBuyFragment.f43313f;
            ChildAccountCreationAskToBuyFragment childAccountCreationAskToBuyFragment = this.f35515a;
            childAccountCreationAskToBuyFragment.t1().setChildAccountToCreate(null);
            childAccountCreationAskToBuyFragment.t1().refreshFamilyMemberDetails();
            childAccountCreationAskToBuyFragment.x1();
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3092f(ChildAccountCreationAskToBuyFragment childAccountCreationAskToBuyFragment, ChildAccount childAccount, Continuation<? super C3092f> continuation) {
        super(2, continuation);
        this.f35512b = childAccountCreationAskToBuyFragment;
        this.f35513c = childAccount;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3092f(this.f35512b, this.f35513c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((C3092f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f35511a;
        if (i10 == 0) {
            r.b(obj);
            ChildAccountCreationAskToBuyFragment childAccountCreationAskToBuyFragment = this.f35512b;
            C1846v c1846v = new C1846v(childAccountCreationAskToBuyFragment.t1().createChildAccount(this.f35513c), new a(childAccountCreationAskToBuyFragment, null));
            b bVar = new b(childAccountCreationAskToBuyFragment);
            this.f35511a = 1;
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
