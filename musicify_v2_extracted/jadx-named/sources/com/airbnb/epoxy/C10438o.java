package com.airbnb.epoxy;

import androidx.recyclerview.widget.C9444m;
import java.util.List;
import p596d5.InterfaceC18051b;

/* JADX INFO: renamed from: com.airbnb.epoxy.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10438o {

    /* JADX INFO: renamed from: a */
    public final List<? extends AbstractC10469w<?>> f38097a;

    /* JADX INFO: renamed from: b */
    public final List<? extends AbstractC10469w<?>> f38098b;

    /* JADX INFO: renamed from: c */
    public final C9444m.d f38099c;

    public C10438o(List<? extends AbstractC10469w<?>> list, List<? extends AbstractC10469w<?>> list2, C9444m.d dVar) {
        this.f38097a = list;
        this.f38098b = list2;
        this.f38099c = dVar;
    }

    /* JADX INFO: renamed from: a */
    public final void m14962a(InterfaceC18051b interfaceC18051b) {
        C9444m.d dVar = this.f38099c;
        if (dVar != null) {
            dVar.m13734b(interfaceC18051b);
            return;
        }
        List<? extends AbstractC10469w<?>> list = this.f38098b;
        boolean zIsEmpty = list.isEmpty();
        List<? extends AbstractC10469w<?>> list2 = this.f38097a;
        if (zIsEmpty && !list2.isEmpty()) {
            interfaceC18051b.mo8624b(0, list2.size());
        } else {
            if (list.isEmpty() || !list2.isEmpty()) {
                return;
            }
            interfaceC18051b.mo8623a(0, list.size());
        }
    }
}
