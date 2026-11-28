package p506z0;

import F.AbstractC1101i;
import F.P;
import F9.c;
import Fj.k;
import G4.A;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.J;
import kotlin.jvm.internal.l;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.h;
import p308oi.p;

/* JADX INFO: renamed from: z0.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.runtime.ComposePausableCompositionException$operationsSequence$1", f = "PausableComposition.kt", l = {579}, m = "invokeSuspend", v = 1)
public final class C6982k extends h implements p<k<? super String>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f86042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f86043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f86044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f86045d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f86046e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C6984l f86047f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6982k(C6984l c6984l, Continuation<? super C6982k> continuation) {
        super(2, continuation);
        this.f86047f = c6984l;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C6982k c6982k = new C6982k(this.f86047f, continuation);
        c6982k.f86046e = obj;
        return c6982k;
    }

    @Override // p308oi.p
    public final Object invoke(k<? super String> kVar, Continuation<? super Unit> continuation) {
        return ((C6982k) create(kVar, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        int i10;
        k kVar;
        int i11;
        int i12;
        String strB;
        int i13;
        int i14;
        String str;
        a aVar = a.COROUTINE_SUSPENDED;
        int i15 = this.f86045d;
        if (i15 == 0) {
            r.b(obj);
            i10 = 0;
            kVar = (k) this.f86046e;
            i11 = 0;
            i12 = 0;
        } else {
            if (i15 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i16 = this.f86044c;
            int i17 = this.f86043b;
            int i18 = this.f86042a;
            kVar = (k) this.f86046e;
            r.b(obj);
            i11 = i17;
            i12 = i16;
            i10 = i18;
        }
        while (true) {
            C6984l c6984l = this.f86047f;
            int i19 = c6984l.f86065d + 10;
            AbstractC1101i abstractC1101i = c6984l.f86064c;
            if (i10 >= Math.min(i19, abstractC1101i.f3637b)) {
                return Unit.f62964a;
            }
            int i20 = i10 + 1;
            int iB = abstractC1101i.b(i10);
            P<Object> p8 = c6984l.f86062a;
            switch (iB) {
                case 0:
                    strB = "up";
                    break;
                case 1:
                    strB = A.b(p8.b(i11), "down ");
                    i11++;
                    break;
                case 2:
                    strB = "remove " + abstractC1101i.b(i20) + ' ' + abstractC1101i.b(i10 + 2);
                    i20 = i10 + 3;
                    break;
                case 3:
                    strB = "move " + abstractC1101i.b(i20) + ' ' + abstractC1101i.b(i10 + 2) + ' ' + abstractC1101i.b(i10 + 3);
                    i20 = i10 + 4;
                    break;
                case 4:
                    strB = "clear";
                    break;
                case 5:
                    i13 = i10 + 2;
                    int iB2 = abstractC1101i.b(i20);
                    i14 = i11 + 1;
                    str = "insertBottomUp " + iB2 + ' ' + p8.b(i11);
                    i20 = i13;
                    strB = str;
                    i11 = i14;
                    break;
                case 6:
                    i13 = i10 + 2;
                    int iB3 = abstractC1101i.b(i20);
                    i14 = i11 + 1;
                    str = "insertTopDown " + iB3 + ' ' + p8.b(i11);
                    i20 = i13;
                    strB = str;
                    i11 = i14;
                    break;
                case 7:
                    Object objB = p8.b(i11);
                    l.e(objB, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
                    J.d(2, objB);
                    i11 += 2;
                    strB = "apply " + ((p) objB);
                    break;
                case 8:
                    strB = "reuse " + c6984l.f86063b.b(i12);
                    i12++;
                    break;
                case 9:
                    strB = "recompose pending";
                    break;
                default:
                    strB = c.a(iB, "unknown op: ");
                    break;
            }
            String str2 = i10 + ": " + strB;
            this.f86046e = kVar;
            this.f86042a = i20;
            this.f86043b = i11;
            this.f86044c = i12;
            this.f86045d = 1;
            if (kVar.a(str2, this) == aVar) {
                return aVar;
            }
            i10 = i20;
        }
    }
}
