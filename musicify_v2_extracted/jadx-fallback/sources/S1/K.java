package S1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K extends android.view.ViewOutlineProvider {
    @Override // android.view.ViewOutlineProvider
    public final void getOutline(android.view.View r2, android.graphics.Outline r3) {
            r1 = this;
            int r1 = r2.getWidth()
            int r2 = r2.getHeight()
            r0 = 0
            r3.setRect(r0, r0, r1, r2)
            r1 = 0
            r3.setAlpha(r1)
            return
    }
}
