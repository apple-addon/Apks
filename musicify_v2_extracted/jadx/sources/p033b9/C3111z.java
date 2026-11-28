package p033b9;

import S.A;
import Sb.S4;
import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.a;
import p308oi.q;
import p446w0.W4;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: b9.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3111z implements q<A, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC3109x f35588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ W4 f35589b;

    public C3111z(AbstractC3109x abstractC3109x, W4 w10) {
        this.f35588a = abstractC3109x;
        this.f35589b = w10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.q
    public final Unit invoke(A a10, InterfaceC6988n interfaceC6988n, Integer num) {
        a aVar;
        A PreferenceCard = a10;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        l.g(PreferenceCard, "$this$PreferenceCard");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            String strS = O1.q.s(interfaceC6988n2, R.string.t_and_c_send_email);
            AbstractC3109x abstractC3109x = this.f35588a;
            boolean z10 = ((String) abstractC3109x.f35579g.getValue()) != null;
            String str = (String) abstractC3109x.f35579g.getValue();
            interfaceC6988n2.P(616357121);
            if (str == null) {
                aVar = null;
            } else {
                interfaceC6988n2.P(-2112916168);
                boolean zO = interfaceC6988n2.O(abstractC3109x);
                Object objA = interfaceC6988n2.A();
                if (zO || objA == InterfaceC6988n.a.f86081a) {
                    objA = new C3110y(abstractC3109x, 0, this.f35589b);
                    interfaceC6988n2.t(objA);
                }
                aVar = (a) objA;
                interfaceC6988n2.J();
            }
            a aVar2 = aVar;
            interfaceC6988n2.J();
            S4.a(null, strS, null, z10, false, false, false, aVar2, null, null, interfaceC6988n2, 0, 885);
        }
        return Unit.f62964a;
    }
}
