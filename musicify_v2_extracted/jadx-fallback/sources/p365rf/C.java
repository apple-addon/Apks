package p365rf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@android.annotation.SuppressLint({"AppCompatCustomView"})
public class C extends android.widget.ImageButton {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f74955a;

    public C(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public C(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public C(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            int r1 = r0.getVisibility()
            r0.f74955a = r1
            return
    }

    public final void b(int r1, boolean r2) {
            r0 = this;
            super.setVisibility(r1)
            if (r2 == 0) goto L7
            r0.f74955a = r1
        L7:
            return
    }

    public final int getUserSetVisibility() {
            r0 = this;
            int r0 = r0.f74955a
            return r0
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int r2) {
            r1 = this;
            r0 = 1
            r1.b(r2, r0)
            return
    }
}
