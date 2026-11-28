package p031b7;

import Dh.g;
import com.apple.android.medialibrary.results.l;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class G<T, R> implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final G<T, R> f35138a = new G<>();

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public final Object mo3apply(Object obj) {
        l lVar = (l) obj;
        if (lVar == null || lVar.getItemCount() == 0) {
            if (lVar != null) {
                lVar.release();
            }
            return Boolean.FALSE;
        }
        CollectionItemView itemAtIndex = lVar.getItemAtIndex(0);
        lVar.release();
        return Boolean.valueOf(itemAtIndex.isFolder());
    }
}
