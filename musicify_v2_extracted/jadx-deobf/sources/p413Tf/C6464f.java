package p413Tf;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: Tf.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C6464f {

    /* JADX INFO: renamed from: a */
    public final String f21753a;

    /* JADX INFO: renamed from: Tf.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C6464f f21754a;

        public a(C6464f c6464f) {
            this.f21754a = c6464f;
        }

        /* JADX INFO: renamed from: a */
        public final void m8698a(StringBuilder sb2, Iterator it) throws IOException {
            if (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                C6464f c6464f = this.f21754a;
                sb2.append(C6464f.m8696b(key));
                sb2.append("=");
                sb2.append(C6464f.m8696b(entry.getValue()));
                while (it.hasNext()) {
                    sb2.append((CharSequence) c6464f.f21753a);
                    Map.Entry entry2 = (Map.Entry) it.next();
                    sb2.append(C6464f.m8696b(entry2.getKey()));
                    sb2.append("=");
                    sb2.append(C6464f.m8696b(entry2.getValue()));
                }
            }
        }
    }

    public C6464f(String str) {
        str.getClass();
        this.f21753a = str;
    }

    /* JADX INFO: renamed from: b */
    public static CharSequence m8696b(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    /* JADX INFO: renamed from: a */
    public final void m8697a(StringBuilder sb2, Iterator it) {
        try {
            if (it.hasNext()) {
                sb2.append(m8696b(it.next()));
                while (it.hasNext()) {
                    sb2.append((CharSequence) this.f21753a);
                    sb2.append(m8696b(it.next()));
                }
            }
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }
}
