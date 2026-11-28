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
import p803oi.InterfaceC21239r;

/* JADX INFO: renamed from: Qj.d0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4859d0 implements InterfaceC4864g<Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4864g[] f16286a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC18781i f16287b;

    /* JADX INFO: renamed from: Qj.d0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1$2", m24904f = "Zip.kt", m24905l = {C13449BR.isTabletPortrait, C13449BR.isTableTopPosture}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<Object>, Object[], Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f16288a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f16289b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object[] f16290c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ AbstractC18781i f16291d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Continuation continuation, InterfaceC21239r interfaceC21239r) {
            super(3, continuation);
            this.f16291d = (AbstractC18781i) interfaceC21239r;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.r] */
        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<Object> interfaceC4866h, Object[] objArr, Continuation<? super Unit> continuation) {
            a aVar = new a(continuation, this.f16291d);
            aVar.f16289b = interfaceC4866h;
            aVar.f16290c = objArr;
            return aVar.invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0042, code lost:
        
            if (r1.emit(r7, r6) == r0) goto L15;
         */
        /* JADX WARN: Type inference failed for: r3v1, types: [gi.i, oi.r] */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            InterfaceC4866h interfaceC4866h;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f16288a;
            if (i10 != 0) {
                if (i10 == 1) {
                    interfaceC4866h = this.f16289b;
                    C8541r.m11034b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            interfaceC4866h = this.f16289b;
            Object[] objArr = this.f16290c;
            Object obj2 = objArr[0];
            Object obj3 = objArr[1];
            Object obj4 = objArr[2];
            this.f16289b = interfaceC4866h;
            this.f16288a = 1;
            obj = this.f16291d.invoke(obj2, obj3, obj4, this);
            if (obj != enumC18475a) {
            }
            return enumC18475a;
            this.f16289b = null;
            this.f16288a = 2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4859d0(InterfaceC4864g[] interfaceC4864gArr, InterfaceC21239r interfaceC21239r) {
        this.f16286a = interfaceC4864gArr;
        this.f16287b = (AbstractC18781i) interfaceC21239r;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [gi.i, oi.r] */
    @Override // p355Qj.InterfaceC4864g
    public final Object collect(InterfaceC4866h<? super Object> interfaceC4866h, Continuation continuation) {
        Object objM8118a = C5499n.m8118a(interfaceC4866h, continuation, C4867h0.f16315a, new a(null, this.f16287b), this.f16286a);
        return objM8118a == EnumC18475a.COROUTINE_SUSPENDED ? objM8118a : Unit.f64582a;
    }
}
