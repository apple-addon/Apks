package p1002zj;

import kotlin.jvm.internal.C19981l;
import p680hj.InterfaceC18965b;
import p903uj.AbstractC23566a0;
import p903uj.C23576f0;
import p903uj.EnumC23596p0;
import p903uj.InterfaceC23563Y;
import p903uj.InterfaceC23572d0;

/* JADX INFO: renamed from: zj.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25947d extends AbstractC23566a0 {
    @Override // p903uj.AbstractC23566a0
    /* JADX INFO: renamed from: g */
    public final InterfaceC23572d0 mo29884g(InterfaceC23563Y key) {
        C19981l.m26525g(key, "key");
        InterfaceC18965b interfaceC18965b = key instanceof InterfaceC18965b ? (InterfaceC18965b) key : null;
        if (interfaceC18965b == null) {
            return null;
        }
        if (interfaceC18965b.mo25159c().mo29882b()) {
            return new C23576f0(interfaceC18965b.mo25159c().getType(), EnumC23596p0.OUT_VARIANCE);
        }
        return interfaceC18965b.mo25159c();
    }
}
