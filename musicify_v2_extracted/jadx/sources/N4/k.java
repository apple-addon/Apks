package N4;

import J3.C1340h;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<g> f12820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f12821b;

    public k(ArrayList arrayList, boolean z10) {
        if (arrayList.isEmpty()) {
            this.f12820a = Collections.EMPTY_LIST;
        } else {
            this.f12820a = Collections.unmodifiableList(new ArrayList(arrayList));
        }
        this.f12821b = z10;
    }

    public static k a(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("routes");
        if (parcelableArrayList != null) {
            for (int i10 = 0; i10 < parcelableArrayList.size(); i10++) {
                Bundle bundle2 = (Bundle) parcelableArrayList.get(i10);
                arrayList.add(bundle2 != null ? new g(bundle2) : null);
            }
        }
        return new k(arrayList, bundle.getBoolean("supportsDynamicGroupRoute", false));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MediaRouteProviderDescriptor{ routes=");
        List<g> list = this.f12820a;
        sb2.append(Arrays.toString(list.toArray()));
        sb2.append(", isValid=");
        int size = list.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            g gVar = list.get(i10);
            if (gVar == null || !gVar.e()) {
                return C1340h.b(sb2, z10, " }");
            }
        }
        z10 = true;
        return C1340h.b(sb2, z10, " }");
    }
}
