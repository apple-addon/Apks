package p031b7;

import Dh.g;
import com.apple.android.medialibrary.results.l;
import com.apple.android.music.model.CollectionItemView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import p042bi.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class A<T, R> implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final A<T, R> f35110a = new A<>();

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public final Object mo3apply(Object obj) {
        l lVar = (l) obj;
        if (lVar == null || lVar.getItemCount() == 0) {
            if (lVar != null) {
                lVar.release();
            }
            return 0L;
        }
        try {
            LinkedHashMap linkedHashMap = C3064b.f35243g;
            ArrayList arrayList = new ArrayList();
            int itemCount = lVar.getItemCount();
            for (int i10 = 0; i10 < itemCount; i10++) {
                arrayList.add(lVar.getItemAtIndex(i10));
            }
            return Long.valueOf(((CollectionItemView) v.b0(arrayList)).getPersistentId());
        } finally {
            lVar.release();
        }
    }
}
