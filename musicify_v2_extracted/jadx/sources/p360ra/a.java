package p360ra;

import F9.k;
import com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf;
import com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf;
import com.apple.android.music.remoteclient.generated.RepeatModeProtobuf;
import com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public PlaybackStateProtobuf f74894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f74895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RepeatModeProtobuf f74896c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ShuffleModeProtobuf f74897d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public QueueEndActionProtobuf f74898e;

    public a() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f74894a == aVar.f74894a && Double.compare(this.f74895b, aVar.f74895b) == 0 && this.f74896c == aVar.f74896c && this.f74897d == aVar.f74897d && this.f74898e == aVar.f74898e;
    }

    public final int hashCode() {
        return this.f74898e.hashCode() + ((this.f74897d.hashCode() + ((this.f74896c.hashCode() + ((Double.hashCode(this.f74895b) + (this.f74894a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        PlaybackStateProtobuf playbackStateProtobuf = this.f74894a;
        double d10 = this.f74895b;
        String strName = this.f74896c.name();
        String strName2 = this.f74897d.name();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(playbackStateProtobuf);
        sb2.append(" rate:");
        sb2.append(d10);
        sb2.append(" repeat:");
        return k.c(sb2, strName, " shuffle:", strName2);
    }

    public a(int i10) {
        PlaybackStateProtobuf state = PlaybackStateProtobuf.PlaybackStateProtobuf_Unknown;
        RepeatModeProtobuf repeatMode = RepeatModeProtobuf.RepeatModeProtobuf_Unknown;
        ShuffleModeProtobuf shuffleMode = ShuffleModeProtobuf.ShuffleModeProtobuf_Unknown;
        QueueEndActionProtobuf autoPlayMode = QueueEndActionProtobuf.None;
        l.g(state, "state");
        l.g(repeatMode, "repeatMode");
        l.g(shuffleMode, "shuffleMode");
        l.g(autoPlayMode, "autoPlayMode");
        this.f74894a = state;
        this.f74895b = 0.0d;
        this.f74896c = repeatMode;
        this.f74897d = shuffleMode;
        this.f74898e = autoPlayMode;
    }
}
