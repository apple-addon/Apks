package com.apple.android.music.profiles2;

import ai.C8535l;
import ai.C8541r;
import ai.C8543t;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15493F;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import la.C20198U0;
import la.C20215a;
import la.C20269n1;
import p064Ck.C0685d0;
import p064Ck.C0687e0;
import p149Gj.C1732w;
import p151H0.C1853i;
import p279N5.C3847B;
import p292Nj.InterfaceC4052G;
import p293O.C4227l;
import p368Rb.C5054I;
import p379S1.C5684H;
import p379S1.C5707j;
import p388Sa.C5814s;
import p388Sa.C5815t;
import p508Yb.AbstractC7972f;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.C25555V;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/profiles2/ArtistInfoFragment;", "LYb/f;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ArtistInfoFragment extends AbstractC7972f {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f49171b = 0;

    /* JADX INFO: renamed from: a */
    public final C8543t f49172a = C8535l.m11031b(new C5814s(this, 7));

    /* JADX INFO: renamed from: com.apple.android.music.profiles2.ArtistInfoFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.profiles2.ArtistInfoFragment$PageContent$1$1", m24904f = "ArtistInfoFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C14128a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C20215a f49174b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14128a(C20215a c20215a, Continuation<? super C14128a> continuation) {
            super(2, continuation);
            this.f49174b = c20215a;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ArtistInfoFragment.this.new C14128a(this.f49174b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14128a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            int i10 = ArtistInfoFragment.f49171b;
            ArtistInfoFragment.this.getFloatingElementsViewModel().propagate(this.f49174b);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles2.ArtistInfoFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14129b implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C20198U0 f49175a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C20215a f49176b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ ArtistInfoFragment f49177c;

        public C14129b(C20198U0 c20198u0, C20215a c20215a, ArtistInfoFragment artistInfoFragment) {
            this.f49175a = c20198u0;
            this.f49176b = c20215a;
            this.f49177c = artistInfoFragment;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                interfaceC25604n2.mo31810P(1487125568);
                ArtistInfoFragment artistInfoFragment = this.f49177c;
                boolean zMo31797C = interfaceC25604n2.mo31797C(artistInfoFragment);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                if (zMo31797C || objMo31795A == c26305a) {
                    objMo31795A = new C0685d0(artistInfoFragment, 7);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A;
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(1487128396);
                boolean zMo31797C2 = interfaceC25604n2.mo31797C(artistInfoFragment);
                Object objMo31795A2 = interfaceC25604n2.mo31795A();
                if (zMo31797C2 || objMo31795A2 == c26305a) {
                    objMo31795A2 = new C0687e0(artistInfoFragment, 11);
                    interfaceC25604n2.mo31830t(objMo31795A2);
                }
                interfaceC25604n2.mo31804J();
                C20269n1.m26754d(this.f49175a, this.f49176b, true, interfaceC21222a, (InterfaceC21222a) objMo31795A2, interfaceC25604n2, C13449BR.showDescription);
            }
            return Unit.f64582a;
        }
    }

    @Override // p508Yb.AbstractC7972f
    public final void PageContent(InterfaceC25604n interfaceC25604n, int i10) {
        int color;
        InterfaceC25604n interfaceC25604n2;
        interfaceC25604n.mo31810P(1397853785);
        C20198U0 c20198u0 = (C20198U0) this.f49172a.getValue();
        if (c20198u0 == null) {
            interfaceC25604n.mo31804J();
            return;
        }
        float f10 = C20269n1.f65725a;
        interfaceC25604n.mo31810P(-972242802);
        Context context = (Context) interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
        interfaceC25604n.mo31810P(1783909610);
        boolean zMo31809O = interfaceC25604n.mo31809O(c20198u0);
        Object objMo31795A = interfaceC25604n.mo31795A();
        InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
        if (zMo31809O || objMo31795A == c26305a) {
            int i11 = C20215a.f65477k;
            C15493F.f52463a.getClass();
            String strConcat = c20198u0.f65396y;
            if (strConcat == null) {
                color = -1;
            } else {
                if (!C1732w.m2973E(strConcat, "#", false)) {
                    strConcat = "#".concat(strConcat);
                }
                try {
                    color = Color.parseColor(strConcat);
                } catch (IllegalArgumentException unused) {
                    color = -1;
                }
            }
            objMo31795A = C20215a.a.m26708a(context, c20198u0.f65395x, Integer.valueOf(color));
            interfaceC25604n.mo31830t(objMo31795A);
        }
        C20215a c20215a = (C20215a) objMo31795A;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31804J();
        boolean zM7345a = C5054I.m7345a(interfaceC25604n);
        interfaceC25604n.mo31810P(1914585752);
        boolean zMo31797C = interfaceC25604n.mo31797C(this) | interfaceC25604n.mo31797C(c20215a);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (zMo31797C || objMo31795A2 == c26305a) {
            objMo31795A2 = new C14128a(c20215a, null);
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        interfaceC25604n.mo31804J();
        C25555V.m31754g(c20215a, (InterfaceC21237p) objMo31795A2, interfaceC25604n);
        if (zM7345a) {
            interfaceC25604n.mo31810P(-777269037);
            interfaceC25604n.mo31810P(1914595617);
            boolean zMo31797C2 = interfaceC25604n.mo31797C(this);
            Object objMo31795A3 = interfaceC25604n.mo31795A();
            if (zMo31797C2 || objMo31795A3 == c26305a) {
                objMo31795A3 = new C3847B(this, 13);
                interfaceC25604n.mo31830t(objMo31795A3);
            }
            interfaceC25604n.mo31804J();
            C5707j.m8286a((InterfaceC21222a) objMo31795A3, new C5684H(3, false, false), C1853i.m3073c(1173670155, true, new C14129b(c20198u0, c20215a, this), interfaceC25604n), interfaceC25604n, C13449BR.textColorOverride);
            interfaceC25604n.mo31804J();
            interfaceC25604n2 = interfaceC25604n;
        } else {
            interfaceC25604n.mo31810P(-776546365);
            interfaceC25604n.mo31810P(1914617761);
            boolean zMo31797C3 = interfaceC25604n.mo31797C(this);
            Object objMo31795A4 = interfaceC25604n.mo31795A();
            if (zMo31797C3 || objMo31795A4 == c26305a) {
                objMo31795A4 = new C5815t(this, 6);
                interfaceC25604n.mo31830t(objMo31795A4);
            }
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A4;
            interfaceC25604n.mo31804J();
            interfaceC25604n.mo31810P(1914620461);
            boolean zMo31797C4 = interfaceC25604n.mo31797C(this);
            Object objMo31795A5 = interfaceC25604n.mo31795A();
            if (zMo31797C4 || objMo31795A5 == c26305a) {
                objMo31795A5 = new C4227l(this, 7);
                interfaceC25604n.mo31830t(objMo31795A5);
            }
            interfaceC25604n.mo31804J();
            interfaceC25604n2 = interfaceC25604n;
            C20269n1.m26754d(c20198u0, c20215a, false, interfaceC21222a, (InterfaceC21222a) objMo31795A5, interfaceC25604n2, C13449BR.showDescription);
            interfaceC25604n2.mo31804J();
        }
        interfaceC25604n2.mo31804J();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        C20198U0 c20198u0 = (C20198U0) this.f49172a.getValue();
        if (c20198u0 != null) {
            return c20198u0.f65384a;
        }
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        return "ArtistBiography";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final boolean isMetricImpressionEnabled() {
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        if (isTablet()) {
            getFloatingElementsViewModel().setTopGradientVisible(false);
            getFloatingElementsViewModel().setBottomGradientVisible(false);
        }
    }
}
