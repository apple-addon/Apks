package androidx.preference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class UnPressableLinearLayout extends android.widget.LinearLayout {
    public UnPressableLinearLayout(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public UnPressableLinearLayout(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSetPressed(boolean r1) {
            r0 = this;
            return
    }
}
