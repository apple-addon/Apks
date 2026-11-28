package Z5;

import android.content.Context;
import android.graphics.Bitmap;
import java.io.File;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q extends kotlin.jvm.internal.n implements p308oi.a<File> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f28184a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(Context context) {
        super(0);
        this.f28184a = context;
    }

    @Override // p308oi.a
    public final File invoke() {
        Bitmap.Config[] configArr = p276n6.g.f65741a;
        File cacheDir = this.f28184a.getCacheDir();
        if (cacheDir == null) {
            throw new IllegalStateException("cacheDir == null");
        }
        cacheDir.mkdirs();
        return cacheDir;
    }
}
