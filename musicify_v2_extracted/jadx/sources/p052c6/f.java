package p052c6;

import F9.j;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f36574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f36575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Z5.f f36576c;

    public f(Drawable drawable, boolean z10, Z5.f fVar) {
        this.f36574a = drawable;
        this.f36575b = z10;
        this.f36576c = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return l.c(this.f36574a, fVar.f36574a) && this.f36575b == fVar.f36575b && this.f36576c == fVar.f36576c;
    }

    public final int hashCode() {
        return this.f36576c.hashCode() + j.b(this.f36574a.hashCode() * 31, 31, this.f36575b);
    }
}
