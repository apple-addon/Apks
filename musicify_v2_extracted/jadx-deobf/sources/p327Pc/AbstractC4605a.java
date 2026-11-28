package p327Pc;

import android.text.TextUtils;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p183Ic.C2364i;
import p306Oc.C4453j;
import p306Oc.InterfaceC4454k;
import p306Oc.InterfaceC4461r;

/* JADX INFO: renamed from: Pc.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4605a<Model> implements InterfaceC4461r<Model, InputStream> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4461r<C4453j, InputStream> f15560a;

    public AbstractC4605a(InterfaceC4461r interfaceC4461r) {
        this.f15560a = interfaceC4461r;
    }

    @Override // p306Oc.InterfaceC4461r
    /* JADX INFO: renamed from: b */
    public final InterfaceC4461r.a<InputStream> mo6760b(Model model, int i10, int i11, C2364i c2364i) {
        String strMo6907c = mo6907c(model);
        if (TextUtils.isEmpty(strMo6907c)) {
            return null;
        }
        C4453j c4453j = new C4453j(strMo6907c, InterfaceC4454k.f15147a);
        List list = Collections.EMPTY_LIST;
        InterfaceC4461r.a<InputStream> aVarMo6760b = this.f15560a.mo6760b(c4453j, i10, i11, c2364i);
        if (aVarMo6760b == null || list.isEmpty()) {
            return aVarMo6760b;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new C4453j((String) it.next()));
        }
        return new InterfaceC4461r.a<>(aVarMo6760b.f15162a, arrayList, aVarMo6760b.f15164c);
    }

    /* JADX INFO: renamed from: c */
    public abstract String mo6907c(Object obj);
}
