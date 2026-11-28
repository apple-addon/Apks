package p457W;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p170I.C2098c;
import p170I.C2126l0;
import p170I.C2137p;
import p170I.InterfaceC2049E;
import p292Nj.InterfaceC4052G;
import p295O1.C4296j;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: W.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animatePlacementDelta$1", m24904f = "LazyLayoutItemAnimation.kt", m24905l = {141, C13449BR.foregroundDrawable}, m24906m = "invokeSuspend", m24907v = 1)
public final class C7360x extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public InterfaceC2049E f24958a;

    /* JADX INFO: renamed from: b */
    public int f24959b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C7350s f24960c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C2126l0 f24961d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ long f24962e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7360x(C7350s c7350s, C2126l0 c2126l0, long j10, Continuation continuation) {
        super(2, continuation);
        this.f24960c = c7350s;
        this.f24961d = c2126l0;
        this.f24962e = j10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C7360x(this.f24960c, this.f24961d, this.f24962e, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C7360x) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0084, code lost:
    
        if (p170I.C2098c.m3480c(r8, r9, r1, r11, r14, 4) == r0) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InterfaceC2049E interfaceC2049E;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f24959b;
        final C7350s c7350s = this.f24960c;
        long j10 = this.f24962e;
        C2098c<C4296j, C2137p> c2098c = c7350s.f24915o;
        try {
            if (i10 != 0) {
                if (i10 == 1) {
                    interfaceC2049E = this.f24958a;
                    C8541r.m11034b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                int i11 = C7350s.f24900t;
                c7350s.m9803f(false);
                c7350s.f24907g = false;
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            boolean zBooleanValue = ((Boolean) c2098c.f6783d.getValue()).booleanValue();
            interfaceC2049E = this.f24961d;
            if (zBooleanValue && interfaceC2049E == null) {
                interfaceC2049E = C7364z.f24970a;
            }
            if (((Boolean) c2098c.f6783d.getValue()).booleanValue()) {
                final long jM6483c = C4296j.m6483c(c2098c.m3481d().f14583a, j10);
                C2098c<C4296j, C2137p> c2098c2 = c7350s.f24915o;
                C4296j c4296j = new C4296j(jM6483c);
                InterfaceC21233l interfaceC21233l = new InterfaceC21233l() { // from class: W.w
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj2) {
                        long jM6483c2 = C4296j.m6483c(((C4296j) ((C2098c) obj2).m3481d()).f14583a, jM6483c);
                        int i12 = C7350s.f24900t;
                        C7350s c7350s2 = c7350s;
                        c7350s2.m9804g(jM6483c2);
                        c7350s2.f24903c.invoke();
                        return Unit.f64582a;
                    }
                };
                this.f24958a = null;
                this.f24959b = 2;
            } else {
                C4296j c4296j2 = new C4296j(j10);
                this.f24958a = interfaceC2049E;
                this.f24959b = 1;
                if (c2098c.m3482e(c4296j2, this) == enumC18475a) {
                }
            }
            return enumC18475a;
            c7350s.f24903c.invoke();
            final long jM6483c2 = C4296j.m6483c(c2098c.m3481d().f14583a, j10);
            C2098c<C4296j, C2137p> c2098c3 = c7350s.f24915o;
            C4296j c4296j3 = new C4296j(jM6483c2);
            InterfaceC21233l interfaceC21233l2 = new InterfaceC21233l() { // from class: W.w
                @Override // p803oi.InterfaceC21233l
                public final Object invoke(Object obj2) {
                    long jM6483c3 = C4296j.m6483c(((C4296j) ((C2098c) obj2).m3481d()).f14583a, jM6483c2);
                    int i12 = C7350s.f24900t;
                    C7350s c7350s2 = c7350s;
                    c7350s2.m9804g(jM6483c3);
                    c7350s2.f24903c.invoke();
                    return Unit.f64582a;
                }
            };
            this.f24958a = null;
            this.f24959b = 2;
        } catch (CancellationException unused) {
        }
    }
}
