package Va;

import I.C1231c;
import I.C1251m;
import I.C1255o;
import I.InterfaceC1249l;
import I.X;
import Nj.G;
import Ta.C2389n;
import Ta.EnumC2382g;
import com.apple.android.music.playback.BR;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.shaders.ui.bubble.MetalShaderGenerationBubbleKt$startGenerationBubbleAnimation$1", f = "MetalShaderGenerationBubble.kt", l = {BR.tracklistGradientVisible}, m = "invokeSuspend")
public final class l extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f23610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List<C1231c<O1.f, C1255o>> f23611b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f23612c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EnumC2382g f23613d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(List<C1231c<O1.f, C1255o>> list, int i10, EnumC2382g enumC2382g, Continuation<? super l> continuation) {
        super(2, continuation);
        this.f23611b = list;
        this.f23612c = i10;
        this.f23613d = enumC2382g;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new l(this.f23611b, this.f23612c, this.f23613d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((l) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        InterfaceC1249l interfaceC1249lA;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f23610a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            C1231c<O1.f, C1255o> c1231c = this.f23611b.get(this.f23612c);
            EnumC2382g enumC2382g = this.f23613d;
            O1.f fVar = new O1.f(k.h(enumC2382g));
            EnumC2382g enumC2382g2 = EnumC2382g.WAIT;
            int i11 = 2250;
            int i12 = (enumC2382g == enumC2382g2 || enumC2382g == EnumC2382g.EXIT) ? 2250 : 500;
            int i13 = i12 + 500;
            if (enumC2382g != enumC2382g2 && enumC2382g != EnumC2382g.EXIT) {
                i11 = 500;
            }
            int i14 = i13 + i11;
            int i15 = k.b.f23609a[enumC2382g.ordinal()];
            if (i15 == 1 || i15 == 2 || i15 == 3) {
                List<O1.f> list = C2389n.f21351h;
                interfaceC1249lA = Ta.G.a(0, i12, i13, i14, list.get(0), list.get(1), list.get(2), new O1.f(k.h(enumC2382g)));
            } else if (i15 == 4) {
                List<O1.f> list2 = C2389n.f21351h;
                interfaceC1249lA = Ta.G.a(0, i12, i13, G3.f.a(i14, i13, 4, i13), list2.get(0), list2.get(1), list2.get(2), new O1.f(k.h(enumC2382g)));
            } else if (i15 != 5) {
                interfaceC1249lA = C1251m.f(0, 0, null, 6);
            } else {
                X.b bVar = new X.b();
                bVar.f6689a = 500;
                bVar.b(0, C2389n.f21351h.get(2)).f500b = C2389n.f21353j;
                bVar.b(bVar.f6689a, new O1.f(k.h(enumC2382g)));
                Unit unit = Unit.f62964a;
                interfaceC1249lA = new X(bVar);
            }
            this.f23610a = 1;
            if (C1231c.c(c1231c, fVar, interfaceC1249lA, null, this, 12) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        return Unit.f62964a;
    }
}
