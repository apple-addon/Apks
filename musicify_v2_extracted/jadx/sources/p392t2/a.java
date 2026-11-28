package p392t2;

import android.graphics.Typeface;
import p253m2.g;
import p272n2.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e.a f75824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Typeface f75825b;

    public a(e.a aVar, Typeface typeface) {
        this.f75824a = aVar;
        this.f75825b = typeface;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g.c cVar = this.f75824a.f65679a;
        if (cVar != null) {
            cVar.c(this.f75825b);
        }
    }
}
