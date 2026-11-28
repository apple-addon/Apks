package p016ae;

import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.internal.a;
import p245le.D;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class l extends a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(D d10) {
        super(d10);
        p227ke.a<GoogleSignInOptions> aVar = Wd.a.f24998a;
        C5538m.i(d10, "GoogleApiClient must not be null");
        C5538m.i(aVar, "Api must not be null");
    }
}
