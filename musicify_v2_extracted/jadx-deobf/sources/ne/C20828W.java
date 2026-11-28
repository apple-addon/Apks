package ne;

import android.os.Bundle;
import java.util.Objects;
import je.C19512b;

/* JADX INFO: renamed from: ne.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20828W extends AbstractC20814H {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ AbstractC20834b f67586g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20828W(AbstractC20834b abstractC20834b, int i10, Bundle bundle) {
        super(abstractC20834b, i10, bundle);
        Objects.requireNonNull(abstractC20834b);
        this.f67586g = abstractC20834b;
    }

    @Override // ne.AbstractC20814H
    /* JADX INFO: renamed from: b */
    public final boolean mo27387b() {
        this.f67586g.f67615l.mo26800a(C19512b.f62728f);
        return true;
    }

    @Override // ne.AbstractC20814H
    /* JADX INFO: renamed from: c */
    public final void mo27388c(C19512b c19512b) {
        AbstractC20834b abstractC20834b = this.f67586g;
        abstractC20834b.getClass();
        abstractC20834b.f67615l.mo26800a(c19512b);
        abstractC20834b.mo24844D(c19512b);
    }
}
