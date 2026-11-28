package p343Q7;

import ai.C8541r;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.model.notifications.BannerTargetLocation;
import com.apple.android.music.model.notifications.InappNotificationsDB;
import com.apple.android.music.model.notifications.InappPayload;
import com.apple.android.music.utils.C15515P0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p1000zh.AbstractC25927m;
import p149Gj.C1708A;
import p292Nj.C4054H;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p364R7.C5034a;
import p364R7.C5038e;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Q7.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.common.banner.UpsellBannerUtils$Companion$refreshForBanner$1", m24904f = "UpsellBannerUtils.kt", m24905l = {62}, m24906m = "invokeSuspend")
public final class C4753l extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f15915a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f15916b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C5034a f15917c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC21222a<Object> f15918d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ BannerTargetLocation f15919e;

    /* JADX INFO: renamed from: Q7.l$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.banner.UpsellBannerUtils$Companion$refreshForBanner$1$payloadSingle$1", m24904f = "UpsellBannerUtils.kt", m24905l = {64}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super InappPayload>, Object> {

        /* JADX INFO: renamed from: a */
        public int f15920a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ BannerTargetLocation f15921b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(BannerTargetLocation bannerTargetLocation, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f15921b = bannerTargetLocation;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f15921b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super InappPayload> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f15920a;
            BannerTargetLocation bannerTargetLocation = this.f15921b;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    new C5038e();
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                    AbstractC25927m<InappPayload> notificationSingle = InappNotificationsDB.getInstance(AppleMusicApplication.C10541a.m15193a()).getNotificationSingle(bannerTargetLocation.getLocation());
                    this.f15920a = 1;
                    obj = C15515P0.m19376a(notificationSingle, this);
                    if (obj == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return (InappPayload) obj;
            } catch (CancellationException e10) {
                throw e10;
            } catch (Throwable unused) {
                C4755n.a aVar = C4755n.f15926a;
                Objects.toString(bannerTargetLocation);
                return C4755n.f15927b;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4753l(C5034a c5034a, InterfaceC21222a interfaceC21222a, BannerTargetLocation bannerTargetLocation, Continuation continuation) {
        super(2, continuation);
        this.f15917c = c5034a;
        this.f15918d = interfaceC21222a;
        this.f15919e = bannerTargetLocation;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C4753l c4753l = new C4753l(this.f15917c, this.f15918d, this.f15919e, continuation);
        c4753l.f15916b = obj;
        return c4753l;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C4753l) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0071  */
    /* JADX WARN: Code duplicated, block: B:25:0x0077  */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Throwable {
        InterfaceC4052G interfaceC4052G;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f15915a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4052G interfaceC4052G2 = (InterfaceC4052G) this.f15916b;
            C7858c c7858c = C4087Y.f13770a;
            ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
            a aVar = new a(this.f15919e, null);
            this.f15916b = interfaceC4052G2;
            this.f15915a = 1;
            Object objM6224f = C4101g.m6224f(executorC7857b, aVar, this);
            if (objM6224f == enumC18475a) {
                return enumC18475a;
            }
            interfaceC4052G = interfaceC4052G2;
            obj = objM6224f;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC4052G = (InterfaceC4052G) this.f15916b;
            C8541r.m11034b(obj);
        }
        C19981l.m26524f(obj, "withContext(...)");
        InappPayload inappPayload = (InappPayload) obj;
        C5034a c5034a = this.f15917c;
        String strMo7341j = c5034a != null ? c5034a.mo7341j() : null;
        if (strMo7341j == null || C1708A.m2860Q(strMo7341j)) {
            C4755n.a aVar2 = C4755n.f15926a;
            inappPayload.getBannerId();
            if (inappPayload != C4755n.f15927b) {
                this.f15918d.invoke();
            } else {
                C4054H.m6144c(interfaceC4052G, "refreshForBanner(): Page should NOT refresh/reload. But execute commitViewCount() to persist the number of views on any displayed banner.", new C4755n.b());
            }
        } else {
            C4755n.a aVar3 = C4755n.f15926a;
            inappPayload.getBannerId();
            strMo7341j.equals(inappPayload.getBannerId());
            if (strMo7341j.equals(inappPayload.getBannerId())) {
                C4054H.m6144c(interfaceC4052G, "refreshForBanner(): Page should NOT refresh/reload. But execute commitViewCount() to persist the number of views on any displayed banner.", new C4755n.b());
            } else {
                this.f15918d.invoke();
            }
        }
        return Unit.f64582a;
    }
}
