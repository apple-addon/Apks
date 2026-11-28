package p523Z5;

import android.content.Context;
import android.graphics.Bitmap;
import java.io.File;
import kotlin.jvm.internal.AbstractC19983n;
import p775n6.C20758g;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: Z5.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8231r extends AbstractC19983n implements InterfaceC21222a<File> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f28583a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8231r(Context context) {
        super(0);
        this.f28583a = context;
    }

    @Override // p803oi.InterfaceC21222a
    public final File invoke() {
        Bitmap.Config[] configArr = C20758g.f67397a;
        File cacheDir = this.f28583a.getCacheDir();
        if (cacheDir == null) {
            throw new IllegalStateException("cacheDir == null");
        }
        cacheDir.mkdirs();
        return cacheDir;
    }
}
