package M7;

import android.content.Context;
import com.apple.android.music.common.actionsheet.C;
import com.apple.android.music.common.actionsheet.C3428t;
import com.apple.android.music.model.CollectionItemView;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends C3428t {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Context f12318f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CollectionItemView f12319g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List<C> f12320h;

    public b(Context context, CollectionItemView collectionItemView, List<C> list) {
        super(context, collectionItemView, list, Collections.EMPTY_LIST);
        this.f12318f = context;
        this.f12319g = collectionItemView;
        this.f12320h = list;
    }

    @Override // com.apple.android.music.common.actionsheet.C3428t, Z6.c, Z6.f
    public final CollectionItemView getItemAtIndex(int i10) {
        return a(this.f12318f, this.f12320h.get(i10), this.f12319g);
    }

    @Override // com.apple.android.music.common.actionsheet.C3428t, Z6.c, Z6.f
    public final int getItemCount() {
        return this.f12320h.size();
    }
}
