package androidx.databinding;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public android.view.ViewStub f30594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.databinding.ViewDataBinding f30595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.view.View f30596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public android.view.ViewStub.OnInflateListener f30597d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.databinding.ViewDataBinding f30598e;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.view.ViewStub.OnInflateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.databinding.p f30599a;

        public a(androidx.databinding.p r1) {
                r0 = this;
                r0.<init>()
                r0.f30599a = r1
                return
        }

        @Override // android.view.ViewStub.OnInflateListener
        public final void onInflate(android.view.ViewStub r4, android.view.View r5) {
                r3 = this;
                androidx.databinding.p r3 = r3.f30599a
                r3.f30596c = r5
                androidx.databinding.ViewDataBinding r0 = r3.f30598e
                androidx.databinding.f r0 = r0.f30570k
                int r1 = r4.getLayoutResource()
                androidx.databinding.DataBinderMapperImpl r2 = androidx.databinding.g.f30584a
                androidx.databinding.ViewDataBinding r0 = r2.getDataBinder(r0, r5, r1)
                r3.f30595b = r0
                r0 = 0
                r3.f30594a = r0
                android.view.ViewStub$OnInflateListener r1 = r3.f30597d
                if (r1 == 0) goto L20
                r1.onInflate(r4, r5)
                r3.f30597d = r0
            L20:
                androidx.databinding.ViewDataBinding r4 = r3.f30598e
                r4.x()
                androidx.databinding.ViewDataBinding r3 = r3.f30598e
                r3.l()
                return
        }
    }

    public p(android.view.ViewStub r2) {
            r1 = this;
            r1.<init>()
            androidx.databinding.p$a r0 = new androidx.databinding.p$a
            r0.<init>(r1)
            r1.f30594a = r2
            r2.setOnInflateListener(r0)
            return
    }

    public final boolean a() {
            r0 = this;
            android.view.View r0 = r0.f30596c
            if (r0 == 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }
}
