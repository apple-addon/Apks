package p984z0;

import kotlin.jvm.internal.C19981l;
import p274N0.InterfaceC3789e;

/* JADX INFO: renamed from: z0.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25640z implements InterfaceC3789e {

    /* JADX INFO: renamed from: a */
    public final InterfaceC25631w f88137a;

    public C25640z(InterfaceC25631w interfaceC25631w) {
        this.f88137a = interfaceC25631w;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C25640z) {
            return C19981l.m26521c(this.f88137a, ((C25640z) obj).f88137a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f88137a.hashCode() * 31;
    }
}
