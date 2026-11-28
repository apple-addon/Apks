package p283ne;

import android.app.PendingIntent;
import android.os.Bundle;
import java.util.Objects;
import p206je.C5155b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class H extends S {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f65910d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Bundle f65911e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AbstractC5527b f65912f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(AbstractC5527b abstractC5527b, int i10, Bundle bundle) {
        super(abstractC5527b);
        Objects.requireNonNull(abstractC5527b);
        this.f65912f = abstractC5527b;
        this.f65910d = i10;
        this.f65911e = bundle;
    }

    @Override // p283ne.S
    public final void a(Boolean bool) {
        AbstractC5527b abstractC5527b = this.f65912f;
        int i10 = this.f65910d;
        if (i10 != 0) {
            abstractC5527b.H(1, null);
            Bundle bundle = this.f65911e;
            c(new C5155b(i10, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null, null));
        } else {
            if (b()) {
                return;
            }
            abstractC5527b.H(1, null);
            c(new C5155b(8, null, null));
        }
    }

    public abstract boolean b();

    public abstract void c(C5155b c5155b);
}
