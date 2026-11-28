package p024b0;

import p133g1.b;
import p308oi.l;

/* JADX INFO: renamed from: b0.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3031p implements l<b, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3031p f34628a = new C3031p();

    @Override // p308oi.l
    public final Boolean invoke(b bVar) {
        N0 n0A = P0.f34338a.a(bVar.f58485a);
        return Boolean.valueOf(n0A == N0.COPY || n0A == N0.CUT);
    }
}
