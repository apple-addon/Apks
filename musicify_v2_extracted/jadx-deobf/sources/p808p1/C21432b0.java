package p808p1;

import ni.InterfaceC20884b;
import p195J3.C2533x;

/* JADX INFO: renamed from: p1.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C21432b0 {

    /* JADX INFO: renamed from: a */
    public final int f69570a;

    public /* synthetic */ C21432b0(int i10) {
        this.f69570a = i10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C21432b0) {
            return this.f69570a == ((C21432b0) obj).f69570a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f69570a);
    }

    public final String toString() {
        return C2533x.m4043d(new StringBuilder("AutoClearFocusBehavior(value="), this.f69570a, ')');
    }
}
