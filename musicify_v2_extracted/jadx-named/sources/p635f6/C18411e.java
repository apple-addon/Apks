package p635f6;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import p688i6.C19106k;

/* JADX INFO: renamed from: f6.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18411e implements InterfaceC18410d<Integer, Uri> {
    @Override // p635f6.InterfaceC18410d
    /* JADX INFO: renamed from: a */
    public final Uri mo24569a(Integer num, C19106k c19106k) {
        Context context = c19106k.f61203a;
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
