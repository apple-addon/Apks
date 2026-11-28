package p920w0;

import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.F4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23904F4 implements InterfaceC21238q<C23953M4, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f79943a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24184r4 f79944b;

    public C23904F4(C24184r4 c24184r4, boolean z10) {
        this.f79943a = z10;
        this.f79944b = c24184r4;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(C23953M4 c23953m4, InterfaceC25604n interfaceC25604n, Integer num) {
        int iIntValue = num.intValue();
        C24233y4.f81821a.m30453b(c23953m4, null, this.f79943a, this.f79944b, null, null, 0.0f, 0.0f, interfaceC25604n, (iIntValue & 14) | 100663296, C13449BR.isPiP);
        return Unit.f64582a;
    }
}
