package N4;

import android.media.RouteListingPreference;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<c> f12964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f12965b;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        public static RouteListingPreference a(y yVar) {
            ArrayList arrayList = new ArrayList();
            for (c cVar : yVar.f12964a) {
                arrayList.add(new RouteListingPreference.Item.Builder(cVar.f12968a).setFlags(0).setSubText(0).setCustomSubtextMessage(null).setSelectionBehavior(cVar.f12969b).build());
            }
            return new RouteListingPreference.Builder().setItems(arrayList).setLinkedItemComponentName(null).setUseSystemOrdering(yVar.f12965b).build();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public List<c> f12966a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f12967b;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f12968a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f12969b;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f12970a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final int f12971b;

            public a(String str) {
                if (TextUtils.isEmpty(str)) {
                    throw new IllegalArgumentException();
                }
                this.f12970a = str;
                this.f12971b = 1;
            }
        }

        public c(a aVar) {
            this.f12968a = aVar.f12970a;
            this.f12969b = aVar.f12971b;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f12968a.equals(cVar.f12968a) && this.f12969b == cVar.f12969b && TextUtils.equals(null, null);
        }

        public final int hashCode() {
            return Objects.hash(this.f12968a, Integer.valueOf(this.f12969b), 0, 0, null);
        }
    }

    public y(b bVar) {
        this.f12964a = bVar.f12966a;
        this.f12965b = bVar.f12967b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return this.f12964a.equals(yVar.f12964a) && this.f12965b == yVar.f12965b;
    }

    public final int hashCode() {
        return Objects.hash(this.f12964a, Boolean.valueOf(this.f12965b), null);
    }
}
