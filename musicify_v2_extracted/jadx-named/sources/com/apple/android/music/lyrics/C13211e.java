package com.apple.android.music.lyrics;

import androidx.lifecycle.AbstractC9138H;
import com.apple.android.music.ttml.javanative.model.SongInfo;
import eightbitlab.com.blurview.BlurTarget;
import kotlin.Pair;
import kotlin.Unit;
import p151H0.C1853i;
import p568bc.C9920e;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.lyrics.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13211e implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC9138H<Pair<SongInfo.SongInfoPtr, Exception>> f46554a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BlurTarget f46555b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ StaticLyricsFragment f46556c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f46557d;

    public C13211e(AbstractC9138H<Pair<SongInfo.SongInfoPtr, Exception>> abstractC9138H, BlurTarget blurTarget, StaticLyricsFragment staticLyricsFragment, String str) {
        this.f46554a = abstractC9138H;
        this.f46555b = blurTarget;
        this.f46556c = staticLyricsFragment;
        this.f46557d = str;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C9920e.m14195b(false, C1853i.m3073c(-1350879957, true, new C13210d(this.f46554a, this.f46555b, this.f46556c, this.f46557d), interfaceC25604n2), interfaceC25604n2, 48, 1);
        }
        return Unit.f64582a;
    }
}
