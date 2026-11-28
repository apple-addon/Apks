package p921w1;

import ni.InterfaceC20884b;

/* JADX INFO: renamed from: w1.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C24271l {

    /* JADX INFO: renamed from: a */
    public final int f81970a;

    public final boolean equals(Object obj) {
        if (obj instanceof C24271l) {
            return this.f81970a == ((C24271l) obj).f81970a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f81970a);
    }

    public final String toString() {
        int i10 = this.f81970a;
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
