package com.apple.android.music.lyrics;

import H0.i;
import Qj.InterfaceC1832g;
import Rb.n;
import androidx.lifecycle.H;
import com.apple.android.music.library3.librarypin.j;
import com.apple.android.music.ttml.javanative.model.SongInfo;
import eightbitlab.com.blurview.BlurTarget;
import kotlin.Pair;
import kotlin.Unit;
import p202ja.C5120i0;
import p308oi.p;
import p506z0.F;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H<Pair<SongInfo.SongInfoPtr, Exception>> f45315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BlurTarget f45316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ StaticLyricsFragment f45317c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f45318d;

    public d(H<Pair<SongInfo.SongInfoPtr, Exception>> h3, BlurTarget blurTarget, StaticLyricsFragment staticLyricsFragment, String str) {
        this.f45315a = h3;
        this.f45316b = blurTarget;
        this.f45317c = staticLyricsFragment;
        this.f45318d = str;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            H<Pair<SongInfo.SongInfoPtr, Exception>> h3 = this.f45315a;
            InterfaceC7000t0 interfaceC7000t0F = j.f(h3, h3.getValue(), interfaceC6988n2, 0);
            interfaceC6988n2.P(228686663);
            Object objA = interfaceC6988n2.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                C5120i0 c5120i0 = C5120i0.f60834a;
                objA = C5120i0.j();
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            F.a(n.f17006a.b(this.f45316b), i.c(1309739499, true, new c(this.f45317c, this.f45318d, interfaceC7000t0F, p333q3.b.b((InterfaceC1832g) objA, Boolean.TRUE, interfaceC6988n2, 48)), interfaceC6988n2), interfaceC6988n2, 56);
        }
        return Unit.f62964a;
    }
}
