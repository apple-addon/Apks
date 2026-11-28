package com.apple.android.music.lyrics;

import androidx.lifecycle.AbstractC9138H;
import com.apple.android.music.library3.librarypin.C13012j;
import com.apple.android.music.ttml.javanative.model.SongInfo;
import eightbitlab.com.blurview.BlurTarget;
import kotlin.Pair;
import kotlin.Unit;
import p151H0.C1853i;
import p355Qj.InterfaceC4864g;
import p368Rb.C5068n;
import p712ja.C19441i0;
import p803oi.InterfaceC21237p;
import p824q3.C21844b;
import p984z0.C25520F;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.lyrics.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13210d implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC9138H<Pair<SongInfo.SongInfoPtr, Exception>> f46550a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BlurTarget f46551b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ StaticLyricsFragment f46552c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f46553d;

    public C13210d(AbstractC9138H<Pair<SongInfo.SongInfoPtr, Exception>> abstractC9138H, BlurTarget blurTarget, StaticLyricsFragment staticLyricsFragment, String str) {
        this.f46550a = abstractC9138H;
        this.f46551b = blurTarget;
        this.f46552c = staticLyricsFragment;
        this.f46553d = str;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            AbstractC9138H<Pair<SongInfo.SongInfoPtr, Exception>> abstractC9138H = this.f46550a;
            InterfaceC25623t0 interfaceC25623t0M16721f = C13012j.m16721f(abstractC9138H, abstractC9138H.getValue(), interfaceC25604n2, 0);
            interfaceC25604n2.mo31810P(228686663);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                C19441i0 c19441i0 = C19441i0.f62417a;
                objMo31795A = C19441i0.m25798j();
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            C25520F.m31681a(C5068n.f17222a.mo31680b(this.f46551b), C1853i.m3073c(1309739499, true, new C13209c(this.f46552c, this.f46553d, interfaceC25623t0M16721f, C21844b.m28509b((InterfaceC4864g) objMo31795A, Boolean.TRUE, interfaceC25604n2, 48)), interfaceC25604n2), interfaceC25604n2, 56);
        }
        return Unit.f64582a;
    }
}
