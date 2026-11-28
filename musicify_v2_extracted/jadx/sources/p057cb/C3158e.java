package p057cb;

import H0.h;
import O1.q;
import Rb.n;
import com.apple.android.music.R;
import kotlin.Unit;
import p308oi.p;
import p446w0.R1;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: cb.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3158e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f36970a = new h(-63531751, a.f36971a, false);

    /* JADX INFO: renamed from: cb.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f36971a = new a();

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                R1.c(p350r0.a.a(), q.s(interfaceC6988n2, R.string.back), null, ((p036bc.a) interfaceC6988n2.y(n.f17009d)).l, interfaceC6988n2, 0, 4);
            }
            return Unit.f62964a;
        }
    }
}
