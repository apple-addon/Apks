package com.airbnb.epoxy;

import java.util.List;

/* JADX INFO: renamed from: com.airbnb.epoxy.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3238o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<? extends AbstractC3245w<?>> f37509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<? extends AbstractC3245w<?>> f37510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.recyclerview.widget.m.d f37511c;

    public C3238o(List<? extends AbstractC3245w<?>> list, List<? extends AbstractC3245w<?>> list2, androidx.recyclerview.widget.m.d dVar) {
        this.f37509a = list;
        this.f37510b = list2;
        this.f37511c = dVar;
    }

    public final void a(p073d5.b bVar) {
        androidx.recyclerview.widget.m.d dVar = this.f37511c;
        if (dVar != null) {
            dVar.b(bVar);
            return;
        }
        List<? extends AbstractC3245w<?>> list = this.f37510b;
        boolean zIsEmpty = list.isEmpty();
        List<? extends AbstractC3245w<?>> list2 = this.f37509a;
        if (zIsEmpty && !list2.isEmpty()) {
            bVar.b(0, list2.size());
        } else {
            if (list.isEmpty() || !list2.isEmpty()) {
                return;
            }
            bVar.a(0, list.size());
        }
    }
}
