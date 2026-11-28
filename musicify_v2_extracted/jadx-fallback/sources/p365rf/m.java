package p365rf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends p468x2.C6757a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f75091d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f75092e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ rf.l.c f75093f;

    public m(rf.l.c r1, int r2, boolean r3) {
            r0 = this;
            r0.f75093f = r1
            r0.f75091d = r2
            r0.f75092e = r3
            r0.<init>()
            return
    }

    @Override // p468x2.C6757a
    public final void d(android.view.View r9, p488y2.j r10) {
            r8 = this;
            android.view.View$AccessibilityDelegate r0 = r8.f82839a
            android.view.accessibility.AccessibilityNodeInfo r1 = r10.f84798a
            r0.onInitializeAccessibilityNodeInfo(r9, r1)
            int r0 = r8.f75091d
            r1 = 0
            r2 = r0
        Lb:
            rf.l$c r3 = r8.f75093f
            if (r1 >= r0) goto L28
            rf.l r3 = r3.f75085g
            rf.l$c r4 = r3.f75072e
            int r4 = r4.f(r1)
            r5 = 2
            if (r4 == r5) goto L23
            rf.l$c r3 = r3.f75072e
            int r3 = r3.f(r1)
            r4 = 3
            if (r3 != r4) goto L25
        L23:
            int r2 = r2 + (-1)
        L25:
            int r1 = r1 + 1
            goto Lb
        L28:
            r3.getClass()
            boolean r7 = r9.isSelected()
            r4 = 1
            r5 = 1
            r3 = 1
            boolean r6 = r8.f75092e
            y2.j$e r8 = y2.j.e.a(r2, r3, r4, r5, r6, r7)
            r10.j(r8)
            return
    }
}
