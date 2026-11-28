package androidx.glance.appwidget.action;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/glance/appwidget/action/InvisibleActionTrampolineActivity;", "Landroid/app/Activity;", "<init>", "()V", "glance-appwidget"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class InvisibleActionTrampolineActivity extends android.app.Activity {
    public InvisibleActionTrampolineActivity() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // android.app.Activity
    public final void onCreate(android.os.Bundle r1) {
            r0 = this;
            super.onCreate(r1)
            android.content.Intent r1 = r0.getIntent()
            p005a3.c.c(r0, r1)
            return
    }
}
