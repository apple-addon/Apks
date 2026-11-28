package F4;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3832f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3834h;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f3840o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f3827a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f3828b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Set<String> f3829c = Collections.EMPTY_SET;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f3830d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f3831e = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3833g = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3835i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f3836j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3837k = -1;
    public int l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3838m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3839n = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f3841p = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f3842q = false;

    public static int a(int i10, String str, String str2, int i11) {
        if (str.isEmpty() || i10 == -1) {
            return i10;
        }
        if (str.equals(str2)) {
            return i10 + i11;
        }
        return -1;
    }
}
