package p280N6;

import com.apple.android.medialibrary.javanative.medialibrary.query.params.ContentRestrictionsNative;

/* JADX INFO: renamed from: N6.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3916d {

    /* JADX INFO: renamed from: a */
    public ContentRestrictionsNative f13312a = new ContentRestrictionsNative();

    public final void finalize() throws Throwable {
        ContentRestrictionsNative contentRestrictionsNative = this.f13312a;
        if (contentRestrictionsNative != null) {
            contentRestrictionsNative.deallocate();
            this.f13312a = null;
        }
    }
}
