package p920w0;

import ai.C8537n;
import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4075S;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p808p1.InterfaceC21446g;

/* JADX INFO: renamed from: w0.S4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.material3.SnackbarHostKt$SnackbarHost$1$1", m24904f = "SnackbarHost.kt", m24905l = {C13449BR.isInUberHeader}, m24906m = "invokeSuspend")
public final class C23994S4 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f80359a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC23960N4 f80360b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21446g f80361c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23994S4(InterfaceC23960N4 interfaceC23960N4, InterfaceC21446g interfaceC21446g, Continuation<? super C23994S4> continuation) {
        super(2, continuation);
        this.f80360b = interfaceC23960N4;
        this.f80361c = interfaceC21446g;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C23994S4(this.f80360b, this.f80361c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C23994S4) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        long jMo28186a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f80359a;
        InterfaceC23960N4 interfaceC23960N4 = this.f80360b;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            if (interfaceC23960N4 != null) {
                EnumC23967O4 duration = interfaceC23960N4.mo30309a().getDuration();
                boolean z10 = interfaceC23960N4.mo30309a().mo30352a() != null;
                int i11 = C24001T4.a.f80407a[duration.ordinal()];
                if (i11 == 1) {
                    jMo28186a = Long.MAX_VALUE;
                } else if (i11 == 2) {
                    jMo28186a = 10000;
                } else {
                    if (i11 != 3) {
                        throw new C8537n();
                    }
                    jMo28186a = 4000;
                }
                InterfaceC21446g interfaceC21446g = this.f80361c;
                if (interfaceC21446g != null) {
                    jMo28186a = interfaceC21446g.mo28186a(jMo28186a, z10);
                }
                this.f80359a = 1;
                if (C4075S.m6178b(jMo28186a, this) == enumC18475a) {
                    return enumC18475a;
                }
            }
            return Unit.f64582a;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C8541r.m11034b(obj);
        interfaceC23960N4.dismiss();
        return Unit.f64582a;
    }
}
