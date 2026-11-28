package p006A6;

import com.apple.android.medialibrary.results.SVMediaError;

/* JADX INFO: renamed from: A6.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0076b extends Exception {

    /* JADX INFO: renamed from: a */
    public final SVMediaError f291a;

    public C0076b(String str, SVMediaError sVMediaError) {
        super(str);
        this.f291a = sVMediaError;
    }

    public C0076b(String str) {
        super(str);
        this.f291a = new SVMediaError();
    }
}
