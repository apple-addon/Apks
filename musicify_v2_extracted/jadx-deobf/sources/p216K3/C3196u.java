package p216K3;

import p118F9.C1357c;
import p987z3.C25739r;

/* JADX INFO: renamed from: K3.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3196u extends Exception {

    /* JADX INFO: renamed from: a */
    public final int f10541a;

    /* JADX INFO: renamed from: b */
    public final boolean f10542b;

    /* JADX INFO: renamed from: c */
    public final C25739r f10543c;

    public C3196u(int i10, C25739r c25739r, boolean z10) {
        super(C1357c.m2282a(i10, "AudioTrack write failed: "));
        this.f10542b = z10;
        this.f10541a = i10;
        this.f10543c = c25739r;
    }
}
