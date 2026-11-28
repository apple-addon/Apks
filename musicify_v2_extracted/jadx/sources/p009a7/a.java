package p009a7;

import Dh.e;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.amplify.AmplifyLoadingViewModel;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f28823b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f28824c;

    public /* synthetic */ a(Object obj, int i10, Object obj2) {
        this.f28822a = i10;
        this.f28823b = obj;
        this.f28824c = obj2;
    }

    @Override // Dh.e
    public final void accept(Object obj) throws Throwable {
        switch (this.f28822a) {
            case 0:
                AmplifyLoadingViewModel.redeemCodeWithBody$lambda$5((AmplifyLoadingViewModel) this.f28823b, (String) this.f28824c, (Throwable) obj);
                break;
            default:
                AppleMusicApplication appleMusicApplication = (AppleMusicApplication) this.f28823b;
                e eVar = (e) this.f28824c;
                SVMediaError sVMediaError = (SVMediaError) obj;
                appleMusicApplication.f37880b = false;
                l.d(sVMediaError);
                sVMediaError.code().name();
                eVar.accept(sVMediaError);
                appleMusicApplication.d();
                break;
        }
    }
}
