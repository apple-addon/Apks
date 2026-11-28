package p321P6;

import com.apple.android.medialibrary.results.AbstractC10525l;

/* JADX INFO: renamed from: P6.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4583a {

    /* JADX INFO: renamed from: a */
    public AbstractC10525l f15500a;

    public final void finalize() throws Throwable {
        AbstractC10525l abstractC10525l = this.f15500a;
        if (abstractC10525l != null) {
            abstractC10525l.release();
            this.f15500a = null;
        }
        super.finalize();
    }
}
