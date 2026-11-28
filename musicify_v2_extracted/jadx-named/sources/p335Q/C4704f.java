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

/* JADX INFO: renamed from: Q.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.interaction.FocusInteractionKt$collectIsFocusedAsState$1$1", m24904f = "FocusInteraction.kt", m24905l = {68}, m24906m = "invokeSuspend", m24907v = 1)
public final class C4704f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f15758a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4709k f15759b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f15760c;

    /* JADX INFO: renamed from: Q.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ArrayList f15761a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC25623t0<Boolean> f15762b;

        public a(ArrayList arrayList, InterfaceC25623t0 interfaceC25623t0) {
            this.f15761a = arrayList;
            this.f15762b = interfaceC25623t0;
        }

        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) {
            InterfaceC4708j interfaceC4708j = (InterfaceC4708j) obj;
            boolean z10 = interfaceC4708j instanceof C4702d;
            ArrayList arrayList = this.f15761a;
            if (z10) {
                arrayList.add(interfaceC4708j);
            } else if (interfaceC4708j instanceof C4703e) {
                arrayList.remove(((C4703e) interfaceC4708j).f15757a);
            }
            this.f15762b.setValue(Boolean.valueOf(!arrayList.isEmpty()));
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4704f(InterfaceC4709k interfaceC4709k, InterfaceC25623t0<Boolean> interfaceC25623t0, Continuation<? super C4704f> continuation) {
        super(2, continuation);
        this.f15759b = interfaceC4709k;
        this.f15760c = interfaceC25623t0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C4704f(this.f15759b, this.f15760c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C4704f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f15758a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            ArrayList arrayList = new ArrayList();
            C4881o0 c4881o0Mo6987c = this.f15759b.mo6987c();
            a aVar = new a(arrayList, this.f15760c);
            this.f15758a = 1;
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
