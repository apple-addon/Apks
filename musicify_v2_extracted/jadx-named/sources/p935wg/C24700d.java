package p935wg;

import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: wg.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C24700d extends AbstractC19983n implements InterfaceC21222a<String> {

    /* JADX INFO: renamed from: a */
    public static final C24700d f84178a = new C24700d(0);

    @Override // p803oi.InterfaceC21222a
    public final String invoke() {
        StringBuilder sb2 = new StringBuilder("Must be called on a background thread, was called on ");
        C24705i.f84181d.getClass();
        sb2.append(C24705i.a.m30706b());
        sb2.append('.');
        return sb2.toString();
    }
}
