package p565b7;

import bi.C10083v;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.model.CollectionItemView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import p083Dh.InterfaceC0875g;

/* JADX INFO: renamed from: b7.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C9796A<T, R> implements InterfaceC0875g {

    /* JADX INFO: renamed from: a */
    public static final C9796A<T, R> f35657a = new C9796A<>();

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public final Object mo32311apply(Object obj) {
        AbstractC10525l abstractC10525l = (AbstractC10525l) obj;
        if (abstractC10525l == null || abstractC10525l.getItemCount() == 0) {
            if (abstractC10525l != null) {
                abstractC10525l.release();
            }
            return 0L;
        }
        try {
            LinkedHashMap linkedHashMap = C9821b.f35790g;
            ArrayList arrayList = new ArrayList();
            int itemCount = abstractC10525l.getItemCount();
            for (int i10 = 0; i10 < itemCount; i10++) {
                arrayList.add(abstractC10525l.getItemAtIndex(i10));
            }
            return Long.valueOf(((CollectionItemView) C10083v.m14446b0(arrayList)).getPersistentId());
        } finally {
            abstractC10525l.release();
        }
    }
}
