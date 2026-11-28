package p347Qb;

import ai.C8541r;
import android.util.Log;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p067D1.C0767v;
import p161Hb.C1934v;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Qb.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.subscription.SubscriptionCoordinator$cancelSubscription$2", m24904f = "SubscriptionCoordinator.kt", m24905l = {C13449BR.nrPlayShareParticipants}, m24906m = "invokeSuspend")
public final class C4778b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Object>, Object> {

    /* JADX INFO: renamed from: a */
    public int f15998a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f15999b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4778b(String str, Continuation<? super C4778b> continuation) {
        super(2, continuation);
        this.f15999b = str;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C4778b(this.f15999b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Object> continuation) {
        return ((C4778b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f15998a;
        String str = this.f15999b;
        try {
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            C0767v.m1394e();
            long j10 = Long.parseLong(str);
            this.f15998a = 1;
            Object objM3224b = C1934v.m3224b(j10, this);
            return objM3224b == enumC18475a ? enumC18475a : objM3224b;
        } catch (NumberFormatException e10) {
            return new Integer(Log.w(C4777a.f15978b, "Cancel subscription - string " + str + " cannot be converted to long", e10));
        }
    }
}
