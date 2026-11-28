package p343Q7;

import ai.C8541r;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.common.C11562Q0;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.C12174w0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.model.notifications.BannerTargetLocation;
import com.apple.android.music.utils.C15515P0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p270Mh.C3751e;
import p292Nj.InterfaceC4052G;
import p364R7.C5034a;
import p364R7.C5038e;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Q7.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.common.banner.UpsellBannerUtils$Companion$subscribeForBanners$1", m24904f = "UpsellBannerUtils.kt", m24905l = {128}, m24906m = "invokeSuspend")
public final class C4754m extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f15922a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BannerTargetLocation f15923b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C11562Q0 f15924c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ MutableLiveData<C11590T0<C5034a<C12174w0>>> f15925d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4754m(BannerTargetLocation bannerTargetLocation, C11562Q0 c11562q0, MutableLiveData<C11590T0<C5034a<C12174w0>>> mutableLiveData, Continuation<? super C4754m> continuation) {
        super(2, continuation);
        this.f15923b = bannerTargetLocation;
        this.f15924c = c11562q0;
        this.f15925d = mutableLiveData;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C4754m(this.f15923b, this.f15924c, this.f15925d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C4754m) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f15922a;
        MutableLiveData<C11590T0<C5034a<C12174w0>>> mutableLiveData = this.f15925d;
        BannerTargetLocation bannerTargetLocation = this.f15923b;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C3751e c3751eM7343a = new C5038e().m7343a(bannerTargetLocation, this.f15924c, new C12174w0(null, false));
                this.f15922a = 1;
                obj = C15515P0.m19376a(c3751eM7343a, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            C19981l.m26524f(obj, "toSuspendable(...)");
            mutableLiveData.postValue(new C11590T0<>(EnumC11592U0.SUCCESS, (C5034a) obj, null));
        } catch (CancellationException e10) {
            throw e10;
        } catch (Throwable th2) {
            C4755n.a aVar = C4755n.f15926a;
            bannerTargetLocation.getLocation();
            mutableLiveData.postValue(new C11590T0<>(EnumC11592U0.FAIL, null, th2));
        }
        return Unit.f64582a;
    }
}
