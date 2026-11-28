package p089E1;

import bi.C10083v;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4130u0;
import p985z1.C25664W;
import p985z1.C25672c;

/* JADX INFO: renamed from: E1.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0977l {

    /* JADX INFO: renamed from: a */
    public C0952L f3140a;

    /* JADX INFO: renamed from: b */
    public C0978m f3141b;

    /* JADX INFO: renamed from: a */
    public final C0952L m1686a(List<? extends InterfaceC0975j> list) {
        InterfaceC0975j interfaceC0975j = null;
        try {
            int size = list.size();
            int i10 = 0;
            InterfaceC0975j interfaceC0975j2 = null;
            while (i10 < size) {
                try {
                    InterfaceC0975j interfaceC0975j3 = list.get(i10);
                    try {
                        interfaceC0975j3.mo1659a(this.f3141b);
                        i10++;
                        interfaceC0975j2 = interfaceC0975j3;
                    } catch (Exception e10) {
                        e = e10;
                        interfaceC0975j = interfaceC0975j3;
                        StringBuilder sb2 = new StringBuilder();
                        StringBuilder sb3 = new StringBuilder("Error while applying EditCommand batch to buffer (length=");
                        sb3.append(this.f3141b.f3142a.m1646a());
                        sb3.append(", composition=");
                        sb3.append(this.f3141b.m1689c());
                        sb3.append(", selection=");
                        C0978m c0978m = this.f3141b;
                        sb3.append((Object) C25664W.m31993i(C4130u0.m6260d(c0978m.f3143b, c0978m.f3144c)));
                        sb3.append("):");
                        sb2.append(sb3.toString());
                        sb2.append('\n');
                        C10083v.m14452h0(list, sb2, "\n", null, null, new C0976k(interfaceC0975j, 0, this), 60);
                        String string = sb2.toString();
                        C19981l.m26524f(string, "toString(...)");
                        throw new RuntimeException(string, e);
                    }
                } catch (Exception e11) {
                    e = e11;
                    interfaceC0975j = interfaceC0975j2;
                }
            }
            C0978m c0978m2 = this.f3141b;
            c0978m2.getClass();
            C25672c c25672c = new C25672c(c0978m2.f3142a.toString());
            C0978m c0978m3 = this.f3141b;
            long jM6260d = C4130u0.m6260d(c0978m3.f3143b, c0978m3.f3144c);
            C25664W c25664w = C25664W.m31992h(this.f3140a.f3075b) ? null : new C25664W(jM6260d);
            C0952L c0952l = new C0952L(c25672c, c25664w != null ? c25664w.f88247a : C4130u0.m6260d(C25664W.m31990f(jM6260d), C25664W.m31991g(jM6260d)), this.f3141b.m1689c());
            this.f3140a = c0952l;
            return c0952l;
        } catch (Exception e12) {
            e = e12;
        }
    }
}
