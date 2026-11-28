package p152h;

import android.os.Build;
import android.os.ext.SdkExtensions;
import android.provider.MediaStore;
import p171i.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l {
    public static k a() {
        c.d dVar = c.d.f59386a;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33 || SdkExtensions.getExtensionVersion(30) >= 2) {
            MediaStore.getPickImagesMaxLimit();
        }
        c.b.a defaultTab = c.b.a.f59383a;
        kotlin.jvm.internal.l.g(defaultTab, "defaultTab");
        if (i10 >= 33 || SdkExtensions.getExtensionVersion(30) >= 2) {
            MediaStore.getPickImagesMaxLimit();
        }
        k kVar = new k();
        kVar.f58973a = dVar;
        kVar.f58974b = defaultTab;
        return kVar;
    }
}
