package p487Xa;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21237p;
import p929w9.InterfaceC24474a;

/* JADX INFO: renamed from: Xa.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.social.SocialProfileActions$unfollowProfile$1", m24904f = "SocialProfileActions.kt", m24905l = {41}, m24906m = "invokeSuspend")
public final class C7766o extends AbstractC18781i implements InterfaceC21237p<InterfaceC24474a, Continuation<? super Object>, Object> {

    /* JADX INFO: renamed from: a */
    public int f26506a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f26507b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f26508c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7766o(String str, Continuation<? super C7766o> continuation) {
        super(2, continuation);
        this.f26508c = str;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C7766o c7766o = new C7766o(this.f26508c, continuation);
        c7766o.f26507b = obj;
        return c7766o;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC24474a interfaceC24474a, Continuation<? super Object> continuation) {
        return ((C7766o) create(interfaceC24474a, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f26506a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        InterfaceC24474a interfaceC24474a = (InterfaceC24474a) this.f26507b;
        this.f26506a = 1;
        Object objMo30629p0 = interfaceC24474a.mo30629p0(this.f26508c, this);
        return objMo30629p0 == enumC18475a ? enumC18475a : objMo30629p0;
    }
}
