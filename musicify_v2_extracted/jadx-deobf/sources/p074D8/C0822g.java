package p074D8;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: D8.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.download.v3.lyrics.OfflineLyricsDownloaderWrapper", m24904f = "OfflineLyricsDownloaderWrapper.kt", m24905l = {C13449BR.hideSeparatorItemAtPosition}, m24906m = "handleJobCompletion")
public final class C0822g extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public String f2785a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f2786b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C0821f f2787c;

    /* JADX INFO: renamed from: d */
    public int f2788d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0822g(C0821f c0821f, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f2787c = c0821f;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f2786b = obj;
        this.f2788d |= Integer.MIN_VALUE;
        return C0821f.m1465a(this.f2787c, null, this);
    }
}
