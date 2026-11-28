package Q7;

import Nj.G;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.common.Q0;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.common.w0;
import com.apple.android.music.model.notifications.BannerTargetLocation;
import com.apple.android.music.utils.P0;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.banner.UpsellBannerUtils$Companion$subscribeForBanners$1", f = "UpsellBannerUtils.kt", l = {128}, m = "invokeSuspend")
public final class m extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BannerTargetLocation f15727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Q0 f15728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MutableLiveData<T0<R7.a<w0>>> f15729d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(BannerTargetLocation bannerTargetLocation, Q0 q2, MutableLiveData<T0<R7.a<w0>>> mutableLiveData, Continuation<? super m> continuation) {
        super(2, continuation);
        this.f15727b = bannerTargetLocation;
        this.f15728c = q2;
        this.f15729d = mutableLiveData;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new m(this.f15727b, this.f15728c, this.f15729d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((m) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f15726a;
        MutableLiveData<T0<R7.a<w0>>> mutableLiveData = this.f15729d;
        BannerTargetLocation bannerTargetLocation = this.f15727b;
        try {
            if (i10 == 0) {
                r.b(obj);
                Mh.e eVarA = new R7.e().a(bannerTargetLocation, this.f15728c, new w0(null, false));
                this.f15726a = 1;
                obj = P0.a(eVarA, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            kotlin.jvm.internal.l.f(obj, "toSuspendable(...)");
            mutableLiveData.postValue(new T0<>(U0.SUCCESS, (R7.a) obj, null));
        } catch (CancellationException e10) {
            throw e10;
        } catch (Throwable th2) {
            n.a aVar2 = n.f15730a;
            bannerTargetLocation.getLocation();
            mutableLiveData.postValue(new T0<>(U0.FAIL, null, th2));
        }
        return Unit.f62964a;
    }
}
