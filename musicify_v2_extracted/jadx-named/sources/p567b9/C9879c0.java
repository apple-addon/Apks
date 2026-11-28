package p567b9;

import ai.C8541r;
import com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p355Qj.C4896w;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: b9.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.fragment.ICloudInviteFragment$sendInvitation$1", m24904f = "ICloudInviteFragment.kt", m24905l = {80}, m24906m = "invokeSuspend")
public final class C9879c0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f36034a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC9881d0 f36035b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f36036c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f36037d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f36038e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC21222a<Unit> f36039f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC21233l<FamilyMemberDetailsResponse, Unit> f36040g;

    /* JADX INFO: renamed from: b9.c0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.fragment.ICloudInviteFragment$sendInvitation$1$1", m24904f = "ICloudInviteFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super FamilyMemberDetailsResponse>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC21222a<Unit> f36041a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC21222a<Unit> interfaceC21222a, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f36041a = interfaceC21222a;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f36041a, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super FamilyMemberDetailsResponse> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            int i10 = AbstractC9881d0.f36047d;
            this.f36041a.invoke();
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: b9.c0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC21222a<Unit> f36042a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC21233l<FamilyMemberDetailsResponse, Unit> f36043b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC21222a<Unit> interfaceC21222a, InterfaceC21233l<? super FamilyMemberDetailsResponse, Unit> interfaceC21233l) {
            this.f36042a = interfaceC21222a;
            this.f36043b = interfaceC21233l;
        }

        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) {
            FamilyMemberDetailsResponse familyMemberDetailsResponse = (FamilyMemberDetailsResponse) obj;
            if (familyMemberDetailsResponse == null) {
                int i10 = AbstractC9881d0.f36047d;
                this.f36042a.invoke();
            } else {
                this.f36043b.invoke(familyMemberDetailsResponse);
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9879c0(AbstractC9881d0 abstractC9881d0, String str, boolean z10, String str2, InterfaceC21222a interfaceC21222a, InterfaceC21233l interfaceC21233l, Continuation continuation) {
        super(2, continuation);
        this.f36035b = abstractC9881d0;
        this.f36036c = str;
        this.f36037d = z10;
        this.f36038e = str2;
        this.f36039f = interfaceC21222a;
        this.f36040g = interfaceC21233l;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InterfaceC21222a<Unit> interfaceC21222a = this.f36039f;
        InterfaceC21233l<FamilyMemberDetailsResponse, Unit> interfaceC21233l = this.f36040g;
        return new C9879c0(this.f36035b, this.f36036c, this.f36037d, this.f36038e, interfaceC21222a, interfaceC21233l, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C9879c0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f36034a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4864g<FamilyMemberDetailsResponse> interfaceC4864gSendInvitation = this.f36035b.m14175t1().sendInvitation(this.f36036c, false, this.f36037d, null, this.f36038e);
            InterfaceC21222a<Unit> interfaceC21222a = this.f36039f;
            C4896w c4896w = new C4896w(interfaceC4864gSendInvitation, new a(interfaceC21222a, null));
            b bVar = new b(interfaceC21222a, this.f36040g);
            this.f36034a = 1;
            if (c4896w.collect(bVar, this) == enumC18475a) {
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
