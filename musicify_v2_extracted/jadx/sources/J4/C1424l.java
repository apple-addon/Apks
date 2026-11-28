package J4;

import android.os.Bundle;

/* JADX INFO: renamed from: J4.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1424l {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f8687g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f8688h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f8689i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f8690j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f8691k;
    public static final String l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f8694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8695d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Bundle f8696e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f8697f;

    static {
        int i10 = C3.d0.f1720a;
        f8687g = Integer.toString(0, 36);
        f8688h = Integer.toString(1, 36);
        f8689i = Integer.toString(2, 36);
        f8690j = Integer.toString(3, 36);
        f8691k = Integer.toString(4, 36);
        l = Integer.toString(5, 36);
    }

    public C1424l(String str, int i10, Bundle bundle) {
        this(1010001300, 9, str, i10, new Bundle(bundle), 0);
    }

    public static C1424l a(Bundle bundle) {
        int i10 = bundle.getInt(f8687g, 0);
        int i11 = bundle.getInt(f8691k, 0);
        String string = bundle.getString(f8688h);
        string.getClass();
        String str = f8689i;
        F3.m.n(bundle.containsKey(str));
        int i12 = bundle.getInt(str);
        Bundle bundle2 = bundle.getBundle(f8690j);
        int i13 = bundle.getInt(l, 0);
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        return new C1424l(i10, i11, string, i12, bundle2, i13);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putInt(f8687g, this.f8692a);
        bundle.putString(f8688h, this.f8694c);
        bundle.putInt(f8689i, this.f8695d);
        bundle.putBundle(f8690j, this.f8696e);
        bundle.putInt(f8691k, this.f8693b);
        bundle.putInt(l, this.f8697f);
        return bundle;
    }

    public C1424l(int i10, int i11, String str, int i12, Bundle bundle, int i13) {
        this.f8692a = i10;
        this.f8693b = i11;
        this.f8694c = str;
        this.f8695d = i12;
        this.f8696e = bundle;
        this.f8697f = i13;
    }
}
