package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class H0 implements android.view.ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.widget.TextView f70061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f70062b;

    public H0(android.widget.TextView r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f70061a = r1
            r0.f70062b = r2
            return
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
            r3 = this;
            android.widget.TextView r0 = r3.f70061a
            android.view.ViewTreeObserver r1 = r0.getViewTreeObserver()
            r1.removeOnGlobalLayoutListener(r3)
            android.text.Layout r1 = r0.getLayout()
            r2 = 0
            if (r1 == 0) goto L26
            android.text.Layout r1 = r0.getLayout()
            java.lang.CharSequence r1 = r1.getText()
            java.lang.String r1 = r1.toString()
            java.lang.String r3 = r3.f70062b
            boolean r3 = r1.equalsIgnoreCase(r3)
            if (r3 != 0) goto L26
            r3 = 1
            goto L27
        L26:
            r3 = r2
        L27:
            java.text.DateFormat r1 = p338q8.G0.f69971a
            android.text.Layout r1 = r0.getLayout()
            java.util.Objects.toString(r1)
            if (r3 == 0) goto L34
            r2 = 8
        L34:
            r0.setVisibility(r2)
            return
    }
}
