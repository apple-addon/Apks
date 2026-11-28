package Pc;

import Ic.i;
import Oc.j;
import Oc.k;
import Oc.r;
import android.text.TextUtils;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<Model> implements r<Model, InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r<j, InputStream> f15370a;

    public a(r rVar) {
        this.f15370a = rVar;
    }

    @Override // Oc.r
    public final r.a<InputStream> b(Model model, int i10, int i11, i iVar) {
        String strC = c(model);
        if (TextUtils.isEmpty(strC)) {
            return null;
        }
        j jVar = new j(strC, k.f14958a);
        List list = Collections.EMPTY_LIST;
        r.a<InputStream> aVarB = this.f15370a.b(jVar, i10, i11, iVar);
        if (aVarB == null || list.isEmpty()) {
            return aVarB;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new j((String) it.next()));
        }
        return new r.a<>(aVarB.f14973a, arrayList, aVarB.f14975c);
    }

    public abstract String c(Object obj);
}
