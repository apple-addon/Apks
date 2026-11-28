package Ka;

import com.apple.android.music.R;
import com.apple.android.music.common.w0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.CommonHeaderCollectionItem;
import com.apple.android.music.settings.fragment.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends w0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f10744c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f10745d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, f fVar, f fVar2) {
        super(fVar, true);
        this.f10745d = cVar;
        this.f10744c = fVar2;
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final CollectionItemView getItemAtIndex(int i10) {
        return i10 == 0 ? new CommonHeaderCollectionItem(this.f10745d.f10746d.getString(R.string.content_restriction_music_title)) : this.f10744c;
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final int getItemCount() {
        return this.f10744c != null ? 2 : 0;
    }
}
