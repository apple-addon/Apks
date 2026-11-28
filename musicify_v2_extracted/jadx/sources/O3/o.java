package O3;

import X3.C2715i;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface o {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final r f14480a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final MediaFormat f14481b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p509z3.r f14482c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Surface f14483d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final MediaCrypto f14484e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final n f14485f;

        public a(r rVar, MediaFormat mediaFormat, p509z3.r rVar2, Surface surface, MediaCrypto mediaCrypto, n nVar) {
            this.f14480a = rVar;
            this.f14481b = mediaFormat;
            this.f14482c = rVar2;
            this.f14483d = surface;
            this.f14484e = mediaCrypto;
            this.f14485f = nVar;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        o a(a aVar) throws IOException;
    }

    void a(int i10, H3.c cVar, long j10, int i11);

    void b(Bundle bundle);

    void c(int i10, int i11, long j10, int i12);

    default void d(t tVar) {
        tVar.run();
    }

    default boolean e(u.b bVar) {
        return false;
    }

    MediaFormat f();

    void flush();

    void g();

    ByteBuffer h(int i10);

    void i(Surface surface);

    void j(int i10);

    void k(int i10, long j10);

    int l();

    int m(MediaCodec.BufferInfo bufferInfo);

    ByteBuffer n(int i10);

    void o(ArrayList arrayList);

    void p(ArrayList arrayList);

    void q(C2715i.e eVar, Handler handler);

    void release();

    void setVideoScalingMode(int i10);
}
