package p567b9;

import ai.C8541r;
import com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.responses.icloud.ChildAccount;
import com.apple.android.music.storeapi.model.responses.icloud.CreateChildAccountResponse;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p355Qj.C4894v;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: b9.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment$createChildAccount$1", m24904f = "ChildAccountCreationAskToBuyFragment.kt", m24905l = {C13449BR.imageUrl}, m24906m = "invokeSuspend")
public final class C9884f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f36058a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ChildAccountCreationAskToBuyFragment f36059b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ChildAccount f36060c;

    /* JADX INFO: renamed from: b9.f$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment$createChildAccount$1$1", m24904f = "ChildAccountCreationAskToBuyFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super CreateChildAccountResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ChildAccountCreationAskToBuyFragment f36061a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ChildAccountCreationAskToBuyFragment childAccountCreationAskToBuyFragment, Continuation<? super a> continuation) {
            super(3, continuation);
            this.f36061a = childAccountCreationAskToBuyFragment;
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super CreateChildAccountResponse> interfaceC4866h, Throwable th2, Continuation<? super Unit> continuation) {
            return new a(this.f36061a, continuation).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            int i10 = ChildAccountCreationAskToBuyFragment.f44531f;
            this.f36061a.m16372z1(false);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: b9.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ChildAccountCreationAskToBuyFragment f36062a;

        public b(ChildAccountCreationAskToBuyFragment childAccountCreationAskToBuyFragment) {
            this.f36062a = childAccountCreationAskToBuyFragment;
        }

        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) {
            int i10 = ChildAccountCreationAskToBuyFragment.f44531f;
            ChildAccountCreationAskToBuyFragment childAccountCreationAskToBuyFragment = this.f36062a;
            childAccountCreationAskToBuyFragment.m14175t1().setChildAccountToCreate(null);
            childAccountCreationAskToBuyFragment.m14175t1().refreshFamilyMemberDetails();
            childAccountCreationAskToBuyFragment.m14180x1();
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9884f(ChildAccountCreationAskToBuyFragment childAccountCreationAskToBuyFragment, ChildAccount childAccount, Continuation<? super C9884f> continuation) {
        super(2, continuation);
        this.f36059b = childAccountCreationAskToBuyFragment;
        this.f36060c = childAccount;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C9884f(this.f36059b, this.f36060c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C9884f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f36058a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            ChildAccountCreationAskToBuyFragment childAccountCreationAskToBuyFragment = this.f36059b;
            C4894v c4894v = new C4894v(childAccountCreationAskToBuyFragment.m14175t1().createChildAccount(this.f36060c), new a(childAccountCreationAskToBuyFragment, null));
            b bVar = new b(childAccountCreationAskToBuyFragment);
            this.f36058a = 1;
            if (c4894v.collect(bVar, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
    }
}
