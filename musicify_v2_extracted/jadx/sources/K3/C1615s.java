package K3;

import I3.C1283d;

/* JADX INFO: renamed from: K3.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1615s extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f10421a;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1615s(int i10, int i11, int i12, int i13, p509z3.r rVar, boolean z10, InterfaceC1606i.d dVar) {
        StringBuilder sbD = A.e.d("AudioTrack init failed 0 Config(", i10, ", ", i11, ", ");
        C1283d.f(sbD, i12, ", ", i13, ") ");
        sbD.append(rVar);
        sbD.append(z10 ? " (recoverable)" : "");
        super(sbD.toString(), dVar);
        this.f10421a = z10;
    }
}
