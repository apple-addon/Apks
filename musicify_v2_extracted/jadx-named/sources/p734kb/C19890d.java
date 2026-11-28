package p734kb;

import ai.C8541r;
import com.apple.android.music.storeapi.model.responses.social.SocialPlaylistResponse;
import com.google.gson.Gson;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p033Bb.C0347g;
import p067D1.C0767v;
import p083Dh.InterfaceC0872d;
import p1000zh.InterfaceC25928n;
import p1000zh.InterfaceC25930p;
import p270Mh.C3747a;
import p292Nj.C4054H;
import p292Nj.C4059J0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p436Uj.C6877d;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: kb.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C19890d<T> implements InterfaceC25930p {

    /* JADX INFO: renamed from: kb.d$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.adapters.BrowseRxBridge$getSocialPlaylistsSingle$$inlined$singleFromCoroutine$1$1", m24904f = "BrowseRxBridge.kt", m24905l = {40}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f64326a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C3747a.a f64327b;

        /* JADX INFO: renamed from: c */
        public C19881E f64328c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3747a.a aVar, Continuation continuation) {
            super(2, continuation);
            Gson gson = C19892f.f64339a;
            this.f64327b = aVar;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C3747a.a aVar = this.f64327b;
            Gson gson = C19892f.f64339a;
            return new a(aVar, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            C19881E c19881e;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f64326a;
            C3747a.a aVar = this.f64327b;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    C19881E c19881e2 = C19881E.f64292a;
                    C0767v.m1394e();
                    this.f64328c = c19881e2;
                    this.f64326a = 1;
                    Object objM555e = C0347g.m555e(this);
                    if (objM555e == enumC18475a) {
                        return enumC18475a;
                    }
                    obj = objM555e;
                    c19881e = c19881e2;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c19881e = this.f64328c;
                    C8541r.m11034b(obj);
                }
                SocialPlaylistResponse socialPlaylistResponse = (SocialPlaylistResponse) obj;
                c19881e.getClass();
                C19981l.m26525g(socialPlaylistResponse, "<this>");
                Gson gson = C19881E.f64293b;
                Object objFromJson = gson.fromJson(gson.toJson(socialPlaylistResponse), (Class<Object>) com.apple.android.music.model.SocialPlaylistResponse.class);
                C19981l.m26524f(objFromJson, "fromJson(...)");
                com.apple.android.music.model.SocialPlaylistResponse socialPlaylistResponse2 = (com.apple.android.music.model.SocialPlaylistResponse) objFromJson;
                if (!aVar.mo318e()) {
                    aVar.m5758a(socialPlaylistResponse2);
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

    /* JADX INFO: renamed from: kb.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC0872d {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C4059J0 f64329a;

        public b(C4059J0 c4059j0) {
            this.f64329a = c4059j0;
        }

        @Override // p083Dh.InterfaceC0872d
        public final void cancel() {
            this.f64329a.mo6132a(null);
        }
    }

    @Override // p1000zh.InterfaceC25930p
    public final void subscribe(InterfaceC25928n<T> interfaceC25928n) {
        C7858c c7858c = C4087Y.f13770a;
        C6877d c6877dM6142a = C4054H.m6142a(ExecutorC7857b.f26834b);
        Gson gson = C19892f.f64339a;
        C3747a.a aVar = (C3747a.a) interfaceC25928n;
        aVar.m5759b(new b(C4101g.m6221c(c6877dM6142a, null, null, new a(aVar, null), 3)));
    }
}
