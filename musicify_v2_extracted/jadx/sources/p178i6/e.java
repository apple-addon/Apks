package p178i6;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f59580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f59581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Throwable f59582c;

    public e(Drawable drawable, g gVar, Throwable th2) {
        this.f59580a = drawable;
        this.f59581b = gVar;
        this.f59582c = th2;
    }

    @Override // p178i6.h
    public final Drawable a() {
        return this.f59580a;
    }

    @Override // p178i6.h
    public final g b() {
        return this.f59581b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (l.c(this.f59580a, eVar.f59580a)) {
            return l.c(this.f59581b, eVar.f59581b) && l.c(this.f59582c, eVar.f59582c);
        }
        return false;
    }

    public final int hashCode() {
        Drawable drawable = this.f59580a;
        int iHashCode = drawable != null ? drawable.hashCode() : 0;
        return this.f59582c.hashCode() + ((this.f59581b.hashCode() + (iHashCode * 31)) * 31);
    }
}
