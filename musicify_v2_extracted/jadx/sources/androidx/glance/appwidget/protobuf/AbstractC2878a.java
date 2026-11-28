package androidx.glance.appwidget.protobuf;

import androidx.glance.appwidget.protobuf.AbstractC2878a;
import androidx.glance.appwidget.protobuf.AbstractC2878a.AbstractC0360a;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2878a<MessageType extends AbstractC2878a<MessageType, BuilderType>, BuilderType extends AbstractC0360a<MessageType, BuilderType>> implements S {
    protected int memoizedHashCode = 0;

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC0360a<MessageType extends AbstractC2878a<MessageType, BuilderType>, BuilderType extends AbstractC0360a<MessageType, BuilderType>> implements T, Cloneable {
    }

    public static <T> void c(Iterable<T> iterable, List<? super T> list) {
        Charset charset = C2902z.f31389a;
        if (!(iterable instanceof E)) {
            if (iterable instanceof b0) {
                list.addAll((Collection) iterable);
                return;
            }
            if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
                ((ArrayList) list).ensureCapacity(((Collection) iterable).size() + list.size());
            }
            int size = list.size();
            for (T t9 : iterable) {
                if (t9 == null) {
                    String str = "Element at index " + (list.size() - size) + " is null.";
                    for (int size2 = list.size() - 1; size2 >= size; size2--) {
                        list.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                list.add(t9);
            }
            return;
        }
        List<?> listH = ((E) iterable).h();
        E e10 = (E) list;
        int size3 = list.size();
        for (Object obj : listH) {
            if (obj == null) {
                String str2 = "Element at index " + (e10.size() - size3) + " is null.";
                for (int size4 = e10.size() - 1; size4 >= size3; size4--) {
                    e10.remove(size4);
                }
                throw new NullPointerException(str2);
            }
            if (obj instanceof AbstractC2886i) {
                e10.z();
            } else if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                AbstractC2886i.f(bArr, 0, bArr.length);
                e10.z();
            } else {
                e10.add((String) obj);
            }
        }
    }

    public int d() {
        throw new UnsupportedOperationException();
    }

    public int e(g0 g0Var) {
        int iD = d();
        if (iD != -1) {
            return iD;
        }
        int i10 = g0Var.i(this);
        g(i10);
        return i10;
    }

    public final String f(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    public void g(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.glance.appwidget.protobuf.S
    public final AbstractC2886i.f toByteString() {
        try {
            int iE = ((AbstractC2900x) this).e(null);
            AbstractC2886i.f fVar = AbstractC2886i.f31288b;
            byte[] bArr = new byte[iE];
            Logger logger = AbstractC2889l.f31335b;
            AbstractC2889l.b bVar = new AbstractC2889l.b(bArr, iE);
            ((AbstractC2900x) this).b(bVar);
            if (bVar.D() == 0) {
                return new AbstractC2886i.f(bArr);
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e10) {
            throw new RuntimeException(f("ByteString"), e10);
        }
    }
}
