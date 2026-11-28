package p278N4;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p195J3.C2501h;

/* JADX INFO: renamed from: N4.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3830k {

    /* JADX INFO: renamed from: a */
    public final List<C3826g> f12978a;

    /* JADX INFO: renamed from: b */
    public final boolean f12979b;

    public C3830k(ArrayList arrayList, boolean z10) {
        if (arrayList.isEmpty()) {
            this.f12978a = Collections.EMPTY_LIST;
        } else {
            this.f12978a = Collections.unmodifiableList(new ArrayList(arrayList));
        }
        this.f12979b = z10;
    }

    /* JADX INFO: renamed from: a */
    public static C3830k m5872a(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("routes");
        if (parcelableArrayList != null) {
            for (int i10 = 0; i10 < parcelableArrayList.size(); i10++) {
                Bundle bundle2 = (Bundle) parcelableArrayList.get(i10);
                arrayList.add(bundle2 != null ? new C3826g(bundle2) : null);
            }
        }
        return new C3830k(arrayList, bundle.getBoolean("supportsDynamicGroupRoute", false));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MediaRouteProviderDescriptor{ routes=");
        List<C3826g> list = this.f12978a;
        sb2.append(Arrays.toString(list.toArray()));
        sb2.append(", isValid=");
        int size = list.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            C3826g c3826g = list.get(i10);
            if (c3826g == null || !c3826g.m5857e()) {
                return C2501h.m3991b(sb2, z10, " }");
            }
        }
        z10 = true;
        return C2501h.m3991b(sb2, z10, " }");
    }
}
