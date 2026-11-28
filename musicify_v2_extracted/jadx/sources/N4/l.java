package N4;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l f12822c = new l(new Bundle(), null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f12823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List<String> f12824b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ArrayList<String> f12825a;

        public final l a() {
            if (this.f12825a == null) {
                return l.f12822c;
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("controlCategories", this.f12825a);
            return new l(bundle, this.f12825a);
        }
    }

    public l(Bundle bundle, ArrayList arrayList) {
        this.f12823a = bundle;
        this.f12824b = arrayList;
    }

    public static l b(Bundle bundle) {
        if (bundle != null) {
            return new l(bundle, null);
        }
        return null;
    }

    public final void a() {
        if (this.f12824b == null) {
            ArrayList<String> stringArrayList = this.f12823a.getStringArrayList("controlCategories");
            this.f12824b = stringArrayList;
            if (stringArrayList == null || stringArrayList.isEmpty()) {
                this.f12824b = Collections.EMPTY_LIST;
            }
        }
    }

    public final ArrayList c() {
        a();
        return new ArrayList(this.f12824b);
    }

    public final boolean d() {
        a();
        return this.f12824b.isEmpty();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        a();
        lVar.a();
        return this.f12824b.equals(lVar.f12824b);
    }

    public final int hashCode() {
        a();
        return this.f12824b.hashCode();
    }

    public final String toString() {
        return "MediaRouteSelector{ controlCategories=" + Arrays.toString(c().toArray()) + " }";
    }
}
