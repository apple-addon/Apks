package p297O3;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import p154H3.C1887c;
import p481X3.C7642i;
import p987z3.C25739r;

/* JADX INFO: renamed from: O3.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC4332o {

    /* JADX INFO: renamed from: O3.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C4335r f14665a;

        /* JADX INFO: renamed from: b */
        public final MediaFormat f14666b;

        /* JADX INFO: renamed from: c */
        public final C25739r f14667c;

        /* JADX INFO: renamed from: d */
        public final Surface f14668d;

        /* JADX INFO: renamed from: e */
        public final MediaCrypto f14669e;

        /* JADX INFO: renamed from: f */
        public final C4331n f14670f;

        public a(C4335r c4335r, MediaFormat mediaFormat, C25739r c25739r, Surface surface, MediaCrypto mediaCrypto, C4331n c4331n) {
            this.f14665a = c4335r;
            this.f14666b = mediaFormat;
            this.f14667c = c25739r;
            this.f14668d = surface;
            this.f14669e = mediaCrypto;
            this.f14670f = c4331n;
        }
    }

    /* JADX INFO: renamed from: O3.o$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        /* JADX INFO: renamed from: a */
        InterfaceC4332o mo6575a(a aVar) throws IOException;
    }

    /* JADX INFO: renamed from: a */
    void mo6559a(int i10, C1887c c1887c, long j10, int i11);

    /* JADX INFO: renamed from: b */
    void mo6560b(Bundle bundle);

    /* JADX INFO: renamed from: c */
    void mo6561c(int i10, int i11, long j10, int i12);

    /* JADX INFO: renamed from: d */
    default void mo6583d(RunnableC4337t runnableC4337t) {
        runnableC4337t.run();
    }

    /* JADX INFO: renamed from: e */
    default boolean mo6584e(AbstractC4338u.b bVar) {
        return false;
    }

    /* JADX INFO: renamed from: f */
    MediaFormat mo6562f();

    void flush();

    /* JADX INFO: renamed from: g */
    void mo6563g();

    /* JADX INFO: renamed from: h */
    ByteBuffer mo6564h(int i10);

    /* JADX INFO: renamed from: i */
    void mo6565i(Surface surface);

    /* JADX INFO: renamed from: j */
    void mo6566j(int i10);

    /* JADX INFO: renamed from: k */
    void mo6567k(int i10, long j10);

    /* JADX INFO: renamed from: l */
    int mo6568l();

    /* JADX INFO: renamed from: m */
    int mo6569m(MediaCodec.BufferInfo bufferInfo);

    /* JADX INFO: renamed from: n */
    ByteBuffer mo6570n(int i10);

    /* JADX INFO: renamed from: o */
    void mo6571o(ArrayList arrayList);

    /* JADX INFO: renamed from: p */
    void mo6572p(ArrayList arrayList);

    /* JADX INFO: renamed from: q */
    void mo6573q(C7642i.e eVar, Handler handler);

    void release();

    void setVideoScalingMode(int i10);
}
