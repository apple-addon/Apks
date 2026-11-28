package p365rf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final rf.y.a f75130a = null;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.util.Comparator<android.view.View> {
        @Override // java.util.Comparator
        public final int compare(android.view.View r1, android.view.View r2) {
                r0 = this;
                android.view.View r1 = (android.view.View) r1
                android.view.View r2 = (android.view.View) r2
                int r0 = r1.getTop()
                int r1 = r2.getTop()
                int r0 = r0 - r1
                return r0
        }
    }

    static {
            rf.y$a r0 = new rf.y$a
            r0.<init>()
            p365rf.y.f75130a = r0
            return
    }

    public static androidx.appcompat.widget.ActionMenuView a(androidx.appcompat.widget.Toolbar r3) {
            r0 = 0
        L1:
            int r1 = r3.getChildCount()
            if (r0 >= r1) goto L15
            android.view.View r1 = r3.getChildAt(r0)
            boolean r2 = r1 instanceof androidx.appcompat.widget.ActionMenuView
            if (r2 == 0) goto L12
            androidx.appcompat.widget.ActionMenuView r1 = (androidx.appcompat.widget.ActionMenuView) r1
            return r1
        L12:
            int r0 = r0 + 1
            goto L1
        L15:
            r3 = 0
            return r3
    }

    public static android.widget.ImageButton b(androidx.appcompat.widget.Toolbar r5) {
            android.graphics.drawable.Drawable r0 = r5.getNavigationIcon()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            r2 = 0
        L9:
            int r3 = r5.getChildCount()
            if (r2 >= r3) goto L23
            android.view.View r3 = r5.getChildAt(r2)
            boolean r4 = r3 instanceof android.widget.ImageButton
            if (r4 == 0) goto L20
            android.widget.ImageButton r3 = (android.widget.ImageButton) r3
            android.graphics.drawable.Drawable r4 = r3.getDrawable()
            if (r4 != r0) goto L20
            return r3
        L20:
            int r2 = r2 + 1
            goto L9
        L23:
            return r1
    }

    public static java.util.ArrayList c(com.google.android.material.appbar.MaterialToolbar r4, java.lang.CharSequence r5) {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
        L6:
            int r2 = r4.getChildCount()
            if (r1 >= r2) goto L26
            android.view.View r2 = r4.getChildAt(r1)
            boolean r3 = r2 instanceof android.widget.TextView
            if (r3 == 0) goto L23
            android.widget.TextView r2 = (android.widget.TextView) r2
            java.lang.CharSequence r3 = r2.getText()
            boolean r3 = android.text.TextUtils.equals(r3, r5)
            if (r3 == 0) goto L23
            r0.add(r2)
        L23:
            int r1 = r1 + 1
            goto L6
        L26:
            return r0
    }
}
