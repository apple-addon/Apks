package p196J4;

import android.os.Bundle;
import p047C3.C0519d0;
import p112F3.C1255m;

/* JADX INFO: renamed from: J4.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2734l {

    /* JADX INFO: renamed from: g */
    public static final String f8786g;

    /* JADX INFO: renamed from: h */
    public static final String f8787h;

    /* JADX INFO: renamed from: i */
    public static final String f8788i;

    /* JADX INFO: renamed from: j */
    public static final String f8789j;

    /* JADX INFO: renamed from: k */
    public static final String f8790k;

    /* JADX INFO: renamed from: l */
    public static final String f8791l;

    /* JADX INFO: renamed from: a */
    public final int f8792a;

    /* JADX INFO: renamed from: b */
    public final int f8793b;

    /* JADX INFO: renamed from: c */
    public final String f8794c;

    /* JADX INFO: renamed from: d */
    public final int f8795d;

    /* JADX INFO: renamed from: e */
    public final Bundle f8796e;

    /* JADX INFO: renamed from: f */
    public final int f8797f;

    static {
        int i10 = C0519d0.f1713a;
        f8786g = Integer.toString(0, 36);
        f8787h = Integer.toString(1, 36);
        f8788i = Integer.toString(2, 36);
        f8789j = Integer.toString(3, 36);
        f8790k = Integer.toString(4, 36);
        f8791l = Integer.toString(5, 36);
    }

    public C2734l(String str, int i10, Bundle bundle) {
        this(1010001300, 9, str, i10, new Bundle(bundle), 0);
    }

    /* JADX INFO: renamed from: a */
    public static C2734l m4492a(Bundle bundle) {
        int i10 = bundle.getInt(f8786g, 0);
        int i11 = bundle.getInt(f8790k, 0);
        String string = bundle.getString(f8787h);
        string.getClass();
        String str = f8788i;
        C1255m.m2200n(bundle.containsKey(str));
        int i12 = bundle.getInt(str);
        Bundle bundle2 = bundle.getBundle(f8789j);
        int i13 = bundle.getInt(f8791l, 0);
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        return new C2734l(i10, i11, string, i12, bundle2, i13);
    }

    /* JADX INFO: renamed from: b */
    public final Bundle m4493b() {
        Bundle bundle = new Bundle();
        bundle.putInt(f8786g, this.f8792a);
        bundle.putString(f8787h, this.f8794c);
        bundle.putInt(f8788i, this.f8795d);
        bundle.putBundle(f8789j, this.f8796e);
        bundle.putInt(f8790k, this.f8793b);
        bundle.putInt(f8791l, this.f8797f);
        return bundle;
    }

    public C2734l(int i10, int i11, String str, int i12, Bundle bundle, int i13) {
        this.f8792a = i10;
        this.f8793b = i11;
        this.f8794c = str;
        this.f8795d = i12;
        this.f8796e = bundle;
        this.f8797f = i13;
    }
}
