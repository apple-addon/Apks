package p163hc;

import Z6.c;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PageModule;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CollectionItemView f59190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PageModule f59191b;

    public b(CollectionItemView collectionItemView, PageModule pageModule) {
        this.f59190a = collectionItemView;
        this.f59191b = pageModule;
    }

    @Override // Z6.c, Z6.f
    public final CollectionItemView getItemAtIndex(int i10) {
        if (i10 == 0) {
            return this.f59190a;
        }
        return this.f59191b.getItemAtIndex(i10 - 1);
    }

    @Override // Z6.c, Z6.f
    public final int getItemCount() {
        return this.f59191b.getItemCount() + 1;
    }
}
