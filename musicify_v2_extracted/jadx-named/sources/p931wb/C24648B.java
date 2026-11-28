package p931wb;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4111l;
import p292Nj.C4128t0;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p952xb.C25081a;
import p952xb.InterfaceC25084d;
import p974yb.C25370b;
import p974yb.C25372d;

/* JADX INFO: renamed from: wb.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.protocolactions.ShowDialogAction$execute$2$1$1$1", m24904f = "ShowDialogAction.kt", m24905l = {84}, m24906m = "invokeSuspend")
public final class C24648B extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f84056a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C25372d f84057b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C25081a f84058c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C4111l f84059d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C24647A f84060e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C4128t0 f84061f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24648B(C25372d c25372d, C25081a c25081a, C4111l c4111l, C24647A c24647a, C4128t0 c4128t0, Continuation continuation) {
        super(2, continuation);
        this.f84057b = c25372d;
        this.f84058c = c25081a;
        this.f84059d = c4111l;
        this.f84060e = c24647a;
        this.f84061f = c4128t0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C4128t0 c4128t0 = this.f84061f;
        return new C24648B(this.f84057b, this.f84058c, this.f84059d, this.f84060e, c4128t0, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C24648B) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0039 A[Catch: Exception -> 0x0011, TryCatch #0 {Exception -> 0x0011, blocks: (B:5:0x000d, B:20:0x0035, B:22:0x0039, B:23:0x003b, B:25:0x0041, B:26:0x0045, B:12:0x001e, B:14:0x0024, B:17:0x002a), top: B:34:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0041 A[Catch: Exception -> 0x0011, TryCatch #0 {Exception -> 0x0011, blocks: (B:5:0x000d, B:20:0x0035, B:22:0x0039, B:23:0x003b, B:25:0x0041, B:26:0x0045, B:12:0x001e, B:14:0x0024, B:17:0x002a), top: B:34:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0045 A[Catch: Exception -> 0x0011, TRY_LEAVE, TryCatch #0 {Exception -> 0x0011, blocks: (B:5:0x000d, B:20:0x0035, B:22:0x0039, B:23:0x003b, B:25:0x0041, B:26:0x0045, B:12:0x001e, B:14:0x0024, B:17:0x002a), top: B:34:0x0009 }] */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        InterfaceC25084d.a aVar;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f84056a;
        C4111l c4111l = this.f84059d;
        C24647A c24647a = this.f84060e;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C25370b c25370b = this.f84057b.f87093a;
                InterfaceC25084d interfaceC25084d = c25370b != null ? c25370b.f87081b : null;
                if (interfaceC25084d != null) {
                    C25081a c25081a = this.f84058c;
                    this.f84056a = 1;
                    obj = interfaceC25084d.mo19214a(c25081a, this);
                    if (obj == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    aVar = InterfaceC25084d.a.Success;
                }
                if (c4111l.m6249w()) {
                    String str = c24647a.f84055b;
                    Thread.dumpStack();
                } else {
                    c4111l.resumeWith(aVar);
                }
                this.f84061f.m6257z0();
                return Unit.f64582a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            aVar = (InterfaceC25084d.a) obj;
            if (aVar == null) {
                aVar = InterfaceC25084d.a.Success;
            }
            if (c4111l.m6249w()) {
                c4111l.resumeWith(aVar);
            } else {
                String str2 = c24647a.f84055b;
                Thread.dumpStack();
            }
        } catch (Exception e10) {
            String str3 = c24647a.f84055b;
            e10.toString();
            if (c4111l.m6249w()) {
                Thread.dumpStack();
            } else {
                c4111l.resumeWith(C8541r.m11033a(e10));
            }
        }
        this.f84061f.m6257z0();
        return Unit.f64582a;
    }
}
