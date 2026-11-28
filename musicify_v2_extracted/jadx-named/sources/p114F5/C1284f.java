package p114F5;

import androidx.window.extensions.WindowExtensionsProvider;
import kotlin.jvm.internal.C19965G;

/* JADX INFO: renamed from: F5.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1284f {

    /* JADX INFO: renamed from: a */
    public static final C1284f f3901a = new C1284f();

    static {
        C19965G.f64588a.mo26494b(C1284f.class).mo26515i();
    }

    /* JADX INFO: renamed from: a */
    public static int m2243a() {
        try {
            return WindowExtensionsProvider.getWindowExtensions().getVendorApiLevel();
        } catch (NoClassDefFoundError unused) {
            int i10 = C1281c.f3894a;
            EnumC1287i enumC1287i = EnumC1287i.STRICT;
            return 0;
        } catch (NullPointerException unused2) {
            int i11 = C1281c.f3894a;
            EnumC1287i enumC1287i2 = EnumC1287i.STRICT;
            return 0;
        } catch (UnsupportedOperationException unused3) {
            int i12 = C1281c.f3894a;
            EnumC1287i enumC1287i3 = EnumC1287i.STRICT;
            return 0;
        }
    }
}
