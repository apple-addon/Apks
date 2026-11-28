package p173i1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G extends kotlin.jvm.internal.n implements p308oi.l<android.view.MotionEvent, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p173i1.F f59434a;

    public G(p173i1.F r1) {
            r0 = this;
            r0.f59434a = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final kotlin.Unit invoke(android.view.MotionEvent r1) {
            r0 = this;
            android.view.MotionEvent r1 = (android.view.MotionEvent) r1
            i1.F r0 = r0.f59434a
            S1.r r0 = r0.f59424a
            if (r0 == 0) goto Le
            r0.invoke(r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        Le:
            java.lang.String r0 = "onTouchEvent"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }
}
