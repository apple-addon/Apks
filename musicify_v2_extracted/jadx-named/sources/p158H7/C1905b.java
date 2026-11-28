package p158H7;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p055Cb.C0619e;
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
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: H7.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C1905b<T> implements InterfaceC25930p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f6197a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f6198b;

    /* JADX INFO: renamed from: H7.b$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.carrier.CarrierRxBridge$carrierSoapRequestSingle$$inlined$singleFromCoroutine$1$1", m24904f = "CarrierRxBridge.kt", m24905l = {40}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f6199a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C3747a.a f6200b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f6201c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f6202d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3747a.a aVar, Continuation continuation, String str, String str2) {
            super(2, continuation);
            this.f6200b = aVar;
            this.f6201c = str;
            this.f6202d = str2;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f6200b, continuation, this.f6201c, this.f6202d);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f6199a;
            C3747a.a aVar = this.f6200b;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    C0767v.m1394e();
                    String str = this.f6201c;
                    String str2 = this.f6202d;
                    this.f6199a = 1;
                    obj = C0619e.m1176b(str, str2, this);
                    if (obj == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                if (!aVar.mo318e()) {
                    aVar.m5758a(obj);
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

    /* JADX INFO: renamed from: H7.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC0872d {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C4059J0 f6203a;

        public b(C4059J0 c4059j0) {
            this.f6203a = c4059j0;
        }

        @Override // p083Dh.InterfaceC0872d
        public final void cancel() {
            this.f6203a.mo6132a(null);
        }
    }

    public C1905b(String str, String str2) {
        this.f6197a = str;
        this.f6198b = str2;
    }

    @Override // p1000zh.InterfaceC25930p
    public final void subscribe(InterfaceC25928n<T> interfaceC25928n) {
        C7858c c7858c = C4087Y.f13770a;
        C3747a.a aVar = (C3747a.a) interfaceC25928n;
        aVar.m5759b(new b(C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b), null, null, new a(aVar, null, this.f6197a, this.f6198b), 3)));
    }
}
