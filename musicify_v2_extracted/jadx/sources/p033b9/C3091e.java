package p033b9;

import Nj.G;
import Qj.C1846v;
import Qj.InterfaceC1833h;
import com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p308oi.q;

/* JADX INFO: renamed from: b9.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment$continueInvitation$1", f = "ChildAccountCreationAskToBuyFragment.kt", l = {BR.hasOwnerRequestedToFollow}, m = "invokeSuspend")
public final class C3091e extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ChildAccountCreationAskToBuyFragment f35502b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f35503c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f35504d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f35505e;

    /* JADX INFO: renamed from: b9.e$a */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment$continueInvitation$1$1", f = "ChildAccountCreationAskToBuyFragment.kt", l = {}, m = "invokeSuspend")
    public static final class a extends i implements q<InterfaceC1833h<? super FamilyMemberDetailsResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ChildAccountCreationAskToBuyFragment f35506a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ChildAccountCreationAskToBuyFragment childAccountCreationAskToBuyFragment, Continuation<? super a> continuation) {
            super(3, continuation);
            this.f35506a = childAccountCreationAskToBuyFragment;
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super FamilyMemberDetailsResponse> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
            return new a(this.f35506a, continuation).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            int i10 = ChildAccountCreationAskToBuyFragment.f43313f;
            this.f35506a.z1(false);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: b9.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ChildAccountCreationAskToBuyFragment f35507a;

        public b(ChildAccountCreationAskToBuyFragment childAccountCreationAskToBuyFragment) {
            this.f35507a = childAccountCreationAskToBuyFragment;
        }

        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) {
            this.f35507a.finish();
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3091e(ChildAccountCreationAskToBuyFragment childAccountCreationAskToBuyFragment, String str, boolean z10, String str2, Continuation<? super C3091e> continuation) {
        super(2, continuation);
        this.f35502b = childAccountCreationAskToBuyFragment;
        this.f35503c = str;
        this.f35504d = z10;
        this.f35505e = str2;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3091e(this.f35502b, this.f35503c, this.f35504d, this.f35505e, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((C3091e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f35501a;
        if (i10 == 0) {
            r.b(obj);
            ChildAccountCreationAskToBuyFragment childAccountCreationAskToBuyFragment = this.f35502b;
            C1846v c1846v = new C1846v(childAccountCreationAskToBuyFragment.t1().sendInvitation(this.f35503c, false, this.f35504d, null, this.f35505e), new a(childAccountCreationAskToBuyFragment, null));
            b bVar = new b(childAccountCreationAskToBuyFragment);
            this.f35501a = 1;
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
