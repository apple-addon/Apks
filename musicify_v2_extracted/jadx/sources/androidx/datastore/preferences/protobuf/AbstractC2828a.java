package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC2828a;
import androidx.datastore.preferences.protobuf.AbstractC2828a.AbstractC0354a;
import java.io.IOException;
import java.util.logging.Logger;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2828a<MessageType extends AbstractC2828a<MessageType, BuilderType>, BuilderType extends AbstractC0354a<MessageType, BuilderType>> implements Q {
    protected int memoizedHashCode = 0;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC0354a<MessageType extends AbstractC2828a<MessageType, BuilderType>, BuilderType extends AbstractC0354a<MessageType, BuilderType>> implements S, Cloneable {
    }

    public int c() {
        throw new UnsupportedOperationException();
    }

    public int d(f0 f0Var) {
        int iC = c();
        if (iC != -1) {
            return iC;
        }
        int iE = f0Var.e(this);
        e(iE);
        return iE;
    }

    public void e(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.datastore.preferences.protobuf.Q
    public final AbstractC2835h.f toByteString() {
        try {
            int iD = ((AbstractC2849w) this).d(null);
            AbstractC2835h.f fVar = AbstractC2835h.f30667b;
            byte[] bArr = new byte[iD];
            Logger logger = AbstractC2838k.f30715b;
            AbstractC2838k.b bVar = new AbstractC2838k.b(bArr, iD);
            ((AbstractC2849w) this).b(bVar);
            if (bVar.f30722e - bVar.f30723f == 0) {
                return new AbstractC2835h.f(bArr);
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e10) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a ByteString threw an IOException (should never happen).", e10);
        }
    }
}
