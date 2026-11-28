package A6;

import com.apple.android.medialibrary.results.SVMediaError;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SVMediaError f328a;

    public b(String str, SVMediaError sVMediaError) {
        super(str);
        this.f328a = sVMediaError;
    }

    public b(String str) {
        super(str);
        this.f328a = new SVMediaError();
    }
}
