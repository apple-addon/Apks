package p469Wb;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Wb.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.ui.component.swipeactions.SwipeActionsContainerKt$SwipeActionsContainer$2$1", m24904f = "SwipeActionsContainer.kt", m24905l = {73}, m24906m = "invokeSuspend")
public final class C7451n extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f25262a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f25263b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C7435A f25264c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C7456s f25265d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f25266e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7451n(boolean z10, C7435A c7435a, C7456s c7456s, int i10, Continuation<? super C7451n> continuation) {
        super(2, continuation);
        this.f25263b = z10;
        this.f25264c = c7435a;
        this.f25265d = c7456s;
        this.f25266e = i10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C7451n(this.f25263b, this.f25264c, this.f25265d, this.f25266e, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C7451n) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f25262a;
        int i11 = this.f25266e;
        C7456s c7456s = this.f25265d;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                if (!this.f25263b) {
                    C7435A c7435a = this.f25264c;
                    if (c7435a.f25182e.mo31756a() != 0.0f) {
                        this.f25262a = 1;
                        if (c7435a.m9887h(this) == enumC18475a) {
                            return enumC18475a;
                        }
                    }
                }
                return Unit.f64582a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            c7456s.m9892a(i11);
            return Unit.f64582a;
        } catch (Throwable th2) {
            c7456s.m9892a(i11);
            throw th2;
        }
    }
}
