package p069D3;

import p987z3.C25747z;

/* JADX INFO: renamed from: D3.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0775c implements C25747z.a {

    /* JADX INFO: renamed from: a */
    public final int f2545a;

    public C0775c(int i10) {
        this.f2545a = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0775c) && this.f2545a == ((C0775c) obj).f2545a;
    }

    public final int hashCode() {
        return this.f2545a;
    }

    public final String toString() {
        return "Mp4AlternateGroup: " + this.f2545a;
    }
}
