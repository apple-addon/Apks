package p429Ua;

import android.graphics.Bitmap;
import p984z0.InterfaceC25546Q;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Ua.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6702a0 implements InterfaceC25546Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC25623t0 f22699a;

    public C6702a0(InterfaceC25623t0 interfaceC25623t0) {
        this.f22699a = interfaceC25623t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p984z0.InterfaceC25546Q
    public final void dispose() {
        Bitmap bitmap = (Bitmap) this.f22699a.getValue();
        if (bitmap != null) {
            bitmap.recycle();
        }
    }
}
