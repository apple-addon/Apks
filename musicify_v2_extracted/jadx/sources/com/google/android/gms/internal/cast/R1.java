package com.google.android.gms.internal.cast;

import com.apple.android.music.playback.BR;
import p038be.C3128q;
import p060ce.AbstractC3213m;
import p146ge.C4993b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class R1 extends AbstractC3213m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4395f2 f52975a;

    public R1(C4395f2 c4395f2) {
        this.f52975a = c4395f2;
    }

    @Override // p060ce.AbstractC3213m
    public final void onTransferFailed(int i10, int i11) {
        C4993b c4993b = C4395f2.f53124j;
        C4395f2.f53124j.a("onTransferFailed with type = %d and reason = %d", Integer.valueOf(i10), Integer.valueOf(i11));
        C4395f2 c4395f2 = this.f52975a;
        c4395f2.e();
        C4428j3 c4428j3B = c4395f2.f53127c.b(c4395f2.f53131g);
        C4364b3 c4364b3Q = C4372c3.q(c4428j3B.h());
        c4364b3Q.e();
        ((C4372c3) c4364b3Q.f52922b).z(i10);
        c4364b3Q.e();
        ((C4372c3) c4364b3Q.f52922b).A(i11);
        c4428j3B.i((C4372c3) c4364b3Q.g());
        c4395f2.f53125a.a((C4436k3) c4428j3B.g(), BR.isInitialized);
        c4395f2.f53133i = false;
    }

    @Override // p060ce.AbstractC3213m
    public final void onTransferred(int i10, C3128q c3128q) {
        C4993b c4993b = C4395f2.f53124j;
        C4395f2.f53124j.a("onTransferred with type = %d", Integer.valueOf(i10));
        C4395f2 c4395f2 = this.f52975a;
        c4395f2.e();
        C4428j3 c4428j3B = c4395f2.f53127c.b(c4395f2.f53131g);
        C4364b3 c4364b3Q = C4372c3.q(c4428j3B.h());
        c4364b3Q.e();
        ((C4372c3) c4364b3Q.f52922b).z(i10);
        c4428j3B.i((C4372c3) c4364b3Q.g());
        c4395f2.f53125a.a((C4436k3) c4428j3B.g(), BR.isInUberHeader);
        c4395f2.f53133i = false;
        c4395f2.f53131g = null;
    }

    @Override // p060ce.AbstractC3213m
    public final void onTransferring(int i10) {
        C4993b c4993b = C4395f2.f53124j;
        C4395f2.f53124j.a("onTransferring with type = %d", Integer.valueOf(i10));
        C4395f2 c4395f2 = this.f52975a;
        c4395f2.f53133i = true;
        c4395f2.e();
        C4428j3 c4428j3B = c4395f2.f53127c.b(c4395f2.f53131g);
        C4364b3 c4364b3Q = C4372c3.q(c4428j3B.h());
        c4364b3Q.e();
        ((C4372c3) c4364b3Q.f52922b).z(i10);
        c4428j3B.i((C4372c3) c4364b3Q.g());
        c4395f2.f53125a.a((C4436k3) c4428j3B.g(), BR.isHidden);
    }
}
