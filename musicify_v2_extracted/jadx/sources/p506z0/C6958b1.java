package p506z0;

import kotlin.jvm.internal.l;
import p426uj.AbstractC6315g;

/* JADX INFO: renamed from: z0.b1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6958b1 extends AbstractC6315g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC6315g f86002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f86003b;

    public C6958b1(AbstractC6315g abstractC6315g, int i10) {
        this.f86002a = abstractC6315g;
        this.f86003b = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C6958b1)) {
            return false;
        }
        C6958b1 c6958b1 = (C6958b1) obj;
        return l.c(c6958b1.f86002a, this.f86002a) && c6958b1.f86003b == this.f86003b;
    }

    public final int hashCode() {
        return this.f86002a.hashCode() + (this.f86003b * 31);
    }
}
