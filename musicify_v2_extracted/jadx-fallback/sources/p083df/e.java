package p083df;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.bottomsheet.b f56877a;

    public e(com.google.android.material.bottomsheet.b r1) {
            r0 = this;
            r0.<init>()
            r0.f56877a = r1
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r3) {
            r2 = this;
            com.google.android.material.bottomsheet.b r2 = r2.f56877a
            boolean r3 = r2.f54444k
            if (r3 == 0) goto L33
            boolean r3 = r2.isShowing()
            if (r3 == 0) goto L33
            boolean r3 = r2.f54445x
            if (r3 != 0) goto L2c
            android.content.Context r3 = r2.getContext()
            r0 = 16843611(0x101035b, float:2.3695965E-38)
            int[] r0 = new int[]{r0}
            android.content.res.TypedArray r3 = r3.obtainStyledAttributes(r0)
            r0 = 0
            r1 = 1
            boolean r0 = r3.getBoolean(r0, r1)
            r2.l = r0
            r3.recycle()
            r2.f54445x = r1
        L2c:
            boolean r3 = r2.l
            if (r3 == 0) goto L33
            r2.cancel()
        L33:
            return
    }
}
