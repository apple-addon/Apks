package p233l0;

/* JADX INFO: renamed from: l0.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5317z {
    public static final void a(android.view.inputmethod.CursorAnchorInfo.Builder r6, p507z1.Q r7, U0.d r8) {
            boolean r0 = r8.h()
            if (r0 != 0) goto L40
            z1.s r0 = r7.f86314b
            int r1 = r0.f86402f
            int r1 = r1 + (-1)
            r2 = 0
            if (r1 >= 0) goto L10
            r1 = r2
        L10:
            float r3 = r8.f21746b
            int r0 = r0.e(r3)
            int r0 = p425ui.j.h(r0, r2, r1)
            z1.s r3 = r7.f86314b
            float r8 = r8.f21748d
            int r8 = r3.e(r8)
            int r8 = p425ui.j.h(r8, r2, r1)
            if (r0 > r8) goto L40
        L28:
            float r1 = r7.f(r0)
            float r2 = r3.f(r0)
            float r4 = r7.g(r0)
            float r5 = r3.b(r0)
            A1.C0938b.b(r6, r1, r2, r4, r5)
            if (r0 == r8) goto L40
            int r0 = r0 + 1
            goto L28
        L40:
            return
    }
}
