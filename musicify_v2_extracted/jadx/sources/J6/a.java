package J6;

import Gj.A;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CollectionItemView f9170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CollectionItemView f9171b;

    public a(CollectionItemView entityCollectionItemView, CollectionItemView collectionItemView) {
        kotlin.jvm.internal.l.g(entityCollectionItemView, "entityCollectionItemView");
        this.f9170a = entityCollectionItemView;
        if (collectionItemView != null) {
            this.f9171b = collectionItemView;
        } else {
            this.f9171b = b();
        }
    }

    public final String a() {
        String id2 = b().getId();
        return (id2 == null || A.Q(id2)) ? "" : b().getId();
    }

    public final CollectionItemView b() {
        CollectionItemView collectionItemView = this.f9170a;
        if (collectionItemView != null) {
            return collectionItemView;
        }
        kotlin.jvm.internal.l.m("mEntityCollectionItemView");
        throw null;
    }
}
