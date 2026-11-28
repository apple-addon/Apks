package E1;

import Nj.C1727u0;
import java.util.List;
import p507z1.C7015c;

/* JADX INFO: renamed from: E1.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1053l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public L f3135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C1054m f3136b;

    public final L a(List<? extends InterfaceC1051j> list) {
        InterfaceC1051j interfaceC1051j = null;
        try {
            int size = list.size();
            int i10 = 0;
            InterfaceC1051j interfaceC1051j2 = null;
            while (i10 < size) {
                try {
                    InterfaceC1051j interfaceC1051j3 = list.get(i10);
                    try {
                        interfaceC1051j3.a(this.f3136b);
                        i10++;
                        interfaceC1051j2 = interfaceC1051j3;
                    } catch (Exception e10) {
                        e = e10;
                        interfaceC1051j = interfaceC1051j3;
                        StringBuilder sb2 = new StringBuilder();
                        StringBuilder sb3 = new StringBuilder("Error while applying EditCommand batch to buffer (length=");
                        sb3.append(this.f3136b.f3137a.a());
                        sb3.append(", composition=");
                        sb3.append(this.f3136b.c());
                        sb3.append(", selection=");
                        C1054m c1054m = this.f3136b;
                        sb3.append((Object) p507z1.W.i(C1727u0.d(c1054m.f3138b, c1054m.f3139c)));
                        sb3.append("):");
                        sb2.append(sb3.toString());
                        sb2.append('\n');
                        p042bi.v.h0(list, sb2, "\n", null, null, new C1052k(interfaceC1051j, 0, this), 60);
                        String string = sb2.toString();
                        kotlin.jvm.internal.l.f(string, "toString(...)");
                        throw new RuntimeException(string, e);
                    }
                } catch (Exception e11) {
                    e = e11;
                    interfaceC1051j = interfaceC1051j2;
                }
            }
            C1054m c1054m2 = this.f3136b;
            c1054m2.getClass();
            C7015c c7015c = new C7015c(c1054m2.f3137a.toString());
            C1054m c1054m3 = this.f3136b;
            long jD = C1727u0.d(c1054m3.f3138b, c1054m3.f3139c);
            p507z1.W w = p507z1.W.h(this.f3135a.f3072b) ? null : new p507z1.W(jD);
            L l = new L(c7015c, w != null ? w.f86329a : C1727u0.d(p507z1.W.f(jD), p507z1.W.g(jD)), this.f3136b.c());
            this.f3135a = l;
            return l;
        } catch (Exception e12) {
            e = e12;
        }
    }
}
