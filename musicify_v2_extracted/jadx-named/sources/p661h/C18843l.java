package p661h;

import android.os.Build;
import android.os.ext.SdkExtensions;
import android.provider.MediaStore;
import kotlin.jvm.internal.C19981l;
import p681i.C19023c;

/* JADX INFO: renamed from: h.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18843l {
    /* JADX INFO: renamed from: a */
    public static C18842k m25087a() {
        C19023c.d dVar = C19023c.d.f60948a;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33 || SdkExtensions.getExtensionVersion(30) >= 2) {
            MediaStore.getPickImagesMaxLimit();
        }
        C19023c.b.a defaultTab = C19023c.b.a.f60945a;
        C19981l.m26525g(defaultTab, "defaultTab");
        if (i10 >= 33 || SdkExtensions.getExtensionVersion(30) >= 2) {
            MediaStore.getPickImagesMaxLimit();
        }
        C18842k c18842k = new C18842k();
        c18842k.f60533a = dVar;
        c18842k.f60534b = defaultTab;
        return c18842k;
    }
}
