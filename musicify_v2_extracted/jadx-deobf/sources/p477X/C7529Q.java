package p477X;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19961C;
import p170I.C2156v0;
import p170I.InterfaceC2125l;
import p293O.InterfaceC4172O0;
import p408Ta.C6402c0;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: X.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.pager.PagerState$animateScrollToPage$3", m24904f = "PagerState.kt", m24905l = {672}, m24906m = "invokeSuspend", m24907v = 1)
public final class C7529Q extends AbstractC18781i implements InterfaceC21237p<InterfaceC4172O0, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f25552a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f25553b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC7532U f25554c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f25555d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ float f25556e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC2125l<Float> f25557f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7529Q(AbstractC7532U abstractC7532U, int i10, float f10, InterfaceC2125l<Float> interfaceC2125l, Continuation<? super C7529Q> continuation) {
        super(2, continuation);
        this.f25554c = abstractC7532U;
        this.f25555d = i10;
        this.f25556e = f10;
        this.f25557f = interfaceC2125l;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C7529Q c7529q = new C7529Q(this.f25554c, this.f25555d, this.f25556e, this.f25557f, continuation);
        c7529q.f25553b = obj;
        return c7529q;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4172O0 interfaceC4172O0, Continuation<? super Unit> continuation) {
        return ((C7529Q) create(interfaceC4172O0, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        int i10;
        Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = this.f25552a;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4172O0 interfaceC4172O0 = (InterfaceC4172O0) this.f25553b;
            AbstractC7532U abstractC7532U = this.f25554c;
            C7526N c7526n = new C7526N(interfaceC4172O0, abstractC7532U);
            this.f25552a = 1;
            float f10 = C7535X.f25607a;
            int i12 = this.f25555d;
            abstractC7532U.f25588s.mo31949f(abstractC7532U.m9982k(new Integer(i12).intValue()));
            Unit unit = Unit.f64582a;
            boolean z10 = i12 > abstractC7532U.f25574e;
            int iMo8749a = (c7526n.mo8749a() - abstractC7532U.f25574e) + 1;
            if (((z10 && i12 > c7526n.mo8749a()) || (!z10 && i12 < abstractC7532U.f25574e)) && Math.abs(i12 - abstractC7532U.f25574e) >= 3) {
                if (z10) {
                    i10 = i12 - iMo8749a;
                    int i13 = abstractC7532U.f25574e;
                    if (i10 < i13) {
                        i10 = i13;
                    }
                } else {
                    int i14 = iMo8749a + i12;
                    i10 = abstractC7532U.f25574e;
                    if (i14 <= i10) {
                        i10 = i14;
                    }
                }
                c7526n.mo8751d(i10);
            }
            Object objM3533c = C2156v0.m3533c(0.0f, c7526n.mo8750b(i12) + this.f25556e, this.f25557f, new C6402c0(new C19961C(), c7526n), this, 4);
            if (objM3533c != obj2) {
                objM3533c = Unit.f64582a;
            }
            if (objM3533c == obj2) {
                return obj2;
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
