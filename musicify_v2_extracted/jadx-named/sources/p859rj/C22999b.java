package p859rj;

import bi.C10077p;
import com.google.android.gms.internal.cast.C16500B0;
import dj.C18164c;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p040Bi.C0428s;
import p040Bi.InterfaceC0411b;
import p106Ei.C1112H;
import p106Ei.C1117M;
import p106Ei.InterfaceC1108D;
import p148Gi.InterfaceC1704a;
import p148Gi.InterfaceC1706c;
import p457W.C7296K;
import p558b0.C9583A1;
import p838qj.C22849e;
import p838qj.C22856l;
import tj.C23360c;

/* JADX INFO: renamed from: rj.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22999b implements InterfaceC0411b {

    /* JADX INFO: renamed from: b */
    public final C23001d f76876b = new C23001d();

    @Override // p040Bi.InterfaceC0411b
    /* JADX INFO: renamed from: a */
    public final C1117M mo732a(C23360c c23360c, InterfaceC1108D builtInsModule, Iterable classDescriptorFactories, InterfaceC1706c platformDependentDeclarationFilter, InterfaceC1704a additionalClassPartsProvider, boolean z10) {
        C19981l.m26525g(builtInsModule, "builtInsModule");
        C19981l.m26525g(classDescriptorFactories, "classDescriptorFactories");
        C19981l.m26525g(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        C19981l.m26525g(additionalClassPartsProvider, "additionalClassPartsProvider");
        Set<C18164c> packageFqNames = C0428s.f1481q;
        C9583A1 c9583a1 = new C9583A1(this.f76876b);
        C19981l.m26525g(packageFqNames, "packageFqNames");
        Set<C18164c> set = packageFqNames;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(set, 10));
        for (C18164c c18164c : set) {
            C22998a.f76875m.getClass();
            String strM29331a = C22998a.m29331a(c18164c);
            InputStream inputStream = (InputStream) c9583a1.invoke(strM29331a);
            if (inputStream == null) {
                throw new IllegalStateException(C0001b.m5e("Resource not found in classpath: ", strM29331a));
            }
            arrayList.add(C23000c.a.m29332a(c18164c, c23360c, builtInsModule, inputStream));
        }
        C1117M c1117m = new C1117M(arrayList);
        C1112H c1112h = new C1112H(c23360c, builtInsModule);
        C16500B0 c16500b0 = new C16500B0(c1117m);
        C22998a c22998a = C22998a.f76875m;
        C22856l c22856l = new C22856l(c23360c, builtInsModule, c16500b0, new C22849e(builtInsModule, c1112h, c22998a), c1117m, classDescriptorFactories, c1112h, additionalClassPartsProvider, platformDependentDeclarationFilter, c22998a.f70306a, null, new C7296K(c23360c), 851968);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((C23000c) it.next()).m29167N0(c22856l);
        }
        return c1117m;
    }
}
