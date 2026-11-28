package V0;

import android.graphics.Bitmap;

/* JADX INFO: renamed from: V0.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2541g implements O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bitmap f23254a;

    public C2541g(Bitmap bitmap) {
        this.f23254a = bitmap;
    }

    public final int a() {
        Bitmap.Config config = this.f23254a.getConfig();
        kotlin.jvm.internal.l.d(config);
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

    public final void b() {
        this.f23254a.prepareToDraw();
    }

    @Override // V0.O
    public final int e() {
        return this.f23254a.getHeight();
    }

    @Override // V0.O
    public final int g() {
        return this.f23254a.getWidth();
    }
}
