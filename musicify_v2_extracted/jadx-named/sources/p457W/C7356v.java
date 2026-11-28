package p457W;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p170I.C2098c;
import p170I.C2126l0;
import p170I.C2134o;
import p292Nj.InterfaceC4052G;
import p498Y0.C7880e;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: W.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateDisappearance$1", m24904f = "LazyLayoutItemAnimation.kt", m24905l = {C13449BR.isActivated}, m24906m = "invokeSuspend", m24907v = 1)
public final class C7356v extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f24946a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7350s f24947b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C2126l0 f24948c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C7880e f24949d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7356v(C7350s c7350s, C2126l0 c2126l0, C7880e c7880e, Continuation continuation) {
        super(2, continuation);
        this.f24947b = c7350s;
        this.f24948c = c2126l0;
        this.f24949d = c7880e;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C7356v(this.f24947b, this.f24948c, this.f24949d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C7356v) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f24946a;
        C7350s c7350s = this.f24947b;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C2098c<Float, C2134o> c2098c = c7350s.f24916p;
                Float f10 = new Float(0.0f);
                C2126l0 c2126l0 = this.f24948c;
                C7354u c7354u = new C7354u(this.f24949d, 0, c7350s);
                this.f24946a = 1;
                if (C2098c.m3480c(c2098c, f10, c2126l0, c7354u, this, 4) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            c7350s.f24911k.setValue(Boolean.TRUE);
            c7350s.m9802e(false);
            return Unit.f64582a;
        } catch (Throwable th2) {
            int i11 = C7350s.f24900t;
            c7350s.m9802e(false);
            throw th2;
        }
    }
}
