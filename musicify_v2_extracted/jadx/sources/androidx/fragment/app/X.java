package androidx.fragment.app;

import android.view.View;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class X implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f31017b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f31018c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f31019d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f31020e;

    public X(int i10, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
        this.f31016a = i10;
        this.f31017b = arrayList;
        this.f31018c = arrayList2;
        this.f31019d = arrayList3;
        this.f31020e = arrayList4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (int i10 = 0; i10 < this.f31016a; i10++) {
            View view = (View) this.f31017b.get(i10);
            String str = (String) this.f31018c.get(i10);
            WeakHashMap<View, p468x2.Q> weakHashMap = p468x2.E.f82782a;
            x2.E.d.n(view, str);
            x2.E.d.n((View) this.f31019d.get(i10), (String) this.f31020e.get(i10));
        }
    }
}
