package p082de;

import java.util.Objects;
import p146ge.p;

/* JADX INFO: renamed from: de.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4931j extends D {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C4929h f56842q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4931j(C4929h c4929h) {
        super(c4929h, false);
        Objects.requireNonNull(c4929h);
        this.f56842q = c4929h;
    }

    @Override // p082de.D
    public final void l() throws p {
        this.f56842q.f56834c.d(m(), 0, -1, null);
    }
}
