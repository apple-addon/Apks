package N6;

import com.apple.android.medialibrary.javanative.medialibrary.query.params.ContentRestrictionsNative;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ContentRestrictionsNative f13147a = new ContentRestrictionsNative();

    public final void finalize() throws Throwable {
        ContentRestrictionsNative contentRestrictionsNative = this.f13147a;
        if (contentRestrictionsNative != null) {
            contentRestrictionsNative.deallocate();
            this.f13147a = null;
        }
    }
}
