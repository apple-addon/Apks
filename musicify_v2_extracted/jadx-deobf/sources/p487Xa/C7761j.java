package p487Xa;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p035Bd.C0354c;
import p803oi.InterfaceC21237p;
import p929w9.InterfaceC24474a;

/* JADX INFO: renamed from: Xa.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.social.SocialProfileActions$followProfile$1", m24904f = "SocialProfileActions.kt", m24905l = {33}, m24906m = "invokeSuspend")
public final class C7761j extends AbstractC18781i implements InterfaceC21237p<InterfaceC24474a, Continuation<? super Object>, Object> {

    /* JADX INFO: renamed from: a */
    public int f26484a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f26485b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f26486c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7761j(String str, Continuation<? super C7761j> continuation) {
        super(2, continuation);
        this.f26486c = str;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C7761j c7761j = new C7761j(this.f26486c, continuation);
        c7761j.f26485b = obj;
        return c7761j;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC24474a interfaceC24474a, Continuation<? super Object> continuation) {
        return ((C7761j) create(interfaceC24474a, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f26484a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        InterfaceC24474a interfaceC24474a = (InterfaceC24474a) this.f26485b;
        List listM568l = C0354c.m568l(this.f26486c);
        this.f26484a = 1;
        Object objMo30603c0 = interfaceC24474a.mo30603c0(listM568l, this);
        return objMo30603c0 == enumC18475a ? enumC18475a : objMo30603c0;
    }
}
