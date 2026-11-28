package p196J4;

import android.content.ComponentName;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import java.util.Objects;
import p047C3.C0519d0;

/* JADX INFO: renamed from: J4.x4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2811x4 implements C2805w4.a {

    /* JADX INFO: renamed from: k */
    public static final String f9216k;

    /* JADX INFO: renamed from: l */
    public static final String f9217l;

    /* JADX INFO: renamed from: m */
    public static final String f9218m;

    /* JADX INFO: renamed from: n */
    public static final String f9219n;

    /* JADX INFO: renamed from: o */
    public static final String f9220o;

    /* JADX INFO: renamed from: p */
    public static final String f9221p;

    /* JADX INFO: renamed from: q */
    public static final String f9222q;

    /* JADX INFO: renamed from: r */
    public static final String f9223r;

    /* JADX INFO: renamed from: s */
    public static final String f9224s;

    /* JADX INFO: renamed from: t */
    public static final String f9225t;

    /* JADX INFO: renamed from: a */
    public final int f9226a;

    /* JADX INFO: renamed from: b */
    public final int f9227b;

    /* JADX INFO: renamed from: c */
    public final int f9228c;

    /* JADX INFO: renamed from: d */
    public final int f9229d;

    /* JADX INFO: renamed from: e */
    public final String f9230e;

    /* JADX INFO: renamed from: f */
    public final String f9231f;

    /* JADX INFO: renamed from: g */
    public final ComponentName f9232g;

    /* JADX INFO: renamed from: h */
    public final IBinder f9233h;

    /* JADX INFO: renamed from: i */
    public final Bundle f9234i;

    /* JADX INFO: renamed from: j */
    public final MediaSession.Token f9235j;

    static {
        int i10 = C0519d0.f1713a;
        f9216k = Integer.toString(0, 36);
        f9217l = Integer.toString(1, 36);
        f9218m = Integer.toString(2, 36);
        f9219n = Integer.toString(3, 36);
        f9220o = Integer.toString(4, 36);
        f9221p = Integer.toString(5, 36);
        f9222q = Integer.toString(6, 36);
        f9223r = Integer.toString(7, 36);
        f9224s = Integer.toString(8, 36);
        f9225t = Integer.toString(9, 36);
    }

    public C2811x4(int i10, int i11, int i12, int i13, String str, String str2, ComponentName componentName, IBinder iBinder, Bundle bundle, MediaSession.Token token) {
        this.f9226a = i10;
        this.f9227b = i11;
        this.f9228c = i12;
        this.f9229d = i13;
        this.f9230e = str;
        this.f9231f = str2;
        this.f9232g = componentName;
        this.f9233h = iBinder;
        this.f9234i = bundle;
        this.f9235j = token;
    }

    @Override // p196J4.C2805w4.a
    /* JADX INFO: renamed from: A */
    public final ComponentName mo4658A() {
        return this.f9232g;
    }

    @Override // p196J4.C2805w4.a
    /* JADX INFO: renamed from: B */
    public final boolean mo4659B() {
        return false;
    }

    @Override // p196J4.C2805w4.a
    /* JADX INFO: renamed from: C */
    public final MediaSession.Token mo4660C() {
        return this.f9235j;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2811x4)) {
            return false;
        }
        C2811x4 c2811x4 = (C2811x4) obj;
        return this.f9226a == c2811x4.f9226a && this.f9227b == c2811x4.f9227b && this.f9228c == c2811x4.f9228c && this.f9229d == c2811x4.f9229d && TextUtils.equals(this.f9230e, c2811x4.f9230e) && TextUtils.equals(this.f9231f, c2811x4.f9231f) && Objects.equals(this.f9232g, c2811x4.f9232g) && Objects.equals(this.f9233h, c2811x4.f9233h) && Objects.equals(this.f9235j, c2811x4.f9235j);
    }

    @Override // p196J4.C2805w4.a
    public final int getType() {
        return this.f9227b;
    }

    @Override // p196J4.C2805w4.a
    public final int getUid() {
        return this.f9226a;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f9226a), Integer.valueOf(this.f9227b), Integer.valueOf(this.f9228c), Integer.valueOf(this.f9229d), this.f9230e, this.f9231f, this.f9232g, this.f9233h, this.f9235j);
    }

    public final String toString() {
        return "SessionToken {pkg=" + this.f9230e + " type=" + this.f9227b + " libraryVersion=" + this.f9228c + " interfaceVersion=" + this.f9229d + " service=" + this.f9231f + " IMediaSession=" + this.f9233h + " extras=" + this.f9234i + "}";
    }

    @Override // p196J4.C2805w4.a
    /* JADX INFO: renamed from: u */
    public final Bundle mo4661u() {
        return new Bundle(this.f9234i);
    }

    @Override // p196J4.C2805w4.a
    /* JADX INFO: renamed from: v */
    public final String mo4662v() {
        return this.f9230e;
    }

    @Override // p196J4.C2805w4.a
    /* JADX INFO: renamed from: w */
    public final Object mo4663w() {
        return this.f9233h;
    }

    @Override // p196J4.C2805w4.a
    /* JADX INFO: renamed from: x */
    public final String mo4664x() {
        return this.f9231f;
    }

    @Override // p196J4.C2805w4.a
    /* JADX INFO: renamed from: y */
    public final int mo4665y() {
        return this.f9229d;
    }

    @Override // p196J4.C2805w4.a
    /* JADX INFO: renamed from: z */
    public final Bundle mo4666z() {
        Bundle bundle = new Bundle();
        bundle.putInt(f9216k, this.f9226a);
        bundle.putInt(f9217l, this.f9227b);
        bundle.putInt(f9218m, this.f9228c);
        bundle.putString(f9219n, this.f9230e);
        bundle.putString(f9220o, this.f9231f);
        bundle.putBinder(f9222q, this.f9233h);
        bundle.putParcelable(f9221p, this.f9232g);
        bundle.putBundle(f9223r, this.f9234i);
        bundle.putInt(f9224s, this.f9229d);
        MediaSession.Token token = this.f9235j;
        if (token != null) {
            bundle.putParcelable(f9225t, token);
        }
        return bundle;
    }
}
