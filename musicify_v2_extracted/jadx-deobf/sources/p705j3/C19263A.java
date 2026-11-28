package p705j3;

import ai.C8541r;
import android.content.Context;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4054H;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: j3.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.glance.session.SessionWorkerKt$runSession$effectExceptionHandler$1$1", m24904f = "SessionWorker.kt", m24905l = {C13449BR.iconDrawable}, m24906m = "invokeSuspend", m24907v = 1)
public final class C19263A extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f61571a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC19283j f61572b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Context f61573c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Throwable f61574d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC19269G f61575e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19263A(AbstractC19283j abstractC19283j, Context context, Throwable th2, InterfaceC19269G interfaceC19269G, Continuation<? super C19263A> continuation) {
        super(2, continuation);
        this.f61572b = abstractC19283j;
        this.f61573c = context;
        this.f61574d = th2;
        this.f61575e = interfaceC19269G;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C19263A(this.f61572b, this.f61573c, this.f61574d, this.f61575e, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C19263A) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f61571a;
        Throwable th2 = this.f61574d;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f61571a = 1;
            AbstractC19283j abstractC19283j = this.f61572b;
            abstractC19283j.f61654c.set(true);
            Unit unitMo10662c = abstractC19283j.mo10662c(this.f61573c, th2);
            if (unitMo10662c != enumC18475a) {
                unitMo10662c = Unit.f64582a;
            }
            if (unitMo10662c == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        C4054H.m6144c(this.f61575e, "Error in composition effect coroutine", th2);
        return Unit.f64582a;
    }
}
