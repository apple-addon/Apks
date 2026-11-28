package p073D7;

import androidx.paging.AbstractC9309b0;
import androidx.paging.C9313d0;
import gi.AbstractC18775c;
import java.util.List;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: D7.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C0797c extends AbstractC9309b0<Integer, C0802h> {

    /* JADX INFO: renamed from: b */
    public final List<C0802h> f2682b;

    public C0797c(List<C0802h> items) {
        C19981l.m26525g(items, "items");
        this.f2682b = items;
    }

    @Override // androidx.paging.AbstractC9309b0
    /* JADX INFO: renamed from: b */
    public final Integer mo1457b(C9313d0<Integer, C0802h> c9313d0) {
        return null;
    }

    @Override // androidx.paging.AbstractC9309b0
    /* JADX INFO: renamed from: d */
    public final Object mo1458d(AbstractC9309b0.a aVar, AbstractC18775c abstractC18775c) {
        List<C0802h> data = this.f2682b;
        C19981l.m26525g(data, "data");
        return new AbstractC9309b0.b.C26106b(data, null, null, Integer.MIN_VALUE, Integer.MIN_VALUE);
    }
}
