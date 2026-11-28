package ae;

import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import java.util.Set;
import java.util.concurrent.Semaphore;
import p908v3.AbstractC23638a;

/* JADX INFO: renamed from: ae.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8496f extends AbstractC23638a {

    /* JADX INFO: renamed from: j */
    public final Semaphore f29477j;

    /* JADX INFO: renamed from: k */
    public final Set f29478k;

    public C8496f(SignInHubActivity signInHubActivity, Set set) {
        this.f78975c = false;
        this.f78976d = false;
        this.f78977e = true;
        this.f78978f = false;
        signInHubActivity.getApplicationContext();
        this.f29477j = new Semaphore(0);
        this.f29478k = set;
    }
}
