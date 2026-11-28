package p052c6;

import Z5.f;
import Z5.q;
import Z5.t;
import java.nio.ByteBuffer;
import kotlin.coroutines.Continuation;
import p178i6.k;
import wk.C6716f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ByteBuffer f36568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f36569b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements h.a<ByteBuffer> {
        @Override // c6.h.a
        public final h a(Object obj, k kVar) {
            return new c((ByteBuffer) obj, kVar);
        }
    }

    public c(ByteBuffer byteBuffer, k kVar) {
        this.f36568a = byteBuffer;
        this.f36569b = kVar;
    }

    @Override // p052c6.h
    public final Object a(Continuation<? super g> continuation) {
        ByteBuffer byteBuffer = this.f36568a;
        try {
            C6716f c6716f = new C6716f();
            c6716f.write(byteBuffer);
            return new m(new t(c6716f, new q(this.f36569b.f59636a), null), null, f.MEMORY);
        } finally {
            byteBuffer.position(0);
        }
    }
}
