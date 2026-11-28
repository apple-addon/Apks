package p355Qj;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19960B;

/* JADX INFO: renamed from: Qj.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4898x<T> implements InterfaceC4866h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19960B f16449a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4866h<T> f16450b;

    /* JADX INFO: renamed from: Qj.x$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onEmpty$1$1", m24904f = "Emitters.kt", m24905l = {C13449BR.horizontalMarginOverride}, m24906m = "emit")
    public static final class a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f16451a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C4898x<T> f16452b;

        /* JADX INFO: renamed from: c */
        public int f16453c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(C4898x<? super T> c4898x, Continuation<? super a> continuation) {
            super(continuation);
            this.f16452b = c4898x;
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f16451a = obj;
            this.f16453c |= Integer.MIN_VALUE;
            return this.f16452b.emit(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4898x(C19960B c19960b, InterfaceC4866h<? super T> interfaceC4866h) {
        this.f16449a = c19960b;
        this.f16450b = interfaceC4866h;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p355Qj.InterfaceC4866h
    public final Object emit(T t9, Continuation<? super Unit> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f16453c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f16453c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, continuation);
            }
        } else {
            aVar = new a(this, continuation);
        }
        Object obj = aVar.f16451a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = aVar.f16453c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            this.f16449a.f64583a = false;
            aVar.f16453c = 1;
            if (this.f16450b.emit(t9, aVar) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
    }
}
