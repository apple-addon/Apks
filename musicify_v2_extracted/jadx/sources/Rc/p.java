package Rc;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import java.security.MessageDigest;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p implements Ic.m<Drawable> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.m<Bitmap> f17138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f17139c;

    public p(Ic.m<Bitmap> mVar, boolean z10) {
        this.f17138b = mVar;
        this.f17139c = z10;
    }

    @Override // Ic.m
    public final Kc.v<Drawable> a(Context context, Kc.v<Drawable> vVar, int i10, int i11) {
        Lc.b bVar = com.bumptech.glide.c.a(context).f52344a;
        Drawable drawable = vVar.get();
        C1885e c1885eA = o.a(bVar, drawable, i10, i11);
        if (c1885eA != null) {
            Kc.v<Bitmap> vVarA = this.f17138b.a(context, c1885eA, i10, i11);
            if (!vVarA.equals(c1885eA)) {
                return new v(context.getResources(), vVarA);
            }
            vVarA.b();
            return vVar;
        }
        if (!this.f17139c) {
            return vVar;
        }
        throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
    }

    @Override // Ic.f
    public final void b(MessageDigest messageDigest) {
        this.f17138b.b(messageDigest);
    }

    @Override // Ic.f
    public final boolean equals(Object obj) {
        if (obj instanceof p) {
            return this.f17138b.equals(((p) obj).f17138b);
        }
        return false;
    }

    @Override // Ic.f
    public final int hashCode() {
        return this.f17138b.hashCode();
    }
}
