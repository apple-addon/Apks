package com.apple.android.music.lyrics;

import H0.i;
import androidx.lifecycle.H;
import com.apple.android.music.ttml.javanative.model.SongInfo;
import eightbitlab.com.blurview.BlurTarget;
import kotlin.Pair;
import kotlin.Unit;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H<Pair<SongInfo.SongInfoPtr, Exception>> f45319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BlurTarget f45320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ StaticLyricsFragment f45321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f45322d;

    public e(H<Pair<SongInfo.SongInfoPtr, Exception>> h3, BlurTarget blurTarget, StaticLyricsFragment staticLyricsFragment, String str) {
        this.f45319a = h3;
        this.f45320b = blurTarget;
        this.f45321c = staticLyricsFragment;
        this.f45322d = str;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            p036bc.e.b(false, i.c(-1350879957, true, new d(this.f45319a, this.f45320b, this.f45321c, this.f45322d), interfaceC6988n2), interfaceC6988n2, 48, 1);
        }
        return Unit.f62964a;
    }
}
