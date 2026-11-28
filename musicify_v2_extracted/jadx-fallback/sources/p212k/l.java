package p212k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l extends P0.o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p212k.h f61658b;

    public l(p212k.h r2) {
            r1 = this;
            r0 = 11
            r1.<init>(r0)
            r1.f61658b = r2
            return
    }

    @Override // p468x2.S
    public final void b() {
            r2 = this;
            k.h r2 = r2.f61658b
            androidx.appcompat.widget.ActionBarContextView r0 = r2.f61587X
            r1 = 1065353216(0x3f800000, float:1.0)
            r0.setAlpha(r1)
            x2.Q r0 = r2.f61590a0
            r1 = 0
            r0.d(r1)
            r2.f61590a0 = r1
            return
    }

    @Override // P0.o, p468x2.S
    public final void d() {
            r2 = this;
            k.h r2 = r2.f61658b
            androidx.appcompat.widget.ActionBarContextView r0 = r2.f61587X
            r1 = 0
            r0.setVisibility(r1)
            androidx.appcompat.widget.ActionBarContextView r0 = r2.f61587X
            android.view.ViewParent r0 = r0.getParent()
            boolean r0 = r0 instanceof android.view.View
            if (r0 == 0) goto L1f
            androidx.appcompat.widget.ActionBarContextView r2 = r2.f61587X
            android.view.ViewParent r2 = r2.getParent()
            android.view.View r2 = (android.view.View) r2
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            x2.E.c.b(r2)
        L1f:
            return
    }
}
