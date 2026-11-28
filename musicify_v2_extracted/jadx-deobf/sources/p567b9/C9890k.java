package p567b9;

import ai.C8541r;
import com.apple.android.music.R;
import com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment;
import com.apple.android.music.storeapi.model.responses.icloud.AppleIdAvailabilityResponse;
import com.apple.android.music.storeapi.model.responses.icloud.ChildAccount;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0324k0;
import p089E1.C0953M;
import p262M9.C3671p;
import p292Nj.InterfaceC4052G;
import p355Qj.C4894v;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: b9.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment$checkAvailability$1", m24904f = "ChildAccountCreationEmailFragment.kt", m24905l = {103}, m24906m = "invokeSuspend")
public final class C9890k extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f36081a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ChildAccountCreationEmailFragment f36082b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ChildAccount f36083c;

    /* JADX INFO: renamed from: b9.k$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment$checkAvailability$1$1", m24904f = "ChildAccountCreationEmailFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super AppleIdAvailabilityResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ChildAccountCreationEmailFragment f36084a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ChildAccountCreationEmailFragment childAccountCreationEmailFragment, Continuation<? super a> continuation) {
            super(3, continuation);
            this.f36084a = childAccountCreationEmailFragment;
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super AppleIdAvailabilityResponse> interfaceC4866h, Throwable th2, Continuation<? super Unit> continuation) {
            return new a(this.f36084a, continuation).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            int i10 = ChildAccountCreationEmailFragment.f44539f;
            this.f36084a.f44540e.setValue(Boolean.FALSE);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: b9.k$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ChildAccountCreationEmailFragment f36085a;

        public b(ChildAccountCreationEmailFragment childAccountCreationEmailFragment) {
            this.f36085a = childAccountCreationEmailFragment;
        }

        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) {
            AppleIdAvailabilityResponse appleIdAvailabilityResponse = (AppleIdAvailabilityResponse) obj;
            boolean zM26521c = appleIdAvailabilityResponse != null ? C19981l.m26521c(appleIdAvailabilityResponse.getSuccess(), Boolean.TRUE) : false;
            ChildAccountCreationEmailFragment childAccountCreationEmailFragment = this.f36085a;
            if (zM26521c) {
                C3671p.m5699p(C0953M.m1666g(childAccountCreationEmailFragment), R.id.family_child_account_password_fragment, null, null, null, 14);
            } else {
                childAccountCreationEmailFragment.m14178w1(childAccountCreationEmailFragment.getString(R.string.error_appleid_exists_title), childAccountCreationEmailFragment.getString(R.string.error_appleid_exists_body), new C0324k0(1));
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9890k(ChildAccountCreationEmailFragment childAccountCreationEmailFragment, ChildAccount childAccount, Continuation<? super C9890k> continuation) {
        super(2, continuation);
        this.f36082b = childAccountCreationEmailFragment;
        this.f36083c = childAccount;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C9890k(this.f36082b, this.f36083c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C9890k) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f36081a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            ChildAccountCreationEmailFragment childAccountCreationEmailFragment = this.f36082b;
            C4894v c4894v = new C4894v(childAccountCreationEmailFragment.m14175t1().checkAppleIDAvailability(this.f36083c), new a(childAccountCreationEmailFragment, null));
            b bVar = new b(childAccountCreationEmailFragment);
            this.f36081a = 1;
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
