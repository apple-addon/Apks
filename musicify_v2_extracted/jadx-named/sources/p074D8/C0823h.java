package p074D8;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: D8.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.download.v3.lyrics.OfflineLyricsDownloaderWrapper", m24904f = "OfflineLyricsDownloaderWrapper.kt", m24905l = {C13449BR.imageWidth}, m24906m = "updateLyricsStateInMediaLibrary")
public final class C0823h extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C0821f f2789a;

    /* JADX INFO: renamed from: b */
    public String f2790b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f2791c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C0821f f2792d;

    /* JADX INFO: renamed from: e */
    public int f2793e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0823h(C0821f c0821f, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f2792d = c0821f;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f2791c = obj;
        this.f2793e |= Integer.MIN_VALUE;
        C0821f c0821f = C0821f.f2777a;
        return this.f2792d.m1469e(null, null, this);
    }
}
