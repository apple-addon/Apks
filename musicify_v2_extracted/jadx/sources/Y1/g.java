package Y1;

import com.apple.android.music.playback.model.PlaybackSource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f26601b;

    public g(String str, c cVar) {
        super(str);
        this.f26600a = str;
        if (cVar != null) {
            this.f26601b = cVar.q();
        } else {
            this.f26601b = PlaybackSource.UNKNOWN;
        }
    }

    @Override // java.lang.Throwable
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CLParsingException (");
        sb2.append(hashCode());
        sb2.append(") : ");
        sb2.append(this.f26600a + " (" + this.f26601b + " at line 0)");
        return sb2.toString();
    }
}
