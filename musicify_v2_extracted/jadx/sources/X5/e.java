package X5;

import android.content.Context;
import android.graphics.Bitmap;
import java.io.File;
import wk.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends kotlin.jvm.internal.n implements p308oi.a<p008a6.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g.a f25801a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g.a aVar) {
        super(0);
        this.f25801a = aVar;
    }

    @Override // p308oi.a
    public final p008a6.a invoke() {
        p008a6.f fVarA;
        p276n6.k kVar = p276n6.k.f65754a;
        Context context = this.f25801a.f25803a;
        synchronized (kVar) {
            try {
                fVarA = p276n6.k.f65755b;
                if (fVarA == null) {
                    p008a6.a.C0330a c0330a = new p008a6.a.C0330a();
                    Bitmap.Config[] configArr = p276n6.g.f65741a;
                    File cacheDir = context.getCacheDir();
                    if (cacheDir == null) {
                        throw new IllegalStateException("cacheDir == null");
                    }
                    cacheDir.mkdirs();
                    File fileK = li.d.k(cacheDir);
                    String str = z.f82455b;
                    c0330a.f28774a = z.a.b(fileK);
                    fVarA = c0330a.a();
                    p276n6.k.f65755b = fVarA;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return fVarA;
    }
}
