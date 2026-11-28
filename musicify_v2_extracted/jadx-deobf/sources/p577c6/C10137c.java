package p577c6;

import java.nio.ByteBuffer;
import kotlin.coroutines.Continuation;
import p523Z5.C8230q;
import p523Z5.C8233t;
import p523Z5.EnumC8219f;
import p688i6.C19106k;
import p939wk.C24742f;

/* JADX INFO: renamed from: c6.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10137c implements InterfaceC10142h {

    /* JADX INFO: renamed from: a */
    public final ByteBuffer f37136a;

    /* JADX INFO: renamed from: b */
    public final C19106k f37137b;

    /* JADX INFO: renamed from: c6.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC10142h.a<ByteBuffer> {
        @Override // p577c6.InterfaceC10142h.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC10142h mo14673a(Object obj, C19106k c19106k) {
            return new C10137c((ByteBuffer) obj, c19106k);
        }
    }

    public C10137c(ByteBuffer byteBuffer, C19106k c19106k) {
        this.f37136a = byteBuffer;
        this.f37137b = c19106k;
    }

    @Override // p577c6.InterfaceC10142h
    /* JADX INFO: renamed from: a */
    public final Object mo14672a(Continuation<? super AbstractC10141g> continuation) {
        ByteBuffer byteBuffer = this.f37136a;
        try {
            C24742f c24742f = new C24742f();
            c24742f.write(byteBuffer);
            return new C10147m(new C8233t(c24742f, new C8230q(this.f37137b.f61203a), null), null, EnumC8219f.MEMORY);
        } finally {
            byteBuffer.position(0);
        }
    }
}
