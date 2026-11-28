package p822q0;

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

/* JADX INFO: renamed from: q0.J0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.material.SnackbarHostKt$SnackbarHost$1$1", m24904f = "SnackbarHost.kt", m24905l = {C13449BR.heroOverlayTitle}, m24906m = "invokeSuspend", m24907v = 1)
public final class C21748J0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f70668a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21738E0 f70669b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21446g f70670c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21748J0(InterfaceC21738E0 interfaceC21738E0, InterfaceC21446g interfaceC21446g, Continuation<? super C21748J0> continuation) {
        super(2, continuation);
        this.f70669b = interfaceC21738E0;
        this.f70670c = interfaceC21446g;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C21748J0(this.f70669b, this.f70670c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C21748J0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        long jMo28186a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f70668a;
        InterfaceC21738E0 interfaceC21738E0 = this.f70669b;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            if (interfaceC21738E0 != null) {
                EnumC21740F0 duration = interfaceC21738E0.getDuration();
                boolean z10 = interfaceC21738E0.m28462a() != null;
                int i11 = C21750K0.a.f70672a[duration.ordinal()];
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
                InterfaceC21446g interfaceC21446g = this.f70670c;
                if (interfaceC21446g != null) {
                    jMo28186a = interfaceC21446g.mo28186a(jMo28186a, z10);
                }
                this.f70668a = 1;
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
        interfaceC21738E0.dismiss();
        return Unit.f64582a;
    }
}
