package p355Qj;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p376Rj.C5499n;
import p803oi.InterfaceC21238q;
import p803oi.InterfaceC21240s;

/* JADX INFO: renamed from: Qj.e0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4861e0 implements InterfaceC4864g<Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4864g[] f16301a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC18781i f16302b;

    /* JADX INFO: renamed from: Qj.e0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$2$2", m24904f = "Zip.kt", m24905l = {C13449BR.isTabletPortrait, C13449BR.isTableTopPosture}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<Object>, Object[], Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f16303a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f16304b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object[] f16305c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ AbstractC18781i f16306d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Continuation continuation, InterfaceC21240s interfaceC21240s) {
            super(3, continuation);
            this.f16306d = (AbstractC18781i) interfaceC21240s;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.s] */
        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<Object> interfaceC4866h, Object[] objArr, Continuation<? super Unit> continuation) {
            a aVar = new a(continuation, this.f16306d);
            aVar.f16304b = interfaceC4866h;
            aVar.f16305c = objArr;
            return aVar.invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0047, code lost:
        
            if (r1.emit(r12, r10) == r0) goto L15;
         */
        /* JADX WARN: Type inference failed for: r5v0, types: [gi.i, oi.s] */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            InterfaceC4866h interfaceC4866h;
            a aVar;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f16303a;
            if (i10 != 0) {
                if (i10 == 1) {
                    interfaceC4866h = this.f16304b;
                    C8541r.m11034b(obj);
                    aVar = this;
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            interfaceC4866h = this.f16304b;
            Object[] objArr = this.f16305c;
            Object obj2 = objArr[0];
            Object obj3 = objArr[1];
            Object obj4 = objArr[2];
            Object obj5 = objArr[3];
            this.f16304b = interfaceC4866h;
            this.f16303a = 1;
            aVar = this;
            obj = this.f16306d.mo3070k(obj2, obj3, obj4, obj5, aVar);
            if (obj != enumC18475a) {
            }
            return enumC18475a;
            aVar.f16304b = null;
            aVar.f16303a = 2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4861e0(InterfaceC4864g[] interfaceC4864gArr, InterfaceC21240s interfaceC21240s) {
        this.f16301a = interfaceC4864gArr;
        this.f16302b = (AbstractC18781i) interfaceC21240s;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [gi.i, oi.s] */
    @Override // p355Qj.InterfaceC4864g
    public final Object collect(InterfaceC4866h<? super Object> interfaceC4866h, Continuation continuation) {
        Object objM8118a = C5499n.m8118a(interfaceC4866h, continuation, C4867h0.f16315a, new a(null, this.f16302b), this.f16301a);
        return objM8118a == EnumC18475a.COROUTINE_SUSPENDED ? objM8118a : Unit.f64582a;
    }
}
