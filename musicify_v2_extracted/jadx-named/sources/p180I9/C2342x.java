package p180I9;

import com.google.firebase.crashlytics.FirebaseCrashlytics;
import p292Nj.InterfaceC4046D;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: I9.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C2342x extends AbstractC18306a implements InterfaceC4046D {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2322d f7626a;

    /* JADX WARN: Illegal instructions before constructor call */
    public C2342x(C2322d c2322d) {
        InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
        this.f7626a = c2322d;
        super(aVar);
    }

    @Override // p292Nj.InterfaceC4046D
    public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
        String str = "Uncaught exception in playlist edit session scope: " + th2;
        String str2 = this.f7626a.f7479g;
        if (str == null || FirebaseCrashlytics.getInstance() == null) {
            return;
        }
        FirebaseCrashlytics.getInstance().log(str);
    }
}
