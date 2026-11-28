package p567b9;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21237p;
import p920w0.C24022W4;
import p920w0.EnumC23967O4;

/* JADX INFO: renamed from: b9.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.fragment.ChildAccountCreationTermsFragment$sendByEmail$1", m24904f = "ChildAccountCreationTermsFragment.kt", m24905l = {C13449BR.icon}, m24906m = "invokeSuspend")
public final class C9849A extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f35941a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC9903x f35942b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f35943c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f35944d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C24022W4 f35945e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f35946f;

    /* JADX INFO: renamed from: b9.A$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C24022W4 f35947a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f35948b;

        public a(C24022W4 c24022w4, String str) {
            this.f35947a = c24022w4;
            this.f35948b = str;
        }

        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) throws Throwable {
            EnumC23967O4 enumC23967O4 = EnumC23967O4.Short;
            C24022W4 c24022w4 = this.f35947a;
            c24022w4.getClass();
            Object objM30351a = c24022w4.m30351a(new C24022W4.b(this.f35948b, enumC23967O4), continuation);
            return objM30351a == EnumC18475a.COROUTINE_SUSPENDED ? objM30351a : Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9849A(AbstractC9903x abstractC9903x, String str, String str2, C24022W4 c24022w4, String str3, Continuation<? super C9849A> continuation) {
        super(2, continuation);
        this.f35942b = abstractC9903x;
        this.f35943c = str;
        this.f35944d = str2;
        this.f35945e = c24022w4;
        this.f35946f = str3;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C9849A(this.f35942b, this.f35943c, this.f35944d, this.f35945e, this.f35946f, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C9849A) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f35941a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4864g<ICloudBaseResponse> interfaceC4864gSendTOS = this.f35942b.m14175t1().sendTOS(this.f35943c, this.f35944d);
            a aVar = new a(this.f35945e, this.f35946f);
            this.f35941a = 1;
            if (interfaceC4864gSendTOS.collect(aVar, this) == enumC18475a) {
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
