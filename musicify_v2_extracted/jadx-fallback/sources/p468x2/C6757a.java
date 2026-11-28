package p468x2;

/* JADX INFO: renamed from: x2.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C6757a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final android.view.View.AccessibilityDelegate f82838c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.view.View.AccessibilityDelegate f82839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p468x2.C6757a.C0881a f82840b;

    /* JADX INFO: renamed from: x2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0881a extends android.view.View.AccessibilityDelegate {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p468x2.C6757a f82841a;

        public C0881a(p468x2.C6757a r1) {
                r0 = this;
                r0.<init>()
                r0.f82841a = r1
                return
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean dispatchPopulateAccessibilityEvent(android.view.View r1, android.view.accessibility.AccessibilityEvent r2) {
                r0 = this;
                x2.a r0 = r0.f82841a
                boolean r0 = r0.a(r1, r2)
                return r0
        }

        @Override // android.view.View.AccessibilityDelegate
        public final android.view.accessibility.AccessibilityNodeProvider getAccessibilityNodeProvider(android.view.View r1) {
                r0 = this;
                x2.a r0 = r0.f82841a
                y2.k r0 = r0.b(r1)
                if (r0 == 0) goto Lb
                android.view.accessibility.AccessibilityNodeProvider r0 = r0.f84821a
                return r0
            Lb:
                r0 = 0
                return r0
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityEvent(android.view.View r1, android.view.accessibility.AccessibilityEvent r2) {
                r0 = this;
                x2.a r0 = r0.f82841a
                r0.c(r1, r2)
                return
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(android.view.View r4, android.view.accessibility.AccessibilityNodeInfo r5) {
                r3 = this;
                y2.j r0 = new y2.j
                r0.<init>(r5)
                java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
                boolean r1 = x2.E.h.c(r4)
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                r2 = 0
                boolean r1 = r1.booleanValue()
                r5.setScreenReaderFocusable(r1)
                boolean r1 = x2.E.h.b(r4)
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                boolean r1 = r1.booleanValue()
                r5.setHeading(r1)
                java.lang.CharSequence r1 = x2.E.h.a(r4)
                r5.setPaneTitle(r1)
                java.lang.CharSequence r1 = x2.E.j.b(r4)
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                r5.setStateDescription(r1)
                x2.a r3 = r3.f82841a
                r3.d(r4, r0)
                r5.getText()
                r3 = 2131364510(0x7f0a0a9e, float:1.834886E38)
                java.lang.Object r3 = r4.getTag(r3)
                java.util.List r3 = (java.util.List) r3
                if (r3 != 0) goto L4b
                java.util.List r3 = java.util.Collections.EMPTY_LIST
            L4b:
                int r4 = r3.size()
                if (r2 >= r4) goto L5d
                java.lang.Object r4 = r3.get(r2)
                y2.j$a r4 = (y2.j.a) r4
                r0.b(r4)
                int r2 = r2 + 1
                goto L4b
            L5d:
                return
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void onPopulateAccessibilityEvent(android.view.View r1, android.view.accessibility.AccessibilityEvent r2) {
                r0 = this;
                x2.a r0 = r0.f82841a
                r0.e(r1, r2)
                return
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean onRequestSendAccessibilityEvent(android.view.ViewGroup r1, android.view.View r2, android.view.accessibility.AccessibilityEvent r3) {
                r0 = this;
                x2.a r0 = r0.f82841a
                boolean r0 = r0.f(r1, r2, r3)
                return r0
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(android.view.View r1, int r2, android.os.Bundle r3) {
                r0 = this;
                x2.a r0 = r0.f82841a
                boolean r0 = r0.g(r1, r2, r3)
                return r0
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void sendAccessibilityEvent(android.view.View r1, int r2) {
                r0 = this;
                x2.a r0 = r0.f82841a
                r0.h(r1, r2)
                return
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void sendAccessibilityEventUnchecked(android.view.View r1, android.view.accessibility.AccessibilityEvent r2) {
                r0 = this;
                x2.a r0 = r0.f82841a
                r0.i(r1, r2)
                return
        }
    }

    static {
            android.view.View$AccessibilityDelegate r0 = new android.view.View$AccessibilityDelegate
            r0.<init>()
            p468x2.C6757a.f82838c = r0
            return
    }

    public C6757a() {
            r1 = this;
            android.view.View$AccessibilityDelegate r0 = p468x2.C6757a.f82838c
            r1.<init>(r0)
            return
    }

    public C6757a(android.view.View.AccessibilityDelegate r1) {
            r0 = this;
            r0.<init>()
            r0.f82839a = r1
            x2.a$a r1 = new x2.a$a
            r1.<init>(r0)
            r0.f82840b = r1
            return
    }

    public boolean a(android.view.View r1, android.view.accessibility.AccessibilityEvent r2) {
            r0 = this;
            android.view.View$AccessibilityDelegate r0 = r0.f82839a
            boolean r0 = r0.dispatchPopulateAccessibilityEvent(r1, r2)
            return r0
    }

    public p488y2.k b(android.view.View r1) {
            r0 = this;
            android.view.View$AccessibilityDelegate r0 = r0.f82839a
            android.view.accessibility.AccessibilityNodeProvider r0 = r0.getAccessibilityNodeProvider(r1)
            if (r0 == 0) goto Le
            y2.k r1 = new y2.k
            r1.<init>(r0)
            return r1
        Le:
            r0 = 0
            return r0
    }

    public void c(android.view.View r1, android.view.accessibility.AccessibilityEvent r2) {
            r0 = this;
            android.view.View$AccessibilityDelegate r0 = r0.f82839a
            r0.onInitializeAccessibilityEvent(r1, r2)
            return
    }

    public void d(android.view.View r1, p488y2.j r2) {
            r0 = this;
            android.view.accessibility.AccessibilityNodeInfo r2 = r2.f84798a
            android.view.View$AccessibilityDelegate r0 = r0.f82839a
            r0.onInitializeAccessibilityNodeInfo(r1, r2)
            return
    }

    public void e(android.view.View r1, android.view.accessibility.AccessibilityEvent r2) {
            r0 = this;
            android.view.View$AccessibilityDelegate r0 = r0.f82839a
            r0.onPopulateAccessibilityEvent(r1, r2)
            return
    }

    public boolean f(android.view.ViewGroup r1, android.view.View r2, android.view.accessibility.AccessibilityEvent r3) {
            r0 = this;
            android.view.View$AccessibilityDelegate r0 = r0.f82839a
            boolean r0 = r0.onRequestSendAccessibilityEvent(r1, r2, r3)
            return r0
    }

    public boolean g(android.view.View r6, int r7, android.os.Bundle r8) {
            r5 = this;
            r0 = 2131364510(0x7f0a0a9e, float:1.834886E38)
            java.lang.Object r0 = r6.getTag(r0)
            java.util.List r0 = (java.util.List) r0
            if (r0 != 0) goto Ld
            java.util.List r0 = java.util.Collections.EMPTY_LIST
        Ld:
            r1 = 0
            r2 = r1
        Lf:
            int r3 = r0.size()
            if (r2 >= r3) goto L42
            java.lang.Object r3 = r0.get(r2)
            y2.j$a r3 = (y2.j.a) r3
            int r4 = r3.a()
            if (r4 != r7) goto L3f
            y2.l r0 = r3.f84817d
            if (r0 == 0) goto L42
            java.lang.Class<? extends y2.l$a> r2 = r3.f84816c
            if (r2 == 0) goto L3a
            java.lang.Class[] r3 = new java.lang.Class[r1]     // Catch: java.lang.Exception -> L3a
            java.lang.reflect.Constructor r2 = r2.getDeclaredConstructor(r3)     // Catch: java.lang.Exception -> L3a
            java.lang.Object[] r3 = new java.lang.Object[r1]     // Catch: java.lang.Exception -> L3a
            java.lang.Object r2 = r2.newInstance(r3)     // Catch: java.lang.Exception -> L3a
            y2.l$a r2 = (y2.l.a) r2     // Catch: java.lang.Exception -> L3a
            r2.getClass()     // Catch: java.lang.Exception -> L3a
        L3a:
            boolean r0 = r0.a(r6)
            goto L43
        L3f:
            int r2 = r2 + 1
            goto Lf
        L42:
            r0 = r1
        L43:
            if (r0 != 0) goto L4b
            android.view.View$AccessibilityDelegate r5 = r5.f82839a
            boolean r0 = r5.performAccessibilityAction(r6, r7, r8)
        L4b:
            if (r0 != 0) goto Laa
            r5 = 2131361834(0x7f0a002a, float:1.8343432E38)
            if (r7 != r5) goto Laa
            if (r8 == 0) goto Laa
            java.lang.String r5 = "ACCESSIBILITY_CLICKABLE_SPAN_ID"
            r7 = -1
            int r5 = r8.getInt(r5, r7)
            r7 = 2131364511(0x7f0a0a9f, float:1.8348861E38)
            java.lang.Object r7 = r6.getTag(r7)
            android.util.SparseArray r7 = (android.util.SparseArray) r7
            if (r7 == 0) goto La9
            java.lang.Object r5 = r7.get(r5)
            java.lang.ref.WeakReference r5 = (java.lang.ref.WeakReference) r5
            if (r5 == 0) goto La9
            java.lang.Object r5 = r5.get()
            android.text.style.ClickableSpan r5 = (android.text.style.ClickableSpan) r5
            if (r5 == 0) goto La9
            android.view.accessibility.AccessibilityNodeInfo r7 = r6.createAccessibilityNodeInfo()
            java.lang.CharSequence r7 = r7.getText()
            boolean r8 = r7 instanceof android.text.Spanned
            if (r8 == 0) goto L92
            r8 = r7
            android.text.Spanned r8 = (android.text.Spanned) r8
            int r7 = r7.length()
            java.lang.Class<android.text.style.ClickableSpan> r0 = android.text.style.ClickableSpan.class
            java.lang.Object[] r7 = r8.getSpans(r1, r7, r0)
            android.text.style.ClickableSpan[] r7 = (android.text.style.ClickableSpan[]) r7
            goto L93
        L92:
            r7 = 0
        L93:
            r8 = r1
        L94:
            if (r7 == 0) goto La9
            int r0 = r7.length
            if (r8 >= r0) goto La9
            r0 = r7[r8]
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto La6
            r5.onClick(r6)
            r1 = 1
            goto La9
        La6:
            int r8 = r8 + 1
            goto L94
        La9:
            r0 = r1
        Laa:
            return r0
    }

    public void h(android.view.View r1, int r2) {
            r0 = this;
            android.view.View$AccessibilityDelegate r0 = r0.f82839a
            r0.sendAccessibilityEvent(r1, r2)
            return
    }

    public void i(android.view.View r1, android.view.accessibility.AccessibilityEvent r2) {
            r0 = this;
            android.view.View$AccessibilityDelegate r0 = r0.f82839a
            r0.sendAccessibilityEventUnchecked(r1, r2)
            return
    }
}
