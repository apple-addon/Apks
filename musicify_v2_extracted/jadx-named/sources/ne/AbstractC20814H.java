package ne;

import android.app.PendingIntent;
import android.os.Bundle;
import java.util.Objects;
import je.C19512b;

/* JADX INFO: renamed from: ne.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC20814H extends AbstractC20824S {

    /* JADX INFO: renamed from: d */
    public final int f67566d;

    /* JADX INFO: renamed from: e */
    public final Bundle f67567e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AbstractC20834b f67568f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC20814H(AbstractC20834b abstractC20834b, int i10, Bundle bundle) {
        super(abstractC20834b);
        Objects.requireNonNull(abstractC20834b);
        this.f67568f = abstractC20834b;
        this.f67566d = i10;
        this.f67567e = bundle;
    }

    @Override // ne.AbstractC20824S
    /* JADX INFO: renamed from: a */
    public final void mo27386a(Boolean bool) {
        AbstractC20834b abstractC20834b = this.f67568f;
        int i10 = this.f67566d;
        if (i10 != 0) {
            abstractC20834b.m27395H(1, null);
            Bundle bundle = this.f67567e;
            mo27388c(new C19512b(i10, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null, null));
        } else {
            if (mo27387b()) {
                return;
            }
            abstractC20834b.m27395H(1, null);
            mo27388c(new C19512b(8, null, null));
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract boolean mo27387b();

    /* JADX INFO: renamed from: c */
    public abstract void mo27388c(C19512b c19512b);
}
