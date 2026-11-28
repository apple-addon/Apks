package com.apple.android.music.common.views;

import ai.C8541r;
import android.content.Context;
import android.view.View;
import bi.C10083v;
import com.apple.android.music.common.EmojiModel;
import com.apple.android.music.library3.librarypin.C13017o;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p112F3.C1255m;
import p149Gj.C1710a;
import p169Hj.C2035a;
import p169Hj.EnumC2037c;
import p170I.C2047D;
import p170I.C2075R0;
import p170I.C2110g;
import p170I.C2128m;
import p170I.InterfaceC2043B;
import p214K1.C3076h;
import p292Nj.C4060K;
import p292Nj.C4075S;
import p292Nj.InterfaceC4052G;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p295O1.C4303q;
import p363R6.C5033b;
import p377S.C5522D0;
import p377S.C5589f1;
import p377S.C5605l;
import p408Ta.C6393W;
import p424U5.C6632P;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.AbstractC21428a;
import p808p1.InterfaceC21454i1;
import p902ui.C23535f;
import p920w0.C23995S5;
import p984z0.C25528H1;
import p984z0.C25555V;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import si.AbstractC23209c;

/* JADX INFO: renamed from: com.apple.android.music.common.views.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12120Z extends AbstractC21428a {

    /* JADX INFO: renamed from: k */
    public final EmojiModel f43749k;

    /* JADX INFO: renamed from: l */
    public final InterfaceC21233l<View, Unit> f43750l;

    /* JADX INFO: renamed from: com.apple.android.music.common.views.Z$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.views.EmojisView$Content$2$1", m24904f = "EmojisView.kt", m24905l = {131}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43751a;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C12120Z.this.new a(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43751a;
            C12120Z c12120z = C12120Z.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                c12120z.getViewModel().getAction().setValue(Boolean.TRUE);
                int i11 = C2035a.f6615d;
                long jM2907u = C1710a.m2907u(c12120z.getViewModel().getMCompleteDuration(), EnumC2037c.MILLISECONDS);
                this.f43751a = 1;
                if (C4075S.m6179c(jM2907u, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            c12120z.getOnAnimationFinished().invoke(c12120z);
            return Unit.f64582a;
        }
    }

    public C12120Z(Context context, EmojiModel emojiModel, InterfaceC21233l interfaceC21233l) {
        super(context, null, 0);
        this.f43749k = emojiModel;
        this.f43750l = interfaceC21233l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [kotlin.coroutines.Continuation] */
    @Override // p808p1.AbstractC21428a
    /* JADX INFO: renamed from: a */
    public final void mo8275a(InterfaceC25604n interfaceC25604n, int i10) {
        String str;
        C12120Z c12120z = this;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        interfaceC25604n2.mo31810P(-88975675);
        c12120z.setViewCompositionStrategy(InterfaceC21454i1.c.f69620a);
        InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
        InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(aVar, 1.0f);
        boolean z10 = false;
        InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
        int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
        InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
        InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8193d, interfaceC25604n2);
        InterfaceC21000g.f68439I.getClass();
        C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
        InterfaceC2043B interfaceC2043B = null;
        if (interfaceC25604n2.mo31821k() == null) {
            C4060K.m6155g();
            throw null;
        }
        interfaceC25604n2.mo31801G();
        if (interfaceC25604n2.mo31817g()) {
            interfaceC25604n2.mo31802H(aVar2);
        } else {
            interfaceC25604n2.mo31828r();
        }
        C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n2);
        C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
        C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
        C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
        C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
        interfaceC25604n2.mo31810P(-1538624876);
        EmojiModel emojiModel = c12120z.f43749k;
        int numberOfEmojis = emojiModel.getNumberOfEmojis();
        int i11 = 0;
        while (true) {
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (i11 >= numberOfEmojis) {
                ?? r10 = interfaceC2043B;
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31831u();
                Unit unit = Unit.f64582a;
                interfaceC25604n2.mo31810P(1656898777);
                boolean zMo31797C = interfaceC25604n2.mo31797C(this);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31797C || objMo31795A == c26305a) {
                    objMo31795A = new a(r10);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                C25555V.m31754g(unit, (InterfaceC21237p) objMo31795A, interfaceC25604n2);
                interfaceC25604n2.mo31804J();
                return;
            }
            if (emojiModel.getEmojiMap().get(Integer.valueOf(i11)) == null) {
                str = (String) C10083v.m14467w0(emojiModel.getEmojiList(), AbstractC23209c.f77436a);
                emojiModel.getEmojiMap().put(Integer.valueOf(i11), str);
            } else {
                str = emojiModel.getEmojiMap().get(Integer.valueOf(i11));
            }
            String str2 = str;
            C23535f c23535f = emojiModel.getMRandomXList().get(i11);
            AbstractC23209c.a random = AbstractC23209c.f77436a;
            C19981l.m26525g(c23535f, "<this>");
            C19981l.m26525g(random, "random");
            try {
                int iM16737l = C13017o.m16737l(random, c23535f);
                InterfaceC4280i interfaceC4280iM8195f = C5589f1.m8195f(C5589f1.m8208s(aVar, emojiModel.getMBoxSize()), emojiModel.getMBoxSize());
                emojiModel.getAction().getValue().booleanValue();
                InterfaceC4280i interfaceC4280iM8128b = C5522D0.m8128b(interfaceC4280iM8195f, ((C4292f) C2110g.m3486a(iM16737l, C2128m.m3509f(emojiModel.getMDurationMillis(), emojiModel.getMDelayMillis().get(i11).intValue(), interfaceC2043B, 4), null, interfaceC25604n2, 0, 12).getValue()).f14580a, ((C4292f) C2110g.m3486a(emojiModel.getAction().getValue().booleanValue() ? emojiModel.getPosYDp() - emojiModel.getAnimationVerticalDistance() : emojiModel.getPosYDp(), new C2075R0(emojiModel.getMDurationMillis(), emojiModel.getMDelayMillis().get(i11).intValue(), C2047D.f6661c), null, interfaceC25604n, 0, 12).getValue()).f14580a);
                InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(InterfaceC4274c.a.f14527h, z10);
                int iHashCode2 = Long.hashCode(interfaceC25604n.mo31823m());
                InterfaceC25533J0 interfaceC25533J0Mo31827q2 = interfaceC25604n.mo31827q();
                InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8128b, interfaceC25604n);
                InterfaceC21000g.f68439I.getClass();
                C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
                if (interfaceC25604n.mo31821k() == null) {
                    C4060K.m6155g();
                    throw null;
                }
                interfaceC25604n.mo31801G();
                if (interfaceC25604n.mo31817g()) {
                    interfaceC25604n.mo31802H(aVar3);
                } else {
                    interfaceC25604n.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d2, InterfaceC21000g.a.f68445f, interfaceC25604n);
                C25528H1.m31692c(interfaceC25533J0Mo31827q2, InterfaceC21000g.a.f68444e, interfaceC25604n);
                C25528H1.m31690a(interfaceC25604n, Integer.valueOf(iHashCode2), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(interfaceC25604n, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c2, InterfaceC21000g.a.f68443d, interfaceC25604n);
                InterfaceC4280i interfaceC4280iM8195f2 = C5589f1.m8195f(C5589f1.m8208s(aVar, emojiModel.getMSize()), emojiModel.getMTextHeight());
                float f10 = emojiModel.getAction().getValue().booleanValue() ? 0.0f : 1.0f;
                interfaceC25604n.mo31810P(-9736565);
                boolean zMo31797C2 = interfaceC25604n.mo31797C(c12120z) | interfaceC25604n.mo31815e(i11);
                Object objMo31795A2 = interfaceC25604n.mo31795A();
                if (zMo31797C2 || objMo31795A2 == c26305a) {
                    objMo31795A2 = new C6393W(i11, 1, c12120z);
                    interfaceC25604n.mo31830t(objMo31795A2);
                }
                interfaceC25604n.mo31804J();
                InterfaceC4280i interfaceC4280iM7328d = C5033b.m7328d(interfaceC4280iM8195f2, ((Number) C2110g.m3487b(f10, C2128m.m3505b((InterfaceC21233l) objMo31795A2), null, interfaceC25604n, 0, 28).getValue()).floatValue());
                float f11 = emojiModel.getAction().getValue().booleanValue() ? 1.0f : 0.0f;
                interfaceC25604n.mo31810P(-9712921);
                boolean zMo31797C3 = interfaceC25604n.mo31797C(c12120z) | interfaceC25604n.mo31815e(i11);
                Object objMo31795A3 = interfaceC25604n.mo31795A();
                if (zMo31797C3 || objMo31795A3 == c26305a) {
                    objMo31795A3 = new C6632P(i11, 2, c12120z);
                    interfaceC25604n.mo31830t(objMo31795A3);
                }
                interfaceC25604n.mo31804J();
                float fFloatValue = ((Number) C2110g.m3487b(f11, C2128m.m3505b((InterfaceC21233l) objMo31795A3), null, interfaceC25604n, 0, 28).getValue()).floatValue();
                InterfaceC4280i interfaceC4280iM2184I = C1255m.m2184I(interfaceC4280iM7328d, fFloatValue, fFloatValue);
                C19981l.m26522d(str2);
                C23995S5.m30325b("\n".concat(str2), interfaceC4280iM2184I, 0L, C4303q.m6512k(emojiModel.getTextSize()), null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, null, interfaceC25604n, 0, 0, 261100);
                interfaceC25604n2 = interfaceC25604n;
                interfaceC25604n2.mo31831u();
                i11++;
                interfaceC2043B = null;
                emojiModel = emojiModel;
                z10 = z10;
                numberOfEmojis = numberOfEmojis;
                aVar = aVar;
                c12120z = this;
            } catch (IllegalArgumentException e10) {
                throw new NoSuchElementException(e10.getMessage());
            }
        }
    }

    public final InterfaceC21233l<View, Unit> getOnAnimationFinished() {
        return this.f43750l;
    }

    public final EmojiModel getViewModel() {
        return this.f43749k;
    }
}
