package p355Qj;

import ai.C8541r;
import com.apple.android.music.library3.C12947Q0;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: Qj.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4902z implements InterfaceC4864g<Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4864g f16472a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC18781i f16473b;

    /* JADX INFO: renamed from: Qj.z$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1", m24904f = "Errors.kt", m24905l = {109, 110}, m24906m = "collect")
    public static final class a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f16474a;

        /* JADX INFO: renamed from: b */
        public int f16475b;

        /* JADX INFO: renamed from: d */
        public C4902z f16477d;

        /* JADX INFO: renamed from: e */
        public InterfaceC4866h f16478e;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f16474a = obj;
            this.f16475b |= Integer.MIN_VALUE;
            return C4902z.this.collect(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4902z(InterfaceC4864g interfaceC4864g, InterfaceC21238q interfaceC21238q) {
        this.f16472a = interfaceC4864g;
        this.f16473b = (AbstractC18781i) interfaceC21238q;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005d, code lost:
    
        if (r5.invoke(r6, r7, r0) == r1) goto L23;
     */
    /* JADX WARN: Type inference failed for: r5v2, types: [gi.i, oi.q] */
    @Override // p355Qj.InterfaceC4864g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object collect(InterfaceC4866h<? super Object> interfaceC4866h, Continuation<? super Unit> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f16475b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f16475b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objM16679i = aVar.f16474a;
        Object obj = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = aVar.f16475b;
        if (i11 == 0) {
            C8541r.m11034b(objM16679i);
            aVar.f16477d = this;
            aVar.f16478e = interfaceC4866h;
            aVar.f16475b = 1;
            objM16679i = C12947Q0.m16679i(this.f16472a, interfaceC4866h, aVar);
            if (objM16679i != obj) {
            }
            return obj;
        }
        if (i11 == 1) {
            interfaceC4866h = aVar.f16478e;
            this = aVar.f16477d;
            C8541r.m11034b(objM16679i);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM16679i);
        }
        return Unit.f64582a;
        Throwable th2 = (Throwable) objM16679i;
        if (th2 != null) {
            ?? r10 = this.f16473b;
            aVar.f16477d = null;
            aVar.f16478e = null;
            aVar.f16475b = 2;
        }
        return Unit.f64582a;
    }
}
