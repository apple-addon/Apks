package androidx.databinding;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public e() {
            r0 = this;
            r0.<init>()
            return
    }

    public java.util.List<androidx.databinding.e> collectDependencies() {
            r0 = this;
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            return r0
    }

    public abstract java.lang.String convertBrIdToString(int r1);

    public abstract androidx.databinding.ViewDataBinding getDataBinder(androidx.databinding.f r1, android.view.View r2, int r3);

    public abstract androidx.databinding.ViewDataBinding getDataBinder(androidx.databinding.f r1, android.view.View[] r2, int r3);

    public abstract int getLayoutId(java.lang.String r1);
}
