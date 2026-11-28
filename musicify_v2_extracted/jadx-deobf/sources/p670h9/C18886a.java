package p670h9;

import android.os.Bundle;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.model.CollectionItemView;
import kotlin.jvm.internal.C19981l;
import p262M9.C3674s;

/* JADX INFO: renamed from: h9.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C18886a extends C18888c {
    @Override // com.apple.android.music.common.C11931r
    /* JADX INFO: renamed from: F */
    public final C3674s.a mo16063F(int i10, View view, BaseActivity context, CollectionItemView item) {
        C19981l.m26525g(context, "context");
        C19981l.m26525g(item, "item");
        C19981l.m26525g(view, "view");
        Bundle bundle = mo16064G(context, i10, item, null, view).f12519a;
        C19981l.m26524f(bundle, "getFragmentBundle(...)");
        bundle.putInt("intent_destination_id", R.id.library_details_fragment);
        bundle.putString("intent_key_library_detail_title", item.getTitle());
        String imageUrl = item.getImageUrl();
        if (imageUrl == null) {
            imageUrl = item.getArtworkToken();
        }
        bundle.putString("artwork_url", imageUrl);
        bundle.putInt("intent_key_show_albums_for_type", 6);
        bundle.putBoolean("intent_key_show_albums", true);
        return new C3674s.a(bundle);
    }
}
