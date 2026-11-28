package ae;

import android.os.Binder;
import com.google.android.gms.auth.api.signin.RevocationBoundService;
import p195J3.C2519q;
import se.C23194h;

/* JADX INFO: renamed from: ae.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class BinderC8509s extends AbstractBinderC8505o {

    /* JADX INFO: renamed from: f */
    public final RevocationBoundService f29485f;

    public BinderC8509s(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService");
        this.f29485f = revocationBoundService;
    }

    /* JADX INFO: renamed from: A */
    public final void m11023A() {
        if (!C23194h.m29491a(this.f29485f, Binder.getCallingUid())) {
            throw new SecurityException(C2519q.m4021d(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
        }
    }
}
