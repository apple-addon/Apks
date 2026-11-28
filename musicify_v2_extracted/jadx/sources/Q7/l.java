package Q7;

import Gj.A;
import Nj.C1699g;
import Nj.G;
import Nj.H;
import Nj.Y;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.model.notifications.BannerTargetLocation;
import com.apple.android.music.model.notifications.InappNotificationsDB;
import com.apple.android.music.model.notifications.InappPayload;
import com.apple.android.music.utils.P0;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.banner.UpsellBannerUtils$Companion$refreshForBanner$1", f = "UpsellBannerUtils.kt", l = {62}, m = "invokeSuspend")
public final class l extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f15720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ R7.a f15721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Object> f15722d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BannerTargetLocation f15723e;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.banner.UpsellBannerUtils$Companion$refreshForBanner$1$payloadSingle$1", f = "UpsellBannerUtils.kt", l = {64}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p<G, Continuation<? super InappPayload>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15724a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ BannerTargetLocation f15725b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(BannerTargetLocation bannerTargetLocation, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f15725b = bannerTargetLocation;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f15725b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super InappPayload> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f15724a;
            BannerTargetLocation bannerTargetLocation = this.f15725b;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    new R7.e();
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                    p522zh.m<InappPayload> notificationSingle = InappNotificationsDB.getInstance(AppleMusicApplication.a.a()).getNotificationSingle(bannerTargetLocation.getLocation());
                    this.f15724a = 1;
                    obj = P0.a(notificationSingle, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                return (InappPayload) obj;
            } catch (CancellationException e10) {
                throw e10;
            } catch (Throwable unused) {
                n.a aVar2 = n.f15730a;
                Objects.toString(bannerTargetLocation);
                return n.f15731b;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(R7.a aVar, p308oi.a aVar2, BannerTargetLocation bannerTargetLocation, Continuation continuation) {
        super(2, continuation);
        this.f15721c = aVar;
        this.f15722d = aVar2;
        this.f15723e = bannerTargetLocation;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        l lVar = new l(this.f15721c, this.f15722d, this.f15723e, continuation);
        lVar.f15720b = obj;
        return lVar;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((l) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0071  */
    /* JADX WARN: Code duplicated, block: B:25:0x0077  */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        G g10;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f15719a;
        if (i10 == 0) {
            r.b(obj);
            G g11 = (G) this.f15720b;
            Xj.c cVar = Y.f13596a;
            Xj.b bVar = Xj.b.f26480b;
            a aVar2 = new a(this.f15723e, null);
            this.f15720b = g11;
            this.f15719a = 1;
            Object objF = C1699g.f(bVar, aVar2, this);
            if (objF == aVar) {
                return aVar;
            }
            g10 = g11;
            obj = objF;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g10 = (G) this.f15720b;
            r.b(obj);
        }
        kotlin.jvm.internal.l.f(obj, "withContext(...)");
        InappPayload inappPayload = (InappPayload) obj;
        R7.a aVar3 = this.f15721c;
        String strJ = aVar3 != null ? aVar3.j() : null;
        if (strJ == null || A.Q(strJ)) {
            n.a aVar4 = n.f15730a;
            inappPayload.getBannerId();
            if (inappPayload != n.f15731b) {
                this.f15722d.invoke();
            } else {
                H.c(g10, "refreshForBanner(): Page should NOT refresh/reload. But execute commitViewCount() to persist the number of views on any displayed banner.", new n.b());
            }
        } else {
            n.a aVar5 = n.f15730a;
            inappPayload.getBannerId();
            strJ.equals(inappPayload.getBannerId());
            if (strJ.equals(inappPayload.getBannerId())) {
                H.c(g10, "refreshForBanner(): Page should NOT refresh/reload. But execute commitViewCount() to persist the number of views on any displayed banner.", new n.b());
            } else {
                this.f15722d.invoke();
            }
        }
        return Unit.f62964a;
    }
}
