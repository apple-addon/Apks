package p935wg;

import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: wg.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C24702f extends AbstractC19983n implements InterfaceC21222a<String> {

    /* JADX INFO: renamed from: a */
    public static final C24702f f84179a = new C24702f(0);

    @Override // p803oi.InterfaceC21222a
    public final String invoke() {
        StringBuilder sb2 = new StringBuilder("Must be called on a blocking thread, was called on ");
        C24705i.f84181d.getClass();
        sb2.append(C24705i.a.m30706b());
        sb2.append('.');
        return sb2.toString();
    }
}
