package p278N4;

import android.media.RouteListingPreference;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: N4.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3844y {

    /* JADX INFO: renamed from: a */
    public final List<c> f13127a;

    /* JADX INFO: renamed from: b */
    public final boolean f13128b;

    /* JADX INFO: renamed from: N4.y$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static RouteListingPreference m5941a(C3844y c3844y) {
            ArrayList arrayList = new ArrayList();
            for (c cVar : c3844y.f13127a) {
                arrayList.add(new RouteListingPreference.Item.Builder(cVar.f13131a).setFlags(0).setSubText(0).setCustomSubtextMessage(null).setSelectionBehavior(cVar.f13132b).build());
            }
            return new RouteListingPreference.Builder().setItems(arrayList).setLinkedItemComponentName(null).setUseSystemOrdering(c3844y.f13128b).build();
        }
    }

    /* JADX INFO: renamed from: N4.y$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public List<c> f13129a;

        /* JADX INFO: renamed from: b */
        public boolean f13130b;
    }

    /* JADX INFO: renamed from: N4.y$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final String f13131a;

        /* JADX INFO: renamed from: b */
        public final int f13132b;

        /* JADX INFO: renamed from: N4.y$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a {

            /* JADX INFO: renamed from: a */
            public final String f13133a;

            /* JADX INFO: renamed from: b */
            public final int f13134b;

            public a(String str) {
                if (TextUtils.isEmpty(str)) {
                    throw new IllegalArgumentException();
                }
                this.f13133a = str;
                this.f13134b = 1;
            }
        }

        public c(a aVar) {
            this.f13131a = aVar.f13133a;
            this.f13132b = aVar.f13134b;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f13131a.equals(cVar.f13131a) && this.f13132b == cVar.f13132b && TextUtils.equals(null, null);
        }

        public final int hashCode() {
            return Objects.hash(this.f13131a, Integer.valueOf(this.f13132b), 0, 0, null);
        }
    }

    public C3844y(b bVar) {
        this.f13127a = bVar.f13129a;
        this.f13128b = bVar.f13130b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3844y)) {
            return false;
        }
        C3844y c3844y = (C3844y) obj;
        return this.f13127a.equals(c3844y.f13127a) && this.f13128b == c3844y.f13128b;
    }

    public final int hashCode() {
        return Objects.hash(this.f13127a, Boolean.valueOf(this.f13128b), null);
    }
}
