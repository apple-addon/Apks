package p389Sb;

import kotlin.jvm.internal.C19981l;
import p138G8.C1592m;

/* JADX INFO: renamed from: Sb.W4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5980W4 {

    /* JADX INFO: renamed from: a */
    public final C6072i5 f20178a;

    /* JADX INFO: renamed from: b */
    public final C6057g5 f20179b;

    /* JADX INFO: renamed from: c */
    public final int f20180c;

    public C5980W4(C6072i5 stateHolder, int i10) {
        boolean z10 = false;
        C6057g5 c6057g5 = new C6057g5(63, z10, z10);
        C19981l.m26525g(stateHolder, "stateHolder");
        this.f20178a = stateHolder;
        this.f20179b = c6057g5;
        this.f20180c = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5980W4)) {
            return false;
        }
        C5980W4 c5980w4 = (C5980W4) obj;
        return C19981l.m26521c(this.f20178a, c5980w4.f20178a) && C19981l.m26521c(this.f20179b, c5980w4.f20179b) && this.f20180c == c5980w4.f20180c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f20180c) + ((this.f20179b.hashCode() + (this.f20178a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TrackActionButtonConfig(stateHolder=");
        sb2.append(this.f20178a);
        sb2.append(", mode=");
        sb2.append(this.f20179b);
        sb2.append(", contentType=");
        return C1592m.m2677b(this.f20180c, ")", sb2);
    }
}
