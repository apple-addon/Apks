package p322pc;

import G4.L;
import H0.i;
import X2.s;
import Z2.H;
import android.content.Intent;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p005a3.n;
import p135g3.B;
import p135g3.C4987a;
import p135g3.f;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: pc.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5702f implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f68487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Intent f68488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f68489c;

    public C5702f(float f10, Intent intent, String str) {
        this.f68487a = f10;
        this.f68488b = intent;
        this.f68489c = str;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            s.a aVar = s.a.f25535a;
            float f10 = this.f68487a;
            f.a(L.b(H.a(B.e(aVar, f10), f10 / 2), n.a(this.f68488b)), C4987a.f58549f, i.c(1091473108, true, new C5701e(this.f68489c, f10), interfaceC6988n2), interfaceC6988n2, BR.showDescription, 0);
        }
        return Unit.f62964a;
    }
}
