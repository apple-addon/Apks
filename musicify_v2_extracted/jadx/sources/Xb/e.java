package Xb;

import K.A0;
import S.C2062f1;
import V0.r;
import com.apple.android.music.R;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e implements p308oi.q<String, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f26228a;

    public e(long j10) {
        this.f26228a = j10;
    }

    @Override // p308oi.q
    public final Unit invoke(String str, InterfaceC6988n interfaceC6988n, Integer num) {
        String it = str;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(it, "it");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            A0.b(p411u1.f.b(R.drawable.list_item_favorite_icon, interfaceC6988n2, 54), null, C2062f1.w(O0.i.a.f14365a, null, 3), new r(this.f26228a, 5), interfaceC6988n2, 28080, 32);
        }
        return Unit.f62964a;
    }
}
