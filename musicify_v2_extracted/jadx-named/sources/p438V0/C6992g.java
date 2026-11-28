package p438V0;

import android.graphics.Bitmap;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: V0.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6992g implements InterfaceC6969O {

    /* JADX INFO: renamed from: a */
    public final Bitmap f23555a;

    public C6992g(Bitmap bitmap) {
        this.f23555a = bitmap;
    }

    /* JADX INFO: renamed from: a */
    public final int m9430a() {
        Bitmap.Config config = this.f23555a.getConfig();
        C19981l.m26522d(config);
        if (config == Bitmap.Config.ALPHA_8) {
            return 1;
        }
        if (config == Bitmap.Config.RGB_565) {
            return 2;
        }
        if (config == Bitmap.Config.ARGB_4444) {
            return 0;
        }
        if (config == Bitmap.Config.RGBA_F16) {
            return 3;
        }
        return config == Bitmap.Config.HARDWARE ? 4 : 0;
    }

    /* JADX INFO: renamed from: b */
    public final void m9431b() {
        this.f23555a.prepareToDraw();
    }

    @Override // p438V0.InterfaceC6969O
    /* JADX INFO: renamed from: e */
    public final int mo9360e() {
        return this.f23555a.getHeight();
    }

    @Override // p438V0.InterfaceC6969O
    /* JADX INFO: renamed from: g */
    public final int mo9361g() {
        return this.f23555a.getWidth();
    }
}
