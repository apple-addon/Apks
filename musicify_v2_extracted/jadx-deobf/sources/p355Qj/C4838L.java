package p355Qj;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p376Rj.C5486a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Qj.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4838L implements InterfaceC4866h<Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC18781i f16188a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4866h f16189b;

    /* JADX INFO: renamed from: Qj.L$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1", m24904f = "Limit.kt", m24905l = {132, C13449BR.errorMode}, m24906m = "emit")
    public static final class a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public C4838L f16190a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f16191b;

        /* JADX INFO: renamed from: c */
        public int f16192c;

        /* JADX INFO: renamed from: e */
        public Object f16194e;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f16191b = obj;
            this.f16192c |= Integer.MIN_VALUE;
            return C4838L.this.emit(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4838L(InterfaceC4866h interfaceC4866h, InterfaceC21237p interfaceC21237p) {
        this.f16188a = (AbstractC18781i) interfaceC21237p;
        this.f16189b = interfaceC4866h;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0069  */
    /* JADX WARN: Code duplicated, block: B:28:0x006c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0063, code lost:
    
        if (r7.emit(r6, r0) == r1) goto L23;
     */
    /* JADX WARN: Type inference failed for: r7v2, types: [gi.i, oi.p] */
    @Override // p355Qj.InterfaceC4866h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, Continuation<? super Unit> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f16192c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f16192c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objInvoke = aVar.f16191b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = aVar.f16192c;
        boolean z10 = true;
        if (i11 == 0) {
            C8541r.m11034b(objInvoke);
            aVar.f16190a = this;
            aVar.f16194e = obj;
            aVar.f16192c = 1;
            objInvoke = this.f16188a.invoke(obj, aVar);
            if (objInvoke != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            obj = aVar.f16194e;
            this = aVar.f16190a;
            C8541r.m11034b(objInvoke);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = aVar.f16190a;
            C8541r.m11034b(objInvoke);
        }
        if (z10) {
            return Unit.f64582a;
        }
        throw new C5486a(this);
        if (((Boolean) objInvoke).booleanValue()) {
            InterfaceC4866h interfaceC4866h = this.f16189b;
            aVar.f16190a = this;
            aVar.f16194e = null;
            aVar.f16192c = 2;
        } else {
            z10 = false;
        }
        if (z10) {
            return Unit.f64582a;
        }
        throw new C5486a(this);
    }
}
