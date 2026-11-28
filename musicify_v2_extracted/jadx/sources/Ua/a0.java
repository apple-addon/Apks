package Ua;

import android.graphics.Bitmap;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a0 implements p506z0.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f22411a;

    public a0(InterfaceC7000t0 interfaceC7000t0) {
        this.f22411a = interfaceC7000t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p506z0.Q
    public final void dispose() {
        Bitmap bitmap = (Bitmap) this.f22411a.getValue();
        if (bitmap != null) {
            bitmap.recycle();
        }
    }
}
