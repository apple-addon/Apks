package p117f6;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import p178i6.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements d<Integer, Uri> {
    @Override // p117f6.d
    public final Uri a(Integer num, k kVar) {
        Context context = kVar.f59636a;
        int iIntValue = num.intValue();
        try {
            if (context.getResources().getResourceEntryName(iIntValue) == null) {
                return null;
            }
            return Uri.parse("android.resource://" + context.getPackageName() + '/' + iIntValue);
        } catch (Resources.NotFoundException unused) {
            return null;
        }
    }
}
