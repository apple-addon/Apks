package p016ae;

import J3.C1358q;
import android.os.Binder;
import com.google.android.gms.auth.api.signin.RevocationBoundService;
import p384se.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s extends o {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RevocationBoundService f29071f;

    public s(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService");
        this.f29071f = revocationBoundService;
    }

    public final void A() {
        if (!h.a(this.f29071f, Binder.getCallingUid())) {
            throw new SecurityException(C1358q.d(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
        }
    }
}
