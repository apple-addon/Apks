package p089e;

import android.content.res.Resources;
import kotlin.jvm.internal.n;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D extends n implements l<Resources, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final D f56981a = new D(1);

    @Override // p308oi.l
    public final Boolean invoke(Resources resources) {
        Resources resources2 = resources;
        kotlin.jvm.internal.l.g(resources2, "resources");
        return Boolean.valueOf((resources2.getConfiguration().uiMode & 48) == 32);
    }
}
