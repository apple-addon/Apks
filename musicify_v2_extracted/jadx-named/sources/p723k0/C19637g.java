package p723k0;

import ni.InterfaceC20884b;
import p195J3.C2533x;

/* JADX INFO: renamed from: k0.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C19637g {

    /* JADX INFO: renamed from: a */
    public final int f63357a;

    public final boolean equals(Object obj) {
        if (obj instanceof C19637g) {
            return this.f63357a == ((C19637g) obj).f63357a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f63357a);
    }

    public final String toString() {
        return C2533x.m4043d(new StringBuilder("TextHighlightType(value="), this.f63357a, ')');
    }
}
