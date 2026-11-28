package p453w7;

import K1.h;
import O0.i;
import O1.c;
import O1.q;
import Rb.n;
import S.C2062f1;
import S.O0;
import V0.C2558y;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p036bc.a;
import p036bc.g;
import p308oi.p;
import p312p1.C5675o0;
import p312p1.r1;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Y {
    public static final void a(final boolean z10, InterfaceC6988n interfaceC6988n, final int i10) {
        String string;
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(-360294531);
        if ((((c6994qI.c(z10) ? 4 : 2) | i10) & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            c cVar = (c) c6994qI.y(C5675o0.f67966h);
            c6994qI.P(48201431);
            float fQ1 = cVar.q1((int) (((r1) c6994qI.y(C5675o0.f67977t)).a() & 4294967295L)) * 0.12f;
            c6994qI.Y(false);
            if (z10) {
                c6994qI.P(1494461115);
                string = ((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b)).getString(R.string.playlist_edit_emptystate_guidance);
                c6994qI.Y(false);
            } else {
                c6994qI.P(1494556626);
                string = ((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b)).getString(R.string.playlist_edit_emptystate_guidance_noanthem);
                c6994qI.Y(false);
            }
            l.d(string);
            float f10 = 36;
            c6994q = c6994qI;
            S5.b(string, O0.i(C2062f1.e(i.a.f14365a, 1.0f), f10, fQ1, f10, 0), C2558y.b(((a) c6994qI.y(n.f17009d)).f35615B, 0.65f), q.k(16), null, null, null, 0L, null, new h(3), 0L, 0, false, 0, 0, null, ((g) c6994qI.y(n.f17010e)).f35713q.d(c6994qI), c6994q, 24576, 0, 130024);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(z10, i10) { // from class: w7.X

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ boolean f80442a;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    Y.a(this.f80442a, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
