package p117F8;

import android.net.Uri;
import com.apple.android.music.playback.player.HlsPlaylistData;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: F8.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.download.v3.producer.HlsDownloadAssetHandler", m24904f = "HlsDownloadAssetHandler.kt", m24905l = {128}, m24906m = "setAssetData")
public final class C1353j extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C1354k f4102a;

    /* JADX INFO: renamed from: b */
    public Uri f4103b;

    /* JADX INFO: renamed from: c */
    public Uri f4104c;

    /* JADX INFO: renamed from: d */
    public Integer f4105d;

    /* JADX INFO: renamed from: e */
    public HlsPlaylistData f4106e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f4107f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C1354k f4108g;

    /* JADX INFO: renamed from: h */
    public int f4109h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1353j(C1354k c1354k, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f4108g = c1354k;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f4107f = obj;
        this.f4109h |= Integer.MIN_VALUE;
        return this.f4108g.m2279k(this);
    }
}
