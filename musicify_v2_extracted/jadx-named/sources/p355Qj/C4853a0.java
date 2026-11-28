package p355Qj;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Qj.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4853a0 implements InterfaceC4864g<Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4864g f16258a;

    /* JADX INFO: renamed from: Qj.a0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC4866h f16259a;

        /* JADX INFO: renamed from: Qj.a0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.FlowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2", m24904f = "Transform.kt", m24905l = {50}, m24906m = "emit")
        public static final class C26006a extends AbstractC18775c {

            /* JADX INFO: renamed from: a */
            public /* synthetic */ Object f16260a;

            /* JADX INFO: renamed from: b */
            public int f16261b;

            public C26006a(Continuation continuation) {
                super(continuation);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                this.f16260a = obj;
                this.f16261b |= Integer.MIN_VALUE;
                return a.this.emit(null, this);
            }
        }

        public a(InterfaceC4866h interfaceC4866h) {
            this.f16259a = interfaceC4866h;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p355Qj.InterfaceC4866h
        public final Object emit(T t9, Continuation<? super Unit> continuation) {
            C26006a c26006a;
            if (continuation instanceof C26006a) {
                c26006a = (C26006a) continuation;
                int i10 = c26006a.f16261b;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c26006a.f16261b = i10 - Integer.MIN_VALUE;
                } else {
                    c26006a = new C26006a(continuation);
                }
            } else {
                c26006a = new C26006a(continuation);
            }
            Object obj = c26006a.f16260a;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = c26006a.f16261b;
            if (i11 == 0) {
                C8541r.m11034b(obj);
                if (t9 != null) {
                    c26006a.f16261b = 1;
                    if (this.f16259a.emit(t9, c26006a) == enumC18475a) {
                        return enumC18475a;
                    }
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

    public C4853a0(InterfaceC4864g interfaceC4864g) {
        this.f16258a = interfaceC4864g;
    }

    @Override // p355Qj.InterfaceC4864g
    public final Object collect(InterfaceC4866h<? super Object> interfaceC4866h, Continuation continuation) {
        Object objCollect = this.f16258a.collect(new a(interfaceC4866h), continuation);
        return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
    }
}
