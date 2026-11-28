package p330q;

import android.content.Context;
import android.content.ContextWrapper;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class U extends ContextWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f68780a = null;

    public static void a(Context context) {
        if ((context instanceof U) || (context.getResources() instanceof W)) {
            return;
        }
        context.getResources();
        int i10 = c0.f68808a;
    }
}
