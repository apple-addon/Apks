package p418U;

import java.util.List;
import p294O0.C4276e;
import p457W.C7311X;
import p757m1.AbstractC20556y0;

/* JADX INFO: renamed from: U.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6534t extends AbstractC6499B {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C6509L f21972H;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ boolean f21973e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C7311X f21974f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f21975g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ int f21976h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C4276e.a f21977j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C4276e.b f21978k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ int f21979l;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ int f21980x;

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ long f21981y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6534t(long j10, boolean z10, InterfaceC6527m interfaceC6527m, C7311X c7311x, int i10, int i11, C4276e.a aVar, C4276e.b bVar, int i12, int i13, long j11, C6509L c6509l) {
        super(j10, z10, interfaceC6527m, c7311x);
        this.f21973e = z10;
        this.f21974f = c7311x;
        this.f21975g = i10;
        this.f21976h = i11;
        this.f21977j = aVar;
        this.f21978k = bVar;
        this.f21979l = i12;
        this.f21980x = i13;
        this.f21981y = j11;
        this.f21972H = c6509l;
    }

    @Override // p418U.AbstractC6499B
    /* JADX INFO: renamed from: C */
    public final C6498A mo8742C(int i10, Object obj, Object obj2, List<? extends AbstractC20556y0> list, long j10) {
        int i11 = i10 == this.f21975g + (-1) ? 0 : this.f21976h;
        return new C6498A(i10, list, this.f21973e, this.f21977j, this.f21978k, this.f21974f.f24765b.getLayoutDirection(), this.f21979l, this.f21980x, i11, this.f21981y, obj, obj2, this.f21972H.f21886n, j10);
    }
}
