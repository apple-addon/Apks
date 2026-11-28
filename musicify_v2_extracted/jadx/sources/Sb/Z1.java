package Sb;

import S.C2062f1;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class Z1 {
    public static final void a(final O0.i iVar, final long j10, float f10, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        float fH;
        final float f11;
        C6994q c6994qI = interfaceC6988n.i(2073821948);
        int i12 = i10 | (c6994qI.O(iVar) ? 4 : 2) | (c6994qI.f(j10) ? 32 : 16) | 128;
        if ((i12 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            f11 = f10;
        } else {
            c6994qI.z0();
            if ((i10 & 1) == 0 || c6994qI.g0()) {
                i11 = i12 & (-897);
                fH = ExtensionsKt.h(X1.f19939a, c6994qI);
            } else {
                c6994qI.I();
                i11 = i12 & (-897);
                fH = f10;
            }
            c6994qI.Z();
            p446w0.R1.b(p411u1.c.a(R.drawable.listitem_video, c6994qI, 6), O1.q.s(c6994qI, R.string.video), C2062f1.n(iVar, fH), j10, c6994qI, 8 | ((i11 << 6) & 7168), 0);
            f11 = fH;
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(j10, f11, i10) { // from class: Sb.Y1

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ long f19964b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ float f19965c;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    long j11 = this.f19964b;
                    float f12 = this.f19965c;
                    Z1.a(this.f19963a, j11, f12, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
