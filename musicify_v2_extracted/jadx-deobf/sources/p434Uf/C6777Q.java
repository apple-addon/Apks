package p434Uf;

import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p112F3.C1255m;

/* JADX INFO: renamed from: Uf.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6777Q {

    /* JADX INFO: renamed from: Uf.Q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends AbstractC6786a<T> {

        /* JADX INFO: renamed from: d */
        public static final a f23006d = new a(new Object[0]);

        /* JADX INFO: renamed from: c */
        public final T[] f23007c;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Object[] objArr) {
            super(0, 0);
            this.f23007c = objArr;
        }

        @Override // p434Uf.AbstractC6786a
        /* JADX INFO: renamed from: a */
        public final T mo9129a(int i10) {
            return this.f23007c[i10];
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Uf.Q$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Iterator<Object> {
        private static final /* synthetic */ b[] $VALUES;
        public static final b INSTANCE;

        static {
            b bVar = new b("INSTANCE", 0);
            INSTANCE = bVar;
            $VALUES = new b[]{bVar};
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public final Object next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public final void remove() {
            C1255m.m2210x("no calls to next() since the last call to remove()", false);
        }
    }

    /* JADX INFO: renamed from: a */
    public static <T> boolean m9159a(Collection<T> collection, Iterator<? extends T> it) {
        collection.getClass();
        it.getClass();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= collection.add(it.next());
        }
        return zAdd;
    }
}
