package p278N4;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: N4.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3831l {

    /* JADX INFO: renamed from: c */
    public static final C3831l f12980c = new C3831l(new Bundle(), null);

    /* JADX INFO: renamed from: a */
    public final Bundle f12981a;

    /* JADX INFO: renamed from: b */
    public List<String> f12982b;

    /* JADX INFO: renamed from: N4.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public ArrayList<String> f12983a;

        /* JADX INFO: renamed from: a */
        public final C3831l m5877a() {
            if (this.f12983a == null) {
                return C3831l.f12980c;
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("controlCategories", this.f12983a);
            return new C3831l(bundle, this.f12983a);
        }
    }

    public C3831l(Bundle bundle, ArrayList arrayList) {
        this.f12981a = bundle;
        this.f12982b = arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static C3831l m5873b(Bundle bundle) {
        if (bundle != null) {
            return new C3831l(bundle, null);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m5874a() {
        if (this.f12982b == null) {
            ArrayList<String> stringArrayList = this.f12981a.getStringArrayList("controlCategories");
            this.f12982b = stringArrayList;
            if (stringArrayList == null || stringArrayList.isEmpty()) {
                this.f12982b = Collections.EMPTY_LIST;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final ArrayList m5875c() {
        m5874a();
        return new ArrayList(this.f12982b);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m5876d() {
        m5874a();
        return this.f12982b.isEmpty();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C3831l)) {
            return false;
        }
        C3831l c3831l = (C3831l) obj;
        m5874a();
        c3831l.m5874a();
        return this.f12982b.equals(c3831l.f12982b);
    }

    public final int hashCode() {
        m5874a();
        return this.f12982b.hashCode();
    }

    public final String toString() {
        return "MediaRouteSelector{ controlCategories=" + Arrays.toString(m5875c().toArray()) + " }";
    }
}
