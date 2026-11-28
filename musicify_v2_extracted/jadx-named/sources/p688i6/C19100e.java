package p688i6;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: i6.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19100e extends AbstractC19103h {

    /* JADX INFO: renamed from: a */
    public final Drawable f61143a;

    /* JADX INFO: renamed from: b */
    public final C19102g f61144b;

    /* JADX INFO: renamed from: c */
    public final Throwable f61145c;

    public C19100e(Drawable drawable, C19102g c19102g, Throwable th2) {
        this.f61143a = drawable;
        this.f61144b = c19102g;
        this.f61145c = th2;
    }

    @Override // p688i6.AbstractC19103h
    /* JADX INFO: renamed from: a */
    public final Drawable mo25307a() {
        return this.f61143a;
    }

    @Override // p688i6.AbstractC19103h
    /* JADX INFO: renamed from: b */
    public final C19102g mo25308b() {
        return this.f61144b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19100e)) {
            return false;
        }
        C19100e c19100e = (C19100e) obj;
        if (C19981l.m26521c(this.f61143a, c19100e.f61143a)) {
            return C19981l.m26521c(this.f61144b, c19100e.f61144b) && C19981l.m26521c(this.f61145c, c19100e.f61145c);
        }
        return false;
    }

    public final int hashCode() {
        Drawable drawable = this.f61143a;
        int iHashCode = drawable != null ? drawable.hashCode() : 0;
        return this.f61145c.hashCode() + ((this.f61144b.hashCode() + (iHashCode * 31)) * 31);
    }
}
