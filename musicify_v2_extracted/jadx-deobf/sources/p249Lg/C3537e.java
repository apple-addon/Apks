package p249Lg;

import java.io.IOException;
import java.util.Map;
import p187Ig.InterfaceC2399d;
import p187Ig.InterfaceC2400e;

/* JADX INFO: renamed from: Lg.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C3537e implements InterfaceC2399d {
    @Override // p187Ig.InterfaceC2396a
    public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
        Map.Entry entry = (Map.Entry) obj;
        InterfaceC2400e interfaceC2400e2 = interfaceC2400e;
        interfaceC2400e2.mo3775d(C3538f.f11876g, entry.getKey());
        interfaceC2400e2.mo3775d(C3538f.f11877h, entry.getValue());
    }
}
