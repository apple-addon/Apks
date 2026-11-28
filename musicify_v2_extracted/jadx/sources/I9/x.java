package I9;

import Nj.D;
import com.google.firebase.crashlytics.FirebaseCrashlytics;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class x extends p108ei.a implements D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f7546a;

    /* JADX WARN: Illegal instructions before constructor call */
    public x(d dVar) {
        D.a aVar = D.a.f13561a;
        this.f7546a = dVar;
        super(aVar);
    }

    @Override // Nj.D
    public final void handleException(p108ei.e eVar, Throwable th2) {
        String str = "Uncaught exception in playlist edit session scope: " + th2;
        String str2 = this.f7546a.f7402g;
        if (str == null || FirebaseCrashlytics.getInstance() == null) {
            return;
        }
        FirebaseCrashlytics.getInstance().log(str);
    }
}
