package p734kb;

import ai.C8541r;
import com.apple.android.music.model.social.SocialBadgeResponse;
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

/* JADX INFO: renamed from: kb.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C19908v<T> implements InterfaceC25930p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f64395a;

    /* JADX INFO: renamed from: kb.v$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.adapters.SocialRxBridge$getSocialBadgingSingle$$inlined$singleFromCoroutine$1$1", m24904f = "SocialRxBridge.kt", m24905l = {40}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f64396a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C3747a.a f64397b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f64398c;

        /* JADX INFO: renamed from: d */
        public C19881E f64399d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3747a.a aVar, Continuation continuation, boolean z10) {
            super(2, continuation);
            this.f64397b = aVar;
            this.f64398c = z10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f64397b, continuation, this.f64398c);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            C19881E c19881e;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f64396a;
            C3747a.a aVar = this.f64397b;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    C19881E c19881e2 = C19881E.f64292a;
                    C0767v.m1394e();
                    boolean z10 = this.f64398c;
                    this.f64399d = c19881e2;
                    this.f64396a = 1;
                    Object objM5705b = C3693p.m5705b(z10, this);
                    if (objM5705b == enumC18475a) {
                        return enumC18475a;
                    }
                    obj = objM5705b;
                    c19881e = c19881e2;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c19881e = this.f64399d;
                    C8541r.m11034b(obj);
                }
                c19881e.getClass();
                SocialBadgeResponse socialBadgeResponseM26348e = C19881E.m26348e((com.apple.android.music.storeapi.model.responses.social.SocialBadgeResponse) obj);
                if (!aVar.mo318e()) {
                    aVar.m5758a(socialBadgeResponseM26348e);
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

    /* JADX INFO: renamed from: kb.v$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC0872d {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C4059J0 f64400a;

        public b(C4059J0 c4059j0) {
            this.f64400a = c4059j0;
        }

        @Override // p083Dh.InterfaceC0872d
        public final void cancel() {
            this.f64400a.mo6132a(null);
        }
    }

    public C19908v(boolean z10) {
        this.f64395a = z10;
    }

    @Override // p1000zh.InterfaceC25930p
    public final void subscribe(InterfaceC25928n<T> interfaceC25928n) {
        C7858c c7858c = C4087Y.f13770a;
        C3747a.a aVar = (C3747a.a) interfaceC25928n;
        aVar.m5759b(new b(C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b), null, null, new a(aVar, null, this.f64395a), 3)));
    }
}
