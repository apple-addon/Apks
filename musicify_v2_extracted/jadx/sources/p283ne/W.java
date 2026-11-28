package p283ne;

import android.os.Bundle;
import java.util.Objects;
import p206je.C5155b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class W extends H {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AbstractC5527b f65930g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W(AbstractC5527b abstractC5527b, int i10, Bundle bundle) {
        super(abstractC5527b, i10, bundle);
        Objects.requireNonNull(abstractC5527b);
        this.f65930g = abstractC5527b;
    }

    @Override // p283ne.H
    public final boolean b() {
        this.f65930g.l.a(C5155b.f61139f);
        return true;
    }

    @Override // p283ne.H
    public final void c(C5155b c5155b) {
        AbstractC5527b abstractC5527b = this.f65930g;
        abstractC5527b.getClass();
        abstractC5527b.l.a(c5155b);
        abstractC5527b.D(c5155b);
    }
}
