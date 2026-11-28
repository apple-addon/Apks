package K;

import V0.C2558y;
import android.content.Context;

/* JADX INFO: renamed from: K.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1544l implements Y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f9725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O1.c f9726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f9727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final S.T0 f9728d;

    public C1544l(Context context, O1.c cVar, long j10, S.T0 t9) {
        this.f9725a = context;
        this.f9726b = cVar;
        this.f9727c = j10;
        this.f9728d = t9;
    }

    @Override // K.Y0
    public final C1542k a() {
        return new C1542k(this.f9725a, this.f9726b, this.f9727c, this.f9728d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C1544l.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type androidx.compose.foundation.AndroidEdgeEffectOverscrollFactory");
        C1544l c1544l = (C1544l) obj;
        return kotlin.jvm.internal.l.c(this.f9725a, c1544l.f9725a) && kotlin.jvm.internal.l.c(this.f9726b, c1544l.f9726b) && C2558y.c(this.f9727c, c1544l.f9727c) && kotlin.jvm.internal.l.c(this.f9728d, c1544l.f9728d);
    }

    public final int hashCode() {
        int iHashCode = (this.f9726b.hashCode() + (this.f9725a.hashCode() * 31)) * 31;
        int i10 = C2558y.f23312j;
        return this.f9728d.hashCode() + F9.h.b(iHashCode, 31, this.f9727c);
    }
}
