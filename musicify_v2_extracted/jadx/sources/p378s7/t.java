package p378s7;

import O1.q;
import com.apple.android.music.R;
import kotlin.Unit;
import p308oi.p;
import p411u1.f;
import p446w0.R1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class t implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C6283b f75438a;

    public t(C6283b c6283b) {
        this.f75438a = c6283b;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            R1.c(f.b(R.drawable.button_icon_shuffle, interfaceC6988n2, 54), q.s(interfaceC6988n2, R.string.play_shuffled), null, this.f75438a.f75352e, interfaceC6988n2, 0, 4);
        }
        return Unit.f62964a;
    }
}
