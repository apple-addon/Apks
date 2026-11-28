package p137g5;

import Gj.A;
import java.io.IOException;
import java.util.Locale;
import kotlin.jvm.internal.l;
import p316p5.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements p295o5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f58609a;

    public a(b db2) {
        l.g(db2, "db");
        this.f58609a = db2;
    }

    @Override // p295o5.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final e J0(String sql) {
        l.g(sql, "sql");
        b db2 = this.f58609a;
        l.g(db2, "db");
        String string = A.k0(sql).toString();
        if (string.length() >= 3) {
            String strSubstring = string.substring(0, 3);
            l.f(strSubstring, "substring(...)");
            String upperCase = strSubstring.toUpperCase(Locale.ROOT);
            l.f(upperCase, "toUpperCase(...)");
            int iHashCode = upperCase.hashCode();
            if (iHashCode == 79487 ? upperCase.equals("PRA") : !(iHashCode == 81978 ? !upperCase.equals("SEL") : !(iHashCode == 85954 && upperCase.equals("WIT")))) {
                e.a aVar = new e.a(db2, sql);
                aVar.f58622d = new int[0];
                aVar.f58623e = new long[0];
                aVar.f58624f = new double[0];
                aVar.f58625g = new String[0];
                aVar.f58626h = new byte[0][];
                return aVar;
            }
        }
        return new e.b(db2, sql);
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f58609a.close();
    }
}
