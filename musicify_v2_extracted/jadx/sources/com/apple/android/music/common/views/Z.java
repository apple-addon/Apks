package com.apple.android.music.common.views;

import Gj.C1149a;
import I.C1239g;
import I.C1251m;
import I.R0;
import S.C2062f1;
import S.C2076l;
import android.content.Context;
import android.view.View;
import com.apple.android.music.common.EmojiModel;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p312p1.AbstractC5643a;
import p312p1.i1;
import p446w0.S5;
import p506z0.H1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Z extends AbstractC5643a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final EmojiModel f42545k;
    public final p308oi.l<View, Unit> l;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.views.EmojisView$Content$2$1", f = "EmojisView.kt", l = {131}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42546a;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Z.this.new a(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f42546a;
            Z z10 = Z.this;
            if (i10 == 0) {
                p020ai.r.b(obj);
                z10.getViewModel().getAction().setValue(Boolean.TRUE);
                int i11 = Hj.a.f6551d;
                long jU = C1149a.u(z10.getViewModel().getMCompleteDuration(), Hj.c.MILLISECONDS);
                this.f42546a = 1;
                if (Nj.S.c(jU, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            z10.getOnAnimationFinished().invoke(z10);
            return Unit.f62964a;
        }
    }

    public Z(Context context, EmojiModel emojiModel, p308oi.l lVar) {
        super(context, null, 0);
        this.f42545k = emojiModel;
        this.l = lVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [kotlin.coroutines.Continuation] */
    @Override // p312p1.AbstractC5643a
    public final void a(InterfaceC6988n interfaceC6988n, int i10) {
        String str;
        Z z10 = this;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        interfaceC6988n2.P(-88975675);
        z10.setViewCompositionStrategy(i1.c.f67935a);
        O0.i.a aVar = O0.i.a.f14365a;
        O0.i iVarD = C2062f1.d(aVar, 1.0f);
        boolean z11 = false;
        InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
        int iHashCode = Long.hashCode(interfaceC6988n2.m());
        p506z0.J0 j0Q = interfaceC6988n2.q();
        O0.i iVarC = O0.h.c(iVarD, interfaceC6988n2);
        InterfaceC5563g.f66765I.getClass();
        o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
        I.B b10 = null;
        if (interfaceC6988n2.k() == null) {
            Nj.K.g();
            throw null;
        }
        interfaceC6988n2.G();
        if (interfaceC6988n2.g()) {
            interfaceC6988n2.H(aVar2);
        } else {
            interfaceC6988n2.r();
        }
        H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n2);
        H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
        H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
        H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
        H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
        interfaceC6988n2.P(-1538624876);
        EmojiModel emojiModel = z10.f42545k;
        int numberOfEmojis = emojiModel.getNumberOfEmojis();
        int i11 = 0;
        while (true) {
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (i11 >= numberOfEmojis) {
                ?? r10 = b10;
                interfaceC6988n2.J();
                interfaceC6988n2.u();
                Unit unit = Unit.f62964a;
                interfaceC6988n2.P(1656898777);
                boolean zC = interfaceC6988n2.C(this);
                Object objA = interfaceC6988n2.A();
                if (zC || objA == c0912a) {
                    objA = new a(r10);
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                p506z0.V.g(unit, (p308oi.p) objA, interfaceC6988n2);
                interfaceC6988n2.J();
                return;
            }
            if (emojiModel.getEmojiMap().get(Integer.valueOf(i11)) == null) {
                str = (String) p042bi.v.w0(emojiModel.getEmojiList(), p387si.c.f75702a);
                emojiModel.getEmojiMap().put(Integer.valueOf(i11), str);
            } else {
                str = emojiModel.getEmojiMap().get(Integer.valueOf(i11));
            }
            String str2 = str;
            p425ui.f fVar = emojiModel.getMRandomXList().get(i11);
            si.c.a random = p387si.c.f75702a;
            kotlin.jvm.internal.l.g(fVar, "<this>");
            kotlin.jvm.internal.l.g(random, "random");
            try {
                int iL = com.apple.android.music.library3.librarypin.o.l(random, fVar);
                O0.i iVarF = C2062f1.f(C2062f1.s(aVar, emojiModel.getMBoxSize()), emojiModel.getMBoxSize());
                emojiModel.getAction().getValue().booleanValue();
                O0.i iVarB = S.D0.b(iVarF, ((O1.f) C1239g.a(iL, C1251m.f(emojiModel.getMDurationMillis(), emojiModel.getMDelayMillis().get(i11).intValue(), b10, 4), null, interfaceC6988n2, 0, 12).getValue()).f14397a, ((O1.f) C1239g.a(emojiModel.getAction().getValue().booleanValue() ? emojiModel.getPosYDp() - emojiModel.getAnimationVerticalDistance() : emojiModel.getPosYDp(), new R0(emojiModel.getMDurationMillis(), emojiModel.getMDelayMillis().get(i11).intValue(), I.D.f6596c), null, interfaceC6988n, 0, 12).getValue()).f14397a);
                InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(O0.c.a.f14346h, z11);
                int iHashCode2 = Long.hashCode(interfaceC6988n.m());
                p506z0.J0 j0Q2 = interfaceC6988n.q();
                O0.i iVarC2 = O0.h.c(iVarB, interfaceC6988n);
                InterfaceC5563g.f66765I.getClass();
                o1.E.a aVar3 = InterfaceC5563g.a.f66767b;
                if (interfaceC6988n.k() == null) {
                    Nj.K.g();
                    throw null;
                }
                interfaceC6988n.G();
                if (interfaceC6988n.g()) {
                    interfaceC6988n.H(aVar3);
                } else {
                    interfaceC6988n.r();
                }
                H1.c(interfaceC5434a0D2, InterfaceC5563g.a.f66771f, interfaceC6988n);
                H1.c(j0Q2, InterfaceC5563g.a.f66770e, interfaceC6988n);
                H1.a(interfaceC6988n, Integer.valueOf(iHashCode2), InterfaceC5563g.a.f66772g);
                H1.b(interfaceC6988n, InterfaceC5563g.a.f66773h);
                H1.c(iVarC2, InterfaceC5563g.a.f66769d, interfaceC6988n);
                O0.i iVarF2 = C2062f1.f(C2062f1.s(aVar, emojiModel.getMSize()), emojiModel.getMTextHeight());
                float f10 = emojiModel.getAction().getValue().booleanValue() ? 0.0f : 1.0f;
                interfaceC6988n.P(-9736565);
                boolean zC2 = interfaceC6988n.C(z10) | interfaceC6988n.e(i11);
                Object objA2 = interfaceC6988n.A();
                if (zC2 || objA2 == c0912a) {
                    objA2 = new Ta.W(i11, 1, z10);
                    interfaceC6988n.t(objA2);
                }
                interfaceC6988n.J();
                O0.i iVarD2 = R6.b.d(iVarF2, ((Number) C1239g.b(f10, C1251m.b((p308oi.l) objA2), null, interfaceC6988n, 0, 28).getValue()).floatValue());
                float f11 = emojiModel.getAction().getValue().booleanValue() ? 1.0f : 0.0f;
                interfaceC6988n.P(-9712921);
                boolean zC3 = interfaceC6988n.C(z10) | interfaceC6988n.e(i11);
                Object objA3 = interfaceC6988n.A();
                if (zC3 || objA3 == c0912a) {
                    objA3 = new U5.P(i11, 2, z10);
                    interfaceC6988n.t(objA3);
                }
                interfaceC6988n.J();
                float fFloatValue = ((Number) C1239g.b(f11, C1251m.b((p308oi.l) objA3), null, interfaceC6988n, 0, 28).getValue()).floatValue();
                O0.i iVarI = F3.m.I(iVarD2, fFloatValue, fFloatValue);
                kotlin.jvm.internal.l.d(str2);
                S5.b("\n".concat(str2), iVarI, 0L, O1.q.k(emojiModel.getTextSize()), null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, null, interfaceC6988n, 0, 0, 261100);
                interfaceC6988n2 = interfaceC6988n;
                interfaceC6988n2.u();
                i11++;
                b10 = null;
                emojiModel = emojiModel;
                z11 = z11;
                numberOfEmojis = numberOfEmojis;
                aVar = aVar;
                z10 = this;
            } catch (IllegalArgumentException e10) {
                throw new NoSuchElementException(e10.getMessage());
            }
        }
    }

    public final p308oi.l<View, Unit> getOnAnimationFinished() {
        return this.l;
    }

    public final EmojiModel getViewModel() {
        return this.f42545k;
    }
}
