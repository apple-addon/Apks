package Tf;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b<T> implements Iterator<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public EnumC0224b f21470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f21471b;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f21472a;

        static {
            int[] iArr = new int[EnumC0224b.values().length];
            f21472a = iArr;
            try {
                iArr[EnumC0224b.DONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21472a[EnumC0224b.READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Tf.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class EnumC0224b {
        private static final /* synthetic */ EnumC0224b[] $VALUES;
        public static final EnumC0224b DONE;
        public static final EnumC0224b FAILED;
        public static final EnumC0224b NOT_READY;
        public static final EnumC0224b READY;

        static {
            EnumC0224b enumC0224b = new EnumC0224b("READY", 0);
            READY = enumC0224b;
            EnumC0224b enumC0224b2 = new EnumC0224b("NOT_READY", 1);
            NOT_READY = enumC0224b2;
            EnumC0224b enumC0224b3 = new EnumC0224b("DONE", 2);
            DONE = enumC0224b3;
            EnumC0224b enumC0224b4 = new EnumC0224b("FAILED", 3);
            FAILED = enumC0224b4;
            $VALUES = new EnumC0224b[]{enumC0224b, enumC0224b2, enumC0224b3, enumC0224b4};
        }

        public EnumC0224b() {
            throw null;
        }

        public static EnumC0224b valueOf(String str) {
            return (EnumC0224b) Enum.valueOf(EnumC0224b.class, str);
        }

        public static EnumC0224b[] values() {
            return (EnumC0224b[]) $VALUES.clone();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        String string;
        EnumC0224b enumC0224b = this.f21470a;
        EnumC0224b enumC0224b2 = EnumC0224b.FAILED;
        F3.m.y(enumC0224b != enumC0224b2);
        int i10 = a.f21472a[this.f21470a.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                this.f21470a = enumC0224b2;
                q.b bVar = (q.b) this;
                int i11 = bVar.f21506e;
                while (true) {
                    int i12 = bVar.f21506e;
                    if (i12 == -1) {
                        bVar.f21470a = EnumC0224b.DONE;
                        string = null;
                        break;
                    }
                    int iB = bVar.b(i12);
                    CharSequence charSequence = bVar.f21504c;
                    if (iB == -1) {
                        iB = charSequence.length();
                        bVar.f21506e = -1;
                    } else {
                        bVar.f21506e = bVar.a(iB);
                    }
                    int i13 = bVar.f21506e;
                    if (i13 != i11) {
                        c.m mVar = bVar.f21505d;
                        if (i11 < iB) {
                            charSequence.charAt(i11);
                            mVar.getClass();
                        }
                        if (iB > i11) {
                            charSequence.charAt(iB - 1);
                            mVar.getClass();
                        }
                        int i14 = bVar.f21507f;
                        if (i14 == 1) {
                            iB = charSequence.length();
                            bVar.f21506e = -1;
                            if (iB > i11) {
                                charSequence.charAt(iB - 1);
                                mVar.getClass();
                            }
                        } else {
                            bVar.f21507f = i14 - 1;
                        }
                        string = charSequence.subSequence(i11, iB).toString();
                        break;
                    }
                    int i15 = i13 + 1;
                    bVar.f21506e = i15;
                    if (i15 > charSequence.length()) {
                        bVar.f21506e = -1;
                    }
                }
                this.f21471b = string;
                if (this.f21470a != EnumC0224b.DONE) {
                    this.f21470a = EnumC0224b.READY;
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
        this.f21470a = EnumC0224b.NOT_READY;
        T t9 = (T) this.f21471b;
        this.f21471b = null;
        return t9;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
