package Uf;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: Uf.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC2476b<T> extends z0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public EnumC0237b f22738a = EnumC0237b.NOT_READY;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public T f22739b;

    /* JADX INFO: renamed from: Uf.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f22740a;

        static {
            int[] iArr = new int[EnumC0237b.values().length];
            f22740a = iArr;
            try {
                iArr[EnumC0237b.DONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22740a[EnumC0237b.READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Uf.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class EnumC0237b {
        private static final /* synthetic */ EnumC0237b[] $VALUES;
        public static final EnumC0237b DONE;
        public static final EnumC0237b FAILED;
        public static final EnumC0237b NOT_READY;
        public static final EnumC0237b READY;

        static {
            EnumC0237b enumC0237b = new EnumC0237b("READY", 0);
            READY = enumC0237b;
            EnumC0237b enumC0237b2 = new EnumC0237b("NOT_READY", 1);
            NOT_READY = enumC0237b2;
            EnumC0237b enumC0237b3 = new EnumC0237b("DONE", 2);
            DONE = enumC0237b3;
            EnumC0237b enumC0237b4 = new EnumC0237b("FAILED", 3);
            FAILED = enumC0237b4;
            $VALUES = new EnumC0237b[]{enumC0237b, enumC0237b2, enumC0237b3, enumC0237b4};
        }

        public EnumC0237b() {
            throw null;
        }

        public static EnumC0237b valueOf(String str) {
            return (EnumC0237b) Enum.valueOf(EnumC0237b.class, str);
        }

        public static EnumC0237b[] values() {
            return (EnumC0237b[]) $VALUES.clone();
        }
    }

    public abstract T a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        EnumC0237b enumC0237b = this.f22738a;
        EnumC0237b enumC0237b2 = EnumC0237b.FAILED;
        F3.m.y(enumC0237b != enumC0237b2);
        int i10 = a.f22740a[this.f22738a.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                this.f22738a = enumC0237b2;
                this.f22739b = a();
                if (this.f22738a != EnumC0237b.DONE) {
                    this.f22738a = EnumC0237b.READY;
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
        this.f22738a = EnumC0237b.NOT_READY;
        T t9 = this.f22739b;
        this.f22739b = null;
        return t9;
    }
}
