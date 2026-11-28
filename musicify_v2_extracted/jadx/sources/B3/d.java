package B3;

import C3.d0;
import android.os.Bundle;
import android.text.Spanned;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f876c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f877d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f878e;

    static {
        int i10 = d0.f1720a;
        f874a = Integer.toString(0, 36);
        f875b = Integer.toString(1, 36);
        f876c = Integer.toString(2, 36);
        f877d = Integer.toString(3, 36);
        f878e = Integer.toString(4, 36);
    }

    public static Bundle a(Spanned spanned, Object obj, int i10, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putInt(f874a, spanned.getSpanStart(obj));
        bundle2.putInt(f875b, spanned.getSpanEnd(obj));
        bundle2.putInt(f876c, spanned.getSpanFlags(obj));
        bundle2.putInt(f877d, i10);
        if (bundle != null) {
            bundle2.putBundle(f878e, bundle);
        }
        return bundle2;
    }
}
