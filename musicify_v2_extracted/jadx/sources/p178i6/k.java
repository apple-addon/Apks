package p178i6;

import F9.j;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import java.util.Arrays;
import jk.t;
import kotlin.jvm.internal.l;
import p198j6.f;
import p198j6.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f59636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bitmap.Config f59637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ColorSpace f59638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f59639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f59640e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f59641f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f59642g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f59643h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f59644i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final t f59645j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p f59646k;
    public final l l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final b f59647m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final b f59648n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final b f59649o;

    public k(Context context, Bitmap.Config config, ColorSpace colorSpace, g gVar, f fVar, boolean z10, boolean z11, boolean z12, String str, t tVar, p pVar, l lVar, b bVar, b bVar2, b bVar3) {
        this.f59636a = context;
        this.f59637b = config;
        this.f59638c = colorSpace;
        this.f59639d = gVar;
        this.f59640e = fVar;
        this.f59641f = z10;
        this.f59642g = z11;
        this.f59643h = z12;
        this.f59644i = str;
        this.f59645j = tVar;
        this.f59646k = pVar;
        this.l = lVar;
        this.f59647m = bVar;
        this.f59648n = bVar2;
        this.f59649o = bVar3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return l.c(this.f59636a, kVar.f59636a) && this.f59637b == kVar.f59637b && l.c(this.f59638c, kVar.f59638c) && l.c(this.f59639d, kVar.f59639d) && this.f59640e == kVar.f59640e && this.f59641f == kVar.f59641f && this.f59642g == kVar.f59642g && this.f59643h == kVar.f59643h && l.c(this.f59644i, kVar.f59644i) && l.c(this.f59645j, kVar.f59645j) && l.c(this.f59646k, kVar.f59646k) && l.c(this.l, kVar.l) && this.f59647m == kVar.f59647m && this.f59648n == kVar.f59648n && this.f59649o == kVar.f59649o;
    }

    public final int hashCode() {
        int iHashCode = (this.f59637b.hashCode() + (this.f59636a.hashCode() * 31)) * 31;
        ColorSpace colorSpace = this.f59638c;
        int iB = j.b(j.b(j.b((this.f59640e.hashCode() + ((this.f59639d.hashCode() + ((iHashCode + (colorSpace != null ? colorSpace.hashCode() : 0)) * 31)) * 31)) * 31, 31, this.f59641f), 31, this.f59642g), 31, this.f59643h);
        String str = this.f59644i;
        return this.f59649o.hashCode() + ((this.f59648n.hashCode() + ((this.f59647m.hashCode() + ((this.l.f59651a.hashCode() + ((this.f59646k.f59665a.hashCode() + ((((iB + (str != null ? str.hashCode() : 0)) * 31) + Arrays.hashCode(this.f59645j.f61449a)) * 31)) * 31)) * 31)) * 31)) * 31);
    }
}
