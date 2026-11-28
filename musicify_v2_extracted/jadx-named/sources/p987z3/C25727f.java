package p987z3;

import android.annotation.SuppressLint;
import android.media.AudioAttributes;
import android.os.Build;
import android.os.Bundle;
import p047C3.C0519d0;

/* JADX INFO: renamed from: z3.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25727f {

    /* JADX INFO: renamed from: i */
    public static final C25727f f88664i = new C25727f(0, 0, 1, false, true, 1, 0);

    /* JADX INFO: renamed from: j */
    public static final String f88665j;

    /* JADX INFO: renamed from: k */
    public static final String f88666k;

    /* JADX INFO: renamed from: l */
    public static final String f88667l;

    /* JADX INFO: renamed from: m */
    public static final String f88668m;

    /* JADX INFO: renamed from: n */
    public static final String f88669n;

    /* JADX INFO: renamed from: o */
    public static final String f88670o;

    /* JADX INFO: renamed from: p */
    public static final String f88671p;

    /* JADX INFO: renamed from: a */
    public final int f88672a;

    /* JADX INFO: renamed from: b */
    public final int f88673b;

    /* JADX INFO: renamed from: c */
    public final int f88674c;

    /* JADX INFO: renamed from: d */
    public final int f88675d;

    /* JADX INFO: renamed from: e */
    public final int f88676e;

    /* JADX INFO: renamed from: f */
    public final boolean f88677f;

    /* JADX INFO: renamed from: g */
    public final boolean f88678g;

    /* JADX INFO: renamed from: h */
    public AudioAttributes f88679h;

    static {
        int i10 = C0519d0.f1713a;
        f88665j = Integer.toString(0, 36);
        f88666k = Integer.toString(1, 36);
        f88667l = Integer.toString(2, 36);
        f88668m = Integer.toString(3, 36);
        f88669n = Integer.toString(4, 36);
        f88670o = Integer.toString(5, 36);
        f88671p = Integer.toString(6, 36);
    }

    public C25727f(int i10, int i11, int i12, boolean z10, boolean z11, int i13, int i14) {
        this.f88672a = i10;
        this.f88673b = i11;
        this.f88674c = i12;
        this.f88675d = i13;
        this.f88676e = i14;
        this.f88677f = z10;
        this.f88678g = z11;
    }

    /* JADX INFO: renamed from: a */
    public static C25727f m32128a(Bundle bundle) {
        String str = f88665j;
        int i10 = bundle.containsKey(str) ? bundle.getInt(str) : 0;
        String str2 = f88666k;
        int i11 = bundle.containsKey(str2) ? bundle.getInt(str2) : 0;
        String str3 = f88667l;
        int i12 = bundle.containsKey(str3) ? bundle.getInt(str3) : 1;
        String str4 = f88668m;
        int i13 = bundle.containsKey(str4) ? bundle.getInt(str4) : 1;
        String str5 = f88669n;
        int i14 = bundle.containsKey(str5) ? bundle.getInt(str5) : 0;
        String str6 = f88670o;
        boolean z10 = bundle.containsKey(str6) ? bundle.getBoolean(str6) : false;
        String str7 = f88671p;
        return new C25727f(i10, i11, i12, z10, bundle.containsKey(str7) ? bundle.getBoolean(str7) : true, i13, i14);
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: b */
    public static C25727f m32129b(AudioAttributes audioAttributes) {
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
        return new C25727f(contentType, flags, usage, zIsContentSpatialized, zAreHapticChannelsMuted, allowedCapturePolicy, i10);
    }

    /* JADX INFO: renamed from: c */
    public final AudioAttributes m32130c() {
        if (this.f88679h == null) {
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(this.f88672a).setFlags(this.f88673b).setUsage(this.f88674c);
            int i10 = Build.VERSION.SDK_INT;
            usage.setAllowedCapturePolicy(this.f88675d);
            usage.setHapticChannelsMuted(this.f88678g);
            if (i10 >= 32) {
                usage.setSpatializationBehavior(this.f88676e);
                usage.setIsContentSpatialized(this.f88677f);
            }
            this.f88679h = usage.build();
        }
        return this.f88679h;
    }

    /* JADX INFO: renamed from: d */
    public final Bundle m32131d() {
        Bundle bundle = new Bundle();
        int i10 = this.f88672a;
        if (i10 != 0) {
            bundle.putInt(f88665j, i10);
        }
        int i11 = this.f88673b;
        if (i11 != 0) {
            bundle.putInt(f88666k, i11);
        }
        int i12 = this.f88674c;
        if (i12 != 1) {
            bundle.putInt(f88667l, i12);
        }
        int i13 = this.f88675d;
        if (i13 != 1) {
            bundle.putInt(f88668m, i13);
        }
        int i14 = this.f88676e;
        if (i14 != 0) {
            bundle.putInt(f88669n, i14);
        }
        boolean z10 = this.f88677f;
        if (z10) {
            bundle.putBoolean(f88670o, z10);
        }
        boolean z11 = this.f88678g;
        if (!z11) {
            bundle.putBoolean(f88671p, z11);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C25727f.class == obj.getClass()) {
            C25727f c25727f = (C25727f) obj;
            if (this.f88672a == c25727f.f88672a && this.f88673b == c25727f.f88673b && this.f88674c == c25727f.f88674c && this.f88675d == c25727f.f88675d && this.f88676e == c25727f.f88676e && this.f88677f == c25727f.f88677f && this.f88678g == c25727f.f88678g) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((((527 + this.f88672a) * 31) + this.f88673b) * 31) + this.f88674c) * 31) + this.f88675d) * 31) + this.f88676e) * 31) + (this.f88677f ? 1 : 0)) * 31) + (this.f88678g ? 1 : 0);
    }
}
