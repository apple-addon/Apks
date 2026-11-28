package p637f8;

import androidx.recyclerview.widget.C9444m;
import com.apple.android.music.model.CollectionItemView;
import java.util.List;

/* JADX INFO: renamed from: f8.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C18418d extends C9444m.e<List<CollectionItemView>> {

    /* JADX INFO: renamed from: a */
    public static final C18418d f59550a = new C18418d();

    @Override // androidx.recyclerview.widget.C9444m.e
    /* JADX INFO: renamed from: a */
    public final boolean mo13735a(List<CollectionItemView> list, List<CollectionItemView> list2) {
        List<CollectionItemView> list3 = list;
        List<CollectionItemView> list4 = list2;
        if (list3 != null || list4 != null) {
            if ((list3 == null) ^ (list4 == null)) {
                return true;
            }
            for (int i10 = 0; i10 < list3.size(); i10++) {
                C18417c c18417c = C18417c.f59549a;
                CollectionItemView collectionItemView = list3.get(i10);
                CollectionItemView collectionItemView2 = list4.get(i10);
                c18417c.getClass();
                if (!C18417c.m24573d(collectionItemView, collectionItemView2)) {
                    break;
                }
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.C9444m.e
    /* JADX INFO: renamed from: b */
    public final boolean mo13736b(List<CollectionItemView> list, List<CollectionItemView> list2) {
        List<CollectionItemView> list3 = list;
        List<CollectionItemView> list4 = list2;
        if ((list3 != null || list4 != null) && list3 != null && list4 != null && list3.size() == list4.size()) {
            for (int i10 = 0; i10 < list3.size(); i10++) {
                C18417c c18417c = C18417c.f59549a;
                CollectionItemView collectionItemView = list3.get(i10);
                CollectionItemView collectionItemView2 = list4.get(i10);
                c18417c.getClass();
                if (!C18417c.m24574e(collectionItemView, collectionItemView2)) {
                    break;
                }
            }
        }
        return false;
    }
}
