package androidx.fragment.app;

import android.view.View;
import java.util.Collection;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: androidx.fragment.app.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2862j extends kotlin.jvm.internal.n implements p308oi.l<Map.Entry<String, View>, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Collection<String> f31087a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2862j(Collection<String> collection) {
        super(1);
        this.f31087a = collection;
    }

    @Override // p308oi.l
    public final Boolean invoke(Map.Entry<String, View> entry) {
        Map.Entry<String, View> entry2 = entry;
        kotlin.jvm.internal.l.g(entry2, "entry");
        Collection<String> collection = this.f31087a;
        View value = entry2.getValue();
        WeakHashMap<View, p468x2.Q> weakHashMap = p468x2.E.f82782a;
        return Boolean.valueOf(p042bi.v.T(collection, x2.E.d.e(value)));
    }
}
