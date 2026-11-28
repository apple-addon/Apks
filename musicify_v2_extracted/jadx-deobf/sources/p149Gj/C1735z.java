package p149Gj;

import java.util.Iterator;
import p128Fj.InterfaceC1460i;

/* JADX INFO: renamed from: Gj.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1735z implements InterfaceC1460i<String> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f5621a;

    public C1735z(String str) {
        this.f5621a = str;
    }

    @Override // p128Fj.InterfaceC1460i
    public final Iterator<String> iterator() {
        return new C1716g(this.f5621a);
    }
}
