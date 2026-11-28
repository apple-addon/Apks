package p437V;

import java.util.List;
import p170I.AbstractC2074Q0;
import p295O1.C4287a;
import p356R.C4907d;
import p457W.C7311X;
import p457W.InterfaceC7312Y;

/* JADX INFO: renamed from: V.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6900A extends AbstractC2074Q0 {

    /* JADX INFO: renamed from: b */
    public final InterfaceC6943o f23258b;

    /* JADX INFO: renamed from: c */
    public final C7311X f23259c;

    /* JADX INFO: renamed from: d */
    public final int f23260d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C7311X f23261e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C6924Z f23262f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f23263g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ int f23264h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ long f23265j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6900A(InterfaceC6943o interfaceC6943o, C7311X c7311x, int i10, C6924Z c6924z, int i11, int i12, long j10) {
        super(2);
        this.f23261e = c7311x;
        this.f23262f = c6924z;
        this.f23263g = i11;
        this.f23264h = i12;
        this.f23265j = j10;
        this.f23258b = interfaceC6943o;
        this.f23259c = c7311x;
        this.f23260d = i10;
    }

    /* JADX INFO: renamed from: C */
    public final C6908I m9277C(int i10, int i11, int i12, int i13, long j10) {
        int iM6454i;
        InterfaceC6943o interfaceC6943o = this.f23258b;
        Object objMo8790f = interfaceC6943o.mo8790f(i10);
        Object objMo8789d = interfaceC6943o.mo8789d(i10);
        List listM3457u = m3457u(this.f23259c, i10, j10);
        if (C4287a.m6451f(j10)) {
            iM6454i = C4287a.m6455j(j10);
        } else {
            if (!C4287a.m6450e(j10)) {
                C4907d.m7139a("does not have fixed height");
            }
            iM6454i = C4287a.m6454i(j10);
        }
        return new C6908I(i10, objMo8790f, iM6454i, i13, this.f23261e.f24765b.getLayoutDirection(), this.f23263g, this.f23264h, listM3457u, this.f23265j, objMo8789d, this.f23262f.f23388m, j10, i11, i12);
    }

    @Override // p170I.AbstractC2074Q0
    /* JADX INFO: renamed from: s */
    public final InterfaceC7312Y mo3456s(int i10, int i11, long j10, int i12) {
        return m9277C(i10, i11, i12, this.f23260d, j10);
    }
}
