package p734kb;

import ai.C8541r;
import com.apple.android.music.model.RecommendedFriendsResponse;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p067D1.C0767v;
import p083Dh.InterfaceC0872d;
import p1000zh.InterfaceC25928n;
import p1000zh.InterfaceC25930p;
import p264Mb.C3693p;
import p270Mh.C3747a;
import p292Nj.C4054H;
import p292Nj.C4059J0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: kb.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C19907u<T> implements InterfaceC25930p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f64389a;

    /* JADX INFO: renamed from: kb.u$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.adapters.SocialRxBridge$getRecommendationsAfterFollowSingle$$inlined$singleFromCoroutine$1$1", m24904f = "SocialRxBridge.kt", m24905l = {40}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f64390a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C3747a.a f64391b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f64392c;

        /* JADX INFO: renamed from: d */
        public C19881E f64393d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3747a.a aVar, String str, Continuation continuation) {
            super(2, continuation);
            this.f64391b = aVar;
            this.f64392c = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f64391b, this.f64392c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            C19881E c19881e;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f64390a;
            C3747a.a aVar = this.f64391b;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    C19881E c19881e2 = C19881E.f64292a;
                    C0767v.m1394e();
                    String str = this.f64392c;
                    this.f64393d = c19881e2;
                    this.f64390a = 1;
                    Object objM5704a = C3693p.m5704a(str, this);
                    if (objM5704a == enumC18475a) {
                        return enumC18475a;
                    }
                    obj = objM5704a;
                    c19881e = c19881e2;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c19881e = this.f64393d;
                    C8541r.m11034b(obj);
                }
                c19881e.getClass();
                RecommendedFriendsResponse recommendedFriendsResponseM26345b = C19881E.m26345b((com.apple.android.music.storeapi.model.responses.social.RecommendedFriendsResponse) obj);
                if (!aVar.mo318e()) {
                    aVar.m5758a(recommendedFriendsResponseM26345b);
                }
            } catch (CancellationException unused) {
            } catch (Exception e10) {
                if (!aVar.mo318e()) {
                    aVar.m5760c(e10);
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: kb.u$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC0872d {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C4059J0 f64394a;

        public b(C4059J0 c4059j0) {
            this.f64394a = c4059j0;
        }

        @Override // p083Dh.InterfaceC0872d
        public final void cancel() {
            this.f64394a.mo6132a(null);
        }
    }

    public C19907u(String str) {
        this.f64389a = str;
    }

    @Override // p1000zh.InterfaceC25930p
    public final void subscribe(InterfaceC25928n<T> interfaceC25928n) {
        C7858c c7858c = C4087Y.f13770a;
        C3747a.a aVar = (C3747a.a) interfaceC25928n;
        aVar.m5759b(new b(C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b), null, null, new a(aVar, this.f64389a, null), 3)));
    }
}
