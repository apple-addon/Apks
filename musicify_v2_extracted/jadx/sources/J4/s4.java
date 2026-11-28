package J4;

import C3.C1005x;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final s4 f9000b = new s4(new HashSet());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f9001c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uf.L<r4> f9002a;

    static {
        int i10 = C3.d0.f1720a;
        f9001c = Integer.toString(0, 36);
    }

    public s4() {
        throw null;
    }

    public s4(HashSet hashSet) {
        this.f9002a = Uf.L.y(hashSet);
    }

    public static s4 a(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f9001c);
        if (parcelableArrayList == null) {
            C1005x.g("Missing commands. Creating an empty SessionCommands");
            return f9000b;
        }
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < parcelableArrayList.size(); i10++) {
            hashSet.add(r4.a((Bundle) parcelableArrayList.get(i10)));
        }
        return new s4(hashSet);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        Uf.z0<r4> it = this.f9002a.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().b());
        }
        bundle.putParcelableArrayList(f9001c, arrayList);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof s4) {
            return this.f9002a.equals(((s4) obj).f9002a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f9002a);
    }
}
