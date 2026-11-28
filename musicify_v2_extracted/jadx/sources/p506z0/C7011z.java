package p506z0;

import N0.e;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: z0.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7011z implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC7005w f86222a;

    public C7011z(InterfaceC7005w interfaceC7005w) {
        this.f86222a = interfaceC7005w;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C7011z) {
            return l.c(this.f86222a, ((C7011z) obj).f86222a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f86222a.hashCode() * 31;
    }
}
