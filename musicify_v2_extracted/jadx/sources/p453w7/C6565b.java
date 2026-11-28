package p453w7;

import H0.h;
import O1.q;
import Rb.n;
import com.apple.android.music.R;
import kotlin.Unit;
import p308oi.p;
import p411u1.f;
import p446w0.R1;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: w7.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6565b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f80451a = new h(-1667998513, a.f80453a, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f80452b = new h(395569919, C0865b.f80454a, false);

    /* JADX INFO: renamed from: w7.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f80453a = new a();

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                R1.c(f.b(R.drawable.ic_swipe_delete, interfaceC6988n2, 54), q.s(interfaceC6988n2, R.string.delete), null, ((p036bc.a) interfaceC6988n2.y(n.f17009d)).l, interfaceC6988n2, 0, 4);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: w7.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0865b implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0865b f80454a = new C0865b();

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                R1.c(f.b(R.drawable.ic_actionitem_more, interfaceC6988n2, 54), q.s(interfaceC6988n2, R.string.more_options), null, I.f80369a, interfaceC6988n2, 3072, 4);
            }
            return Unit.f62964a;
        }
    }
}
