package p031B9;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p306Oc.C4446c;
import p779nb.AbstractC20779a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: B9.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.token.MediaApiTokenProviderImpl$renewAuthToken$2", m24904f = "MediaApiTokenProviderImpl.kt", m24905l = {131}, m24906m = "invokeSuspend")
public final class C0276g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a */
    public int f960a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0277h f961b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0276g(C0277h c0277h, Continuation<? super C0276g> continuation) {
        super(2, continuation);
        this.f961b = c0277h;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C0276g(this.f961b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Boolean> continuation) {
        return ((C0276g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f960a;
        C0277h c0277h = this.f961b;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                String str = c0277h.f963b;
                AbstractC20779a abstractC20779aM26780e = C4446c.m6770h().m26780e();
                this.f960a = 1;
                obj = abstractC20779aM26780e.mo24817e(this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            String str2 = c0277h.f963b;
            return bool;
        } catch (CancellationException e10) {
            String str3 = c0277h.f963b;
            throw e10;
        } catch (Exception e11) {
            String str4 = c0277h.f963b;
            e11.toString();
            return Boolean.FALSE;
        }
    }
}
