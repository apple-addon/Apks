package p025B3;

import android.os.Bundle;
import android.text.Spanned;
import p047C3.C0519d0;

/* JADX INFO: renamed from: B3.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0232d {

    /* JADX INFO: renamed from: a */
    public static final String f855a;

    /* JADX INFO: renamed from: b */
    public static final String f856b;

    /* JADX INFO: renamed from: c */
    public static final String f857c;

    /* JADX INFO: renamed from: d */
    public static final String f858d;

    /* JADX INFO: renamed from: e */
    public static final String f859e;

    static {
        int i10 = C0519d0.f1713a;
        f855a = Integer.toString(0, 36);
        f856b = Integer.toString(1, 36);
        f857c = Integer.toString(2, 36);
        f858d = Integer.toString(3, 36);
        f859e = Integer.toString(4, 36);
    }

    /* JADX INFO: renamed from: a */
    public static Bundle m481a(Spanned spanned, Object obj, int i10, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putInt(f855a, spanned.getSpanStart(obj));
        bundle2.putInt(f856b, spanned.getSpanEnd(obj));
        bundle2.putInt(f857c, spanned.getSpanFlags(obj));
        bundle2.putInt(f858d, i10);
        if (bundle != null) {
            bundle2.putBundle(f859e, bundle);
        }
        return bundle2;
    }
}
