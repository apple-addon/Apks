package F5;

import androidx.window.extensions.WindowExtensionsProvider;
import kotlin.jvm.internal.G;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f3888a = new f();

    static {
        G.f62970a.b(f.class).i();
    }

    public static int a() {
        try {
            return WindowExtensionsProvider.getWindowExtensions().getVendorApiLevel();
        } catch (NoClassDefFoundError unused) {
            int i10 = c.f3881a;
            i iVar = i.STRICT;
            return 0;
        } catch (NullPointerException unused2) {
            int i11 = c.f3881a;
            i iVar2 = i.STRICT;
            return 0;
        } catch (UnsupportedOperationException unused3) {
            int i12 = c.f3881a;
            i iVar3 = i.STRICT;
            return 0;
        }
    }
}
