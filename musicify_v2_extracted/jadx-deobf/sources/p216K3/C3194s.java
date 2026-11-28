package p216K3;

import p000A.C0004e;
import p174I3.C2212d;
import p987z3.C25739r;

/* JADX INFO: renamed from: K3.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3194s extends Exception {

    /* JADX INFO: renamed from: a */
    public final boolean f10540a;

    /* JADX WARN: Illegal instructions before constructor call */
    public C3194s(int i10, int i11, int i12, int i13, C25739r c25739r, boolean z10, InterfaceC3184i.d dVar) {
        StringBuilder sbM31d = C0004e.m31d("AudioTrack init failed 0 Config(", i10, ", ", i11, ", ");
        C2212d.m3579f(sbM31d, i12, ", ", i13, ") ");
        sbM31d.append(c25739r);
        sbM31d.append(z10 ? " (recoverable)" : "");
        super(sbM31d.toString(), dVar);
        this.f10540a = z10;
    }
}
