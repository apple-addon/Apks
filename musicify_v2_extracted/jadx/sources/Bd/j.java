package Bd;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j<K, V> implements Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient int f1256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final transient ConcurrentHashMap<K, V> f1257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient int f1258c;

    public j(int i10, int i11) {
        this.f1257b = new ConcurrentHashMap<>(i10, 0.8f, 4);
        this.f1256a = i11;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        this.f1258c = objectInputStream.readInt();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(this.f1258c);
    }

    public final void a(Serializable serializable, Object obj) {
        if (this.f1257b.size() >= this.f1256a) {
            synchronized (this) {
                if (this.f1257b.size() >= this.f1256a) {
                    this.f1257b.clear();
                }
            }
        }
        this.f1257b.put(serializable, obj);
    }

    public final void b(Object obj, Object obj2) {
        if (this.f1257b.size() >= this.f1256a) {
            synchronized (this) {
                if (this.f1257b.size() >= this.f1256a) {
                    this.f1257b.clear();
                }
            }
        }
        this.f1257b.putIfAbsent(obj, obj2);
    }

    public Object readResolve() {
        int i10 = this.f1258c;
        return new j(i10, i10);
    }
}
