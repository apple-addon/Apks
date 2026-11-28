package p355Qj;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19962D;

/* JADX INFO: renamed from: Qj.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4830E<T> implements InterfaceC4866h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19962D f16149a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f16150b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC4866h<T> f16151c;

    /* JADX INFO: renamed from: Qj.E$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.FlowKt__LimitKt$drop$2$1", m24904f = "Limit.kt", m24905l = {22}, m24906m = "emit")
    public static final class a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f16152a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C4830E<T> f16153b;

        /* JADX INFO: renamed from: c */
        public int f16154c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(C4830E<? super T> c4830e, Continuation<? super a> continuation) {
            super(continuation);
            this.f16153b = c4830e;
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f16152a = obj;
            this.f16154c |= Integer.MIN_VALUE;
            return this.f16153b.emit(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4830E(C19962D c19962d, int i10, InterfaceC4866h<? super T> interfaceC4866h) {
        this.f16149a = c19962d;
        this.f16150b = i10;
        this.f16151c = interfaceC4866h;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p355Qj.InterfaceC4866h
    public final Object emit(T t9, Continuation<? super Unit> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f16154c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f16154c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, continuation);
            }
        } else {
            aVar = new a(this, continuation);
        }
        Object obj = aVar.f16152a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = aVar.f16154c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            C19962D c19962d = this.f16149a;
            int i12 = c19962d.f64585a;
            if (i12 < this.f16150b) {
                c19962d.f64585a = i12 + 1;
                return Unit.f64582a;
            }
            aVar.f16154c = 1;
            if (this.f16151c.emit(t9, aVar) == enumC18475a) {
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
