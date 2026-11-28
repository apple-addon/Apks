package p369rj;

import Bi.s;
import Ei.D;
import Ei.H;
import Ei.M;
import Gi.a;
import W.K;
import com.google.android.gms.internal.cast.B0;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.l;
import p024b0.A1;
import p042bi.p;
import p348qj.C6242e;
import p348qj.C6249l;
import p408tj.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements Bi.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f75150b = new d();

    @Override // Bi.b
    public final M a(c cVar, D builtInsModule, Iterable classDescriptorFactories, Gi.c platformDependentDeclarationFilter, a additionalClassPartsProvider, boolean z10) {
        l.g(builtInsModule, "builtInsModule");
        l.g(classDescriptorFactories, "classDescriptorFactories");
        l.g(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        l.g(additionalClassPartsProvider, "additionalClassPartsProvider");
        Set<p087dj.c> packageFqNames = s.f1492q;
        A1 a10 = new A1(this.f75150b);
        l.g(packageFqNames, "packageFqNames");
        Set<p087dj.c> set = packageFqNames;
        ArrayList arrayList = new ArrayList(p.A(set, 10));
        for (p087dj.c cVar2 : set) {
            a.f75149m.getClass();
            String strA = a.a(cVar2);
            InputStream inputStream = (InputStream) a10.invoke(strA);
            if (inputStream == null) {
                throw new IllegalStateException(A.b.e("Resource not found in classpath: ", strA));
            }
            arrayList.add(c.a.a(cVar2, cVar, builtInsModule, inputStream));
        }
        M m10 = new M(arrayList);
        H h3 = new H(cVar, builtInsModule);
        B0 b10 = new B0(m10);
        a aVar = a.f75149m;
        C6249l c6249l = new C6249l(cVar, builtInsModule, b10, new C6242e(builtInsModule, h3, aVar), m10, classDescriptorFactories, h3, additionalClassPartsProvider, platformDependentDeclarationFilter, aVar.f68615a, null, new K(cVar), 851968);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((c) it.next()).N0(c6249l);
        }
        return m10;
    }
}
