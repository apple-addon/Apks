package p371Re;

import android.content.Context;
import android.content.res.Resources;
import com.apple.android.music.R;

/* JADX INFO: renamed from: Re.M0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5174M0 {
    /* JADX INFO: renamed from: a */
    public static String m7516a(Context context) {
        try {
            return context.getResources().getResourcePackageName(R.string.common_google_play_services_unknown_issue);
        } catch (Resources.NotFoundException unused) {
            return context.getPackageName();
        }
    }
}
