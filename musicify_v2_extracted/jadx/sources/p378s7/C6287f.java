package p378s7;

import H0.h;
import Rb.n;
import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.q;
import p411u1.c;
import p446w0.R1;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: s7.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6287f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f75361a = new h(1873220227, a.f75362a, false);

    /* JADX INFO: renamed from: s7.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements q<String, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f75362a = new a();

        @Override // p308oi.q
        public final Unit invoke(String str, InterfaceC6988n interfaceC6988n, Integer num) {
            String it = str;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            l.g(it, "it");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                R1.b(c.a(R.drawable.search_toplevelcontext_safety_arrow, interfaceC6988n2, 6), "", null, ((p036bc.a) interfaceC6988n2.y(n.f17009d)).l, interfaceC6988n2, 56, 4);
            }
            return Unit.f62964a;
        }
    }
}
