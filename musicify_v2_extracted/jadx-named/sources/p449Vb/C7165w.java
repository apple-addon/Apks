package p449Vb;

import p170I.C2084W;
import p195J3.C2501h;

/* JADX INFO: renamed from: Vb.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C7165w {

    /* JADX INFO: renamed from: a */
    public final int f24380a;

    /* JADX INFO: renamed from: b */
    public final int f24381b;

    /* JADX INFO: renamed from: c */
    public final boolean f24382c;

    public C7165w(int i10, int i11, boolean z10) {
        this.f24380a = i10;
        this.f24381b = i11;
        this.f24382c = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7165w)) {
            return false;
        }
        C7165w c7165w = (C7165w) obj;
        return this.f24380a == c7165w.f24380a && this.f24381b == c7165w.f24381b && this.f24382c == c7165w.f24382c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f24382c) + C2084W.m3470a(this.f24381b, Integer.hashCode(this.f24380a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("StateIcon(iconRes=");
        sb2.append(this.f24380a);
        sb2.append(", descriptionRes=");
        sb2.append(this.f24381b);
        sb2.append(", isClickable=");
        return C2501h.m3991b(sb2, this.f24382c, ")");
    }
}
