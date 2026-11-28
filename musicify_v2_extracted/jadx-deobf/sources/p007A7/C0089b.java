package p007A7;

import kotlin.jvm.internal.C19981l;
import p195J3.C2446B;

/* JADX INFO: renamed from: A7.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C0089b {

    /* JADX INFO: renamed from: a */
    public final String f316a;

    /* JADX INFO: renamed from: b */
    public final String f317b;

    public C0089b(String str, String str2) {
        this.f316a = str;
        this.f317b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0089b)) {
            return false;
        }
        C0089b c0089b = (C0089b) obj;
        return C19981l.m26521c(this.f316a, c0089b.f316a) && C19981l.m26521c(this.f317b, c0089b.f317b);
    }

    public final int hashCode() {
        return this.f317b.hashCode() + (this.f316a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RecordLabel(id=");
        sb2.append(this.f316a);
        sb2.append(", name=");
        return C2446B.m3847a(sb2, this.f317b, ")");
    }
}
