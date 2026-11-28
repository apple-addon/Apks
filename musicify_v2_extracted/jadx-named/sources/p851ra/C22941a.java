package p851ra;

import com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf;
import com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf;
import com.apple.android.music.remoteclient.generated.RepeatModeProtobuf;
import com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf;
import kotlin.jvm.internal.C19981l;
import p118F9.C1365k;

/* JADX INFO: renamed from: ra.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C22941a {

    /* JADX INFO: renamed from: a */
    public PlaybackStateProtobuf f76616a;

    /* JADX INFO: renamed from: b */
    public double f76617b;

    /* JADX INFO: renamed from: c */
    public RepeatModeProtobuf f76618c;

    /* JADX INFO: renamed from: d */
    public ShuffleModeProtobuf f76619d;

    /* JADX INFO: renamed from: e */
    public QueueEndActionProtobuf f76620e;

    public C22941a() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22941a)) {
            return false;
        }
        C22941a c22941a = (C22941a) obj;
        return this.f76616a == c22941a.f76616a && Double.compare(this.f76617b, c22941a.f76617b) == 0 && this.f76618c == c22941a.f76618c && this.f76619d == c22941a.f76619d && this.f76620e == c22941a.f76620e;
    }

    public final int hashCode() {
        return this.f76620e.hashCode() + ((this.f76619d.hashCode() + ((this.f76618c.hashCode() + ((Double.hashCode(this.f76617b) + (this.f76616a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        PlaybackStateProtobuf playbackStateProtobuf = this.f76616a;
        double d10 = this.f76617b;
        String strName = this.f76618c.name();
        String strName2 = this.f76619d.name();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(playbackStateProtobuf);
        sb2.append(" rate:");
        sb2.append(d10);
        sb2.append(" repeat:");
        return C1365k.m2299c(sb2, strName, " shuffle:", strName2);
    }

    public C22941a(int i10) {
        PlaybackStateProtobuf state = PlaybackStateProtobuf.PlaybackStateProtobuf_Unknown;
        RepeatModeProtobuf repeatMode = RepeatModeProtobuf.RepeatModeProtobuf_Unknown;
        ShuffleModeProtobuf shuffleMode = ShuffleModeProtobuf.ShuffleModeProtobuf_Unknown;
        QueueEndActionProtobuf autoPlayMode = QueueEndActionProtobuf.None;
        C19981l.m26525g(state, "state");
        C19981l.m26525g(repeatMode, "repeatMode");
        C19981l.m26525g(shuffleMode, "shuffleMode");
        C19981l.m26525g(autoPlayMode, "autoPlayMode");
        this.f76616a = state;
        this.f76617b = 0.0d;
        this.f76618c = repeatMode;
        this.f76619d = shuffleMode;
        this.f76620e = autoPlayMode;
    }
}
