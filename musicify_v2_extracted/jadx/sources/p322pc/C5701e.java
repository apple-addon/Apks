package p322pc;

import X2.C2699a;
import X2.C2704f;
import X2.D;
import X2.F;
import X2.j;
import X2.s;
import com.apple.android.music.R;
import kotlin.Unit;
import p114f3.a;
import p135g3.B;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: pc.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5701e implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f68485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f68486b;

    public C5701e(String str, float f10) {
        this.f68485a = str;
        this.f68486b = f10;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            D.a(new C2699a(R.drawable.ic_widgets_appicon_note), this.f68485a, B.e(s.a.f25535a, this.f68486b * 0.6f), 0, new C2704f(new F(((a) interfaceC6988n2.y(j.f25520e)).f57861r)), interfaceC6988n2, 32768, 8);
        }
        return Unit.f62964a;
    }
}
