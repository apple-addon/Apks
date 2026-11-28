package lb;

import ai.C8541r;
import com.apple.android.music.storeapi.model.ErrorCode;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p713jb.C19476a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: lb.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.api.StoreApi$signIn$errorCode$1", m24904f = "StoreApi.kt", m24905l = {200}, m24906m = "invokeSuspend")
public final class C20311f extends AbstractC18781i implements InterfaceC21233l<Continuation<? super ErrorCode>, Object> {

    /* JADX INFO: renamed from: a */
    public int f65969a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C20307b f65970b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f65971c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20311f(C20307b c20307b, boolean z10, Continuation continuation) {
        super(1, continuation);
        this.f65970b = c20307b;
        this.f65971c = z10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C20311f(this.f65970b, this.f65971c, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super ErrorCode> continuation) {
        return ((C20311f) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Exception {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f65969a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        C19476a c19476a = this.f65970b.f65936b;
        this.f65969a = 1;
        Object objM25833b = c19476a.m25833b(this.f65971c, this);
        return objM25833b == enumC18475a ? enumC18475a : objM25833b;
    }
}
