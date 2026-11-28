package p196J4;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Objects;
import p047C3.C0519d0;
import p047C3.C0550x;
import p434Uf.AbstractC6772L;
import p434Uf.AbstractC6837z0;

/* JADX INFO: renamed from: J4.s4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2781s4 {

    /* JADX INFO: renamed from: b */
    public static final C2781s4 f9108b = new C2781s4(new HashSet());

    /* JADX INFO: renamed from: c */
    public static final String f9109c;

    /* JADX INFO: renamed from: a */
    public final AbstractC6772L<C2775r4> f9110a;

    static {
        int i10 = C0519d0.f1713a;
        f9109c = Integer.toString(0, 36);
    }

    public C2781s4() {
        throw null;
    }

    public C2781s4(HashSet hashSet) {
        this.f9110a = AbstractC6772L.m9153y(hashSet);
    }

    /* JADX INFO: renamed from: a */
    public static C2781s4 m4616a(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f9109c);
        if (parcelableArrayList == null) {
            C0550x.m1062g("Missing commands. Creating an empty SessionCommands");
            return f9108b;
        }
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < parcelableArrayList.size(); i10++) {
            hashSet.add(C2775r4.m4613a((Bundle) parcelableArrayList.get(i10)));
        }
        return new C2781s4(hashSet);
    }

    /* JADX INFO: renamed from: b */
    public final Bundle m4617b() {
        Bundle bundle = new Bundle();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        AbstractC6837z0<C2775r4> it = this.f9110a.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().m4614b());
        }
        bundle.putParcelableArrayList(f9109c, arrayList);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2781s4) {
            return this.f9110a.equals(((C2781s4) obj).f9110a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f9110a);
    }
}
