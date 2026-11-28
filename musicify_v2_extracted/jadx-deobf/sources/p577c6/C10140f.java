package p577c6;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p523Z5.EnumC8219f;

/* JADX INFO: renamed from: c6.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10140f extends AbstractC10141g {

    /* JADX INFO: renamed from: a */
    public final Drawable f37142a;

    /* JADX INFO: renamed from: b */
    public final boolean f37143b;

    /* JADX INFO: renamed from: c */
    public final EnumC8219f f37144c;

    public C10140f(Drawable drawable, boolean z10, EnumC8219f enumC8219f) {
        this.f37142a = drawable;
        this.f37143b = z10;
        this.f37144c = enumC8219f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10140f)) {
            return false;
        }
        C10140f c10140f = (C10140f) obj;
        return C19981l.m26521c(this.f37142a, c10140f.f37142a) && this.f37143b == c10140f.f37143b && this.f37144c == c10140f.f37144c;
    }

    public final int hashCode() {
        return this.f37144c.hashCode() + C1364j.m2296b(this.f37142a.hashCode() * 31, 31, this.f37143b);
    }
}
