package Y9;

import V0.C2558y;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import kotlin.Unit;
import p268mh.C5512i;
import p268mh.x;
import p268mh.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26819a;

    /* JADX WARN: Code duplicated, block: B:22:0x0056  */
    @Override // p308oi.a
    public final Object invoke() {
        boolean z10;
        switch (this.f26819a) {
            case 0:
                if (A.b.g()) {
                    z10 = true;
                } else {
                    Qb.a.f15781a.getClass();
                    if (Qb.a.h()) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
                return Boolean.valueOf(z10);
            case 1:
                int i10 = AlbumPageFragment.f39671k;
                return C4.f.h(Boolean.FALSE);
            case 2:
                return C4.f.h(Boolean.TRUE);
            case 3:
                return Unit.f62964a;
            default:
                float f10 = C5512i.f65561a;
                long j10 = C2558y.f23311i;
                return new x(j10, new z(j10 != 16 ? C2558y.b(j10, C2558y.d(j10) * 0.7f) : j10), C5512i.f65561a, 0.15f, 16);
        }
    }
}
