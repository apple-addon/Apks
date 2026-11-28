package p829q8;

import android.content.Context;
import com.apple.android.music.R;
import com.apple.android.music.model.CollectionItemView;
import p133G3.C1491f;

/* JADX INFO: renamed from: q8.s2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class C22630s2 extends C21972G0 {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f75123b = 0;

    /* JADX INFO: renamed from: H */
    public static String m29034H(Context context, CollectionItemView collectionItemView) {
        if (collectionItemView == null) {
            return "";
        }
        String str = collectionItemView.getTitle() + " " + collectionItemView.getSubTitle() + " ";
        int contentType = collectionItemView.getContentType();
        if (contentType != 1) {
            if (contentType != 2) {
                if (contentType == 3) {
                    StringBuilder sbM2562c = C1491f.m2562c(str);
                    sbM2562c.append(context.getString(R.string.album));
                    return sbM2562c.toString();
                }
                if (contentType == 4) {
                    StringBuilder sbM2562c2 = C1491f.m2562c(str);
                    sbM2562c2.append(context.getString(R.string.playlist));
                    return sbM2562c2.toString();
                }
                if (contentType == 9) {
                    StringBuilder sbM2562c3 = C1491f.m2562c(str);
                    sbM2562c3.append(context.getString(R.string.station));
                    return sbM2562c3.toString();
                }
                if (contentType != 14) {
                    if (contentType == 24) {
                        return context.getString(R.string.image);
                    }
                    if (contentType != 42) {
                        return "";
                    }
                }
            }
            StringBuilder sbM2562c4 = C1491f.m2562c(str);
            sbM2562c4.append(context.getString(R.string.video));
            return sbM2562c4.toString();
        }
        StringBuilder sbM2562c5 = C1491f.m2562c(str);
        sbM2562c5.append(context.getString(R.string.song));
        return sbM2562c5.toString();
    }
}
