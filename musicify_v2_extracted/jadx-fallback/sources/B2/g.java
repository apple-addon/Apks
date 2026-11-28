package B2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g implements p468x2.r {
    @Override // p468x2.r
    public final p468x2.C6759c a(android.view.View r9, p468x2.C6759c r10) {
            r8 = this;
            java.lang.String r8 = "ReceiveContent"
            r0 = 3
            boolean r8 = android.util.Log.isLoggable(r8, r0)
            if (r8 == 0) goto Lc
            java.util.Objects.toString(r10)
        Lc:
            x2.c$e r8 = r10.f82842a
            int r8 = r8.h()
            r0 = 2
            if (r8 != r0) goto L16
            return r10
        L16:
            x2.c$e r8 = r10.f82842a
            android.content.ClipData r10 = r8.a()
            int r8 = r8.D()
            android.widget.TextView r9 = (android.widget.TextView) r9
            java.lang.CharSequence r0 = r9.getText()
            android.text.Editable r0 = (android.text.Editable) r0
            android.content.Context r9 = r9.getContext()
            r1 = 0
            r2 = r1
            r3 = r2
        L2f:
            int r4 = r10.getItemCount()
            if (r2 >= r4) goto L86
            android.content.ClipData$Item r4 = r10.getItemAt(r2)
            r5 = 1
            r6 = r8 & 1
            if (r6 == 0) goto L4b
            java.lang.CharSequence r4 = r4.coerceToText(r9)
            boolean r6 = r4 instanceof android.text.Spanned
            if (r6 == 0) goto L4f
            java.lang.String r4 = r4.toString()
            goto L4f
        L4b:
            java.lang.CharSequence r4 = r4.coerceToStyledText(r9)
        L4f:
            if (r4 == 0) goto L83
            if (r3 != 0) goto L73
            int r3 = android.text.Selection.getSelectionStart(r0)
            int r6 = android.text.Selection.getSelectionEnd(r0)
            int r7 = java.lang.Math.min(r3, r6)
            int r7 = java.lang.Math.max(r1, r7)
            int r3 = java.lang.Math.max(r3, r6)
            int r3 = java.lang.Math.max(r1, r3)
            android.text.Selection.setSelection(r0, r3)
            r0.replace(r7, r3, r4)
            r3 = r5
            goto L83
        L73:
            int r5 = android.text.Selection.getSelectionEnd(r0)
            java.lang.String r6 = "\n"
            r0.insert(r5, r6)
            int r5 = android.text.Selection.getSelectionEnd(r0)
            r0.insert(r5, r4)
        L83:
            int r2 = r2 + 1
            goto L2f
        L86:
            r8 = 0
            return r8
    }
}
