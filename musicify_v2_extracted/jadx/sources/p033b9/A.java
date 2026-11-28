package p033b9;

import Nj.G;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p446w0.O4;
import p446w0.W4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.icloud2.fragment.ChildAccountCreationTermsFragment$sendByEmail$1", f = "ChildAccountCreationTermsFragment.kt", l = {BR.icon}, m = "invokeSuspend")
public final class A extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC3109x f35395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f35396c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f35397d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ W4 f35398e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f35399f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ W4 f35400a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f35401b;

        public a(W4 w10, String str) {
            this.f35400a = w10;
            this.f35401b = str;
        }

        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) throws Throwable {
            O4 o10 = O4.Short;
            W4 w10 = this.f35400a;
            w10.getClass();
            Object objA = w10.a(new W4.b(this.f35401b, o10), continuation);
            return objA == p129fi.a.COROUTINE_SUSPENDED ? objA : Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(AbstractC3109x abstractC3109x, String str, String str2, W4 w10, String str3, Continuation<? super A> continuation) {
        super(2, continuation);
        this.f35395b = abstractC3109x;
        this.f35396c = str;
        this.f35397d = str2;
        this.f35398e = w10;
        this.f35399f = str3;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new A(this.f35395b, this.f35396c, this.f35397d, this.f35398e, this.f35399f, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((A) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f35394a;
        if (i10 == 0) {
            r.b(obj);
            InterfaceC1832g<ICloudBaseResponse> interfaceC1832gSendTOS = this.f35395b.t1().sendTOS(this.f35396c, this.f35397d);
            a aVar2 = new a(this.f35398e, this.f35399f);
            this.f35394a = 1;
            if (interfaceC1832gSendTOS.collect(aVar2, this) == aVar) {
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
