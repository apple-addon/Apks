package p039Bh;

import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: renamed from: Bh.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0403a extends RuntimeException {
    private static final long serialVersionUID = 3026362227162912146L;

    /* JADX INFO: renamed from: a */
    public final List<Throwable> f1429a;

    /* JADX INFO: renamed from: b */
    public final String f1430b;

    /* JADX INFO: renamed from: c */
    public Throwable f1431c;

    /* JADX INFO: renamed from: Bh.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends RuntimeException {
        private static final long serialVersionUID = 3875212506787802066L;

        @Override // java.lang.Throwable
        public final synchronized Throwable fillInStackTrace() {
            return this;
        }
    }

    /* JADX INFO: renamed from: Bh.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {
        /* JADX INFO: renamed from: a */
        public abstract b mo720a(Serializable serializable);
    }

    /* JADX INFO: renamed from: Bh.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends b {

        /* JADX INFO: renamed from: a */
        public final PrintStream f1432a;

        public c(PrintStream printStream) {
            this.f1432a = printStream;
        }

        @Override // p039Bh.C0403a.b
        /* JADX INFO: renamed from: a */
        public final b mo720a(Serializable serializable) {
            this.f1432a.print(serializable);
            return this;
        }
    }

    /* JADX INFO: renamed from: Bh.a$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends b {

        /* JADX INFO: renamed from: a */
        public final PrintWriter f1433a;

        public d(PrintWriter printWriter) {
            this.f1433a = printWriter;
        }

        @Override // p039Bh.C0403a.b
        /* JADX INFO: renamed from: a */
        public final b mo720a(Serializable serializable) {
            this.f1433a.print(serializable);
            return this;
        }
    }

    public C0403a(Throwable... thArr) {
        this(Arrays.asList(thArr));
    }

    /* JADX INFO: renamed from: a */
    public static void m718a(b bVar, Throwable th2, String str) {
        bVar.mo720a(str).mo720a(th2).mo720a('\n');
        for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
            bVar.mo720a("\t\tat ").mo720a(stackTraceElement).mo720a('\n');
        }
        if (th2.getCause() != null) {
            bVar.mo720a("\tCaused by: ");
            m718a(bVar, th2.getCause(), "");
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m719b(b bVar) {
        bVar.mo720a(this).mo720a("\n");
        for (StackTraceElement stackTraceElement : getStackTrace()) {
            bVar.mo720a("\tat ").mo720a(stackTraceElement).mo720a("\n");
        }
        int i10 = 1;
        for (Throwable th2 : this.f1429a) {
            bVar.mo720a("  ComposedException ").mo720a(Integer.valueOf(i10)).mo720a(" :\n");
            m718a(bVar, th2, "\t");
            i10++;
        }
        bVar.mo720a("\n");
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable getCause() {
        int i10;
        try {
            if (this.f1431c == null) {
                String property = System.getProperty("line.separator");
                if (this.f1429a.size() > 1) {
                    IdentityHashMap identityHashMap = new IdentityHashMap();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Multiple exceptions (");
                    sb2.append(this.f1429a.size());
                    sb2.append(")");
                    sb2.append(property);
                    for (Throwable cause : this.f1429a) {
                        int i11 = 0;
                        while (cause != null) {
                            for (int i12 = 0; i12 < i11; i12++) {
                                sb2.append("  ");
                            }
                            sb2.append("|-- ");
                            sb2.append(cause.getClass().getCanonicalName());
                            sb2.append(": ");
                            String message = cause.getMessage();
                            if (message == null || !message.contains(property)) {
                                sb2.append(message);
                                sb2.append(property);
                            } else {
                                sb2.append(property);
                                for (String str : message.split(property)) {
                                    for (int i13 = 0; i13 < i11 + 2; i13++) {
                                        sb2.append("  ");
                                    }
                                    sb2.append(str);
                                    sb2.append(property);
                                }
                            }
                            int i14 = 0;
                            while (true) {
                                i10 = i11 + 2;
                                if (i14 >= i10) {
                                    break;
                                }
                                sb2.append("  ");
                                i14++;
                            }
                            StackTraceElement[] stackTrace = cause.getStackTrace();
                            if (stackTrace.length > 0) {
                                sb2.append("at ");
                                sb2.append(stackTrace[0]);
                                sb2.append(property);
                            }
                            if (identityHashMap.containsKey(cause)) {
                                Throwable cause2 = cause.getCause();
                                if (cause2 == null) {
                                    break;
                                }
                                for (int i15 = 0; i15 < i10; i15++) {
                                    sb2.append("  ");
                                }
                                sb2.append("|-- ");
                                sb2.append("(cause not expanded again) ");
                                sb2.append(cause2.getClass().getCanonicalName());
                                sb2.append(": ");
                                sb2.append(cause2.getMessage());
                                sb2.append(property);
                                break;
                            }
                            identityHashMap.put(cause, Boolean.TRUE);
                            cause = cause.getCause();
                            i11++;
                        }
                    }
                    this.f1431c = new a(sb2.toString().trim());
                } else {
                    this.f1431c = this.f1429a.get(0);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f1431c;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f1430b;
    }

    @Override // java.lang.Throwable
    public final void printStackTrace() {
        printStackTrace(System.err);
    }

    @Override // java.lang.Throwable
    public final void printStackTrace(PrintStream printStream) {
        m719b(new c(printStream));
    }

    public C0403a(List list) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Throwable th2 = (Throwable) it.next();
                if (th2 instanceof C0403a) {
                    linkedHashSet.addAll(((C0403a) th2).f1429a);
                } else if (th2 != null) {
                    linkedHashSet.add(th2);
                } else {
                    linkedHashSet.add(new NullPointerException("Throwable was null!"));
                }
            }
        } else {
            linkedHashSet.add(new NullPointerException("errors was null"));
        }
        if (!linkedHashSet.isEmpty()) {
            List<Throwable> listUnmodifiableList = Collections.unmodifiableList(new ArrayList(linkedHashSet));
            this.f1429a = listUnmodifiableList;
            this.f1430b = listUnmodifiableList.size() + " exceptions occurred. ";
            return;
        }
        throw new IllegalArgumentException("errors is empty");
    }

    @Override // java.lang.Throwable
    public final void printStackTrace(PrintWriter printWriter) {
        m719b(new d(printWriter));
    }
}
