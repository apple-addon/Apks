package p434Uf;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;

/* JADX INFO: renamed from: Uf.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6761A<K, V> extends AbstractC6808l<Object, Object> {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: g */
    public transient int f22955g;

    public C6761A() {
        super(C6822s.m9206b(12));
        this.f22955g = 2;
        this.f22955g = 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.f22955g = 2;
        int i10 = objectInputStream.readInt();
        m9167k(C6822s.m9206b(12));
        for (int i11 = 0; i11 < i10; i11++) {
            Collection collection = get(objectInputStream.readObject());
            int i12 = objectInputStream.readInt();
            for (int i13 = 0; i13 < i12; i13++) {
                collection.add(objectInputStream.readObject());
            }
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        C6821r0.m9204b(this, objectOutputStream);
    }

    @Override // p434Uf.AbstractC6794e
    /* JADX INFO: renamed from: i */
    public final Collection mo9092i() {
        return C6824t.m9219d(this.f22955g);
    }
}
