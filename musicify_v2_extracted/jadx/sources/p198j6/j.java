package p198j6;

import Nj.C1709l;
import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f60230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k<View> f60231b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ViewTreeObserver f60232c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1709l f60233d;

    public j(k kVar, ViewTreeObserver viewTreeObserver, C1709l c1709l) {
        this.f60231b = kVar;
        this.f60232c = viewTreeObserver;
        this.f60233d = c1709l;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        k<View> kVar = this.f60231b;
        g size = kVar.getSize();
        if (size != null) {
            kVar.p(this.f60232c, this);
            if (!this.f60230a) {
                this.f60230a = true;
                this.f60233d.resumeWith(size);
            }
        }
        return true;
    }
}
