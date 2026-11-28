package com.apple.android.music.common.views;

/* JADX INFO: renamed from: com.apple.android.music.common.views.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3547j0 extends p250m.b {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final android.graphics.Paint.Cap f42602m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final android.graphics.Paint.Join f42603n;

    public C3547j0(android.content.Context r2) {
            r1 = this;
            r1.<init>(r2)
            android.graphics.Paint r0 = r1.f64607a
            android.graphics.Paint$Cap r0 = r0.getStrokeCap()
            r1.f42602m = r0
            android.graphics.Paint r0 = r1.f64607a
            android.graphics.Paint$Join r0 = r0.getStrokeJoin()
            r1.f42603n = r0
            android.content.res.Resources r2 = r2.getResources()
            r0 = 2131165482(0x7f07012a, float:1.7945182E38)
            float r2 = r2.getDimension(r0)
            float r0 = r1.f64609c
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L29
            r1.f64609c = r2
            r1.invalidateSelf()
        L29:
            return
    }

    @Override // p250m.b
    public final void setProgress(float r3) {
            r2 = this;
            r0 = 0
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            android.graphics.Paint r1 = r2.f64607a
            if (r0 != 0) goto L12
            android.graphics.Paint$Cap r0 = android.graphics.Paint.Cap.ROUND
            r1.setStrokeCap(r0)
            android.graphics.Paint$Join r0 = android.graphics.Paint.Join.ROUND
            r1.setStrokeJoin(r0)
            goto L1c
        L12:
            android.graphics.Paint$Cap r0 = r2.f42602m
            r1.setStrokeCap(r0)
            android.graphics.Paint$Join r0 = r2.f42603n
            r1.setStrokeJoin(r0)
        L1c:
            super.setProgress(r3)
            return
    }
}
