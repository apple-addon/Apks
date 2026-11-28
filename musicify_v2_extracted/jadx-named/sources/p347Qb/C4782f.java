package p347Qb;

import ai.C8541r;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.storeapi.stores.ConfigurationStore;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p067D1.C0767v;
import p292Nj.InterfaceC4052G;
import p355Qj.InterfaceC4864g;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Qb.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.subscription.SubscriptionCoordinator$retryWhenBagAvailable$1", m24904f = "SubscriptionCoordinator.kt", m24905l = {540, 540, 542}, m24906m = "invokeSuspend")
public final class C4782f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f16006a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f16007b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4782f(boolean z10, Continuation<? super C4782f> continuation) {
        super(2, continuation);
        this.f16007b = z10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C4782f(this.f16007b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C4782f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0051, code lost:
    
        if (p347Qb.C4777a.m7049c(true, r1, r6) == r0) goto L23;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f16006a;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                ConfigurationStore configurationStoreM26792d = C0767v.m1394e().m26792d();
                this.f16006a = 1;
                obj = ConfigurationStore.bagConfigFlow$default(configurationStoreM26792d, false, this, 1, null);
                if (obj == enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else if (i10 == 2) {
                C8541r.m11034b(obj);
                C4777a c4777a = C4777a.f15977a;
                boolean z10 = this.f16007b;
                this.f16006a = 3;
                c4777a.getClass();
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
            this.f16006a = 2;
            if (C12947Q0.m16692v((InterfaceC4864g) obj, this) != enumC18475a) {
                C4777a c4777a2 = C4777a.f15977a;
                boolean z11 = this.f16007b;
                this.f16006a = 3;
                c4777a2.getClass();
            }
            return enumC18475a;
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception e11) {
            C4777a c4777a3 = C4777a.f15977a;
            e11.getMessage();
        }
    }
}
