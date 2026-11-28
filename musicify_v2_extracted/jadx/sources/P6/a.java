package P6;

import com.apple.android.medialibrary.results.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f15311a;

    public final void finalize() throws Throwable {
        l lVar = this.f15311a;
        if (lVar != null) {
            lVar.release();
            this.f15311a = null;
        }
        super.finalize();
    }
}
