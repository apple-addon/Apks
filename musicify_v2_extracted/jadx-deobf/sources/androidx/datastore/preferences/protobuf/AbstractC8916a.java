package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC8916a;
import androidx.datastore.preferences.protobuf.AbstractC8916a.a;
import java.io.IOException;
import java.util.logging.Logger;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8916a<MessageType extends AbstractC8916a<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> implements InterfaceC8907Q {
    protected int memoizedHashCode = 0;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<MessageType extends AbstractC8916a<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> implements InterfaceC8908S, Cloneable {
    }

    /* JADX INFO: renamed from: c */
    public int mo11802c() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: d */
    public int mo11803d(InterfaceC8927f0 interfaceC8927f0) {
        int iMo11802c = mo11802c();
        if (iMo11802c != -1) {
            return iMo11802c;
        }
        int iMo11781e = interfaceC8927f0.mo11781e(this);
        mo11804e(iMo11781e);
        return iMo11781e;
    }

    /* JADX INFO: renamed from: e */
    public void mo11804e(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC8907Q
    public final AbstractC8930h.f toByteString() {
        try {
            int iMo11803d = ((AbstractC8957w) this).mo11803d(null);
            AbstractC8930h.f fVar = AbstractC8930h.f31122b;
            byte[] bArr = new byte[iMo11803d];
            Logger logger = AbstractC8936k.f31171b;
            AbstractC8936k.b bVar = new AbstractC8936k.b(bArr, iMo11803d);
            ((AbstractC8957w) this).mo11752b(bVar);
            if (bVar.f31178e - bVar.f31179f == 0) {
                return new AbstractC8930h.f(bArr);
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e10) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a ByteString threw an IOException (should never happen).", e10);
        }
    }
}
