package F8;

import android.net.Uri;
import com.apple.android.music.playback.player.HlsPlaylistData;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.download.v3.producer.HlsDownloadAssetHandler", f = "HlsDownloadAssetHandler.kt", l = {128}, m = "setAssetData")
public final class j extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f4087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Uri f4088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Uri f4089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Integer f4090d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public HlsPlaylistData f4091e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f4092f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k f4093g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4094h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, p150gi.c cVar) {
        super(cVar);
        this.f4093g = kVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f4092f = obj;
        this.f4094h |= Integer.MIN_VALUE;
        return this.f4093g.k(this);
    }
}
