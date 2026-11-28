package p434Uf;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: Uf.r0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6821r0 {

    /* JADX INFO: renamed from: Uf.r0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> {

        /* JADX INFO: renamed from: a */
        public final Field f23152a;

        public a(Field field) {
            this.f23152a = field;
            field.setAccessible(true);
        }
    }

    /* JADX INFO: renamed from: a */
    public static <T> a<T> m9203a(Class<T> cls, String str) {
        try {
            return new a<>(cls.getDeclaredField(str));
        } catch (NoSuchFieldException e10) {
            throw new AssertionError(e10);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m9204b(AbstractC6804j abstractC6804j, ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(abstractC6804j.mo9139b().size());
        for (Map.Entry entry : abstractC6804j.mo9139b().entrySet()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeInt(((Collection) entry.getValue()).size());
            Iterator it = ((Collection) entry.getValue()).iterator();
            while (it.hasNext()) {
                objectOutputStream.writeObject(it.next());
            }
        }
    }
}
