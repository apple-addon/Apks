package p943x2;

import android.view.VelocityTracker;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: x2.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24903y {

    /* JADX INFO: renamed from: a */
    public static final Map<VelocityTracker, C24904z> f84741a = Collections.synchronizedMap(new WeakHashMap());

    /* JADX INFO: renamed from: x2.y$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static float m31052a(VelocityTracker velocityTracker, int i10) {
            return velocityTracker.getAxisVelocity(i10);
        }
    }
}
