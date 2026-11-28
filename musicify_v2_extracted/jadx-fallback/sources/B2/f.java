package B2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        public static void a(android.widget.TextView r0, int r1, float r2) {
                r0.setLineHeight(r1, r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b implements android.view.ActionMode.Callback {
        @Override // android.view.ActionMode.Callback
        public final boolean onActionItemClicked(android.view.ActionMode r1, android.view.MenuItem r2) {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // android.view.ActionMode.Callback
        public final boolean onCreateActionMode(android.view.ActionMode r1, android.view.Menu r2) {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // android.view.ActionMode.Callback
        public final void onDestroyActionMode(android.view.ActionMode r1) {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // android.view.ActionMode.Callback
        public final boolean onPrepareActionMode(android.view.ActionMode r1, android.view.Menu r2) {
                r0 = this;
                r0 = 0
                throw r0
        }
    }

    public static v2.b.a a(android.widget.TextView r1) {
            v2.b$a r0 = new v2.b$a
            android.text.PrecomputedText$Params r1 = r1.getTextMetricsParams()
            r0.<init>(r1)
            return r0
    }

    public static void b(android.widget.TextView r2, int r3) {
            p133g1.c.e(r3)
            android.text.TextPaint r0 = r2.getPaint()
            r1 = 0
            int r0 = r0.getFontMetricsInt(r1)
            if (r3 == r0) goto L15
            int r3 = r3 - r0
            float r3 = (float) r3
            r0 = 1065353216(0x3f800000, float:1.0)
            r2.setLineSpacing(r3, r0)
        L15:
            return
    }

    public static android.view.ActionMode.Callback c(android.view.ActionMode.Callback r1) {
            boolean r0 = r1 instanceof B2.f.b
            if (r0 != 0) goto L5
            return r1
        L5:
            B2.f$b r1 = (B2.f.b) r1
            r1 = 0
            throw r1
    }
}
