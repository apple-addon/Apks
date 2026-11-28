package com.apple.android.music.collection.mediaapi.fragment;

import android.content.Context;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p368Rb.C5068n;
import p568bc.C9922g;
import p568bc.C9923h;
import p803oi.InterfaceC21237p;
import p920w0.C23995S5;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10820H {

    /* JADX INFO: renamed from: a */
    public static final C1852h f39904a = new C1852h(1894727151, a.f39906a, false);

    /* JADX INFO: renamed from: b */
    public static final C1852h f39905b = new C1852h(237866298, b.f39907a, false);

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.H$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f39906a = new a();

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.H$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final b f39907a = new b();

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                String string = ((Context) interfaceC25604n2.mo31835y(AndroidCompositionLocals_androidKt.f30409b)).getString(R.string.playlist_description_hint);
                C19981l.m26524f(string, "getString(...)");
                C23995S5.m30325b(string, null, C9923h.f36351w0, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36266t.m24823d(interfaceC25604n2), interfaceC25604n2, C13449BR.showDescription, 0, 131066);
            }
            return Unit.f64582a;
        }
    }
}
