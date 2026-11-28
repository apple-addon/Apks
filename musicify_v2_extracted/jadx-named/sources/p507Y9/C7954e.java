package p507Y9;

import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import kotlin.Unit;
import mh.C20690i;
import mh.C20705x;
import mh.C20707z;
import p000A.C0001b;
import p048C4.C0558f;
import p347Qb.C4777a;
import p438V0.C7017y;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: Y9.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C7954e implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f27184a;

    /* JADX WARN: Code duplicated, block: B:22:0x0056  */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        boolean z10;
        switch (this.f27184a) {
            case 0:
                if (C0001b.m7g()) {
                    z10 = true;
                } else {
                    C4777a.f15977a.getClass();
                    if (C4777a.m7054h()) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
                return Boolean.valueOf(z10);
            case 1:
                int i10 = AlbumPageFragment.f40849k;
                return C0558f.m1093h(Boolean.FALSE);
            case 2:
                return C0558f.m1093h(Boolean.TRUE);
            case 3:
                return Unit.f64582a;
            default:
                float f10 = C20690i.f67217a;
                long j10 = C7017y.f23612i;
                return new C20705x(j10, new C20707z(j10 != 16 ? C7017y.m9469b(j10, C7017y.m9471d(j10) * 0.7f) : j10), C20690i.f67217a, 0.15f, 16);
        }
    }
}
