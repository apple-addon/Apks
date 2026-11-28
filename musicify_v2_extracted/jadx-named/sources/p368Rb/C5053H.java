package p368Rb;

import ai.C8541r;
import android.content.Context;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Rb.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.ui.UtilsKt$systemMotionEnabledFlow$2", m24904f = "Utils.kt", m24905l = {C13449BR.isTrackActionVisible}, m24906m = "invokeSuspend")
public final class C5053H extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super Boolean>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f17202a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f17203b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Context f17204c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5053H(Context context, Continuation<? super C5053H> continuation) {
        super(2, continuation);
        this.f17204c = context;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C5053H c5053h = new C5053H(this.f17204c, continuation);
        c5053h.f17203b = obj;
        return c5053h;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4866h<? super Boolean> interfaceC4866h, Continuation<? super Unit> continuation) {
        return ((C5053H) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f17202a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4866h interfaceC4866h = (InterfaceC4866h) this.f17203b;
            Context context = this.f17204c;
            C19981l.m26522d(context);
            Boolean boolValueOf = Boolean.valueOf(C5054I.m7346b(context));
            this.f17202a = 1;
            if (interfaceC4866h.emit(boolValueOf, this) == enumC18475a) {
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
