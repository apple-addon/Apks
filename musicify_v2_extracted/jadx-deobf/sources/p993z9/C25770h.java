package p993z9;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p1000zh.AbstractC25923i;
import p190Ij.C2430b;
import p334Pj.C4692r;
import p334Pj.InterfaceC4694t;
import p394Sh.AbstractC6205a;
import p485X8.C7744t;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: z9.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.others.SuspendableUtilsKt$asFlow$1", m24904f = "SuspendableUtils.kt", m24905l = {C13449BR.footnote}, m24906m = "invokeSuspend")
public final class C25770h extends AbstractC18781i implements InterfaceC21237p<InterfaceC4694t<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f89254a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f89255b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC25923i f89256c;

    /* JADX INFO: renamed from: z9.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC6205a<Object> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC4694t<Object> f89257b;

        public a(InterfaceC4694t<Object> interfaceC4694t) {
            this.f89257b = interfaceC4694t;
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: b */
        public final void mo1743b() {
            this.f89257b.mo6941H(null);
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: c */
        public final void mo1744c(Object t9) {
            C19981l.m26525g(t9, "t");
            try {
                C2430b.m3835i(this.f89257b, t9);
            } catch (InterruptedException unused) {
            }
        }

        @Override // p1000zh.InterfaceC25925k
        public final void onError(Throwable e10) {
            C19981l.m26525g(e10, "e");
            this.f89257b.mo6941H(e10);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25770h(AbstractC25923i abstractC25923i, Continuation continuation) {
        super(2, continuation);
        this.f89256c = abstractC25923i;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C25770h c25770h = new C25770h(this.f89256c, continuation);
        c25770h.f89255b = obj;
        return c25770h;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4694t<Object> interfaceC4694t, Continuation<? super Unit> continuation) {
        return ((C25770h) create(interfaceC4694t, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f89254a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4694t interfaceC4694t = (InterfaceC4694t) this.f89255b;
            a aVar = new a(interfaceC4694t);
            this.f89256c.mo32274d(aVar);
            C7744t c7744t = new C7744t(aVar, 7);
            this.f89254a = 1;
            if (C4692r.m6982a(interfaceC4694t, c7744t, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
    }
}
