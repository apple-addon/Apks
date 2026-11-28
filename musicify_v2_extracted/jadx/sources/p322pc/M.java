package p322pc;

import X2.C2699a;
import X2.C2704f;
import X2.D;
import X2.F;
import X2.j;
import X2.s;
import android.content.Context;
import com.apple.android.music.R;
import kotlin.Unit;
import p114f3.a;
import p135g3.B;
import p263mc.O;
import p302oc.b;
import p308oi.p;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class M implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f68389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f68390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f68391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f68392d;

    public M(int i10, Context context, boolean z10, InterfaceC7000t0 interfaceC7000t0) {
        this.f68389a = i10;
        this.f68390b = context;
        this.f68391c = z10;
        this.f68392d = interfaceC7000t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            D.a(new C2699a(this.f68389a), this.f68390b.getString((this.f68391c && ((O.d) this.f68392d.getValue()).f65292i) ? R.string.pause_button : R.string.play_button), B.e(s.a.f25535a, b.f67317M), 0, new C2704f(new F(((a) interfaceC6988n2.y(j.f25520e)).f57849e)), interfaceC6988n2, 32768, 8);
        }
        return Unit.f62964a;
    }
}
