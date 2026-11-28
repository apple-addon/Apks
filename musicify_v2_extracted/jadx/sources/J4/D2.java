package J4;

import android.content.res.Resources;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class D2 implements Tf.r {
    @Override // Tf.r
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
