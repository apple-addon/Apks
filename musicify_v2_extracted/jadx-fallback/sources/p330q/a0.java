package p330q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a0 implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p310p.a f68801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.appcompat.widget.c f68802b;

    public a0(androidx.appcompat.widget.c r4) {
            r3 = this;
            r3.<init>()
            r3.f68802b = r4
            p.a r0 = new p.a
            androidx.appcompat.widget.Toolbar r1 = r4.f29828a
            android.content.Context r1 = r1.getContext()
            java.lang.CharSequence r4 = r4.f29835h
            r0.<init>()
            r2 = 4096(0x1000, float:5.74E-42)
            r0.f67462e = r2
            r0.f67464g = r2
            r2 = 0
            r0.l = r2
            r0.f67469m = r2
            r2 = 0
            r0.f67470n = r2
            r0.f67471o = r2
            r2 = 16
            r0.f67472p = r2
            r0.f67466i = r1
            r0.f67458a = r4
            r3.f68801a = r0
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r2) {
            r1 = this;
            androidx.appcompat.widget.c r2 = r1.f68802b
            android.view.Window$Callback r0 = r2.f29838k
            if (r0 == 0) goto L10
            boolean r2 = r2.l
            if (r2 == 0) goto L10
            r2 = 0
            p.a r1 = r1.f68801a
            r0.onMenuItemSelected(r2, r1)
        L10:
            return
    }
}
