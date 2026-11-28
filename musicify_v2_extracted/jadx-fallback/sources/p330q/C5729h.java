package p330q;

/* JADX INFO: renamed from: q.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5729h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p330q.C5728g f68826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.content.res.ColorStateList f68827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.graphics.PorterDuff.Mode f68828c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f68829d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f68830e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f68831f;

    public C5729h(p330q.C5728g r2) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f68827b = r0
            r1.f68828c = r0
            r0 = 0
            r1.f68829d = r0
            r1.f68830e = r0
            r1.f68826a = r2
            return
    }

    public final void a() {
            r3 = this;
            q.g r0 = r3.f68826a
            android.graphics.drawable.Drawable r1 = r0.getCheckMarkDrawable()
            if (r1 == 0) goto L36
            boolean r2 = r3.f68829d
            if (r2 != 0) goto L10
            boolean r2 = r3.f68830e
            if (r2 == 0) goto L36
        L10:
            android.graphics.drawable.Drawable r1 = r1.mutate()
            boolean r2 = r3.f68829d
            if (r2 == 0) goto L1d
            android.content.res.ColorStateList r2 = r3.f68827b
            r1.setTintList(r2)
        L1d:
            boolean r2 = r3.f68830e
            if (r2 == 0) goto L26
            android.graphics.PorterDuff$Mode r3 = r3.f68828c
            r1.setTintMode(r3)
        L26:
            boolean r3 = r1.isStateful()
            if (r3 == 0) goto L33
            int[] r3 = r0.getDrawableState()
            r1.setState(r3)
        L33:
            r0.setCheckMarkDrawable(r1)
        L36:
            return
    }
}
