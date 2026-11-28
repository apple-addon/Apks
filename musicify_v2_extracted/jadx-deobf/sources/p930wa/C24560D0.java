package p930wa;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p355Qj.InterfaceC4866h;

/* JADX INFO: renamed from: wa.D0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C24560D0<T> implements InterfaceC4866h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4866h f83716a;

    /* JADX INFO: renamed from: wa.D0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.replayinapp.ReplayUtil$transformTopBackgroundShaderOnListScroll$1$1$invokeSuspend$$inlined$filter$1$2", m24904f = "ReplayUtil.kt", m24905l = {50}, m24906m = "emit")
    public static final class a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f83717a;

        /* JADX INFO: renamed from: b */
        public int f83718b;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f83717a = obj;
            this.f83718b |= Integer.MIN_VALUE;
            return C24560D0.this.emit(null, this);
        }
    }

    public C24560D0(InterfaceC4866h interfaceC4866h) {
        this.f83716a = interfaceC4866h;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p355Qj.InterfaceC4866h
    public final Object emit(Object obj, Continuation continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f83718b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f83718b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj2 = aVar.f83717a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = aVar.f83718b;
        if (i11 == 0) {
            C8541r.m11034b(obj2);
            if (!Float.isNaN(((Number) ((Pair) obj).component1()).floatValue())) {
                aVar.f83718b = 1;
                if (this.f83716a.emit(obj, aVar) == enumC18475a) {
                    return enumC18475a;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj2);
        }
        return Unit.f64582a;
    }
}
