package p567b9;

import ai.C8541r;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9146P;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.common.viewmodel.FamilyViewModel;
import com.apple.android.music.icloud2.fragment.FamilyInfoFragment;
import com.apple.android.music.icloud2.model.FamilyInfoViewModel;
import com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;
import p355Qj.C4853a0;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4899x0;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: b9.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.fragment.FamilyInfoFragment$observeFamilyData$1", m24904f = "FamilyInfoFragment.kt", m24905l = {106}, m24906m = "invokeSuspend")
public final class C9855G extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f35959a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ FamilyInfoFragment f35960b;

    /* JADX INFO: renamed from: b9.G$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.fragment.FamilyInfoFragment$observeFamilyData$1$1", m24904f = "FamilyInfoFragment.kt", m24905l = {107}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f35961a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ FamilyInfoFragment f35962b;

        /* JADX INFO: renamed from: b9.G$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26120a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ FamilyInfoFragment f35963a;

            /* JADX INFO: renamed from: b9.G$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.fragment.FamilyInfoFragment$observeFamilyData$1$1$1", m24904f = "FamilyInfoFragment.kt", m24905l = {108, 108}, m24906m = "emit")
            public static final class C26121a extends AbstractC18775c {

                /* JADX INFO: renamed from: a */
                public FamilyInfoFragment f35964a;

                /* JADX INFO: renamed from: b */
                public /* synthetic */ Object f35965b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C26120a<T> f35966c;

                /* JADX INFO: renamed from: d */
                public int f35967d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C26121a(C26120a<? super T> c26120a, Continuation<? super C26121a> continuation) {
                    super(continuation);
                    this.f35966c = c26120a;
                }

                @Override // gi.AbstractC18773a
                public final Object invokeSuspend(Object obj) {
                    this.f35965b = obj;
                    this.f35967d |= Integer.MIN_VALUE;
                    return this.f35966c.emit(null, this);
                }
            }

            public C26120a(FamilyInfoFragment familyInfoFragment) {
                this.f35963a = familyInfoFragment;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Code restructure failed: missing block: B:20:0x005d, code lost:
            
                if (com.apple.android.music.icloud2.fragment.FamilyInfoFragment.m16375x1(r5, (com.apple.android.music.icloud2.model.FamilyInfoViewModel.AbstractC12541b) r7, r0) == r1) goto L21;
             */
            @Override // p355Qj.InterfaceC4866h
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(FamilyMemberDetailsResponse familyMemberDetailsResponse, Continuation<? super Unit> continuation) {
                C26121a c26121a;
                FamilyInfoFragment familyInfoFragment;
                if (continuation instanceof C26121a) {
                    c26121a = (C26121a) continuation;
                    int i10 = c26121a.f35967d;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c26121a.f35967d = i10 - Integer.MIN_VALUE;
                    } else {
                        c26121a = new C26121a(this, continuation);
                    }
                } else {
                    c26121a = new C26121a(this, continuation);
                }
                Object objOnFamilyMemberDetails = c26121a.f35965b;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i11 = c26121a.f35967d;
                if (i11 != 0) {
                    if (i11 == 1) {
                        familyInfoFragment = c26121a.f35964a;
                        C8541r.m11034b(objOnFamilyMemberDetails);
                    } else {
                        if (i11 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C8541r.m11034b(objOnFamilyMemberDetails);
                    }
                    return Unit.f64582a;
                }
                C8541r.m11034b(objOnFamilyMemberDetails);
                int i12 = FamilyInfoFragment.f44578e;
                familyInfoFragment = this.f35963a;
                FamilyInfoViewModel familyInfoViewModelM16377z1 = familyInfoFragment.m16377z1();
                FamilyViewModel familyViewModelM14175t1 = familyInfoFragment.m14175t1();
                c26121a.f35964a = familyInfoFragment;
                c26121a.f35967d = 1;
                objOnFamilyMemberDetails = familyInfoViewModelM16377z1.onFamilyMemberDetails(familyViewModelM14175t1, familyMemberDetailsResponse, c26121a);
                if (objOnFamilyMemberDetails != enumC18475a) {
                }
                return enumC18475a;
                c26121a.f35964a = null;
                c26121a.f35967d = 2;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(FamilyInfoFragment familyInfoFragment, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f35962b = familyInfoFragment;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f35962b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f35961a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                FamilyInfoFragment familyInfoFragment = this.f35962b;
                InterfaceC4899x0<FamilyMemberDetailsResponse> familyMemberDetailsFlow = familyInfoFragment.m14175t1().getFamilyMemberDetailsFlow();
                C26120a c26120a = new C26120a(familyInfoFragment);
                this.f35961a = 1;
                Object objCollect = familyMemberDetailsFlow.collect(new C4853a0.a(c26120a), this);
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
    public C9855G(FamilyInfoFragment familyInfoFragment, Continuation<? super C9855G> continuation) {
        super(2, continuation);
        this.f35960b = familyInfoFragment;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C9855G(this.f35960b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C9855G) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f35959a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            FamilyInfoFragment familyInfoFragment = this.f35960b;
            InterfaceC9131C viewLifecycleOwner = familyInfoFragment.getViewLifecycleOwner();
            C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            AbstractC9187u.b bVar = AbstractC9187u.b.STARTED;
            a aVar = new a(familyInfoFragment, null);
            this.f35959a = 1;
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
