package ae;

import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.internal.AbstractC16481a;
import ke.C19920a;
import ne.C20856m;
import p471Wd.C7469a;
import p750le.C20330D;

/* JADX INFO: renamed from: ae.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC8502l extends AbstractC16481a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC8502l(C20330D c20330d) {
        super(c20330d);
        C19920a<GoogleSignInOptions> c19920a = C7469a.f25333a;
        C20856m.m27428i(c20330d, "GoogleApiClient must not be null");
        C20856m.m27428i(c19920a, "Api must not be null");
    }
}
