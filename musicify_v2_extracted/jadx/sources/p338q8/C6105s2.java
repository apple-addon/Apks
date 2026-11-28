package p338q8;

import G3.f;
import android.content.Context;
import com.apple.android.music.R;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.s2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class C6105s2 extends G0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f73415b = 0;

    public static String H(Context context, CollectionItemView collectionItemView) {
        if (collectionItemView == null) {
            return "";
        }
        String str = collectionItemView.getTitle() + " " + collectionItemView.getSubTitle() + " ";
        int contentType = collectionItemView.getContentType();
        if (contentType != 1) {
            if (contentType != 2) {
                if (contentType == 3) {
                    StringBuilder sbC = f.c(str);
                    sbC.append(context.getString(R.string.album));
                    return sbC.toString();
                }
                if (contentType == 4) {
                    StringBuilder sbC2 = f.c(str);
                    sbC2.append(context.getString(R.string.playlist));
                    return sbC2.toString();
                }
                if (contentType == 9) {
                    StringBuilder sbC3 = f.c(str);
                    sbC3.append(context.getString(R.string.station));
                    return sbC3.toString();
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
            StringBuilder sbC4 = f.c(str);
            sbC4.append(context.getString(R.string.video));
            return sbC4.toString();
        }
        StringBuilder sbC5 = f.c(str);
        sbC5.append(context.getString(R.string.song));
        return sbC5.toString();
    }
}
