package p984z0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18780h;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19968J;
import kotlin.jvm.internal.C19981l;
import p108F.AbstractC1189P;
import p108F.AbstractC1214i;
import p118F9.C1357c;
import p128Fj.AbstractC1462k;
import p134G4.C1505A;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: z0.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.runtime.ComposePausableCompositionException$operationsSequence$1", m24904f = "PausableComposition.kt", m24905l = {579}, m24906m = "invokeSuspend", m24907v = 1)
public final class C25595k extends AbstractC18780h implements InterfaceC21237p<AbstractC1462k<? super String>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f87951a;

    /* JADX INFO: renamed from: b */
    public int f87952b;

    /* JADX INFO: renamed from: c */
    public int f87953c;

    /* JADX INFO: renamed from: d */
    public int f87954d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f87955e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C25598l f87956f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25595k(C25598l c25598l, Continuation<? super C25595k> continuation) {
        super(2, continuation);
        this.f87956f = c25598l;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C25595k c25595k = new C25595k(this.f87956f, continuation);
        c25595k.f87955e = obj;
        return c25595k;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(AbstractC1462k<? super String> abstractC1462k, Continuation<? super Unit> continuation) {
        return ((C25595k) create(abstractC1462k, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        int i10;
        AbstractC1462k abstractC1462k;
        int i11;
        int i12;
        String strM2595b;
        int i13;
        int i14;
        String str;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i15 = this.f87954d;
        if (i15 == 0) {
            C8541r.m11034b(obj);
            i10 = 0;
            abstractC1462k = (AbstractC1462k) this.f87955e;
            i11 = 0;
            i12 = 0;
        } else {
            if (i15 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i16 = this.f87953c;
            int i17 = this.f87952b;
            int i18 = this.f87951a;
            abstractC1462k = (AbstractC1462k) this.f87955e;
            C8541r.m11034b(obj);
            i11 = i17;
            i12 = i16;
            i10 = i18;
        }
        while (true) {
            C25598l c25598l = this.f87956f;
            int i19 = c25598l.f87975d + 10;
            AbstractC1214i abstractC1214i = c25598l.f87974c;
            if (i10 >= Math.min(i19, abstractC1214i.f3647b)) {
                return Unit.f64582a;
            }
            int i20 = i10 + 1;
            int iM2115b = abstractC1214i.m2115b(i10);
            AbstractC1189P<Object> abstractC1189P = c25598l.f87972a;
            switch (iM2115b) {
                case 0:
                    strM2595b = "up";
                    break;
                case 1:
                    strM2595b = C1505A.m2595b(abstractC1189P.m2061b(i11), "down ");
                    i11++;
                    break;
                case 2:
                    strM2595b = "remove " + abstractC1214i.m2115b(i20) + ' ' + abstractC1214i.m2115b(i10 + 2);
                    i20 = i10 + 3;
                    break;
                case 3:
                    strM2595b = "move " + abstractC1214i.m2115b(i20) + ' ' + abstractC1214i.m2115b(i10 + 2) + ' ' + abstractC1214i.m2115b(i10 + 3);
                    i20 = i10 + 4;
                    break;
                case 4:
                    strM2595b = "clear";
                    break;
                case 5:
                    i13 = i10 + 2;
                    int iM2115b2 = abstractC1214i.m2115b(i20);
                    i14 = i11 + 1;
                    str = "insertBottomUp " + iM2115b2 + ' ' + abstractC1189P.m2061b(i11);
                    i20 = i13;
                    strM2595b = str;
                    i11 = i14;
                    break;
                case 6:
                    i13 = i10 + 2;
                    int iM2115b3 = abstractC1214i.m2115b(i20);
                    i14 = i11 + 1;
                    str = "insertTopDown " + iM2115b3 + ' ' + abstractC1189P.m2061b(i11);
                    i20 = i13;
                    strM2595b = str;
                    i11 = i14;
                    break;
                case 7:
                    Object objM2061b = abstractC1189P.m2061b(i11);
                    C19981l.m26523e(objM2061b, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
                    C19968J.m26506d(2, objM2061b);
                    i11 += 2;
                    strM2595b = "apply " + ((InterfaceC21237p) objM2061b);
                    break;
                case 8:
                    strM2595b = "reuse " + c25598l.f87973b.m2061b(i12);
                    i12++;
                    break;
                case 9:
                    strM2595b = "recompose pending";
                    break;
                default:
                    strM2595b = C1357c.m2282a(iM2115b, "unknown op: ");
                    break;
            }
            String str2 = i10 + ": " + strM2595b;
            this.f87955e = abstractC1462k;
            this.f87951a = i20;
            this.f87952b = i11;
            this.f87953c = i12;
            this.f87954d = 1;
            if (abstractC1462k.mo2501a(str2, this) == enumC18475a) {
                return enumC18475a;
            }
            i10 = i20;
        }
    }
}
