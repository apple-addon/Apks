package p245le;

import java.util.Arrays;
import ke.a.d;
import p227ke.a;
import p283ne.C5537l;

/* JADX INFO: renamed from: le.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5396a<O extends a.d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f64382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f64383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a.d f64384c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f64385d;

    public C5396a(a aVar, a.d dVar, String str) {
        this.f64383b = aVar;
        this.f64384c = dVar;
        this.f64385d = str;
        this.f64382a = Arrays.hashCode(new Object[]{aVar, dVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C5396a)) {
            return false;
        }
        C5396a c5396a = (C5396a) obj;
        return C5537l.a(this.f64383b, c5396a.f64383b) && C5537l.a(this.f64384c, c5396a.f64384c) && C5537l.a(this.f64385d, c5396a.f64385d);
    }

    public final int hashCode() {
        return this.f64382a;
    }
}
