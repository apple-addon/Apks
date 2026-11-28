package p154H3;

import android.media.MediaCodec;

/* JADX INFO: renamed from: H3.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1887c {

    /* JADX INFO: renamed from: a */
    public byte[] f6104a;

    /* JADX INFO: renamed from: b */
    public byte[] f6105b;

    /* JADX INFO: renamed from: c */
    public int f6106c;

    /* JADX INFO: renamed from: d */
    public int[] f6107d;

    /* JADX INFO: renamed from: e */
    public int[] f6108e;

    /* JADX INFO: renamed from: f */
    public int f6109f;

    /* JADX INFO: renamed from: g */
    public int f6110g;

    /* JADX INFO: renamed from: h */
    public int f6111h;

    /* JADX INFO: renamed from: i */
    public final MediaCodec.CryptoInfo f6112i;

    /* JADX INFO: renamed from: j */
    public final a f6113j;

    /* JADX INFO: renamed from: H3.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final MediaCodec.CryptoInfo f6114a;

        /* JADX INFO: renamed from: b */
        public final MediaCodec.CryptoInfo.Pattern f6115b = new MediaCodec.CryptoInfo.Pattern(0, 0);

        public a(MediaCodec.CryptoInfo cryptoInfo) {
            this.f6114a = cryptoInfo;
        }
    }

    public C1887c() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.f6112i = cryptoInfo;
        this.f6113j = new a(cryptoInfo);
    }
}
