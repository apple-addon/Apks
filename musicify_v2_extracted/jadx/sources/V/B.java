package V;

import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B extends K {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ P f22974f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(P p8, int i10, int i11, A a10, S s10) {
        super(p8, i10, i11, a10, s10);
        this.f22974f = p8;
    }

    @Override // V.K
    public final J b(int i10, I[] iArr, List<C2512c> list, int i11) {
        return new J(i10, iArr, this.f22974f, list, i11);
    }
}
