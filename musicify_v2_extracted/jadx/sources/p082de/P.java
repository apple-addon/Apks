package p082de;

import android.util.LruCache;
import java.util.ArrayList;
import java.util.Objects;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class P extends LruCache {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4925d f56760a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P(C4925d c4925d) {
        super(20);
        Objects.requireNonNull(c4925d);
        this.f56760a = c4925d;
    }

    @Override // android.util.LruCache
    public final /* bridge */ /* synthetic */ void entryRemoved(boolean z10, Object obj, Object obj2, Object obj3) {
        Integer num = (Integer) obj;
        if (z10) {
            ArrayList arrayList = this.f56760a.f56785g;
            C5538m.h(arrayList);
            arrayList.add(num);
        }
    }
}
