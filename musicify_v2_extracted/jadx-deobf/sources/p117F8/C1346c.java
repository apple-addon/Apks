package p117F8;

import ai.C8541r;
import com.apple.android.music.download.controller.DownloadService;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p083Dh.InterfaceC0872d;
import p1000zh.InterfaceC25928n;
import p1000zh.InterfaceC25930p;
import p159H8.C1909b;
import p270Mh.C3747a;
import p292Nj.C4054H;
import p292Nj.C4059J0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p803oi.InterfaceC21237p;
import p870s8.C23119a;
import p895u8.C23432c;
import p992z8.C25755a;
import p992z8.C25758d;
import p992z8.C25759e;
import p992z8.InterfaceC25760f;

/* JADX INFO: renamed from: F8.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C1346c<T> implements InterfaceC25930p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1345b f4065a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ DownloadService f4066b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1909b f4067c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C23119a f4068d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C23432c f4069e;

    /* JADX INFO: renamed from: F8.c$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.download.v3.producer.DownloadablesFactoryImpl$createAssetDownloadable$$inlined$singleFromCoroutine$1$1", m24904f = "DownloadablesFactoryImpl.kt", m24905l = {40}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f4070a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C3747a.a f4071b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C1345b f4072c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ DownloadService f4073d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C1909b f4074e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ C23119a f4075f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ C23432c f4076g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3747a.a aVar, Continuation continuation, C1345b c1345b, DownloadService downloadService, C1909b c1909b, C23119a c23119a, C23432c c23432c) {
            super(2, continuation);
            this.f4071b = aVar;
            this.f4072c = c1345b;
            this.f4073d = downloadService;
            this.f4074e = c1909b;
            this.f4075f = c23119a;
            this.f4076g = c23432c;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f4071b, continuation, this.f4072c, this.f4073d, this.f4074e, this.f4075f, this.f4076g);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Throwable {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f4070a;
            C3747a.a aVar = this.f4071b;
            C1909b c1909b = this.f4074e;
            C1345b c1345b = this.f4072c;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    DownloadService downloadService = this.f4073d;
                    C23119a c23119a = this.f4075f;
                    C23432c c23432c = this.f4076g;
                    this.f4070a = 1;
                    obj = C1345b.m2265a(c1345b, downloadService, c1909b, c23119a, c23432c, this);
                    if (obj == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                C25755a c25755a = (C25755a) obj;
                C25759e c25759e = c1345b.f4063a.get(InterfaceC25760f.e.ASSET);
                if (c25759e == null) {
                    c25759e = new C25759e(7);
                }
                C25758d c25758d = new C25758d(c1909b, c25755a, c25759e);
                if (!aVar.mo318e()) {
                    aVar.m5758a(c25758d);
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

    /* JADX INFO: renamed from: F8.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC0872d {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C4059J0 f4077a;

        public b(C4059J0 c4059j0) {
            this.f4077a = c4059j0;
        }

        @Override // p083Dh.InterfaceC0872d
        public final void cancel() {
            this.f4077a.mo6132a(null);
        }
    }

    public C1346c(C1345b c1345b, DownloadService downloadService, C1909b c1909b, C23119a c23119a, C23432c c23432c) {
        this.f4065a = c1345b;
        this.f4066b = downloadService;
        this.f4067c = c1909b;
        this.f4068d = c23119a;
        this.f4069e = c23432c;
    }

    @Override // p1000zh.InterfaceC25930p
    public final void subscribe(InterfaceC25928n<T> interfaceC25928n) {
        C7858c c7858c = C4087Y.f13770a;
        C3747a.a aVar = (C3747a.a) interfaceC25928n;
        aVar.m5759b(new b(C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b), null, null, new a(aVar, null, this.f4065a, this.f4066b, this.f4067c, this.f4068d, this.f4069e), 3)));
    }
}
