package p223Ka;

import com.apple.android.music.R;
import com.apple.android.music.common.C12174w0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.CommonHeaderCollectionItem;
import com.apple.android.music.settings.fragment.C14799f;

/* JADX INFO: renamed from: Ka.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3255b extends C12174w0 {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C14799f f10866c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C3256c f10867d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3255b(C3256c c3256c, C14799f c14799f, C14799f c14799f2) {
        super(c14799f, true);
        this.f10867d = c3256c;
        this.f10866c = c14799f2;
    }

    @Override // com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public final CollectionItemView getItemAtIndex(int i10) {
        return i10 == 0 ? new CommonHeaderCollectionItem(this.f10867d.f10868d.getString(R.string.content_restriction_music_title)) : this.f10866c;
    }

    @Override // com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public final int getItemCount() {
        return this.f10866c != null ? 2 : 0;
    }
}
