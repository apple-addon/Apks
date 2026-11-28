package p446w0;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F4 implements q<M4, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f78170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C6488r4 f78171b;

    public F4(C6488r4 c6488r4, boolean z10) {
        this.f78170a = z10;
        this.f78171b = c6488r4;
    }

    @Override // p308oi.q
    public final Unit invoke(M4 m10, InterfaceC6988n interfaceC6988n, Integer num) {
        int iIntValue = num.intValue();
        C6537y4.f79999a.b(m10, null, this.f78170a, this.f78171b, null, null, 0.0f, 0.0f, interfaceC6988n, (iIntValue & 14) | 100663296, BR.isPiP);
        return Unit.f62964a;
    }
}
