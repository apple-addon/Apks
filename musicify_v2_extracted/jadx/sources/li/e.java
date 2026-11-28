package li;

import Fj.i;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements i<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BufferedReader f64543a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Iterator<String>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f64544a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f64545b;

        public a() {
        }

        @Override // java.util.Iterator
        public final boolean hasNext() throws IOException {
            if (this.f64544a == null && !this.f64545b) {
                String line = e.this.f64543a.readLine();
                this.f64544a = line;
                if (line == null) {
                    this.f64545b = true;
                }
            }
            return this.f64544a != null;
        }

        @Override // java.util.Iterator
        public final String next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            String str = this.f64544a;
            this.f64544a = null;
            l.d(str);
            return str;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public e(BufferedReader bufferedReader) {
        this.f64543a = bufferedReader;
    }

    @Override // Fj.i
    public final Iterator<String> iterator() {
        return new a();
    }
}
