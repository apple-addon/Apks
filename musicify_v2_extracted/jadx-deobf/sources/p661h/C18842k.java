package p661h;

import android.os.Build;
import android.os.ext.SdkExtensions;
import android.provider.MediaStore;
import p681i.C19023c;

/* JADX INFO: renamed from: h.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18842k {

    /* JADX INFO: renamed from: a */
    public C19023c.f f60533a = C19023c.c.f60947a;

    /* JADX INFO: renamed from: b */
    public C19023c.b f60534b;

    public C18842k() {
        boolean z10 = true;
        if (Build.VERSION.SDK_INT < 33 && SdkExtensions.getExtensionVersion(30) < 2) {
            z10 = false;
        }
        if (z10) {
            MediaStore.getPickImagesMaxLimit();
        }
        this.f60534b = C19023c.b.a.f60945a;
    }
}
