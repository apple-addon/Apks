package p567b9;

import ai.C8541r;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9146P;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.icloud2.fragment.FamilyInfoFragment;
import com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;
import p355Qj.C4853a0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: b9.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.fragment.FamilyInfoFragment$observeFamilyData$2", m24904f = "FamilyInfoFragment.kt", m24905l = {114}, m24906m = "invokeSuspend")
public final class C9856H extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f35968a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ FamilyInfoFragment f35969b;

    /* JADX INFO: renamed from: b9.H$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.fragment.FamilyInfoFragment$observeFamilyData$2$1", m24904f = "FamilyInfoFragment.kt", m24905l = {115}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f35970a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ FamilyInfoFragment f35971b;

        /* JADX INFO: renamed from: b9.H$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26122a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ FamilyInfoFragment f35972a;

            public C26122a(FamilyInfoFragment familyInfoFragment) {
                this.f35972a = familyInfoFragment;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                int i10 = FamilyInfoFragment.f44578e;
                this.f35972a.m16377z1().onSharedPaymentDetails((ITunesAccountPaymentInfoResponse) obj);
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(FamilyInfoFragment familyInfoFragment, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f35971b = familyInfoFragment;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f35971b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f35970a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                FamilyInfoFragment familyInfoFragment = this.f35971b;
                InterfaceC4864g<ITunesAccountPaymentInfoResponse> sharedPaymentDetailsFlow = familyInfoFragment.m14175t1().getSharedPaymentDetailsFlow();
                C26122a c26122a = new C26122a(familyInfoFragment);
                this.f35970a = 1;
                Object objCollect = sharedPaymentDetailsFlow.collect(new C4853a0.a(c26122a), this);
                if (objCollect != obj2) {
                    objCollect = Unit.f64582a;
                }
                if (objCollect == obj2) {
                    return obj2;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9856H(FamilyInfoFragment familyInfoFragment, Continuation<? super C9856H> continuation) {
        super(2, continuation);
        this.f35969b = familyInfoFragment;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C9856H(this.f35969b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C9856H) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f35968a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            FamilyInfoFragment familyInfoFragment = this.f35969b;
            InterfaceC9131C viewLifecycleOwner = familyInfoFragment.getViewLifecycleOwner();
            C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            AbstractC9187u.b bVar = AbstractC9187u.b.STARTED;
            a aVar = new a(familyInfoFragment, null);
            this.f35968a = 1;
            if (C9146P.m12787b(viewLifecycleOwner, bVar, aVar, this) == enumC18475a) {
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
