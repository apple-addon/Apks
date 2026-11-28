package p297o7;

import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.b0;
import com.apple.android.music.J;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AlbumPageController f67020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaEntity[] f67021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f67022c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f67023d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Album f67024e;

    public /* synthetic */ r(int i10, AlbumPageController albumPageController, Album album, Map map, MediaEntity[] mediaEntityArr) {
        this.f67020a = albumPageController;
        this.f67021b = mediaEntityArr;
        this.f67022c = i10;
        this.f67023d = map;
        this.f67024e = album;
    }

    @Override // com.airbnb.epoxy.b0
    public final void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        AlbumPageController albumPageController = this.f67020a;
        MediaEntity[] mediaEntityArr = this.f67021b;
        Album album = this.f67024e;
        AlbumPageController.buildModelsInternal$lambda$87$lambda$69$lambda$66(albumPageController, mediaEntityArr, this.f67022c, this.f67023d, album, (J) abstractC3245w, (AbstractC3235l.a) obj, i10);
    }
}
