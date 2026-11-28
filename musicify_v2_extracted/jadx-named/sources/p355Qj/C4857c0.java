package p355Qj;

import ai.C8541r;
import bi.C10049A;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19962D;

/* JADX INFO: renamed from: Qj.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4857c0<T> implements InterfaceC4866h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4866h<C10049A<? extends T>> f16280a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19962D f16281b;

    /* JADX INFO: renamed from: Qj.c0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$1$1", m24904f = "Transform.kt", m24905l = {67}, m24906m = "emit")
    public static final class a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f16282a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C4857c0<T> f16283b;

        /* JADX INFO: renamed from: c */
        public int f16284c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(C4857c0<? super T> c4857c0, Continuation<? super a> continuation) {
            super(continuation);
            this.f16283b = c4857c0;
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f16282a = obj;
            this.f16284c |= Integer.MIN_VALUE;
            return this.f16283b.emit(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4857c0(InterfaceC4866h<? super C10049A<? extends T>> interfaceC4866h, C19962D c19962d) {
        this.f16280a = interfaceC4866h;
        this.f16281b = c19962d;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p355Qj.InterfaceC4866h
    public final Object emit(T t9, Continuation<? super Unit> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f16284c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f16284c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, continuation);
            }
        } else {
            aVar = new a(this, continuation);
        }
        Object obj = aVar.f16282a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = aVar.f16284c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            C19962D c19962d = this.f16281b;
            int i12 = c19962d.f64585a;
            c19962d.f64585a = i12 + 1;
            if (i12 < 0) {
                throw new ArithmeticException("Index overflow has happened");
            }
            C10049A<? extends T> c10049a = new C10049A<>(i12, t9);
            aVar.f16284c = 1;
            if (this.f16280a.emit(c10049a, aVar) == enumC18475a) {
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
