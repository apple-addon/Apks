package h9;

import M9.s;
import android.os.Bundle;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.model.CollectionItemView;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends c {
    @Override // com.apple.android.music.common.r
    public final s.a F(int i10, View view, BaseActivity context, CollectionItemView item) {
        l.g(context, "context");
        l.g(item, "item");
        l.g(view, "view");
        Bundle bundle = G(context, i10, item, null, view).f12367a;
        l.f(bundle, "getFragmentBundle(...)");
        bundle.putInt("intent_destination_id", R.id.library_details_fragment);
        bundle.putString("intent_key_library_detail_title", item.getTitle());
        String imageUrl = item.getImageUrl();
        if (imageUrl == null) {
            imageUrl = item.getArtworkToken();
        }
        bundle.putString("artwork_url", imageUrl);
        bundle.putInt("intent_key_show_albums_for_type", 6);
        bundle.putBoolean("intent_key_show_albums", true);
        return new s.a(bundle);
    }
}
