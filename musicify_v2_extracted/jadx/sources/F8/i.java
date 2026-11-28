package F8;

import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.player.HlsPlaylistData;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.download.v3.producer.HlsDownloadAssetHandler", f = "HlsDownloadAssetHandler.kt", l = {BR.showBottomMargin, 382, 388}, m = "processEncryptionKey")
public final class i extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f4082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public HlsPlaylistData f4083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f4084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f4085d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4086e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(k kVar, p150gi.c cVar) {
        super(cVar);
        this.f4085d = kVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f4084c = obj;
        this.f4086e |= Integer.MIN_VALUE;
        return this.f4085d.h(null, this);
    }
}
