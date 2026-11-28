package p198j6;

import X5.k;
import android.content.Context;
import android.util.DisplayMetrics;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f60221a;

    public b(Context context) {
        this.f60221a = context;
    }

    @Override // p198j6.h
    public final Object a(k kVar) {
        DisplayMetrics displayMetrics = this.f60221a.getResources().getDisplayMetrics();
        a.C0719a c0719a = new a.C0719a(Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels));
        return new g(c0719a, c0719a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            return l.c(this.f60221a, ((b) obj).f60221a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f60221a.hashCode();
    }
}
