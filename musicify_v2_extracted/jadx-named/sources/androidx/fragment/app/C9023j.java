package androidx.fragment.app;

import android.view.View;
import bi.C10083v;
import java.util.Collection;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: renamed from: androidx.fragment.app.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9023j extends AbstractC19983n implements InterfaceC21233l<Map.Entry<String, View>, Boolean> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Collection<String> f31549a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9023j(Collection<String> collection) {
        super(1);
        this.f31549a = collection;
    }

    @Override // p803oi.InterfaceC21233l
    public final Boolean invoke(Map.Entry<String, View> entry) {
        Map.Entry<String, View> entry2 = entry;
        C19981l.m26525g(entry2, "entry");
        Collection<String> collection = this.f31549a;
        View value = entry2.getValue();
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        return Boolean.valueOf(C10083v.m14436T(collection, C24861E.d.m30936e(value)));
    }
}
