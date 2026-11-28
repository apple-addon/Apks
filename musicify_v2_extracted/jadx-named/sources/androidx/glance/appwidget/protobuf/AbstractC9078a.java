package androidx.glance.appwidget.protobuf;

import androidx.glance.appwidget.protobuf.AbstractC9078a;
import androidx.glance.appwidget.protobuf.AbstractC9078a.a;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9078a<MessageType extends AbstractC9078a<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> implements InterfaceC9070S {
    protected int memoizedHashCode = 0;

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<MessageType extends AbstractC9078a<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> implements InterfaceC9071T, Cloneable {
    }

    /* JADX INFO: renamed from: c */
    public static <T> void m12467c(Iterable<T> iterable, List<? super T> list) {
        Charset charset = C9123z.f31854a;
        if (!(iterable instanceof InterfaceC9057E)) {
            if (iterable instanceof InterfaceC9081b0) {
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
        List<?> listM12385h = ((InterfaceC9057E) iterable).m12385h();
        InterfaceC9057E interfaceC9057E = (InterfaceC9057E) list;
        int size3 = list.size();
        for (Object obj : listM12385h) {
            if (obj == null) {
                String str2 = "Element at index " + (interfaceC9057E.size() - size3) + " is null.";
                for (int size4 = interfaceC9057E.size() - 1; size4 >= size3; size4--) {
                    interfaceC9057E.remove(size4);
                }
                throw new NullPointerException(str2);
            }
            if (obj instanceof AbstractC9094i) {
                interfaceC9057E.m12387z();
            } else if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                AbstractC9094i.m12525f(bArr, 0, bArr.length);
                interfaceC9057E.m12387z();
            } else {
                interfaceC9057E.add((String) obj);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public int mo12468d() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: e */
    public int mo12469e(InterfaceC9091g0 interfaceC9091g0) {
        int iMo12468d = mo12468d();
        if (iMo12468d != -1) {
            return iMo12468d;
        }
        int iMo12450i = interfaceC9091g0.mo12450i(this);
        mo12471g(iMo12450i);
        return iMo12450i;
    }

    /* JADX INFO: renamed from: f */
    public final String m12470f(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    /* JADX INFO: renamed from: g */
    public void mo12471g(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.glance.appwidget.protobuf.InterfaceC9070S
    public final AbstractC9094i.f toByteString() {
        try {
            int iMo12469e = ((AbstractC9121x) this).mo12469e(null);
            AbstractC9094i.f fVar = AbstractC9094i.f31752b;
            byte[] bArr = new byte[iMo12469e];
            Logger logger = AbstractC9100l.f31800b;
            AbstractC9100l.b bVar = new AbstractC9100l.b(bArr, iMo12469e);
            ((AbstractC9121x) this).mo12410b(bVar);
            if (bVar.m12648D() == 0) {
                return new AbstractC9094i.f(bArr);
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e10) {
            throw new RuntimeException(m12470f("ByteString"), e10);
        }
    }
}
