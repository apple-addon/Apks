package p390Sc;

import com.bumptech.glide.load.data.InterfaceC16286e;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: Sc.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6192a implements InterfaceC16286e<ByteBuffer> {

    /* JADX INFO: renamed from: a */
    public final ByteBuffer f20883a;

    /* JADX INFO: renamed from: Sc.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements InterfaceC16286e.a<ByteBuffer> {
        @Override // com.bumptech.glide.load.data.InterfaceC16286e.a
        /* JADX INFO: renamed from: a */
        public final Class<ByteBuffer> mo8460a() {
            return ByteBuffer.class;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16286e.a
        /* JADX INFO: renamed from: b */
        public final InterfaceC16286e<ByteBuffer> mo8461b(ByteBuffer byteBuffer) {
            return new C6192a(byteBuffer);
        }
    }

    public C6192a(ByteBuffer byteBuffer) {
        this.f20883a = byteBuffer;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC16286e
    /* JADX INFO: renamed from: a */
    public final ByteBuffer mo8458a() throws IOException {
        ByteBuffer byteBuffer = this.f20883a;
        byteBuffer.position(0);
        return byteBuffer;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC16286e
    /* JADX INFO: renamed from: b */
    public final void mo8459b() {
    }
}
