package p688i6;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import java.util.Arrays;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p708j6.C19321g;
import p708j6.EnumC19320f;
import p721jk.C19599t;

/* JADX INFO: renamed from: i6.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19106k {

    /* JADX INFO: renamed from: a */
    public final Context f61203a;

    /* JADX INFO: renamed from: b */
    public final Bitmap.Config f61204b;

    /* JADX INFO: renamed from: c */
    public final ColorSpace f61205c;

    /* JADX INFO: renamed from: d */
    public final C19321g f61206d;

    /* JADX INFO: renamed from: e */
    public final EnumC19320f f61207e;

    /* JADX INFO: renamed from: f */
    public final boolean f61208f;

    /* JADX INFO: renamed from: g */
    public final boolean f61209g;

    /* JADX INFO: renamed from: h */
    public final boolean f61210h;

    /* JADX INFO: renamed from: i */
    public final String f61211i;

    /* JADX INFO: renamed from: j */
    public final C19599t f61212j;

    /* JADX INFO: renamed from: k */
    public final C19111p f61213k;

    /* JADX INFO: renamed from: l */
    public final C19107l f61214l;

    /* JADX INFO: renamed from: m */
    public final EnumC19097b f61215m;

    /* JADX INFO: renamed from: n */
    public final EnumC19097b f61216n;

    /* JADX INFO: renamed from: o */
    public final EnumC19097b f61217o;

    public C19106k(Context context, Bitmap.Config config, ColorSpace colorSpace, C19321g c19321g, EnumC19320f enumC19320f, boolean z10, boolean z11, boolean z12, String str, C19599t c19599t, C19111p c19111p, C19107l c19107l, EnumC19097b enumC19097b, EnumC19097b enumC19097b2, EnumC19097b enumC19097b3) {
        this.f61203a = context;
        this.f61204b = config;
        this.f61205c = colorSpace;
        this.f61206d = c19321g;
        this.f61207e = enumC19320f;
        this.f61208f = z10;
        this.f61209g = z11;
        this.f61210h = z12;
        this.f61211i = str;
        this.f61212j = c19599t;
        this.f61213k = c19111p;
        this.f61214l = c19107l;
        this.f61215m = enumC19097b;
        this.f61216n = enumC19097b2;
        this.f61217o = enumC19097b3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19106k)) {
            return false;
        }
        C19106k c19106k = (C19106k) obj;
        return C19981l.m26521c(this.f61203a, c19106k.f61203a) && this.f61204b == c19106k.f61204b && C19981l.m26521c(this.f61205c, c19106k.f61205c) && C19981l.m26521c(this.f61206d, c19106k.f61206d) && this.f61207e == c19106k.f61207e && this.f61208f == c19106k.f61208f && this.f61209g == c19106k.f61209g && this.f61210h == c19106k.f61210h && C19981l.m26521c(this.f61211i, c19106k.f61211i) && C19981l.m26521c(this.f61212j, c19106k.f61212j) && C19981l.m26521c(this.f61213k, c19106k.f61213k) && C19981l.m26521c(this.f61214l, c19106k.f61214l) && this.f61215m == c19106k.f61215m && this.f61216n == c19106k.f61216n && this.f61217o == c19106k.f61217o;
    }

    public final int hashCode() {
        int iHashCode = (this.f61204b.hashCode() + (this.f61203a.hashCode() * 31)) * 31;
        ColorSpace colorSpace = this.f61205c;
        int iM2296b = C1364j.m2296b(C1364j.m2296b(C1364j.m2296b((this.f61207e.hashCode() + ((this.f61206d.hashCode() + ((iHashCode + (colorSpace != null ? colorSpace.hashCode() : 0)) * 31)) * 31)) * 31, 31, this.f61208f), 31, this.f61209g), 31, this.f61210h);
        String str = this.f61211i;
        return this.f61217o.hashCode() + ((this.f61216n.hashCode() + ((this.f61215m.hashCode() + ((this.f61214l.f61219a.hashCode() + ((this.f61213k.f61233a.hashCode() + ((((iM2296b + (str != null ? str.hashCode() : 0)) * 31) + Arrays.hashCode(this.f61212j.f63044a)) * 31)) * 31)) * 31)) * 31)) * 31);
    }
}
