package p225Kc;

import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p183Ic.EnumC2356a;
import p183Ic.InterfaceC2361f;

/* JADX INFO: renamed from: Kc.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3276q extends Exception {

    /* JADX INFO: renamed from: f */
    public static final StackTraceElement[] f11045f = new StackTraceElement[0];
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    public final List<Throwable> f11046a;

    /* JADX INFO: renamed from: b */
    public InterfaceC2361f f11047b;

    /* JADX INFO: renamed from: c */
    public EnumC2356a f11048c;

    /* JADX INFO: renamed from: d */
    public Class<?> f11049d;

    /* JADX INFO: renamed from: e */
    public final String f11050e;

    public C3276q(String str) {
        this(str, Collections.EMPTY_LIST);
    }

    /* JADX INFO: renamed from: a */
    public static void m5165a(Throwable th2, ArrayList arrayList) {
        if (!(th2 instanceof C3276q)) {
            arrayList.add(th2);
            return;
        }
        Iterator<Throwable> it = ((C3276q) th2).f11046a.iterator();
        while (it.hasNext()) {
            m5165a(it.next(), arrayList);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m5166b(List list, a aVar) throws IOException {
        int size = list.size();
        int i10 = 0;
        while (i10 < size) {
            aVar.append("Cause (");
            int i11 = i10 + 1;
            aVar.append(String.valueOf(i11));
            aVar.append(" of ");
            aVar.append(String.valueOf(size));
            aVar.append("): ");
            Throwable th2 = (Throwable) list.get(i10);
            if (th2 instanceof C3276q) {
                ((C3276q) th2).m5168d(aVar);
            } else {
                m5167c(th2, aVar);
            }
            i10 = i11;
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m5167c(Throwable th2, Appendable appendable) {
        try {
            appendable.append(th2.getClass().toString()).append(": ").append(th2.getMessage()).append('\n');
        } catch (IOException unused) {
            throw new RuntimeException(th2);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m5168d(Appendable appendable) {
        m5167c(this, appendable);
        try {
            m5166b(this.f11046a, new a(appendable));
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        StringBuilder sb2 = new StringBuilder(71);
        sb2.append(this.f11050e);
        sb2.append(this.f11049d != null ? ", " + this.f11049d : "");
        sb2.append(this.f11048c != null ? ", " + this.f11048c : "");
        sb2.append(this.f11047b != null ? ", " + this.f11047b : "");
        ArrayList<Throwable> arrayList = new ArrayList();
        m5165a(this, arrayList);
        if (arrayList.isEmpty()) {
            return sb2.toString();
        }
        if (arrayList.size() == 1) {
            sb2.append("\nThere was 1 root cause:");
        } else {
            sb2.append("\nThere were ");
            sb2.append(arrayList.size());
            sb2.append(" root causes:");
        }
        for (Throwable th2 : arrayList) {
            sb2.append('\n');
            sb2.append(th2.getClass().getName());
            sb2.append('(');
            sb2.append(th2.getMessage());
            sb2.append(')');
        }
        sb2.append("\n call GlideException#logRootCauses(String) for more detail");
        return sb2.toString();
    }

    @Override // java.lang.Throwable
    public final void printStackTrace() {
        m5168d(System.err);
    }

    public C3276q(String str, List<Throwable> list) {
        this.f11050e = str;
        setStackTrace(f11045f);
        this.f11046a = list;
    }

    @Override // java.lang.Throwable
    public final void printStackTrace(PrintStream printStream) {
        m5168d(printStream);
    }

    @Override // java.lang.Throwable
    public final void printStackTrace(PrintWriter printWriter) {
        m5168d(printWriter);
    }

    /* JADX INFO: renamed from: Kc.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Appendable {

        /* JADX INFO: renamed from: a */
        public final Appendable f11051a;

        /* JADX INFO: renamed from: b */
        public boolean f11052b = true;

        public a(Appendable appendable) {
            this.f11051a = appendable;
        }

        @Override // java.lang.Appendable
        public final Appendable append(char c10) throws IOException {
            boolean z10 = this.f11052b;
            Appendable appendable = this.f11051a;
            if (z10) {
                this.f11052b = false;
                appendable.append("  ");
            }
            this.f11052b = c10 == '\n';
            appendable.append(c10);
            return this;
        }

        @Override // java.lang.Appendable
        public final Appendable append(CharSequence charSequence) throws IOException {
            if (charSequence == null) {
                charSequence = "";
            }
            append(charSequence, 0, charSequence.length());
            return this;
        }

        @Override // java.lang.Appendable
        public final Appendable append(CharSequence charSequence, int i10, int i11) throws IOException {
            if (charSequence == null) {
                charSequence = "";
            }
            boolean z10 = this.f11052b;
            Appendable appendable = this.f11051a;
            boolean z11 = false;
            if (z10) {
                this.f11052b = false;
                appendable.append("  ");
            }
            if (charSequence.length() > 0 && charSequence.charAt(i11 - 1) == '\n') {
                z11 = true;
            }
            this.f11052b = z11;
            appendable.append(charSequence, i10, i11);
            return this;
        }
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        return this;
    }
}
