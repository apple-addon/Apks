package p252m1;

/* JADX INFO: renamed from: m1.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC5440d0 extends p252m1.InterfaceC5474v {
    default p252m1.InterfaceC5436b0 G0(int r7, int r8, java.util.Map<p252m1.AbstractC5433a, java.lang.Integer> r9, p308oi.l<? super m1.y0.a, kotlin.Unit> r10) {
            r6 = this;
            r4 = 0
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r5 = r10
            m1.b0 r6 = r0.e2(r1, r2, r3, r4, r5)
            return r6
    }

    default p252m1.InterfaceC5436b0 e2(int r9, int r10, java.util.Map r11, androidx.compose.ui.platform.a.C0347a.c r12, p308oi.l r13) {
            r8 = this;
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r1 = r9 & r0
            if (r1 != 0) goto La
            r0 = r0 & r10
            if (r0 != 0) goto La
            goto L28
        La:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Size("
            r0.<init>(r1)
            r0.append(r9)
            java.lang.String r1 = " x "
            r0.append(r1)
            r0.append(r10)
            java.lang.String r1 = ") is out of range. Each dimension must be between 0 and 16777215."
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            p234l1.a.b(r0)
        L28:
            m1.c0 r1 = new m1.c0
            r6 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r7 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return r1
    }
}
