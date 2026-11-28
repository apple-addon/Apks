package p402T4;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p355Qj.InterfaceC4866h;

/* JADX INFO: renamed from: T4.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6337p<T> implements InterfaceC4866h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4866h f21317a;

    /* JADX INFO: renamed from: T4.p$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.paging.ConflatedEventBus$special$$inlined$mapNotNull$1$2", m24904f = "ConflatedEventBus.kt", m24905l = {C13449BR.isFirst}, m24906m = "emit")
    public static final class a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f21318a;

        /* JADX INFO: renamed from: b */
        public int f21319b;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f21318a = obj;
            this.f21319b |= Integer.MIN_VALUE;
            return C6337p.this.emit(null, this);
        }
    }

    public C6337p(InterfaceC4866h interfaceC4866h) {
        this.f21317a = interfaceC4866h;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p355Qj.InterfaceC4866h
    public final Object emit(Object obj, Continuation continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f21319b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f21319b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj2 = aVar.f21318a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = aVar.f21319b;
        if (i11 == 0) {
            C8541r.m11034b(obj2);
            Object second = ((Pair) obj).getSecond();
            if (second != null) {
                aVar.f21319b = 1;
                if (this.f21317a.emit(second, aVar) == enumC18475a) {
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
