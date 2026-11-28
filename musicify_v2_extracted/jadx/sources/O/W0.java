package O;

import Nj.C1699g;
import com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragmentKt;
import kotlin.Unit;
import p020ai.InterfaceC2826f;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class W0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13912b;

    public /* synthetic */ W0(C1738a1 c1738a1) {
        this.f13911a = 0;
        this.f13912b = c1738a1;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f13911a) {
            case 0:
                float fFloatValue = ((Float) obj).floatValue();
                float fFloatValue2 = ((Float) obj2).floatValue();
                C1738a1 c1738a1 = (C1738a1) this.f13912b;
                C1699g.c(c1738a1.f2(), null, null, new c1(c1738a1, fFloatValue, fFloatValue2, null), 3);
                return Boolean.TRUE;
            case 1:
                ((Integer) obj2).getClass();
                int iM = com.apple.android.music.library3.librarypin.o.m(7);
                AccountSettingsSubscriptionFragmentKt.b((H0.h) this.f13912b, (InterfaceC6988n) obj, iM);
                return Unit.f62964a;
            default:
                ((Integer) obj2).getClass();
                int iM2 = com.apple.android.music.library3.librarypin.o.m(1);
                p453w7.I.b((p308oi.a) this.f13912b, (InterfaceC6988n) obj, iM2);
                return Unit.f62964a;
        }
    }

    public /* synthetic */ W0(InterfaceC2826f interfaceC2826f, int i10, int i11) {
        this.f13911a = i11;
        this.f13912b = interfaceC2826f;
    }
}
