package com.apple.android.music.profiles2;

import Ck.d0;
import Ck.e0;
import Gj.w;
import N5.B;
import Nj.G;
import O.C1760l;
import Rb.I;
import S1.C2115j;
import S1.H;
import Sa.C2144s;
import Sa.C2145t;
import Yb.f;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.F;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.l;
import p020ai.r;
import p020ai.t;
import p150gi.e;
import p150gi.i;
import p242la.C5319a;
import p242la.C5360n1;
import p242la.U0;
import p308oi.p;
import p506z0.InterfaceC6988n;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/profiles2/ArtistInfoFragment;", "LYb/f;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ArtistInfoFragment extends f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f47881b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f47882a = l.b(new C2144s(this, 7));

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.profiles2.ArtistInfoFragment$PageContent$1$1", f = "ArtistInfoFragment.kt", l = {}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C5319a f47884b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C5319a c5319a, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f47884b = c5319a;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ArtistInfoFragment.this.new a(this.f47884b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            int i10 = ArtistInfoFragment.f47881b;
            ArtistInfoFragment.this.getFloatingElementsViewModel().propagate(this.f47884b);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ U0 f47885a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C5319a f47886b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ArtistInfoFragment f47887c;

        public b(U0 u9, C5319a c5319a, ArtistInfoFragment artistInfoFragment) {
            this.f47885a = u9;
            this.f47886b = c5319a;
            this.f47887c = artistInfoFragment;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                interfaceC6988n2.P(1487125568);
                ArtistInfoFragment artistInfoFragment = this.f47887c;
                boolean zC = interfaceC6988n2.C(artistInfoFragment);
                Object objA = interfaceC6988n2.A();
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                if (zC || objA == c0912a) {
                    objA = new d0(artistInfoFragment, 7);
                    interfaceC6988n2.t(objA);
                }
                p308oi.a aVar = (p308oi.a) objA;
                interfaceC6988n2.J();
                interfaceC6988n2.P(1487128396);
                boolean zC2 = interfaceC6988n2.C(artistInfoFragment);
                Object objA2 = interfaceC6988n2.A();
                if (zC2 || objA2 == c0912a) {
                    objA2 = new e0(artistInfoFragment, 11);
                    interfaceC6988n2.t(objA2);
                }
                interfaceC6988n2.J();
                C5360n1.d(this.f47885a, this.f47886b, true, aVar, (p308oi.a) objA2, interfaceC6988n2, BR.showDescription);
            }
            return Unit.f62964a;
        }
    }

    @Override // Yb.f
    public final void PageContent(InterfaceC6988n interfaceC6988n, int i10) {
        int color;
        InterfaceC6988n interfaceC6988n2;
        interfaceC6988n.P(1397853785);
        U0 u9 = (U0) this.f47882a.getValue();
        if (u9 == null) {
            interfaceC6988n.J();
            return;
        }
        float f10 = C5360n1.f64087a;
        interfaceC6988n.P(-972242802);
        Context context = (Context) interfaceC6988n.y(AndroidCompositionLocals_androidKt.f29972b);
        interfaceC6988n.P(1783909610);
        boolean zO = interfaceC6988n.O(u9);
        Object objA = interfaceC6988n.A();
        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
        if (zO || objA == c0912a) {
            int i11 = C5319a.f63843k;
            F.f51085a.getClass();
            String strConcat = u9.f63763y;
            if (strConcat == null) {
                color = -1;
            } else {
                if (!w.E(strConcat, "#", false)) {
                    strConcat = "#".concat(strConcat);
                }
                try {
                    color = Color.parseColor(strConcat);
                } catch (IllegalArgumentException unused) {
                    color = -1;
                }
            }
            objA = C5319a.C0757a.a(context, u9.f63762x, Integer.valueOf(color));
            interfaceC6988n.t(objA);
        }
        C5319a c5319a = (C5319a) objA;
        interfaceC6988n.J();
        interfaceC6988n.J();
        boolean zA = I.a(interfaceC6988n);
        interfaceC6988n.P(1914585752);
        boolean zC = interfaceC6988n.C(this) | interfaceC6988n.C(c5319a);
        Object objA2 = interfaceC6988n.A();
        if (zC || objA2 == c0912a) {
            objA2 = new a(c5319a, null);
            interfaceC6988n.t(objA2);
        }
        interfaceC6988n.J();
        V.g(c5319a, (p) objA2, interfaceC6988n);
        if (zA) {
            interfaceC6988n.P(-777269037);
            interfaceC6988n.P(1914595617);
            boolean zC2 = interfaceC6988n.C(this);
            Object objA3 = interfaceC6988n.A();
            if (zC2 || objA3 == c0912a) {
                objA3 = new B(this, 13);
                interfaceC6988n.t(objA3);
            }
            interfaceC6988n.J();
            C2115j.a((p308oi.a) objA3, new H(3, false, false), H0.i.c(1173670155, true, new b(u9, c5319a, this), interfaceC6988n), interfaceC6988n, BR.textColorOverride);
            interfaceC6988n.J();
            interfaceC6988n2 = interfaceC6988n;
        } else {
            interfaceC6988n.P(-776546365);
            interfaceC6988n.P(1914617761);
            boolean zC3 = interfaceC6988n.C(this);
            Object objA4 = interfaceC6988n.A();
            if (zC3 || objA4 == c0912a) {
                objA4 = new C2145t(this, 6);
                interfaceC6988n.t(objA4);
            }
            p308oi.a aVar = (p308oi.a) objA4;
            interfaceC6988n.J();
            interfaceC6988n.P(1914620461);
            boolean zC4 = interfaceC6988n.C(this);
            Object objA5 = interfaceC6988n.A();
            if (zC4 || objA5 == c0912a) {
                objA5 = new C1760l(this, 7);
                interfaceC6988n.t(objA5);
            }
            interfaceC6988n.J();
            interfaceC6988n2 = interfaceC6988n;
            C5360n1.d(u9, c5319a, false, aVar, (p308oi.a) objA5, interfaceC6988n2, BR.showDescription);
            interfaceC6988n2.J();
        }
        interfaceC6988n2.J();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageId() {
        U0 u9 = (U0) this.f47882a.getValue();
        if (u9 != null) {
            return u9.f63752a;
        }
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageType() {
        return "ArtistBiography";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isMetricImpressionEnabled() {
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        if (isTablet()) {
            getFloatingElementsViewModel().setTopGradientVisible(false);
            getFloatingElementsViewModel().setBottomGradientVisible(false);
        }
    }
}
