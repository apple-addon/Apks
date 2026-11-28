package Uf;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A<K, V> extends AbstractC2486l<Object, Object> {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public transient int f22663g;

    public A() {
        super(C2492s.b(12));
        this.f22663g = 2;
        this.f22663g = 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.f22663g = 2;
        int i10 = objectInputStream.readInt();
        k(C2492s.b(12));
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
        r0.b(this, objectOutputStream);
    }

    @Override // Uf.AbstractC2479e
    public final Collection i() {
        return C2493t.d(this.f22663g);
    }
}
