package Ff;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class c extends android.view.View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.CharSequence f4403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.graphics.drawable.Drawable f4404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4405c;

    public c(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public c(android.content.Context r3, android.util.AttributeSet r4) {
            r2 = this;
            r2.<init>(r3, r4)
            int[] r0 = We.a.f25026V
            q.X r3 = p330q.X.e(r3, r4, r0)
            android.content.res.TypedArray r4 = r3.f68786b
            r0 = 2
            java.lang.CharSequence r0 = r4.getText(r0)
            r2.f4403a = r0
            r0 = 0
            android.graphics.drawable.Drawable r1 = r3.b(r0)
            r2.f4404b = r1
            r1 = 1
            int r4 = r4.getResourceId(r1, r0)
            r2.f4405c = r4
            r3.g()
            return
    }
}
