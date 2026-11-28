package androidx.fragment.app;

import android.view.View;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: renamed from: androidx.fragment.app.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9005X implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f31477a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ArrayList f31478b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ArrayList f31479c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ArrayList f31480d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ArrayList f31481e;

    public RunnableC9005X(int i10, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
        this.f31477a = i10;
        this.f31478b = arrayList;
        this.f31479c = arrayList2;
        this.f31480d = arrayList3;
        this.f31481e = arrayList4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (int i10 = 0; i10 < this.f31477a; i10++) {
            View view = (View) this.f31478b.get(i10);
            String str = (String) this.f31479c.get(i10);
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            C24861E.d.m30945n(view, str);
            C24861E.d.m30945n((View) this.f31480d.get(i10), (String) this.f31481e.get(i10));
        }
    }
}
