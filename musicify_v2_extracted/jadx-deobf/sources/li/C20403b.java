package li;

import ai.C8537n;
import bi.AbstractC10063b;
import java.io.File;
import java.util.ArrayDeque;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import p128Fj.InterfaceC1460i;

/* JADX INFO: renamed from: li.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20403b implements InterfaceC1460i<File> {

    /* JADX INFO: renamed from: a */
    public final File f66173a;

    /* JADX INFO: renamed from: b */
    public final EnumC20404c f66174b;

    /* JADX INFO: renamed from: li.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a extends c {
    }

    /* JADX INFO: renamed from: li.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b extends AbstractC10063b<File> {

        /* JADX INFO: renamed from: c */
        public final ArrayDeque<c> f66175c;

        /* JADX INFO: renamed from: li.b$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public final class a extends a {

            /* JADX INFO: renamed from: b */
            public boolean f66177b;

            /* JADX INFO: renamed from: c */
            public File[] f66178c;

            /* JADX INFO: renamed from: d */
            public int f66179d;

            /* JADX INFO: renamed from: e */
            public boolean f66180e;

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ b f66181f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(b bVar, File rootDir) {
                super(rootDir);
                C19981l.m26525g(rootDir, "rootDir");
                this.f66181f = bVar;
            }

            @Override // li.C20403b.c
            /* JADX INFO: renamed from: a */
            public final File mo26881a() {
                boolean z10 = this.f66180e;
                File file = this.f66188a;
                b bVar = this.f66181f;
                if (!z10 && this.f66178c == null) {
                    C20403b.this.getClass();
                    File[] fileArrListFiles = file.listFiles();
                    this.f66178c = fileArrListFiles;
                    if (fileArrListFiles == null) {
                        C20403b.this.getClass();
                        this.f66180e = true;
                    }
                }
                File[] fileArr = this.f66178c;
                if (fileArr != null && this.f66179d < fileArr.length) {
                    C19981l.m26522d(fileArr);
                    int i10 = this.f66179d;
                    this.f66179d = i10 + 1;
                    return fileArr[i10];
                }
                if (this.f66177b) {
                    C20403b.this.getClass();
                    return null;
                }
                this.f66177b = true;
                return file;
            }
        }

        /* JADX INFO: renamed from: li.b$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public final class C26247b extends c {

            /* JADX INFO: renamed from: b */
            public boolean f66182b;

            @Override // li.C20403b.c
            /* JADX INFO: renamed from: a */
            public final File mo26881a() {
                if (this.f66182b) {
                    return null;
                }
                this.f66182b = true;
                return this.f66188a;
            }
        }

        /* JADX INFO: renamed from: li.b$b$c */
        /* JADX INFO: compiled from: MusicApp */
        public final class c extends a {

            /* JADX INFO: renamed from: b */
            public boolean f66183b;

            /* JADX INFO: renamed from: c */
            public File[] f66184c;

            /* JADX INFO: renamed from: d */
            public int f66185d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ b f66186e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(b bVar, File rootDir) {
                super(rootDir);
                C19981l.m26525g(rootDir, "rootDir");
                this.f66186e = bVar;
            }

            @Override // li.C20403b.c
            /* JADX INFO: renamed from: a */
            public final File mo26881a() {
                boolean z10 = this.f66183b;
                File file = this.f66188a;
                b bVar = this.f66186e;
                if (!z10) {
                    C20403b.this.getClass();
                    this.f66183b = true;
                    return file;
                }
                File[] fileArr = this.f66184c;
                if (fileArr != null && this.f66185d >= fileArr.length) {
                    C20403b.this.getClass();
                    return null;
                }
                if (fileArr == null) {
                    File[] fileArrListFiles = file.listFiles();
                    this.f66184c = fileArrListFiles;
                    if (fileArrListFiles == null) {
                        C20403b.this.getClass();
                    }
                    File[] fileArr2 = this.f66184c;
                    if (fileArr2 == null || fileArr2.length == 0) {
                        C20403b.this.getClass();
                        return null;
                    }
                }
                File[] fileArr3 = this.f66184c;
                C19981l.m26522d(fileArr3);
                int i10 = this.f66185d;
                this.f66185d = i10 + 1;
                return fileArr3[i10];
            }
        }

        /* JADX INFO: renamed from: li.b$b$d */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class d {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f66187a;

            static {
                int[] iArr = new int[EnumC20404c.values().length];
                try {
                    iArr[EnumC20404c.TOP_DOWN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC20404c.BOTTOM_UP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f66187a = iArr;
            }
        }

        public b() {
            ArrayDeque<c> arrayDeque = new ArrayDeque<>();
            this.f66175c = arrayDeque;
            if (C20403b.this.f66173a.isDirectory()) {
                arrayDeque.push(m26880b(C20403b.this.f66173a));
            } else {
                if (!C20403b.this.f66173a.isFile()) {
                    this.f36796a = 2;
                    return;
                }
                File rootFile = C20403b.this.f66173a;
                C19981l.m26525g(rootFile, "rootFile");
                arrayDeque.push(new C26247b(rootFile));
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // bi.AbstractC10063b
        /* JADX INFO: renamed from: a */
        public final void mo334a() {
            T t9;
            while (true) {
                ArrayDeque<c> arrayDeque = this.f66175c;
                c cVarPeek = arrayDeque.peek();
                if (cVarPeek != null) {
                    File fileMo26881a = cVarPeek.mo26881a();
                    if (fileMo26881a != null) {
                        if (!fileMo26881a.equals(cVarPeek.f66188a) && fileMo26881a.isDirectory()) {
                            int size = arrayDeque.size();
                            C20403b.this.getClass();
                            if (size < Integer.MAX_VALUE) {
                                arrayDeque.push(m26880b(fileMo26881a));
                            }
                        }
                        t9 = fileMo26881a;
                        break;
                    }
                    arrayDeque.pop();
                } else {
                    t9 = 0;
                    break;
                }
            }
            if (t9 == 0) {
                this.f36796a = 2;
            } else {
                this.f36797b = t9;
                this.f36796a = 1;
            }
        }

        /* JADX INFO: renamed from: b */
        public final a m26880b(File file) {
            int i10 = d.f66187a[C20403b.this.f66174b.ordinal()];
            if (i10 == 1) {
                return new c(this, file);
            }
            if (i10 == 2) {
                return new a(this, file);
            }
            throw new C8537n();
        }
    }

    /* JADX INFO: renamed from: li.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c {

        /* JADX INFO: renamed from: a */
        public final File f66188a;

        public c(File root) {
            C19981l.m26525g(root, "root");
            this.f66188a = root;
        }

        /* JADX INFO: renamed from: a */
        public abstract File mo26881a();
    }

    public C20403b(File start, EnumC20404c enumC20404c) {
        C19981l.m26525g(start, "start");
        this.f66173a = start;
        this.f66174b = enumC20404c;
    }

    @Override // p128Fj.InterfaceC1460i
    public final Iterator<File> iterator() {
        return new b();
    }
}
