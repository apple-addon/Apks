package p514z8;

import com.apple.android.music.playback.player.MediaPlayerContext;
import com.apple.android.music.playback.player.MediaPlayerContextFactory;
import p202ja.C5143u0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String[] f87262d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f87263e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b() {
        super(true, true, 5.0d);
        boolean z10 = true;
        this.f87262d = c.f87266c;
        MediaPlayerContext mediaPlayerContextCreatePlayerContext = MediaPlayerContextFactory.createPlayerContext();
        C5143u0.f60961a.getClass();
        boolean zBooleanValue = ((Boolean) C5143u0.j().d(C5143u0.f60962b, Boolean.FALSE)).booleanValue();
        String strI = C5143u0.i();
        int iHashCode = strI.hashCode();
        if (iHashCode == -2060034152 ? !strI.equals("HIGH_RES_LOSSLESS") : iHashCode == -1136849092 ? !strI.equals("LOSSLESS") : !(iHashCode == -252246206 && strI.equals("HIGH_QUALITY"))) {
            z10 = false;
        }
        mediaPlayerContextCreatePlayerContext.isHlsStreamingEnabled();
        this.f87263e = (zBooleanValue || z10) ? c.f87264a : c.f87265b;
    }
}
