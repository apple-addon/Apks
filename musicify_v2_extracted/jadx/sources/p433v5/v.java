package p433v5;

import A.c;
import A.e;
import android.annotation.SuppressLint;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SuppressLint({"UnknownNullness"})
    public final View f77386b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f77385a = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<p> f77387c = new ArrayList<>();

    @Deprecated
    public v() {
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f77386b == vVar.f77386b && this.f77385a.equals(vVar.f77385a);
    }

    public final int hashCode() {
        return this.f77385a.hashCode() + (this.f77386b.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbE = e.e("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n", "    view = ");
        sbE.append(this.f77386b);
        sbE.append("\n");
        String strD = c.d(sbE.toString(), "    values:");
        HashMap map = this.f77385a;
        for (String str : map.keySet()) {
            strD = strD + "    " + str + ": " + map.get(str) + "\n";
        }
        return strD;
    }

    public v(View view) {
        this.f77386b = view;
    }
}
