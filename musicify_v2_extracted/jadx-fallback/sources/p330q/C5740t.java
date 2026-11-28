package p330q;

/* JADX INFO: renamed from: q.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5740t {
    public static boolean a(android.view.DragEvent r2, android.widget.TextView r3, android.app.Activity r4) {
            r4.requestDragAndDropPermissions(r2)
            float r4 = r2.getX()
            float r0 = r2.getY()
            int r4 = r3.getOffsetForPosition(r4, r0)
            r3.beginBatchEdit()
            java.lang.CharSequence r0 = r3.getText()     // Catch: java.lang.Throwable -> L41
            android.text.Spannable r0 = (android.text.Spannable) r0     // Catch: java.lang.Throwable -> L41
            android.text.Selection.setSelection(r0, r4)     // Catch: java.lang.Throwable -> L41
            android.content.ClipData r2 = r2.getClipData()     // Catch: java.lang.Throwable -> L41
            int r4 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L41
            r0 = 31
            r1 = 3
            if (r4 < r0) goto L2c
            x2.c$a r4 = new x2.c$a     // Catch: java.lang.Throwable -> L41
            r4.<init>(r2, r1)     // Catch: java.lang.Throwable -> L41
            goto L35
        L2c:
            x2.c$c r4 = new x2.c$c     // Catch: java.lang.Throwable -> L41
            r4.<init>()     // Catch: java.lang.Throwable -> L41
            r4.f82844a = r2     // Catch: java.lang.Throwable -> L41
            r4.f82845b = r1     // Catch: java.lang.Throwable -> L41
        L35:
            x2.c r2 = r4.build()     // Catch: java.lang.Throwable -> L41
            p468x2.E.h(r3, r2)     // Catch: java.lang.Throwable -> L41
            r3.endBatchEdit()
            r2 = 1
            return r2
        L41:
            r2 = move-exception
            r3.endBatchEdit()
            throw r2
    }

    public static boolean b(android.view.DragEvent r2, android.view.View r3, android.app.Activity r4) {
            r4.requestDragAndDropPermissions(r2)
            android.content.ClipData r2 = r2.getClipData()
            int r4 = android.os.Build.VERSION.SDK_INT
            r0 = 31
            r1 = 3
            if (r4 < r0) goto L14
            x2.c$a r4 = new x2.c$a
            r4.<init>(r2, r1)
            goto L1d
        L14:
            x2.c$c r4 = new x2.c$c
            r4.<init>()
            r4.f82844a = r2
            r4.f82845b = r1
        L1d:
            x2.c r2 = r4.build()
            p468x2.E.h(r3, r2)
            r2 = 1
            return r2
    }
}
