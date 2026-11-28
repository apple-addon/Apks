package p035Bd;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: Bd.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0361j<K, V> implements Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    public final transient int f1238a;

    /* JADX INFO: renamed from: b */
    public final transient ConcurrentHashMap<K, V> f1239b;

    /* JADX INFO: renamed from: c */
    public transient int f1240c;

    public C0361j(int i10, int i11) {
        this.f1239b = new ConcurrentHashMap<>(i10, 0.8f, 4);
        this.f1238a = i11;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        this.f1240c = objectInputStream.readInt();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(this.f1240c);
    }

    /* JADX INFO: renamed from: a */
    public final void m599a(Serializable serializable, Object obj) {
        if (this.f1239b.size() >= this.f1238a) {
            synchronized (this) {
                if (this.f1239b.size() >= this.f1238a) {
                    this.f1239b.clear();
                }
            }
        }
        this.f1239b.put(serializable, obj);
    }

    /* JADX INFO: renamed from: b */
    public final void m600b(Object obj, Object obj2) {
        if (this.f1239b.size() >= this.f1238a) {
            synchronized (this) {
                if (this.f1239b.size() >= this.f1238a) {
                    this.f1239b.clear();
                }
            }
        }
        this.f1239b.putIfAbsent(obj, obj2);
    }

    public Object readResolve() {
        int i10 = this.f1240c;
        return new C0361j(i10, i10);
    }
}
