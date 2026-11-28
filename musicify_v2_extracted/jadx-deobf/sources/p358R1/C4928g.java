package p358R1;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import p292Nj.InterfaceC4052G;
import p419U0.C6544d;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p874t1.C23247c;

/* JADX INFO: renamed from: R1.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.ui.viewinterop.BringIntoViewNode$requester$1$1", m24904f = "AndroidViewHolder.android.kt", m24905l = {763}, m24906m = "invokeSuspend", m24907v = 1)
public final class C4928g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f16603a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4930i f16604b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C6544d f16605c;

    /* JADX INFO: renamed from: R1.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21222a<C6544d> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C6544d f16606a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C6544d c6544d) {
            super(0);
            this.f16606a = c6544d;
        }

        @Override // p803oi.InterfaceC21222a
        public final C6544d invoke() {
            return this.f16606a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4928g(C4930i c4930i, C6544d c6544d, Continuation<? super C4928g> continuation) {
        super(2, continuation);
        this.f16604b = c4930i;
        this.f16605c = c6544d;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C4928g(this.f16604b, this.f16605c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C4928g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f16603a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            a aVar = new a(this.f16605c);
            this.f16603a = 1;
            if (C23247c.m29548a(this.f16604b, aVar, this) == enumC18475a) {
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
