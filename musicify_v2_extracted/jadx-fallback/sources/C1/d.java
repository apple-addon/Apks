package C1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1559a = null;

        static {
                android.text.Layout$Alignment[] r0 = android.text.Layout.Alignment.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                android.text.Layout$Alignment r1 = android.text.Layout.Alignment.ALIGN_CENTER     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                C1.d.a.f1559a = r0
                return
        }
    }

    public static final float a(android.text.Layout r4, int r5, android.graphics.Paint r6) {
            float r0 = r4.getLineLeft(r5)
            java.lang.ThreadLocal<A1.C> r1 = A1.F.f135a
            int r1 = r4.getEllipsisCount(r5)
            r2 = 0
            if (r1 <= 0) goto L59
            int r1 = r4.getParagraphDirection(r5)
            r3 = 1
            if (r1 != r3) goto L59
            int r1 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r1 >= 0) goto L59
            int r1 = r4.getLineStart(r5)
            int r2 = r4.getEllipsisStart(r5)
            int r2 = r2 + r1
            float r1 = r4.getPrimaryHorizontal(r2)
            float r1 = r1 - r0
            java.lang.String r2 = "…"
            float r6 = r6.measureText(r2)
            float r6 = r6 + r1
            android.text.Layout$Alignment r5 = r4.getParagraphAlignment(r5)
            if (r5 != 0) goto L35
            r5 = -1
            goto L3d
        L35:
            int[] r1 = C1.d.a.f1559a
            int r5 = r5.ordinal()
            r5 = r1[r5]
        L3d:
            if (r5 != r3) goto L4e
            float r5 = java.lang.Math.abs(r0)
            int r4 = r4.getWidth()
            float r4 = (float) r4
            float r4 = r4 - r6
            r6 = 1073741824(0x40000000, float:2.0)
            float r4 = r4 / r6
        L4c:
            float r4 = r4 + r5
            return r4
        L4e:
            float r5 = java.lang.Math.abs(r0)
            int r4 = r4.getWidth()
            float r4 = (float) r4
            float r4 = r4 - r6
            goto L4c
        L59:
            return r2
    }

    public static final float b(android.text.Layout r3, int r4, android.graphics.Paint r5) {
            java.lang.ThreadLocal<A1.C> r0 = A1.F.f135a
            int r0 = r3.getEllipsisCount(r4)
            if (r0 <= 0) goto L6d
            int r0 = r3.getParagraphDirection(r4)
            r1 = -1
            if (r0 != r1) goto L6d
            int r0 = r3.getWidth()
            float r0 = (float) r0
            float r2 = r3.getLineRight(r4)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L6d
            int r0 = r3.getLineStart(r4)
            int r2 = r3.getEllipsisStart(r4)
            int r2 = r2 + r0
            float r0 = r3.getPrimaryHorizontal(r2)
            float r2 = r3.getLineRight(r4)
            float r2 = r2 - r0
            java.lang.String r0 = "…"
            float r5 = r5.measureText(r0)
            float r5 = r5 + r2
            android.text.Layout$Alignment r0 = r3.getParagraphAlignment(r4)
            if (r0 != 0) goto L3c
            goto L44
        L3c:
            int[] r1 = C1.d.a.f1559a
            int r0 = r0.ordinal()
            r1 = r1[r0]
        L44:
            r0 = 1
            if (r1 != r0) goto L5c
            int r0 = r3.getWidth()
            float r0 = (float) r0
            float r4 = r3.getLineRight(r4)
            float r0 = r0 - r4
            int r3 = r3.getWidth()
            float r3 = (float) r3
            float r3 = r3 - r5
            r4 = 1073741824(0x40000000, float:2.0)
            float r3 = r3 / r4
        L5a:
            float r0 = r0 - r3
            return r0
        L5c:
            int r0 = r3.getWidth()
            float r0 = (float) r0
            float r4 = r3.getLineRight(r4)
            float r0 = r0 - r4
            int r3 = r3.getWidth()
            float r3 = (float) r3
            float r3 = r3 - r5
            goto L5a
        L6d:
            r3 = 0
            return r3
    }
}
