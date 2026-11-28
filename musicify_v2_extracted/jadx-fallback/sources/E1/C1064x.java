package E1;

/* JADX INFO: renamed from: E1.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C1064x implements E1.InterfaceInputConnectionC1063w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S0.u f3160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.view.inputmethod.InputConnection f3161b;

    public C1064x(android.view.inputmethod.InputConnection r1, S0.u r2) {
            r0 = this;
            r0.<init>()
            r0.f3160a = r2
            r0.f3161b = r1
            return
    }

    @Override // E1.InterfaceInputConnectionC1063w
    public final void a() {
            r1 = this;
            android.view.inputmethod.InputConnection r0 = r1.f3161b
            if (r0 == 0) goto La
            r0.closeConnection()
            r0 = 0
            r1.f3161b = r0
        La:
            return
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
            r0 = this;
            android.view.inputmethod.InputConnection r0 = r0.f3161b
            if (r0 == 0) goto L9
            boolean r0 = r0.beginBatchEdit()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int r1) {
            r0 = this;
            android.view.inputmethod.InputConnection r0 = r0.f3161b
            if (r0 == 0) goto L9
            boolean r0 = r0.clearMetaKeyStates(r1)
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
            r1 = this;
            android.view.inputmethod.InputConnection r0 = r1.f3161b
            if (r0 == 0) goto Lc
            r1.a()
            S0.u r0 = r1.f3160a
            r0.invoke(r1)
        Lc:
            return
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(android.view.inputmethod.CompletionInfo r1) {
            r0 = this;
            android.view.inputmethod.InputConnection r0 = r0.f3161b
            if (r0 == 0) goto L9
            boolean r0 = r0.commitCompletion(r1)
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(android.view.inputmethod.InputContentInfo r1, int r2, android.os.Bundle r3) {
            r0 = this;
            android.view.inputmethod.InputConnection r0 = r0.f3161b
            if (r0 == 0) goto L9
            boolean r0 = r0.commitContent(r1, r2, r3)
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(android.view.inputmethod.CorrectionInfo r1) {
            r0 = this;
            android.view.inputmethod.InputConnection r0 = r0.f3161b
            if (r0 == 0) goto L9
            boolean r0 = r0.commitCorrection(r1)
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(java.lang.CharSequence r1, int r2) {
            r0 = this;
            android.view.inputmethod.InputConnection r0 = r0.f3161b
            if (r0 == 0) goto L9
            boolean r0 = r0.commitText(r1, r2)
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int r1, int r2) {
            r0 = this;
            android.view.inputmethod.InputConnection r0 = r0.f3161b
            if (r0 == 0) goto L9
            boolean r0 = r0.deleteSurroundingText(r1, r2)
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int r1, int r2) {
            r0 = this;
            android.view.inputmethod.InputConnection r0 = r0.f3161b
            if (r0 == 0) goto L9
            boolean r0 = r0.deleteSurroundingTextInCodePoints(r1, r2)
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
            r0 = this;
            android.view.inputmethod.InputConnection r0 = r0.f3161b
            if (r0 == 0) goto L9
            boolean r0 = r0.endBatchEdit()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
            r0 = this;
            android.view.inputmethod.InputConnection r0 = r0.f3161b
            if (r0 == 0) goto L9
            boolean r0 = r0.finishComposingText()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int r1) {
            r0 = this;
            android.view.inputmethod.InputConnection r0 = r0.f3161b
            if (r0 == 0) goto L9
            int r0 = r0.getCursorCapsMode(r1)
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final android.view.inputmethod.ExtractedText getExtractedText(android.view.inputmethod.ExtractedTextRequest r1, int r2) {
            r0 = this;
            android.view.inputmethod.InputConnection r0 = r0.f3161b
            if (r0 == 0) goto L9
            android.view.inputmethod.ExtractedText r0 = r0.getExtractedText(r1, r2)
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final android.os.Handler getHandler() {
            r0 = this;
            android.view.inputmethod.InputConnection r0 = r0.f3161b
            if (r0 == 0) goto L9
            android.os.Handler r0 = r0.getHandler()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final java.lang.CharSequence getSelectedText(int r1) {
            r0 = this;
            android.view.inputmethod.InputConnection r0 = r0.f3161b
            if (r0 == 0) goto L9
            java.lang.CharSequence r0 = r0.getSelectedText(r1)
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final java.lang.CharSequence getTextAfterCursor(int r1, int r2) {
            r0 = this;
            android.view.inputmethod.InputConnection r0 = r0.f3161b
            if (r0 == 0) goto L9
            java.lang.CharSequence r0 = r0.getTextAfterCursor(r1, r2)
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final java.lang.CharSequence getTextBeforeCursor(int r1, int r2) {
            r0 = this;
            android.view.inputmethod.InputConnection r0 = r0.f3161b
            if (r0 == 0) goto L9
            java.lang.CharSequence r0 = r0.getTextBeforeCursor(r1, r2)
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int r1) {
            r0 = this;
            android.view.inputmethod.InputConnection r0 = r0.f3161b
            if (r0 == 0) goto L9
            boolean r0 = r0.performContextMenuAction(r1)
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int r1) {
            r0 = this;
            android.view.inputmethod.InputConnection r0 = r0.f3161b
            if (r0 == 0) goto L9
            boolean r0 = r0.performEditorAction(r1)
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(java.lang.String r1, android.os.Bundle r2) {
            r0 = this;
            android.view.inputmethod.InputConnection r0 = r0.f3161b
            if (r0 == 0) goto L9
            boolean r0 = r0.performPrivateCommand(r1, r2)
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean reportFullscreenMode(boolean r1) {
            r0 = this;
            android.view.inputmethod.InputConnection r0 = r0.f3161b
            if (r0 == 0) goto L9
            boolean r0 = r0.reportFullscreenMode(r1)
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean requestCursorUpdates(int r1) {
            r0 = this;
            android.view.inputmethod.InputConnection r0 = r0.f3161b
            if (r0 == 0) goto L9
            boolean r0 = r0.requestCursorUpdates(r1)
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(android.view.KeyEvent r1) {
            r0 = this;
            android.view.inputmethod.InputConnection r0 = r0.f3161b
            if (r0 == 0) goto L9
            boolean r0 = r0.sendKeyEvent(r1)
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int r1, int r2) {
            r0 = this;
            android.view.inputmethod.InputConnection r0 = r0.f3161b
            if (r0 == 0) goto L9
            boolean r0 = r0.setComposingRegion(r1, r2)
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(java.lang.CharSequence r1, int r2) {
            r0 = this;
            android.view.inputmethod.InputConnection r0 = r0.f3161b
            if (r0 == 0) goto L9
            boolean r0 = r0.setComposingText(r1, r2)
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int r1, int r2) {
            r0 = this;
            android.view.inputmethod.InputConnection r0 = r0.f3161b
            if (r0 == 0) goto L9
            boolean r0 = r0.setSelection(r1, r2)
            return r0
        L9:
            r0 = 0
            return r0
    }
}
