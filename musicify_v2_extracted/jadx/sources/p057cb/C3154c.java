package p057cb;

import E1.M;
import H0.h;
import O0.i;
import Rb.n;
import S.C2062f1;
import S.O0;
import U.InterfaceC2404d;
import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p036bc.g;
import p308oi.q;
import p446w0.S5;
import p506z0.InterfaceC6988n;
import p507z1.X;

/* JADX INFO: renamed from: cb.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3154c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f36942a = new h(1548645183, a.f36943a, false);

    /* JADX INFO: renamed from: cb.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f36943a = new a();

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2404d item = interfaceC2404d;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            l.g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                String strS = O1.q.s(interfaceC6988n2, R.string.social_find_and_follow_friends_no_recommendations);
                X xD = ((g) interfaceC6988n2.y(n.f17010e)).l.d(interfaceC6988n2);
                S5.b(strS, O0.f(C2062f1.e(i.a.f14365a, 1.0f), M.f(interfaceC6988n2, R.dimen.default_padding)), ((p036bc.a) interfaceC6988n2.y(n.f17009d)).f35667z, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, xD, interfaceC6988n2, 0, 0, 130040);
            }
            return Unit.f62964a;
        }
    }
}
