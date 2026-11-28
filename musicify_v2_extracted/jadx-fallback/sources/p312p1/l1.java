package p312p1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l1 implements android.view.View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p312p1.AbstractC5643a f67947a;

    public l1(p312p1.AbstractC5643a r1) {
            r0 = this;
            r0.<init>()
            r0.f67947a = r1
            return
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(android.view.View r1) {
            r0 = this;
            return
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(android.view.View r4) {
            r3 = this;
            p1.a r3 = r3.f67947a
            android.view.ViewParent r4 = r3.getParent()
            x2.M r0 = p468x2.M.f82801a
            Fj.i r4 = Fj.p.x(r0, r4)
            java.util.Iterator r4 = r4.iterator()
        L10:
            boolean r0 = r4.hasNext()
            r1 = 0
            if (r0 == 0) goto L40
            java.lang.Object r0 = r4.next()
            android.view.ViewParent r0 = (android.view.ViewParent) r0
            boolean r2 = r0 instanceof android.view.View
            if (r2 == 0) goto L10
            android.view.View r0 = (android.view.View) r0
            java.lang.String r2 = "<this>"
            kotlin.jvm.internal.l.g(r0, r2)
            r2 = 2131363484(0x7f0a069c, float:1.8346778E38)
            java.lang.Object r0 = r0.getTag(r2)
            boolean r2 = r0 instanceof java.lang.Boolean
            if (r2 == 0) goto L36
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            goto L37
        L36:
            r0 = 0
        L37:
            if (r0 == 0) goto L3d
            boolean r1 = r0.booleanValue()
        L3d:
            if (r1 == 0) goto L10
            r1 = 1
        L40:
            if (r1 != 0) goto L45
            r3.d()
        L45:
            return
    }
}
