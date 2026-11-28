package p198j6;

import X5.k;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f60222a;

    public d(g gVar) {
        this.f60222a = gVar;
    }

    @Override // p198j6.h
    public final Object a(k kVar) {
        return this.f60222a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            return l.c(this.f60222a, ((d) obj).f60222a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f60222a.hashCode();
    }
}
