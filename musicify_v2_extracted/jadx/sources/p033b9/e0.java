package p033b9;

import U.L;
import com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment;
import kotlin.Pair;
import kotlin.Unit;
import p308oi.a;
import p425ui.j;
import p506z0.InterfaceC6996r0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e0 implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f35509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f35510c;

    public /* synthetic */ e0(Object obj, InterfaceC7000t0 interfaceC7000t0, int i10) {
        this.f35508a = i10;
        this.f35509b = obj;
        this.f35510c = interfaceC7000t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        InterfaceC7000t0 interfaceC7000t0 = this.f35510c;
        Object obj = this.f35509b;
        switch (this.f35508a) {
            case 0:
                int i10 = ICloudMemberEnterPasswordFragment.f43428e;
                ((ICloudMemberEnterPasswordFragment) obj).A1((String) interfaceC7000t0.getValue());
                return Unit.f62964a;
            default:
                L l = (L) obj;
                return new Pair(Float.valueOf(j.g(l.h() == 0 ? l.i() / ((InterfaceC6996r0) interfaceC7000t0).p() : 1.0f, 0.0f, 1.0f)), Float.valueOf(l.i()));
        }
    }
}
