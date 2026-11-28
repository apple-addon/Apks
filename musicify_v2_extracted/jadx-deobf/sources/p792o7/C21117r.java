package p792o7;

import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.C10571J;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.Map;

/* JADX INFO: renamed from: o7.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C21117r implements InterfaceC10411b0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AlbumPageController f68694a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaEntity[] f68695b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f68696c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Map f68697d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Album f68698e;

    public /* synthetic */ C21117r(int i10, AlbumPageController albumPageController, Album album, Map map, MediaEntity[] mediaEntityArr) {
        this.f68694a = albumPageController;
        this.f68695b = mediaEntityArr;
        this.f68696c = i10;
        this.f68697d = map;
        this.f68698e = album;
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public final void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        AlbumPageController albumPageController = this.f68694a;
        MediaEntity[] mediaEntityArr = this.f68695b;
        Album album = this.f68698e;
        AlbumPageController.buildModelsInternal$lambda$87$lambda$69$lambda$66(albumPageController, mediaEntityArr, this.f68696c, this.f68697d, album, (C10571J) abstractC10469w, (AbstractC10432l.a) obj, i10);
    }
}
