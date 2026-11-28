package p196J4;

import android.content.res.Resources;
import p413Tf.InterfaceC6476r;

/* JADX INFO: renamed from: J4.D2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2557D2 implements InterfaceC6476r {
    @Override // p413Tf.InterfaceC6476r
    public final Object get() {
        Resources system = Resources.getSystem();
        int dimensionPixelSize = system.getDisplayMetrics().widthPixels;
        try {
            dimensionPixelSize = system.getDimensionPixelSize(system.getIdentifier("config_mediaMetadataBitmapMaxSize", "dimen", "android"));
        } catch (Resources.NotFoundException unused) {
        }
        return Integer.valueOf(dimensionPixelSize);
    }
}
