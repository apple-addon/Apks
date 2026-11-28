package p152h;

import android.os.Build;
import android.os.ext.SdkExtensions;
import android.provider.MediaStore;
import p171i.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c.f f58973a = c.C0702c.f59385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c.b f58974b;

    public k() {
        boolean z10 = true;
        if (Build.VERSION.SDK_INT < 33 && SdkExtensions.getExtensionVersion(30) < 2) {
            z10 = false;
        }
        if (z10) {
            MediaStore.getPickImagesMaxLimit();
        }
        this.f58974b = c.b.a.f59383a;
    }
}
