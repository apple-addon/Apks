package p469Wb;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p032Ba.C0292O;
import p048C4.C0558f;
import p292Nj.InterfaceC4052G;
import p355Qj.C4877m0;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Wb.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.ui.component.swipeactions.SwipeActionsContainerKt$SwipeActionsContainer$1$1", m24904f = "SwipeActionsContainer.kt", m24905l = {61}, m24906m = "invokeSuspend")
public final class C7450m extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f25256a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7456s f25257b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f25258c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C7435A f25259d;

    /* JADX INFO: renamed from: Wb.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f25260a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C7435A f25261b;

        public a(int i10, C7435A c7435a) {
            this.f25260a = i10;
            this.f25261b = c7435a;
        }

        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) {
            Integer num = (Integer) obj;
            if (num == null || num.intValue() != this.f25260a) {
                C7435A c7435a = this.f25261b;
                if (c7435a.f25182e.mo31756a() != 0.0f) {
                    Object objM9887h = c7435a.m9887h(continuation);
                    return objM9887h == EnumC18475a.COROUTINE_SUSPENDED ? objM9887h : Unit.f64582a;
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7450m(int i10, C7456s c7456s, C7435A c7435a, Continuation continuation) {
        super(2, continuation);
        this.f25257b = c7456s;
        this.f25258c = i10;
        this.f25259d = c7435a;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C7450m(this.f25258c, this.f25257b, this.f25259d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C7450m) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f25256a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C4877m0 c4877m0M1097l = C0558f.m1097l(new C0292O(this.f25257b, 1));
            a aVar = new a(this.f25258c, this.f25259d);
            this.f25256a = 1;
            if (c4877m0M1097l.collect(aVar, this) == enumC18475a) {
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
