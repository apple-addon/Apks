package li;

import Fj.i;
import java.io.File;
import java.util.ArrayDeque;
import java.util.Iterator;
import kotlin.jvm.internal.l;
import p020ai.n;
import p042bi.AbstractC3138b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements i<File> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f64527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final li.c f64528b;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a extends c {
    }

    /* JADX INFO: renamed from: li.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public final class C0762b extends AbstractC3138b<File> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayDeque<c> f64529c;

        /* JADX INFO: renamed from: li.b$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public final class a extends a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public boolean f64531b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public File[] f64532c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f64533d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public boolean f64534e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ C0762b f64535f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C0762b c0762b, File rootDir) {
                super(rootDir);
                l.g(rootDir, "rootDir");
                this.f64535f = c0762b;
            }

            @Override // li.b.c
            public final File a() {
                boolean z10 = this.f64534e;
                File file = this.f64542a;
                C0762b c0762b = this.f64535f;
                if (!z10 && this.f64532c == null) {
                    b.this.getClass();
                    File[] fileArrListFiles = file.listFiles();
                    this.f64532c = fileArrListFiles;
                    if (fileArrListFiles == null) {
                        b.this.getClass();
                        this.f64534e = true;
                    }
                }
                File[] fileArr = this.f64532c;
                if (fileArr != null && this.f64533d < fileArr.length) {
                    l.d(fileArr);
                    int i10 = this.f64533d;
                    this.f64533d = i10 + 1;
                    return fileArr[i10];
                }
                if (this.f64531b) {
                    b.this.getClass();
                    return null;
                }
                this.f64531b = true;
                return file;
            }
        }

        /* JADX INFO: renamed from: li.b$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public final class C0763b extends c {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public boolean f64536b;

            @Override // li.b.c
            public final File a() {
                if (this.f64536b) {
                    return null;
                }
                this.f64536b = true;
                return this.f64542a;
            }
        }

        /* JADX INFO: renamed from: li.b$b$c */
        /* JADX INFO: compiled from: MusicApp */
        public final class c extends a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public boolean f64537b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public File[] f64538c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f64539d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ C0762b f64540e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C0762b c0762b, File rootDir) {
                super(rootDir);
                l.g(rootDir, "rootDir");
                this.f64540e = c0762b;
            }

            @Override // li.b.c
            public final File a() {
                boolean z10 = this.f64537b;
                File file = this.f64542a;
                C0762b c0762b = this.f64540e;
                if (!z10) {
                    b.this.getClass();
                    this.f64537b = true;
                    return file;
                }
                File[] fileArr = this.f64538c;
                if (fileArr != null && this.f64539d >= fileArr.length) {
                    b.this.getClass();
                    return null;
                }
                if (fileArr == null) {
                    File[] fileArrListFiles = file.listFiles();
                    this.f64538c = fileArrListFiles;
                    if (fileArrListFiles == null) {
                        b.this.getClass();
                    }
                    File[] fileArr2 = this.f64538c;
                    if (fileArr2 == null || fileArr2.length == 0) {
                        b.this.getClass();
                        return null;
                    }
                }
                File[] fileArr3 = this.f64538c;
                l.d(fileArr3);
                int i10 = this.f64539d;
                this.f64539d = i10 + 1;
                return fileArr3[i10];
            }
        }

        /* JADX INFO: renamed from: li.b$b$d */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f64541a;

            static {
                int[] iArr = new int[li.c.values().length];
                try {
                    iArr[li.c.TOP_DOWN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[li.c.BOTTOM_UP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f64541a = iArr;
            }
        }

        public C0762b() {
            ArrayDeque<c> arrayDeque = new ArrayDeque<>();
            this.f64529c = arrayDeque;
            if (b.this.f64527a.isDirectory()) {
                arrayDeque.push(b(b.this.f64527a));
            } else {
                if (!b.this.f64527a.isFile()) {
                    this.f36235a = 2;
                    return;
                }
                File rootFile = b.this.f64527a;
                l.g(rootFile, "rootFile");
                arrayDeque.push(new C0763b(rootFile));
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p042bi.AbstractC3138b
        public final void a() {
            T t9;
            while (true) {
                ArrayDeque<c> arrayDeque = this.f64529c;
                c cVarPeek = arrayDeque.peek();
                if (cVarPeek != null) {
                    File fileA = cVarPeek.a();
                    if (fileA != null) {
                        if (!fileA.equals(cVarPeek.f64542a) && fileA.isDirectory()) {
                            int size = arrayDeque.size();
                            b.this.getClass();
                            if (size < Integer.MAX_VALUE) {
                                arrayDeque.push(b(fileA));
                            }
                        }
                        t9 = fileA;
                        break;
                    }
                    arrayDeque.pop();
                } else {
                    t9 = 0;
                    break;
                }
            }
            if (t9 == 0) {
                this.f36235a = 2;
            } else {
                this.f36236b = t9;
                this.f36235a = 1;
            }
        }

        public final a b(File file) {
            int i10 = d.f64541a[b.this.f64528b.ordinal()];
            if (i10 == 1) {
                return new c(this, file);
            }
            if (i10 == 2) {
                return new a(this, file);
            }
            throw new n();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final File f64542a;

        public c(File root) {
            l.g(root, "root");
            this.f64542a = root;
        }

        public abstract File a();
    }

    public b(File start, li.c cVar) {
        l.g(start, "start");
        this.f64527a = start;
        this.f64528b = cVar;
    }

    @Override // Fj.i
    public final Iterator<File> iterator() {
        return new C0762b();
    }
}
