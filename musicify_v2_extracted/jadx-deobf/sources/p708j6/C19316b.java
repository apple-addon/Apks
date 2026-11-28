package p708j6;

import android.content.Context;
import android.util.DisplayMetrics;
import kotlin.jvm.internal.C19981l;
import p483X5.C7672k;

/* JADX INFO: renamed from: j6.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19316b implements InterfaceC19322h {

    /* JADX INFO: renamed from: a */
    public final Context f61792a;

    public C19316b(Context context) {
        this.f61792a = context;
    }

    @Override // p708j6.InterfaceC19322h
    /* JADX INFO: renamed from: a */
    public final Object mo10388a(C7672k c7672k) {
        DisplayMetrics displayMetrics = this.f61792a.getResources().getDisplayMetrics();
        AbstractC19315a.a aVar = new AbstractC19315a.a(Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels));
        return new C19321g(aVar, aVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19316b) {
            return C19981l.m26521c(this.f61792a, ((C19316b) obj).f61792a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f61792a.hashCode();
    }
}
