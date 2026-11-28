package p322pc;

import H0.i;
import X2.j;
import X2.s;
import android.content.Context;
import com.apple.android.music.profiles.A;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p135g3.B;
import p135g3.t;
import p135g3.y;
import p135g3.z;
import p236l3.e;
import p236l3.f;
import p302oc.b;
import p302oc.c;
import p308oi.q;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d0 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements q<z, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f68484a;

        public a(String str) {
            this.f68484a = str;
        }

        @Override // p308oi.q
        public final Unit invoke(z zVar, InterfaceC6988n interfaceC6988n, Integer num) {
            z Row = zVar;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            num.intValue();
            l.g(Row, "$this$Row");
            f fVarA = c.a(c.f67357b, ((p114f3.a) interfaceC6988n2.y(j.f25520e)).f57861r, interfaceC6988n2, 4);
            s sVarG = B.g(s.a.f25535a);
            String str = this.f68484a;
            if (str == null) {
                str = "";
            }
            e.a(str, sVarG, fVarA, 1, interfaceC6988n2, 3072, 0);
            return Unit.f62964a;
        }
    }

    public static final void a(String str, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(-1206719806);
        if ((((c6994qI.O(str) ? 4 : 2) | i10) & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
        } else {
            s.a aVar = s.a.f25535a;
            float f10 = b.f67341j;
            y.a(t.c(aVar, f10, b.f67350t / ((Context) c6994qI.y(j.f25517b)).getResources().getConfiguration().fontScale, (2 * f10) + 6, 4), 0, 0, i.c(-1830533666, true, new a(str), c6994qI), c6994qI, 3072, 6);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new A(i10, 2, str);
        }
    }
}
