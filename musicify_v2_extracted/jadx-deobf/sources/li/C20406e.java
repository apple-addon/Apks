package li;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.C19981l;
import p128Fj.InterfaceC1460i;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: li.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20406e implements InterfaceC1460i<String> {

    /* JADX INFO: renamed from: a */
    public final BufferedReader f66189a;

    /* JADX INFO: renamed from: li.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Iterator<String>, InterfaceC21665a {

        /* JADX INFO: renamed from: a */
        public String f66190a;

        /* JADX INFO: renamed from: b */
        public boolean f66191b;

        public a() {
        }

        @Override // java.util.Iterator
        public final boolean hasNext() throws IOException {
            if (this.f66190a == null && !this.f66191b) {
                String line = C20406e.this.f66189a.readLine();
                this.f66190a = line;
                if (line == null) {
                    this.f66191b = true;
                }
            }
            return this.f66190a != null;
        }

        @Override // java.util.Iterator
        public final String next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            String str = this.f66190a;
            this.f66190a = null;
            C19981l.m26522d(str);
            return str;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C20406e(BufferedReader bufferedReader) {
        this.f66189a = bufferedReader;
    }

    @Override // p128Fj.InterfaceC1460i
    public final Iterator<String> iterator() {
        return new a();
    }
}
