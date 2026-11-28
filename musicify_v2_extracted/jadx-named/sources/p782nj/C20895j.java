package p782nj;

import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21222a;
import tj.InterfaceC23366i;
import tj.InterfaceC23369l;

/* JADX INFO: renamed from: nj.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20895j extends AbstractC20886a {

    /* JADX INFO: renamed from: b */
    public final InterfaceC23366i<InterfaceC20897l> f67791b;

    public C20895j(InterfaceC23369l storageManager, InterfaceC21222a<? extends InterfaceC20897l> interfaceC21222a) {
        C19981l.m26525g(storageManager, "storageManager");
        this.f67791b = storageManager.mo29656c(new C20894i(0, interfaceC21222a));
    }

    @Override // p782nj.AbstractC20886a
    /* JADX INFO: renamed from: i */
    public final InterfaceC20897l mo27457i() {
        return this.f67791b.invoke();
    }
}
