package p024b0;

import com.apple.android.music.social.fragments.SocialEditProfileOptionsFragment;
import java.util.List;
import kotlin.Unit;
import p308oi.a;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class K implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f34279b;

    public /* synthetic */ K(InterfaceC7000t0 interfaceC7000t0, int i10) {
        this.f34278a = i10;
        this.f34279b = interfaceC7000t0;
    }

    @Override // p308oi.a
    public final Object invoke() {
        InterfaceC7000t0 interfaceC7000t0 = this.f34279b;
        switch (this.f34278a) {
            case 0:
                if (interfaceC7000t0 != null) {
                    return (List) interfaceC7000t0.getValue();
                }
                return null;
            case 1:
                float f10 = SocialEditProfileOptionsFragment.f50041g;
                interfaceC7000t0.setValue(Boolean.TRUE);
                return Unit.f62964a;
            default:
                interfaceC7000t0.setValue(Boolean.FALSE);
                return Unit.f62964a;
        }
    }
}
