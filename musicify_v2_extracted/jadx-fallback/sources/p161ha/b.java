package p161ha;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends android.view.ViewOutlineProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Float f59111a;

    public b(java.lang.Float r1) {
            r0 = this;
            r0.f59111a = r1
            r0.<init>()
            return
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(android.view.View r7, android.graphics.Outline r8) {
            r6 = this;
            int r3 = r7.getWidth()
            int r4 = r7.getHeight()
            java.lang.Float r6 = r6.f59111a
            float r5 = r6.floatValue()
            r1 = 0
            r2 = 0
            r0 = r8
            r0.setRoundRect(r1, r2, r3, r4, r5)
            return
    }
}
