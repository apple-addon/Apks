package p355Qj;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19962D;
import p376Rj.C5486a;

/* JADX INFO: renamed from: Qj.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4835I implements InterfaceC4864g<Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4864g f16169a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f16170b;

    /* JADX INFO: renamed from: Qj.I$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.FlowKt__LimitKt$take$$inlined$unsafeFlow$1", m24904f = "Limit.kt", m24905l = {112}, m24906m = "collect")
    public static final class a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f16171a;

        /* JADX INFO: renamed from: b */
        public int f16172b;

        /* JADX INFO: renamed from: d */
        public Object f16174d;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f16171a = obj;
            this.f16172b |= Integer.MIN_VALUE;
            return C4835I.this.collect(null, this);
        }
    }

    public C4835I(InterfaceC4864g interfaceC4864g, int i10) {
        this.f16169a = interfaceC4864g;
        this.f16170b = i10;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x005d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p355Qj.InterfaceC4864g
    public final Object collect(InterfaceC4866h<? super Object> interfaceC4866h, Continuation<? super Unit> continuation) {
        a aVar;
        Object obj;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f16172b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f16172b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj2 = aVar.f16171a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = aVar.f16172b;
        if (i11 == 0) {
            C8541r.m11034b(obj2);
            Object obj3 = new Object();
            C19962D c19962d = new C19962D();
            try {
                InterfaceC4864g interfaceC4864g = this.f16169a;
                C4836J c4836j = new C4836J(c19962d, this.f16170b, interfaceC4866h, obj3);
                aVar.f16174d = obj3;
                aVar.f16172b = 1;
                if (interfaceC4864g.collect(c4836j, aVar) == enumC18475a) {
                    return enumC18475a;
                }
            } catch (C5486a e10) {
                e = e10;
                obj = obj3;
                if (e.f18702a != obj) {
                    throw e;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = aVar.f16174d;
            try {
                C8541r.m11034b(obj2);
            } catch (C5486a e11) {
                e = e11;
                if (e.f18702a != obj) {
                    throw e;
                }
            }
        }
        return Unit.f64582a;
    }
}
