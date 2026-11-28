package p509z3;

import C3.d0;
import android.annotation.SuppressLint;
import android.media.AudioAttributes;
import android.os.Build;
import android.os.Bundle;

/* JADX INFO: renamed from: z3.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7043f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C7043f f86736i = new C7043f(0, 0, 1, false, true, 1, 0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f86737j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f86738k;
    public static final String l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f86739m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f86740n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f86741o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f86742p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f86743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f86744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f86745c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f86746d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f86747e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f86748f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f86749g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AudioAttributes f86750h;

    static {
        int i10 = d0.f1720a;
        f86737j = Integer.toString(0, 36);
        f86738k = Integer.toString(1, 36);
        l = Integer.toString(2, 36);
        f86739m = Integer.toString(3, 36);
        f86740n = Integer.toString(4, 36);
        f86741o = Integer.toString(5, 36);
        f86742p = Integer.toString(6, 36);
    }

    public C7043f(int i10, int i11, int i12, boolean z10, boolean z11, int i13, int i14) {
        this.f86743a = i10;
        this.f86744b = i11;
        this.f86745c = i12;
        this.f86746d = i13;
        this.f86747e = i14;
        this.f86748f = z10;
        this.f86749g = z11;
    }

    public static C7043f a(Bundle bundle) {
        String str = f86737j;
        int i10 = bundle.containsKey(str) ? bundle.getInt(str) : 0;
        String str2 = f86738k;
        int i11 = bundle.containsKey(str2) ? bundle.getInt(str2) : 0;
        String str3 = l;
        int i12 = bundle.containsKey(str3) ? bundle.getInt(str3) : 1;
        String str4 = f86739m;
        int i13 = bundle.containsKey(str4) ? bundle.getInt(str4) : 1;
        String str5 = f86740n;
        int i14 = bundle.containsKey(str5) ? bundle.getInt(str5) : 0;
        String str6 = f86741o;
        boolean z10 = bundle.containsKey(str6) ? bundle.getBoolean(str6) : false;
        String str7 = f86742p;
        return new C7043f(i10, i11, i12, z10, bundle.containsKey(str7) ? bundle.getBoolean(str7) : true, i13, i14);
    }

    @SuppressLint({"WrongConstant"})
    public static C7043f b(AudioAttributes audioAttributes) {
        boolean zIsContentSpatialized;
        int i10;
        int contentType = audioAttributes.getContentType();
        int flags = audioAttributes.getFlags();
        int usage = audioAttributes.getUsage();
        int i11 = Build.VERSION.SDK_INT;
        int allowedCapturePolicy = audioAttributes.getAllowedCapturePolicy();
        boolean zAreHapticChannelsMuted = audioAttributes.areHapticChannelsMuted();
        if (i11 >= 32) {
            int spatializationBehavior = audioAttributes.getSpatializationBehavior();
            zIsContentSpatialized = audioAttributes.isContentSpatialized();
            i10 = spatializationBehavior;
        } else {
            zIsContentSpatialized = false;
            i10 = 0;
        }
        return new C7043f(contentType, flags, usage, zIsContentSpatialized, zAreHapticChannelsMuted, allowedCapturePolicy, i10);
    }

    public final AudioAttributes c() {
        if (this.f86750h == null) {
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(this.f86743a).setFlags(this.f86744b).setUsage(this.f86745c);
            int i10 = Build.VERSION.SDK_INT;
            usage.setAllowedCapturePolicy(this.f86746d);
            usage.setHapticChannelsMuted(this.f86749g);
            if (i10 >= 32) {
                usage.setSpatializationBehavior(this.f86747e);
                usage.setIsContentSpatialized(this.f86748f);
            }
            this.f86750h = usage.build();
        }
        return this.f86750h;
    }

    public final Bundle d() {
        Bundle bundle = new Bundle();
        int i10 = this.f86743a;
        if (i10 != 0) {
            bundle.putInt(f86737j, i10);
        }
        int i11 = this.f86744b;
        if (i11 != 0) {
            bundle.putInt(f86738k, i11);
        }
        int i12 = this.f86745c;
        if (i12 != 1) {
            bundle.putInt(l, i12);
        }
        int i13 = this.f86746d;
        if (i13 != 1) {
            bundle.putInt(f86739m, i13);
        }
        int i14 = this.f86747e;
        if (i14 != 0) {
            bundle.putInt(f86740n, i14);
        }
        boolean z10 = this.f86748f;
        if (z10) {
            bundle.putBoolean(f86741o, z10);
        }
        boolean z11 = this.f86749g;
        if (!z11) {
            bundle.putBoolean(f86742p, z11);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C7043f.class == obj.getClass()) {
            C7043f c7043f = (C7043f) obj;
            if (this.f86743a == c7043f.f86743a && this.f86744b == c7043f.f86744b && this.f86745c == c7043f.f86745c && this.f86746d == c7043f.f86746d && this.f86747e == c7043f.f86747e && this.f86748f == c7043f.f86748f && this.f86749g == c7043f.f86749g) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((((527 + this.f86743a) * 31) + this.f86744b) * 31) + this.f86745c) * 31) + this.f86746d) * 31) + this.f86747e) * 31) + (this.f86748f ? 1 : 0)) * 31) + (this.f86749g ? 1 : 0);
    }
}
