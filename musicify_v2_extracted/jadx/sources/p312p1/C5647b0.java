package p312p1;

import J3.C1366x;
import p287ni.b;

/* JADX INFO: renamed from: p1.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@b
public final class C5647b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f67885a;

    public /* synthetic */ C5647b0(int i10) {
        this.f67885a = i10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C5647b0) {
            return this.f67885a == ((C5647b0) obj).f67885a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f67885a);
    }

    public final String toString() {
        return C1366x.d(new StringBuilder("AutoClearFocusBehavior(value="), this.f67885a, ')');
    }
}
