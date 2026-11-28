package p198J6;

import com.apple.android.music.model.CollectionItemView;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;

/* JADX INFO: renamed from: J6.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2831a {

    /* JADX INFO: renamed from: a */
    public final CollectionItemView f9281a;

    /* JADX INFO: renamed from: b */
    public final CollectionItemView f9282b;

    public C2831a(CollectionItemView entityCollectionItemView, CollectionItemView collectionItemView) {
        C19981l.m26525g(entityCollectionItemView, "entityCollectionItemView");
        this.f9281a = entityCollectionItemView;
        if (collectionItemView != null) {
            this.f9282b = collectionItemView;
        } else {
            this.f9282b = m4684b();
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m4683a() {
        String id2 = m4684b().getId();
        return (id2 == null || C1708A.m2860Q(id2)) ? "" : m4684b().getId();
    }

    /* JADX INFO: renamed from: b */
    public final CollectionItemView m4684b() {
        CollectionItemView collectionItemView = this.f9281a;
        if (collectionItemView != null) {
            return collectionItemView;
        }
        C19981l.m26531m("mEntityCollectionItemView");
        throw null;
    }
}
