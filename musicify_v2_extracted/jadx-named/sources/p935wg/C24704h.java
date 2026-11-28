package p935wg;

import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: wg.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C24704h extends AbstractC19983n implements InterfaceC21222a<String> {

    /* JADX INFO: renamed from: a */
    public static final C24704h f84180a = new C24704h(0);

    @Override // p803oi.InterfaceC21222a
    public final String invoke() {
        StringBuilder sb2 = new StringBuilder("Must not be called on a main thread, was called on ");
        C24705i.f84181d.getClass();
        sb2.append(C24705i.a.m30706b());
        sb2.append('.');
        return sb2.toString();
    }
}
