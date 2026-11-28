package p499Y1;

import com.apple.android.music.playback.model.PlaybackSource;

/* JADX INFO: renamed from: Y1.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7894g extends Exception {

    /* JADX INFO: renamed from: a */
    public final String f26958a;

    /* JADX INFO: renamed from: b */
    public final String f26959b;

    public C7894g(String str, C7890c c7890c) {
        super(str);
        this.f26958a = str;
        if (c7890c != null) {
            this.f26959b = c7890c.m10363q();
        } else {
            this.f26959b = PlaybackSource.UNKNOWN;
        }
    }

    @Override // java.lang.Throwable
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CLParsingException (");
        sb2.append(hashCode());
        sb2.append(") : ");
        sb2.append(this.f26958a + " (" + this.f26959b + " at line 0)");
        return sb2.toString();
    }
}
