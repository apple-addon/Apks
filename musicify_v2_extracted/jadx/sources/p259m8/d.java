package p259m8;

import Dh.g;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.FollowsResponse;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements g<FollowsResponse, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CollectionItemView f65164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f65165b;

    public d(e eVar, CollectionItemView collectionItemView) {
        this.f65165b = eVar;
        this.f65164a = collectionItemView;
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public final Boolean mo3apply(FollowsResponse followsResponse) throws Throwable {
        return Boolean.valueOf(this.f65165b.f65167a.contains(this.f65164a.getId()));
    }
}
