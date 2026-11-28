package p910v5;

import android.annotation.SuppressLint;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import p000A.C0002c;
import p000A.C0004e;

/* JADX INFO: renamed from: v5.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23665v {

    /* JADX INFO: renamed from: b */
    @SuppressLint({"UnknownNullness"})
    public final View f79143b;

    /* JADX INFO: renamed from: a */
    public final HashMap f79142a = new HashMap();

    /* JADX INFO: renamed from: c */
    public final ArrayList<AbstractC23659p> f79144c = new ArrayList<>();

    @Deprecated
    public C23665v() {
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C23665v)) {
            return false;
        }
        C23665v c23665v = (C23665v) obj;
        return this.f79143b == c23665v.f79143b && this.f79142a.equals(c23665v.f79142a);
    }

    public final int hashCode() {
        return this.f79142a.hashCode() + (this.f79143b.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbM32e = C0004e.m32e("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n", "    view = ");
        sbM32e.append(this.f79143b);
        sbM32e.append("\n");
        String strM10d = C0002c.m10d(sbM32e.toString(), "    values:");
        HashMap map = this.f79142a;
        for (String str : map.keySet()) {
            strM10d = strM10d + "    " + str + ": " + map.get(str) + "\n";
        }
        return strM10d;
    }

    public C23665v(View view) {
        this.f79143b = view;
    }
}
