package p831qc;

import android.content.Context;
import com.apple.android.music.R;
import kotlin.Unit;
import p480X2.C7593D;
import p480X2.C7598a;
import p480X2.C7603f;
import p480X2.InterfaceC7616s;
import p651g3.C18637B;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: qc.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C22791o implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f75953a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f75954b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f75955c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C7603f f75956d;

    public C22791o(int i10, Context context, boolean z10, C7603f c7603f) {
        this.f75953a = i10;
        this.f75954b = context;
        this.f75955c = z10;
        this.f75956d = c7603f;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C7593D.m10093a(new C7598a(this.f75953a), this.f75954b.getString(this.f75955c ? R.string.ax_video_player_pause : R.string.ax_video_player_play), C18637B.m24772e(InterfaceC7616s.a.f25880a, C22795s.f75974i), 0, this.f75956d, interfaceC25604n2, 32768, 8);
        }
        return Unit.f64582a;
    }
}
