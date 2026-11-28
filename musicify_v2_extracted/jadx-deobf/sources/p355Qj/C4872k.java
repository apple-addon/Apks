package p355Qj;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p190Ij.C2430b;
import p334Pj.InterfaceC4684j;
import p334Pj.InterfaceC4696v;

/* JADX INFO: renamed from: Qj.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C4872k {

    /* JADX INFO: renamed from: Qj.k$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.FlowKt__ChannelsKt", m24904f = "Channels.kt", m24905l = {32, 33}, m24906m = "emitAllImpl$FlowKt__ChannelsKt")
    public static final class a<T> extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public InterfaceC4866h f16325a;

        /* JADX INFO: renamed from: b */
        public InterfaceC4696v f16326b;

        /* JADX INFO: renamed from: c */
        public InterfaceC4684j f16327c;

        /* JADX INFO: renamed from: d */
        public boolean f16328d;

        /* JADX INFO: renamed from: e */
        public /* synthetic */ Object f16329e;

        /* JADX INFO: renamed from: f */
        public int f16330f;

        public a() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f16329e = obj;
            this.f16330f |= Integer.MIN_VALUE;
            return C4872k.m7107a(null, null, false, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0065  */
    /* JADX WARN: Code duplicated, block: B:28:0x0066  */
    /* JADX WARN: Code duplicated, block: B:31:0x0072 A[Catch: all -> 0x0034, TRY_LEAVE, TryCatch #1 {all -> 0x0034, blocks: (B:13:0x002e, B:25:0x0055, B:29:0x006a, B:31:0x0072, B:20:0x0046, B:24:0x0051), top: B:47:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0087 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0089  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0084, code lost:
    
        if (r2.emit(r9, r0) == r1) goto L33;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0084 -> B:14:0x0031). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object m7107a(InterfaceC4866h<? super T> interfaceC4866h, InterfaceC4696v<? extends T> interfaceC4696v, boolean z10, Continuation<? super Unit> continuation) {
        a aVar;
        InterfaceC4684j<? extends T> it;
        InterfaceC4684j<? extends T> interfaceC4684j;
        InterfaceC4866h<? super T> interfaceC4866h2;
        Object objMo6969a;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f16330f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f16330f = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f16329e;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = aVar.f16330f;
        try {
            if (i11 == 0) {
                C8541r.m11034b(obj);
                if (interfaceC4866h instanceof C4831E0) {
                    throw ((C4831E0) interfaceC4866h).f16155a;
                }
                it = interfaceC4696v.iterator();
                aVar.f16325a = interfaceC4866h;
                aVar.f16326b = interfaceC4696v;
                aVar.f16327c = it;
                aVar.f16328d = z10;
                aVar.f16330f = 1;
                objMo6969a = it.mo6969a(aVar);
                if (objMo6969a == enumC18475a) {
                    interfaceC4866h2 = interfaceC4866h;
                    interfaceC4684j = it;
                    obj = objMo6969a;
                    if (!((Boolean) obj).booleanValue()) {
                        if (z10) {
                            interfaceC4696v.mo6949a(null);
                        }
                        return Unit.f64582a;
                    }
                    T next = interfaceC4684j.next();
                    aVar.f16325a = interfaceC4866h2;
                    aVar.f16326b = interfaceC4696v;
                    aVar.f16327c = interfaceC4684j;
                    aVar.f16328d = z10;
                    aVar.f16330f = 2;
                }
                return enumC18475a;
            }
            if (i11 == 1) {
                z10 = aVar.f16328d;
                interfaceC4684j = aVar.f16327c;
                interfaceC4696v = aVar.f16326b;
                interfaceC4866h2 = aVar.f16325a;
                C8541r.m11034b(obj);
                if (!((Boolean) obj).booleanValue()) {
                    if (z10) {
                        interfaceC4696v.mo6949a(null);
                    }
                    return Unit.f64582a;
                }
                T next2 = interfaceC4684j.next();
                aVar.f16325a = interfaceC4866h2;
                aVar.f16326b = interfaceC4696v;
                aVar.f16327c = interfaceC4684j;
                aVar.f16328d = z10;
                aVar.f16330f = 2;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z10 = aVar.f16328d;
                interfaceC4684j = aVar.f16327c;
                interfaceC4696v = aVar.f16326b;
                interfaceC4866h2 = aVar.f16325a;
                C8541r.m11034b(obj);
            }
            it = interfaceC4684j;
            interfaceC4866h = interfaceC4866h2;
            aVar.f16325a = interfaceC4866h;
            aVar.f16326b = interfaceC4696v;
            aVar.f16327c = it;
            aVar.f16328d = z10;
            aVar.f16330f = 1;
            objMo6969a = it.mo6969a(aVar);
            if (objMo6969a == enumC18475a) {
                interfaceC4866h2 = interfaceC4866h;
                interfaceC4684j = it;
                obj = objMo6969a;
                if (!((Boolean) obj).booleanValue()) {
                    if (z10) {
                        interfaceC4696v.mo6949a(null);
                    }
                    return Unit.f64582a;
                }
                T next3 = interfaceC4684j.next();
                aVar.f16325a = interfaceC4866h2;
                aVar.f16326b = interfaceC4696v;
                aVar.f16327c = interfaceC4684j;
                aVar.f16328d = z10;
                aVar.f16330f = 2;
            }
            return enumC18475a;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                if (z10) {
                    C2430b.m3829c(interfaceC4696v, th2);
                }
                throw th3;
            }
        }
    }
}
