package p355Qj;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19962D;

/* JADX INFO: renamed from: Qj.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4836J<T> implements InterfaceC4866h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19962D f16175a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f16176b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC4866h<T> f16177c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f16178d;

    /* JADX INFO: renamed from: Qj.J$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1", m24904f = "Limit.kt", m24905l = {59, 61}, m24906m = "emit")
    public static final class a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f16179a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C4836J<T> f16180b;

        /* JADX INFO: renamed from: c */
        public int f16181c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(C4836J<? super T> c4836j, Continuation<? super a> continuation) {
            super(continuation);
            this.f16180b = c4836j;
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f16179a = obj;
            this.f16181c |= Integer.MIN_VALUE;
            return this.f16180b.emit(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4836J(C19962D c19962d, int i10, InterfaceC4866h<? super T> interfaceC4866h, Object obj) {
        this.f16175a = c19962d;
        this.f16176b = i10;
        this.f16177c = interfaceC4866h;
        this.f16178d = obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004c, code lost:
    
        if (r5.emit(r7, r0) == r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005a, code lost:
    
        if (p649g1.C18623c.m24748c(r5, r7, r6.f16178d, r0) == r1) goto L25;
     */
    @Override // p355Qj.InterfaceC4866h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(T t9, Continuation<? super Unit> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f16181c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f16181c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, continuation);
            }
        } else {
            aVar = new a(this, continuation);
        }
        Object obj = aVar.f16179a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = aVar.f16181c;
        if (i11 != 0) {
            if (i11 == 1) {
                C8541r.m11034b(obj);
                return Unit.f64582a;
            }
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return Unit.f64582a;
        }
        C8541r.m11034b(obj);
        C19962D c19962d = this.f16175a;
        int i12 = c19962d.f64585a + 1;
        c19962d.f64585a = i12;
        int i13 = this.f16176b;
        InterfaceC4866h<T> interfaceC4866h = this.f16177c;
        if (i12 < i13) {
            aVar.f16181c = 1;
        } else {
            aVar.f16181c = 2;
        }
        return enumC18475a;
    }
}
