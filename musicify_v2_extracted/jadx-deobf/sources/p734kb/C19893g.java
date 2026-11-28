package p734kb;

import ai.C8541r;
import com.apple.android.music.model.FollowsResponse;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p067D1.C0767v;
import p083Dh.InterfaceC0872d;
import p099Eb.C1057b;
import p1000zh.InterfaceC25928n;
import p1000zh.InterfaceC25930p;
import p270Mh.C3747a;
import p292Nj.C4054H;
import p292Nj.C4059J0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: kb.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C19893g<T> implements InterfaceC25930p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f64340a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f64341b;

    /* JADX INFO: renamed from: kb.g$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.adapters.ConnectRxBridge$getFollowsSingle$$inlined$singleFromCoroutine$1$1", m24904f = "ConnectRxBridge.kt", m24905l = {40}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f64342a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C3747a.a f64343b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f64344c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f64345d;

        /* JADX INFO: renamed from: e */
        public C19894h f64346e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3747a.a aVar, Continuation continuation, String str, String str2) {
            super(2, continuation);
            this.f64343b = aVar;
            this.f64344c = str;
            this.f64345d = str2;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f64343b, continuation, this.f64344c, this.f64345d);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            C19894h c19894h;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f64342a;
            C3747a.a aVar = this.f64343b;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    C19894h c19894h2 = C19894h.f64348a;
                    C0767v.m1394e();
                    String str = this.f64344c;
                    String str2 = this.f64345d;
                    this.f64346e = c19894h2;
                    this.f64342a = 1;
                    Object objM1782a = C1057b.m1782a(str, "200", str2, this);
                    if (objM1782a == enumC18475a) {
                        return enumC18475a;
                    }
                    obj = objM1782a;
                    c19894h = c19894h2;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c19894h = this.f64346e;
                    C8541r.m11034b(obj);
                }
                c19894h.getClass();
                FollowsResponse followsResponseM26352b = C19894h.m26352b((com.apple.android.music.storeapi.model.responses.connect.FollowsResponse) obj);
                if (!aVar.mo318e()) {
                    aVar.m5758a(followsResponseM26352b);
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

    /* JADX INFO: renamed from: kb.g$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC0872d {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C4059J0 f64347a;

        public b(C4059J0 c4059j0) {
            this.f64347a = c4059j0;
        }

        @Override // p083Dh.InterfaceC0872d
        public final void cancel() {
            this.f64347a.mo6132a(null);
        }
    }

    public C19893g(String str, String str2) {
        this.f64340a = str;
        this.f64341b = str2;
    }

    @Override // p1000zh.InterfaceC25930p
    public final void subscribe(InterfaceC25928n<T> interfaceC25928n) {
        C7858c c7858c = C4087Y.f13770a;
        C3747a.a aVar = (C3747a.a) interfaceC25928n;
        aVar.m5759b(new b(C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b), null, null, new a(aVar, null, this.f64340a, this.f64341b), 3)));
    }
}
