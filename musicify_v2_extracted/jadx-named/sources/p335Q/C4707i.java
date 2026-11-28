package p335Q;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p355Qj.C4881o0;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Q.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.interaction.HoverInteractionKt$collectIsHoveredAsState$1$1", m24904f = "HoverInteraction.kt", m24905l = {68}, m24906m = "invokeSuspend", m24907v = 1)
public final class C4707i extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f15764a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4709k f15765b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f15766c;

    /* JADX INFO: renamed from: Q.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ArrayList f15767a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC25623t0<Boolean> f15768b;

        public a(ArrayList arrayList, InterfaceC25623t0 interfaceC25623t0) {
            this.f15767a = arrayList;
            this.f15768b = interfaceC25623t0;
        }

        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) {
            InterfaceC4708j interfaceC4708j = (InterfaceC4708j) obj;
            boolean z10 = interfaceC4708j instanceof C4705g;
            ArrayList arrayList = this.f15767a;
            if (z10) {
                arrayList.add(interfaceC4708j);
            } else if (interfaceC4708j instanceof C4706h) {
                arrayList.remove(((C4706h) interfaceC4708j).f15763a);
            }
            this.f15768b.setValue(Boolean.valueOf(!arrayList.isEmpty()));
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4707i(InterfaceC4709k interfaceC4709k, InterfaceC25623t0 interfaceC25623t0, Continuation continuation) {
        super(2, continuation);
        this.f15765b = interfaceC4709k;
        this.f15766c = interfaceC25623t0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C4707i(this.f15765b, this.f15766c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C4707i) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f15764a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            ArrayList arrayList = new ArrayList();
            C4881o0 c4881o0Mo6987c = this.f15765b.mo6987c();
            a aVar = new a(arrayList, this.f15766c);
            this.f15764a = 1;
            c4881o0Mo6987c.getClass();
            if (C4881o0.m7109l(c4881o0Mo6987c, aVar, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
    }
}
