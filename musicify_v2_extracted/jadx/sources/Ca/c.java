package Ca;

import android.os.Bundle;
import com.apple.android.music.sdk.SDKLandingFragment;
import com.apple.android.music.sdk.SdkLandingViewModel;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p291o1.InterfaceC5563g;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2108b;

    public /* synthetic */ c(Object obj, int i10) {
        this.f2107a = i10;
        this.f2108b = obj;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f2107a) {
            case 0:
                Bundle result = (Bundle) obj2;
                l.g((String) obj, "<unused var>");
                l.g(result, "result");
                ((SdkLandingViewModel) ((SDKLandingFragment) this.f2108b).f48746a.getValue()).onConsentResult(result.getBoolean("consent_granted"));
                break;
            default:
                ((InterfaceC5563g.a.C0784a) this.f2108b).invoke(obj);
                break;
        }
        return Unit.f62964a;
    }
}
