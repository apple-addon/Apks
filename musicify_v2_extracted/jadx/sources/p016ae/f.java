package p016ae;

import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import java.util.Set;
import java.util.concurrent.Semaphore;
import p431v3.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Semaphore f29063j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Set f29064k;

    public f(SignInHubActivity signInHubActivity, Set set) {
        this.f77219c = false;
        this.f77220d = false;
        this.f77221e = true;
        this.f77222f = false;
        signInHubActivity.getApplicationContext();
        this.f29063j = new Semaphore(0);
        this.f29064k = set;
    }
}
