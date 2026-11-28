package p448Va;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p133G3.C1491f;
import p170I.C2086X;
import p170I.C2098c;
import p170I.C2128m;
import p170I.C2134o;
import p170I.InterfaceC2125l;
import p292Nj.InterfaceC4052G;
import p295O1.C4292f;
import p408Ta.C6378G;
import p408Ta.C6423n;
import p408Ta.EnumC6409g;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Va.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.shaders.ui.bubble.MetalShaderGenerationBubbleKt$startGenerationBubbleAnimation$1", m24904f = "MetalShaderGenerationBubble.kt", m24905l = {C13449BR.tracklistGradientVisible}, m24906m = "invokeSuspend")
public final class C7070l extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f23914a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ List<C2098c<C4292f, C2134o>> f23915b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f23916c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ EnumC6409g f23917d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7070l(List<C2098c<C4292f, C2134o>> list, int i10, EnumC6409g enumC6409g, Continuation<? super C7070l> continuation) {
        super(2, continuation);
        this.f23915b = list;
        this.f23916c = i10;
        this.f23917d = enumC6409g;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C7070l(this.f23915b, this.f23916c, this.f23917d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C7070l) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        InterfaceC2125l interfaceC2125lM8652a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f23914a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C2098c<C4292f, C2134o> c2098c = this.f23915b.get(this.f23916c);
            EnumC6409g enumC6409g = this.f23917d;
            C4292f c4292f = new C4292f(C7069k.m9609h(enumC6409g));
            EnumC6409g enumC6409g2 = EnumC6409g.WAIT;
            int i11 = 2250;
            int i12 = (enumC6409g == enumC6409g2 || enumC6409g == EnumC6409g.EXIT) ? 2250 : 500;
            int i13 = i12 + 500;
            if (enumC6409g != enumC6409g2 && enumC6409g != EnumC6409g.EXIT) {
                i11 = 500;
            }
            int i14 = i13 + i11;
            int i15 = C7069k.b.f23913a[enumC6409g.ordinal()];
            if (i15 == 1 || i15 == 2 || i15 == 3) {
                List<C4292f> list = C6423n.f21617h;
                interfaceC2125lM8652a = C6378G.m8652a(0, i12, i13, i14, list.get(0), list.get(1), list.get(2), new C4292f(C7069k.m9609h(enumC6409g)));
            } else if (i15 == 4) {
                List<C4292f> list2 = C6423n.f21617h;
                interfaceC2125lM8652a = C6378G.m8652a(0, i12, i13, C1491f.m2560a(i14, i13, 4, i13), list2.get(0), list2.get(1), list2.get(2), new C4292f(C7069k.m9609h(enumC6409g)));
            } else if (i15 != 5) {
                interfaceC2125lM8652a = C2128m.m3509f(0, 0, null, 6);
            } else {
                C2086X.b bVar = new C2086X.b();
                bVar.f6754a = 500;
                bVar.m3473b(0, C6423n.f21617h.get(2)).f472b = C6423n.f21619j;
                bVar.m3473b(bVar.f6754a, new C4292f(C7069k.m9609h(enumC6409g)));
                Unit unit = Unit.f64582a;
                interfaceC2125lM8652a = new C2086X(bVar);
            }
            this.f23914a = 1;
            if (C2098c.m3480c(c2098c, c4292f, interfaceC2125lM8652a, null, this, 12) == enumC18475a) {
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
