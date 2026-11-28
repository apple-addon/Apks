package p992z8;

import com.apple.android.music.playback.player.MediaPlayerContext;
import com.apple.android.music.playback.player.MediaPlayerContextFactory;
import p712ja.C19465u0;

/* JADX INFO: renamed from: z8.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C25756b extends C25759e {

    /* JADX INFO: renamed from: d */
    public final String[] f89208d;

    /* JADX INFO: renamed from: e */
    public final String[] f89209e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25756b() {
        super(true, true, 5.0d);
        boolean z10 = true;
        this.f89208d = C25757c.f89212c;
        MediaPlayerContext mediaPlayerContextCreatePlayerContext = MediaPlayerContextFactory.createPlayerContext();
        C19465u0.f62547a.getClass();
        boolean zBooleanValue = ((Boolean) C19465u0.m25828j().m25679d(C19465u0.f62548b, Boolean.FALSE)).booleanValue();
        String strM25827i = C19465u0.m25827i();
        int iHashCode = strM25827i.hashCode();
        if (iHashCode == -2060034152 ? !strM25827i.equals("HIGH_RES_LOSSLESS") : iHashCode == -1136849092 ? !strM25827i.equals("LOSSLESS") : !(iHashCode == -252246206 && strM25827i.equals("HIGH_QUALITY"))) {
            z10 = false;
        }
        mediaPlayerContextCreatePlayerContext.isHlsStreamingEnabled();
        this.f89209e = (zBooleanValue || z10) ? C25757c.f89210a : C25757c.f89211b;
    }
}
