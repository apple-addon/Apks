package W4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h extends androidx.recyclerview.widget.RecyclerView.D {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final android.graphics.drawable.Drawable f24774u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final android.content.res.ColorStateList f24775v;
    public final android.util.SparseArray<android.view.View> w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f24776x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f24777y;

    public h(android.view.View r5) {
            r4 = this;
            r4.<init>(r5)
            android.util.SparseArray r0 = new android.util.SparseArray
            r1 = 4
            r0.<init>(r1)
            r4.w = r0
            r1 = 16908310(0x1020016, float:2.387729E-38)
            android.view.View r2 = r5.findViewById(r1)
            android.widget.TextView r2 = (android.widget.TextView) r2
            r0.put(r1, r2)
            r1 = 16908304(0x1020010, float:2.3877274E-38)
            android.view.View r3 = r5.findViewById(r1)
            r0.put(r1, r3)
            r1 = 16908294(0x1020006, float:2.3877246E-38)
            android.view.View r3 = r5.findViewById(r1)
            r0.put(r1, r3)
            r1 = 2131363443(0x7f0a0673, float:1.8346695E38)
            android.view.View r3 = r5.findViewById(r1)
            r0.put(r1, r3)
            r1 = 16908350(0x102003e, float:2.3877403E-38)
            android.view.View r3 = r5.findViewById(r1)
            r0.put(r1, r3)
            android.graphics.drawable.Drawable r5 = r5.getBackground()
            r4.f24774u = r5
            if (r2 == 0) goto L4d
            android.content.res.ColorStateList r5 = r2.getTextColors()
            r4.f24775v = r5
        L4d:
            return
    }

    public final android.view.View s(int r3) {
            r2 = this;
            android.util.SparseArray<android.view.View> r0 = r2.w
            java.lang.Object r1 = r0.get(r3)
            android.view.View r1 = (android.view.View) r1
            if (r1 == 0) goto Lb
            return r1
        Lb:
            android.view.View r2 = r2.f33215a
            android.view.View r2 = r2.findViewById(r3)
            if (r2 == 0) goto L16
            r0.put(r3, r2)
        L16:
            return r2
    }
}
