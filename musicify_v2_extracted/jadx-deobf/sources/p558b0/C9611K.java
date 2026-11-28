package p558b0;

import com.apple.android.music.social.fragments.SocialEditProfileOptionsFragment;
import java.util.List;
import kotlin.Unit;
import p803oi.InterfaceC21222a;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: b0.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9611K implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f34801a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0 f34802b;

    public /* synthetic */ C9611K(InterfaceC25623t0 interfaceC25623t0, int i10) {
        this.f34801a = i10;
        this.f34802b = interfaceC25623t0;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        InterfaceC25623t0 interfaceC25623t0 = this.f34802b;
        switch (this.f34801a) {
            case 0:
                if (interfaceC25623t0 != null) {
                    return (List) interfaceC25623t0.getValue();
                }
                return null;
            case 1:
                float f10 = SocialEditProfileOptionsFragment.f51412g;
                interfaceC25623t0.setValue(Boolean.TRUE);
                return Unit.f64582a;
            default:
                interfaceC25623t0.setValue(Boolean.FALSE);
                return Unit.f64582a;
        }
    }
}
