package p453w7;

import H0.h;
import K.C1565w;
import O0.i;
import Rb.n;
import V0.C2558y;
import com.apple.android.music.R;
import kotlin.Unit;
import p308oi.p;
import p411u1.c;
import p446w0.R1;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: w7.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6567d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f80470a = new h(-165173477, a.f80471a, false);

    /* JADX INFO: renamed from: w7.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f80471a = new a();

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                R1.b(c.a(R.drawable.playlist_editing_imagepicker, interfaceC6988n2, 6), null, C1565w.b(i.a.f14365a, C2558y.f23310h, p003a0.h.f28635a), ((p036bc.a) interfaceC6988n2.y(n.f17009d)).l, interfaceC6988n2, 56, 0);
            }
            return Unit.f62964a;
        }
    }
}
