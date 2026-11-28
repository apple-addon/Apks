package H3;

import android.media.MediaCodec;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f6054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f6055b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6056c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f6057d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f6058e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6059f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6060g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6061h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MediaCodec.CryptoInfo f6062i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f6063j;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MediaCodec.CryptoInfo f6064a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final MediaCodec.CryptoInfo.Pattern f6065b = new MediaCodec.CryptoInfo.Pattern(0, 0);

        public a(MediaCodec.CryptoInfo cryptoInfo) {
            this.f6064a = cryptoInfo;
        }
    }

    public c() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.f6062i = cryptoInfo;
        this.f6063j = new a(cryptoInfo);
    }
}
