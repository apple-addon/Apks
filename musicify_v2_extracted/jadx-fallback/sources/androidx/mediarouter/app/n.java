package androidx.mediarouter.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n {
    public static int a(android.content.Context r4) {
            android.content.res.Resources r0 = r4.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            int r1 = r0.widthPixels
            int r2 = r0.heightPixels
            r3 = 1
            if (r1 >= r2) goto L11
            r1 = r3
            goto L12
        L11:
            r1 = 0
        L12:
            android.util.TypedValue r2 = new android.util.TypedValue
            r2.<init>()
            android.content.res.Resources r4 = r4.getResources()
            if (r1 == 0) goto L21
            r1 = 2131166230(0x7f070416, float:1.79467E38)
            goto L24
        L21:
            r1 = 2131166229(0x7f070415, float:1.7946697E38)
        L24:
            r4.getValue(r1, r2, r3)
            int r4 = r2.type
            r1 = 5
            if (r4 != r1) goto L32
            float r4 = r2.getDimension(r0)
        L30:
            int r4 = (int) r4
            return r4
        L32:
            r1 = 6
            if (r4 != r1) goto L3e
            int r4 = r0.widthPixels
            float r0 = (float) r4
            float r4 = (float) r4
            float r4 = r2.getFraction(r0, r4)
            goto L30
        L3e:
            r4 = -2
            return r4
    }
}
