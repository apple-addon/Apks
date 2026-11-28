package p057cb;

import com.apple.applemediaservices.onboardingkit.PrivacyLinkKt;
import kotlin.Unit;
import p308oi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i1 implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f37021b;

    public /* synthetic */ i1(int i10, a aVar) {
        this.f37020a = i10;
        this.f37021b = aVar;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f37020a) {
            case 0:
                this.f37021b.invoke();
                return Unit.f62964a;
            default:
                return PrivacyLinkKt.PrivacyLink$lambda$3$lambda$2(this.f37021b);
        }
    }
}
