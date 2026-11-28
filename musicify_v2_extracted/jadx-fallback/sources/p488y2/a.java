package p488y2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends android.text.style.ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f84794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p488y2.j f84795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f84796c;

    public a(int r1, p488y2.j r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f84794a = r1
            r0.f84795b = r2
            r0.f84796c = r3
            return
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(android.view.View r3) {
            r2 = this;
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            java.lang.String r0 = "ACCESSIBILITY_CLICKABLE_SPAN_ID"
            int r1 = r2.f84794a
            r3.putInt(r0, r1)
            y2.j r0 = r2.f84795b
            android.view.accessibility.AccessibilityNodeInfo r0 = r0.f84798a
            int r2 = r2.f84796c
            r0.performAction(r2, r3)
            return
    }
}
