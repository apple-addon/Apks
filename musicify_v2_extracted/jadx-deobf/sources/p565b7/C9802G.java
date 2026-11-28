package p565b7;

import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.model.CollectionItemView;
import p083Dh.InterfaceC0875g;

/* JADX INFO: renamed from: b7.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C9802G<T, R> implements InterfaceC0875g {

    /* JADX INFO: renamed from: a */
    public static final C9802G<T, R> f35685a = new C9802G<>();

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public final Object mo32311apply(Object obj) {
        AbstractC10525l abstractC10525l = (AbstractC10525l) obj;
        if (abstractC10525l == null || abstractC10525l.getItemCount() == 0) {
            if (abstractC10525l != null) {
                abstractC10525l.release();
            }
            return Boolean.FALSE;
        }
        CollectionItemView itemAtIndex = abstractC10525l.getItemAtIndex(0);
        abstractC10525l.release();
        return Boolean.valueOf(itemAtIndex.isFolder());
    }
}
