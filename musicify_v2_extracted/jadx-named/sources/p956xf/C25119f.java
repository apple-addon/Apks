package p956xf;

import android.content.res.Configuration;
import android.graphics.Typeface;
import android.os.Build;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import p035Bd.C0354c;

/* JADX INFO: renamed from: xf.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25119f {
    /* JADX INFO: renamed from: a */
    public static Typeface m31244a(Configuration configuration, Typeface typeface) {
        if (Build.VERSION.SDK_INT < 31 || configuration.fontWeightAdjustment == Integer.MAX_VALUE || configuration.fontWeightAdjustment == 0 || typeface == null) {
            return null;
        }
        return Typeface.create(typeface, C0354c.m562f(configuration.fontWeightAdjustment + typeface.getWeight(), 1, ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE), typeface.isItalic());
    }
}
