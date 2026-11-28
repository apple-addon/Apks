package p033b9;

import com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment;
import kotlin.Unit;
import p308oi.l;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class W implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f35454b;

    public /* synthetic */ W(InterfaceC7000t0 interfaceC7000t0, int i10) {
        this.f35453a = i10;
        this.f35454b = interfaceC7000t0;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        InterfaceC7000t0 interfaceC7000t0 = this.f35454b;
        switch (this.f35453a) {
            case 0:
                String it = (String) obj;
                kotlin.jvm.internal.l.g(it, "it");
                int i10 = ICloudCVVVerificationFragment.f43411f;
                interfaceC7000t0.setValue(it);
                break;
            default:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                interfaceC7000t0.setValue(bool);
                break;
        }
        return Unit.f62964a;
    }
}
