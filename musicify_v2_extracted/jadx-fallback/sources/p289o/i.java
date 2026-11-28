package p289o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class i implements android.view.Window.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.view.Window.Callback f66310a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        public static boolean a(android.view.Window.Callback r0, android.view.SearchEvent r1) {
                boolean r0 = r0.onSearchRequested(r1)
                return r0
        }

        public static android.view.ActionMode b(android.view.Window.Callback r0, android.view.ActionMode.Callback r1, int r2) {
                android.view.ActionMode r0 = r0.onWindowStartingActionMode(r1, r2)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {
        public static void a(android.view.Window.Callback r0, java.util.List<android.view.KeyboardShortcutGroup> r1, android.view.Menu r2, int r3) {
                r0.onProvideKeyboardShortcuts(r1, r2, r3)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {
        public static void a(android.view.Window.Callback r0, boolean r1) {
                r0.onPointerCaptureChanged(r1)
                return
        }
    }

    public i(android.view.Window.Callback r1) {
            r0 = this;
            r0.<init>()
            if (r1 == 0) goto L8
            r0.f66310a = r1
            return
        L8:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Window callback may not be null"
            r0.<init>(r1)
            throw r0
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(android.view.MotionEvent r1) {
            r0 = this;
            android.view.Window$Callback r0 = r0.f66310a
            boolean r0 = r0.dispatchGenericMotionEvent(r1)
            return r0
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(android.view.accessibility.AccessibilityEvent r1) {
            r0 = this;
            android.view.Window$Callback r0 = r0.f66310a
            boolean r0 = r0.dispatchPopulateAccessibilityEvent(r1)
            return r0
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(android.view.MotionEvent r1) {
            r0 = this;
            android.view.Window$Callback r0 = r0.f66310a
            boolean r0 = r0.dispatchTouchEvent(r1)
            return r0
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(android.view.MotionEvent r1) {
            r0 = this;
            android.view.Window$Callback r0 = r0.f66310a
            boolean r0 = r0.dispatchTrackballEvent(r1)
            return r0
    }

    @Override // android.view.Window.Callback
    public final void onActionModeFinished(android.view.ActionMode r1) {
            r0 = this;
            android.view.Window$Callback r0 = r0.f66310a
            r0.onActionModeFinished(r1)
            return
    }

    @Override // android.view.Window.Callback
    public final void onActionModeStarted(android.view.ActionMode r1) {
            r0 = this;
            android.view.Window$Callback r0 = r0.f66310a
            r0.onActionModeStarted(r1)
            return
    }

    @Override // android.view.Window.Callback
    public final void onAttachedToWindow() {
            r0 = this;
            android.view.Window$Callback r0 = r0.f66310a
            r0.onAttachedToWindow()
            return
    }

    @Override // android.view.Window.Callback
    public final void onDetachedFromWindow() {
            r0 = this;
            android.view.Window$Callback r0 = r0.f66310a
            r0.onDetachedFromWindow()
            return
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int r1, android.view.MenuItem r2) {
            r0 = this;
            android.view.Window$Callback r0 = r0.f66310a
            boolean r0 = r0.onMenuItemSelected(r1, r2)
            return r0
    }

    @Override // android.view.Window.Callback
    public boolean onMenuOpened(int r1, android.view.Menu r2) {
            r0 = this;
            android.view.Window$Callback r0 = r0.f66310a
            boolean r0 = r0.onMenuOpened(r1, r2)
            return r0
    }

    @Override // android.view.Window.Callback
    public void onPanelClosed(int r1, android.view.Menu r2) {
            r0 = this;
            android.view.Window$Callback r0 = r0.f66310a
            r0.onPanelClosed(r1, r2)
            return
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean r1) {
            r0 = this;
            android.view.Window$Callback r0 = r0.f66310a
            o.i.c.a(r0, r1)
            return
    }

    @Override // android.view.Window.Callback
    public void onProvideKeyboardShortcuts(java.util.List<android.view.KeyboardShortcutGroup> r1, android.view.Menu r2, int r3) {
            r0 = this;
            android.view.Window$Callback r0 = r0.f66310a
            o.i.b.a(r0, r1, r2, r3)
            return
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
            r0 = this;
            android.view.Window$Callback r0 = r0.f66310a
            boolean r0 = r0.onSearchRequested()
            return r0
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(android.view.SearchEvent r1) {
            r0 = this;
            android.view.Window$Callback r0 = r0.f66310a
            boolean r0 = o.i.a.a(r0, r1)
            return r0
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(android.view.WindowManager.LayoutParams r1) {
            r0 = this;
            android.view.Window$Callback r0 = r0.f66310a
            r0.onWindowAttributesChanged(r1)
            return
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean r1) {
            r0 = this;
            android.view.Window$Callback r0 = r0.f66310a
            r0.onWindowFocusChanged(r1)
            return
    }
}
