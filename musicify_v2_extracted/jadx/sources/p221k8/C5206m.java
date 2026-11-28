package p221k8;

import H.U;
import H0.h;
import O0.i;
import Rb.n;
import S.C2062f1;
import S.O0;
import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p036bc.g;
import p308oi.p;
import p308oi.q;
import p446w0.S5;
import p506z0.InterfaceC6988n;
import p507z1.X;

/* JADX INFO: renamed from: k8.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5206m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f62433a = new h(-1813118223, a.f62435a, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f62434b = new h(1593386230, b.f62436a, false);

    /* JADX INFO: renamed from: k8.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements q<U, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f62435a = new a();

        @Override // p308oi.q
        public final Unit invoke(U u9, InterfaceC6988n interfaceC6988n, Integer num) {
            U AnimatedVisibility = u9;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            num.intValue();
            l.g(AnimatedVisibility, "$this$AnimatedVisibility");
            String strS = O1.q.s(interfaceC6988n2, R.string.location);
            X xD = ((g) interfaceC6988n2.y(n.f17010e)).f35710n.d(interfaceC6988n2);
            S5.b(strS, O0.j(C2062f1.e(i.a.f14365a, 1.0f), 0.0f, 0.0f, 0.0f, X0.f62267a, 7), ((p036bc.a) interfaceC6988n2.y(n.f17009d)).f35667z, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, xD, interfaceC6988n2, 48, 0, 130040);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: k8.m$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f62436a = new b();

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                S5.b(O1.q.s(interfaceC6988n2, R.string.search_cities), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n2, 0, 0, 262142);
            }
            return Unit.f62964a;
        }
    }
}
