package p546a7;

import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.amplify.AmplifyLoadingViewModel;
import kotlin.jvm.internal.C19981l;
import p083Dh.InterfaceC0873e;

/* JADX INFO: renamed from: a7.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C8428a implements InterfaceC0873e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f29232a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f29233b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f29234c;

    public /* synthetic */ C8428a(Object obj, int i10, Object obj2) {
        this.f29232a = i10;
        this.f29233b = obj;
        this.f29234c = obj2;
    }

    @Override // p083Dh.InterfaceC0873e
    public final void accept(Object obj) throws Throwable {
        switch (this.f29232a) {
            case 0:
                AmplifyLoadingViewModel.redeemCodeWithBody$lambda$5((AmplifyLoadingViewModel) this.f29233b, (String) this.f29234c, (Throwable) obj);
                break;
            default:
                AppleMusicApplication appleMusicApplication = (AppleMusicApplication) this.f29233b;
                InterfaceC0873e interfaceC0873e = (InterfaceC0873e) this.f29234c;
                SVMediaError sVMediaError = (SVMediaError) obj;
                appleMusicApplication.f38477b = false;
                C19981l.m26522d(sVMediaError);
                sVMediaError.code().name();
                interfaceC0873e.accept(sVMediaError);
                appleMusicApplication.m15186d();
                break;
        }
    }
}
