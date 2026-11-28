package p110f;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.jvm.internal.n;
import p308oi.l;
import p506z0.D;
import p506z0.J;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final J f57458a = new J(a.f57459a);

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends n implements l<D, Activity> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f57459a = new a(1);

        @Override // p308oi.l
        public final Activity invoke(D d10) {
            Context baseContext = (Context) d10.n(AndroidCompositionLocals_androidKt.f29972b);
            while (baseContext instanceof ContextWrapper) {
                if (baseContext instanceof Activity) {
                    return (Activity) baseContext;
                }
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
            }
            baseContext = null;
            return (Activity) baseContext;
        }
    }
}
