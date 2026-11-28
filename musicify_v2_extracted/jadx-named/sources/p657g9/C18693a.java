package p657g9;

import android.content.res.Resources;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.model.CommonHeaderCollectionItem;

/* JADX INFO: renamed from: g9.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C18693a extends CommonHeaderCollectionItem {

    /* JADX INFO: renamed from: a */
    public final int f60229a;

    /* JADX INFO: renamed from: b */
    public final int f60230b;

    public C18693a(String str, int i10, int i11) {
        super(str);
        this.f46767id = "play_shuffle_buttons_header_id";
        this.f60229a = i10;
        this.f60230b = i11;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public final int getContentType() {
        return 0;
    }

    @Override // com.apple.android.music.model.CommonHeaderCollectionItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getSubTitle() {
        int i10;
        int i11 = this.f60229a;
        if (i11 == 1) {
            i10 = R.plurals.song_number;
        } else if (i11 != 2) {
            i10 = (i11 == 3 || i11 == 5 || i11 == 7 || i11 == 8) ? R.plurals.album_number : 0;
        } else {
            i10 = R.plurals.music_video_number;
        }
        if (i10 == 0) {
            return null;
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        Resources resources = AppleMusicApplication.C10541a.m15193a().getResources();
        int i12 = this.f60230b;
        return resources.getQuantityString(i10, i12, Integer.valueOf(i12));
    }
}
