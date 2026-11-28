package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.C2845s.b;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2843p<T extends C2845s.b<T>> {
    public abstract void a(Map.Entry entry);

    public abstract AbstractC2849w.e b(C2842o c2842o, Q q2, int i10);

    public abstract C2845s<T> c(Object obj);

    public abstract C2845s<T> d(Object obj);

    public abstract boolean e(Q q2);

    public abstract void f(Object obj);

    public abstract Object g(Object obj) throws IOException;

    public abstract void h(Object obj) throws IOException;

    public abstract void i(Object obj) throws IOException;

    public abstract void j(Map.Entry entry) throws IOException;
}
