package p552aj;

import bi.C10076o;
import bi.C10077p;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p515Yi.C8011p;
import p515Yi.C8014s;
import p626ej.C18334v;

/* JADX INFO: renamed from: aj.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8556g {

    /* JADX INFO: renamed from: a */
    public final List<C8011p> f29596a;

    public C8556g(C8014s typeTable) {
        C19981l.m26525g(typeTable, "typeTable");
        List<C8011p> list = typeTable.f27764c;
        if ((typeTable.f27763b & 1) == 1) {
            int i10 = typeTable.f27765d;
            C19981l.m26524f(list, "getTypeList(...)");
            List<C8011p> list2 = list;
            ArrayList arrayList = new ArrayList(C10077p.m14397A(list2, 10));
            int i11 = 0;
            for (Object obj : list2) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    C10076o.m14396z();
                    throw null;
                }
                C8011p c8011pM10523g = (C8011p) obj;
                if (i11 >= i10) {
                    c8011pM10523g.getClass();
                    C8011p.c cVarM10517l = C8011p.m10517l(c8011pM10523g);
                    cVarM10517l.f27704d |= 2;
                    cVarM10517l.f27706f = true;
                    c8011pM10523g = cVarM10517l.m10523g();
                    if (!c8011pM10523g.isInitialized()) {
                        throw new C18334v();
                    }
                }
                arrayList.add(c8011pM10523g);
                i11 = i12;
            }
            list = arrayList;
        }
        C19981l.m26524f(list, "run(...)");
        this.f29596a = list;
    }

    /* JADX INFO: renamed from: a */
    public final C8011p m11052a(int i10) {
        return this.f29596a.get(i10);
    }
}
