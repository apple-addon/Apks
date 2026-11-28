package p341qc;

import X2.C2699a;
import X2.C2704f;
import X2.D;
import X2.s;
import android.content.Context;
import com.apple.android.music.R;
import kotlin.Unit;
import p135g3.B;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class n implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f74240b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C2704f f74241c;

    public n(int i10, Context context, C2704f c2704f) {
        this.f74239a = i10;
        this.f74240b = context;
        this.f74241c = c2704f;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            D.a(new C2699a(this.f74239a), this.f74240b.getString(R.string.upnext_button_previous_track), B.e(s.a.f25535a, s.f74262h), 0, this.f74241c, interfaceC6988n2, 32768, 8);
        }
        return Unit.f62964a;
    }
}
