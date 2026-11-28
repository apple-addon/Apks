package Sb;

import J3.C1340h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f19661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f19662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f19663c;

    public O(boolean z10, boolean z11, boolean z12) {
        this.f19661a = z10;
        this.f19662b = z11;
        this.f19663c = z12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O)) {
            return false;
        }
        O o10 = (O) obj;
        return this.f19661a == o10.f19661a && this.f19662b == o10.f19662b && this.f19663c == o10.f19663c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f19663c) + F9.j.b(Boolean.hashCode(this.f19661a) * 31, 31, this.f19662b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AudioBadgeState(hasDolbyAtmos=");
        sb2.append(this.f19661a);
        sb2.append(", hasLossless=");
        sb2.append(this.f19662b);
        sb2.append(", hasHiResLossless=");
        return C1340h.b(sb2, this.f19663c, ")");
    }
}
