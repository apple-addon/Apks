package p567b9;

import com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment;
import kotlin.Pair;
import kotlin.Unit;
import p418U.C6509L;
import p803oi.InterfaceC21222a;
import p902ui.C23539j;
import p984z0.InterfaceC25617r0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: b9.e0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C9883e0 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36055a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f36056b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0 f36057c;

    public /* synthetic */ C9883e0(Object obj, InterfaceC25623t0 interfaceC25623t0, int i10) {
        this.f36055a = i10;
        this.f36056b = obj;
        this.f36057c = interfaceC25623t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        InterfaceC25623t0 interfaceC25623t0 = this.f36057c;
        Object obj = this.f36056b;
        switch (this.f36055a) {
            case 0:
                int i10 = ICloudMemberEnterPasswordFragment.f44646e;
                ((ICloudMemberEnterPasswordFragment) obj).m16386A1((String) interfaceC25623t0.getValue());
                return Unit.f64582a;
            default:
                C6509L c6509l = (C6509L) obj;
                return new Pair(Float.valueOf(C23539j.m29859g(c6509l.m8757h() == 0 ? c6509l.m8758i() / ((InterfaceC25617r0) interfaceC25623t0).mo31950p() : 1.0f, 0.0f, 1.0f)), Float.valueOf(c6509l.m8758i()));
        }
    }
}
