package p033b9;

import com.apple.android.music.icloud2.fragment.ChildAccountCreationNameFragment;
import kotlin.Unit;
import p308oi.l;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: b9.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3100n implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f35546b;

    public /* synthetic */ C3100n(InterfaceC7000t0 interfaceC7000t0, int i10) {
        this.f35545a = i10;
        this.f35546b = interfaceC7000t0;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        InterfaceC7000t0 interfaceC7000t0 = this.f35546b;
        String it = (String) obj;
        switch (this.f35545a) {
            case 0:
                kotlin.jvm.internal.l.g(it, "it");
                int i10 = ChildAccountCreationNameFragment.f43335e;
                interfaceC7000t0.setValue(it);
                break;
            default:
                kotlin.jvm.internal.l.g(it, "it");
                interfaceC7000t0.setValue(it);
                break;
        }
        return Unit.f62964a;
    }
}
