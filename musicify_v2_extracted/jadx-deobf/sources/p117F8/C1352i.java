package p117F8;

import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.player.HlsPlaylistData;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: F8.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.download.v3.producer.HlsDownloadAssetHandler", m24904f = "HlsDownloadAssetHandler.kt", m24905l = {C13449BR.showBottomMargin, 382, 388}, m24906m = "processEncryptionKey")
public final class C1352i extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C1354k f4097a;

    /* JADX INFO: renamed from: b */
    public HlsPlaylistData f4098b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f4099c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C1354k f4100d;

    /* JADX INFO: renamed from: e */
    public int f4101e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1352i(C1354k c1354k, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f4100d = c1354k;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f4099c = obj;
        this.f4101e |= Integer.MIN_VALUE;
        return this.f4100d.m2276h(null, this);
    }
}
