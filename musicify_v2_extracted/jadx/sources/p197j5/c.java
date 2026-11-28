package p197j5;

import androidx.room.w;
import com.apple.android.music.playback.BR;
import p150gi.e;
import p308oi.l;
import p423ue.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.room.util.DBUtil__DBUtil_androidKt", f = "DBUtil.android.kt", l = {BR.isPlaylist, BR.isPreviewPlaying, BR.isPreviewPlaying}, m = "performSuspending")
public final class c<R> extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public w f60176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l f60177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f60178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f60179d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f60180e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f60181f;

    public c() {
        throw null;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f60180e = obj;
        this.f60181f |= Integer.MIN_VALUE;
        return a.k(null, this, null, false, false);
    }
}
