package p413Tf;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p112F3.C1255m;

/* JADX INFO: renamed from: Tf.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6460b<T> implements Iterator<T> {

    /* JADX INFO: renamed from: a */
    public b f21736a;

    /* JADX INFO: renamed from: b */
    public String f21737b;

    /* JADX INFO: renamed from: Tf.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f21738a;

        static {
            int[] iArr = new int[b.values().length];
            f21738a = iArr;
            try {
                iArr[b.DONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21738a[b.READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Tf.b$b */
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

    @Override // java.util.Iterator
    public final boolean hasNext() {
        String string;
        b bVar = this.f21736a;
        b bVar2 = b.FAILED;
        C1255m.m2211y(bVar != bVar2);
        int i10 = a.f21738a[this.f21736a.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                this.f21736a = bVar2;
                C6475q.b bVar3 = (C6475q.b) this;
                int i11 = bVar3.f21772e;
                while (true) {
                    int i12 = bVar3.f21772e;
                    if (i12 == -1) {
                        bVar3.f21736a = b.DONE;
                        string = null;
                        break;
                    }
                    int iMo8701b = bVar3.mo8701b(i12);
                    CharSequence charSequence = bVar3.f21770c;
                    if (iMo8701b == -1) {
                        iMo8701b = charSequence.length();
                        bVar3.f21772e = -1;
                    } else {
                        bVar3.f21772e = bVar3.mo8700a(iMo8701b);
                    }
                    int i13 = bVar3.f21772e;
                    if (i13 != i11) {
                        AbstractC6461c.m mVar = bVar3.f21771d;
                        if (i11 < iMo8701b) {
                            charSequence.charAt(i11);
                            mVar.getClass();
                        }
                        if (iMo8701b > i11) {
                            charSequence.charAt(iMo8701b - 1);
                            mVar.getClass();
                        }
                        int i14 = bVar3.f21773f;
                        if (i14 == 1) {
                            iMo8701b = charSequence.length();
                            bVar3.f21772e = -1;
                            if (iMo8701b > i11) {
                                charSequence.charAt(iMo8701b - 1);
                                mVar.getClass();
                            }
                        } else {
                            bVar3.f21773f = i14 - 1;
                        }
                        string = charSequence.subSequence(i11, iMo8701b).toString();
                        break;
                    }
                    int i15 = i13 + 1;
                    bVar3.f21772e = i15;
                    if (i15 > charSequence.length()) {
                        bVar3.f21772e = -1;
                    }
                }
                this.f21737b = string;
                if (this.f21736a != b.DONE) {
                    this.f21736a = b.READY;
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
        this.f21736a = b.NOT_READY;
        T t9 = (T) this.f21737b;
        this.f21737b = null;
        return t9;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
