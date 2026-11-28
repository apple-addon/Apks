package p434Uf;

import java.util.NoSuchElementException;
import p112F3.C1255m;

/* JADX INFO: renamed from: Uf.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6788b<T> extends AbstractC6837z0<T> {

    /* JADX INFO: renamed from: a */
    public b f23030a = b.NOT_READY;

    /* JADX INFO: renamed from: b */
    public T f23031b;

    /* JADX INFO: renamed from: Uf.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f23032a;

        static {
            int[] iArr = new int[b.values().length];
            f23032a = iArr;
            try {
                iArr[b.DONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23032a[b.READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Uf.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ b[] $VALUES;
        public static final b DONE;
        public static final b FAILED;
        public static final b NOT_READY;
        public static final b READY;

        static {
            b bVar = new b("READY", 0);
            READY = bVar;
            b bVar2 = new b("NOT_READY", 1);
            NOT_READY = bVar2;
            b bVar3 = new b("DONE", 2);
            DONE = bVar3;
            b bVar4 = new b("FAILED", 3);
            FAILED = bVar4;
            $VALUES = new b[]{bVar, bVar2, bVar3, bVar4};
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
    }

    /* JADX INFO: renamed from: a */
    public abstract T mo9157a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        b bVar = this.f23030a;
        b bVar2 = b.FAILED;
        C1255m.m2211y(bVar != bVar2);
        int i10 = a.f23032a[this.f23030a.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                this.f23030a = bVar2;
                this.f23031b = mo9157a();
                if (this.f23030a != b.DONE) {
                    this.f23030a = b.READY;
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f23030a = b.NOT_READY;
        T t9 = this.f23031b;
        this.f23031b = null;
        return t9;
    }
}
