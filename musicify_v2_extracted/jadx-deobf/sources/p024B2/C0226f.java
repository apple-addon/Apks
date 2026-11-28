package p024B2;

import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import p649g1.C18623c;
import p907v2.C23636b;

/* JADX INFO: renamed from: B2.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0226f {

    /* JADX INFO: renamed from: B2.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static void m472a(TextView textView, int i10, float f10) {
            textView.setLineHeight(i10, f10);
        }
    }

    /* JADX INFO: renamed from: B2.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b implements ActionMode.Callback {
        @Override // android.view.ActionMode.Callback
        public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            throw null;
        }

        @Override // android.view.ActionMode.Callback
        public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            throw null;
        }

        @Override // android.view.ActionMode.Callback
        public final void onDestroyActionMode(ActionMode actionMode) {
            throw null;
        }

        @Override // android.view.ActionMode.Callback
        public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C23636b.a m469a(TextView textView) {
        return new C23636b.a(textView.getTextMetricsParams());
    }

    /* JADX INFO: renamed from: b */
    public static void m470b(TextView textView, int i10) {
        C18623c.m24750e(i10);
        int fontMetricsInt = textView.getPaint().getFontMetricsInt(null);
        if (i10 != fontMetricsInt) {
            textView.setLineSpacing(i10 - fontMetricsInt, 1.0f);
        }
    }

    /* JADX INFO: renamed from: c */
    public static ActionMode.Callback m471c(ActionMode.Callback callback) {
        if (!(callback instanceof b)) {
            return callback;
        }
        throw null;
    }
}
