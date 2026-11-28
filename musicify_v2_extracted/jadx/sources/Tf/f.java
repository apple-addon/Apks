package Tf;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f21487a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final f f21488a;

        public a(f fVar) {
            this.f21488a = fVar;
        }

        public final void a(StringBuilder sb2, Iterator it) throws IOException {
            if (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                f fVar = this.f21488a;
                sb2.append(f.b(key));
                sb2.append("=");
                sb2.append(f.b(entry.getValue()));
                while (it.hasNext()) {
                    sb2.append((CharSequence) fVar.f21487a);
                    Map.Entry entry2 = (Map.Entry) it.next();
                    sb2.append(f.b(entry2.getKey()));
                    sb2.append("=");
                    sb2.append(f.b(entry2.getValue()));
                }
            }
        }
    }

    public f(String str) {
        str.getClass();
        this.f21487a = str;
    }

    public static CharSequence b(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    public final void a(StringBuilder sb2, Iterator it) {
        try {
            if (it.hasNext()) {
                sb2.append(b(it.next()));
                while (it.hasNext()) {
                    sb2.append((CharSequence) this.f21487a);
                    sb2.append(b(it.next()));
                }
            }
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }
}
