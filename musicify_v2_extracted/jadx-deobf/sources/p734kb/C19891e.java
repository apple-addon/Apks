package p734kb;

import ai.C8541r;
import com.apple.android.music.model.BaseResponse;
import com.apple.android.music.model.PageModuleResponse;
import com.apple.android.music.model.PageModuleResponseLinkerKt;
import com.google.gson.Gson;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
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

/* JADX INFO: renamed from: kb.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C19891e<T> implements InterfaceC25930p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f64330a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Map f64331b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f64332c;

    /* JADX INFO: renamed from: kb.e$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.adapters.BrowseRxBridge$postToUrlWithHeadersSingle$$inlined$singleFromCoroutine$1$1", m24904f = "BrowseRxBridge.kt", m24905l = {40}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f64333a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C3747a.a f64334b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f64335c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ Map f64336d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f64337e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3747a.a aVar, Continuation continuation, String str, Map map, String str2) {
            super(2, continuation);
            Gson gson = C19892f.f64339a;
            this.f64334b = aVar;
            this.f64335c = str;
            this.f64336d = map;
            this.f64337e = str2;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C3747a.a aVar = this.f64334b;
            Gson gson = C19892f.f64339a;
            return new a(aVar, continuation, this.f64335c, this.f64336d, this.f64337e);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f64333a;
            C3747a.a aVar = this.f64334b;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    C0767v.m1394e();
                    String str = this.f64335c;
                    Map map = this.f64336d;
                    String str2 = this.f64337e;
                    this.f64333a = 1;
                    obj = C0347g.m556f(this, str, str2, map);
                    if (obj == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                Object objFromJson = C19892f.f64339a.fromJson((String) obj, (Class<Object>) BaseResponse.class);
                PageModuleResponse pageModuleResponse = objFromJson instanceof PageModuleResponse ? (PageModuleResponse) objFromJson : null;
                if (pageModuleResponse != null) {
                    PageModuleResponseLinkerKt.linkContentItems(pageModuleResponse);
                }
                if (!aVar.mo318e()) {
                    aVar.m5758a(objFromJson);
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

    /* JADX INFO: renamed from: kb.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC0872d {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C4059J0 f64338a;

        public b(C4059J0 c4059j0) {
            this.f64338a = c4059j0;
        }

        @Override // p083Dh.InterfaceC0872d
        public final void cancel() {
            this.f64338a.mo6132a(null);
        }
    }

    public C19891e(String str, String str2, Map map) {
        Gson gson = C19892f.f64339a;
        this.f64330a = str;
        this.f64331b = map;
        this.f64332c = str2;
    }

    @Override // p1000zh.InterfaceC25930p
    public final void subscribe(InterfaceC25928n<T> interfaceC25928n) {
        C7858c c7858c = C4087Y.f13770a;
        C6877d c6877dM6142a = C4054H.m6142a(ExecutorC7857b.f26834b);
        Gson gson = C19892f.f64339a;
        C3747a.a aVar = (C3747a.a) interfaceC25928n;
        aVar.m5759b(new b(C4101g.m6221c(c6877dM6142a, null, null, new a(aVar, null, this.f64330a, this.f64331b, this.f64332c), 3)));
    }
}
