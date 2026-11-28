package p447w1;

import p287ni.b;

/* JADX INFO: renamed from: w1.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@b
public final class C6557l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f80145a;

    public final boolean equals(Object obj) {
        if (obj instanceof C6557l) {
            return this.f80145a == ((C6557l) obj).f80145a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f80145a);
    }

    public final String toString() {
        int i10 = this.f80145a;
        if (i10 == 0) {
            return "Button";
        }
        if (i10 == 1) {
            return "Checkbox";
        }
        if (i10 == 2) {
            return "Switch";
        }
        if (i10 == 3) {
            return "RadioButton";
        }
        if (i10 == 4) {
            return "Tab";
        }
        if (i10 == 5) {
            return "Image";
        }
        if (i10 == 6) {
            return "DropdownList";
        }
        if (i10 == 7) {
            return "Picker";
        }
        return i10 == 8 ? "Carousel" : "Unknown";
    }
}
