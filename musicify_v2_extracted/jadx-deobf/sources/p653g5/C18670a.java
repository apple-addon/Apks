package p653g5;

import java.io.IOException;
import java.util.Locale;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p790o5.InterfaceC21050a;
import p812p5.InterfaceC21518b;

/* JADX INFO: renamed from: g5.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18670a implements InterfaceC21050a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21518b f60164a;

    public C18670a(InterfaceC21518b db2) {
        C19981l.m26525g(db2, "db");
        this.f60164a = db2;
    }

    @Override // p790o5.InterfaceC21050a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final AbstractC18674e mo24558J0(String sql) {
        C19981l.m26525g(sql, "sql");
        InterfaceC21518b db2 = this.f60164a;
        C19981l.m26525g(db2, "db");
        String string = C1708A.m2880k0(sql).toString();
        if (string.length() >= 3) {
            String strSubstring = string.substring(0, 3);
            C19981l.m26524f(strSubstring, "substring(...)");
            String upperCase = strSubstring.toUpperCase(Locale.ROOT);
            C19981l.m26524f(upperCase, "toUpperCase(...)");
            int iHashCode = upperCase.hashCode();
            if (iHashCode == 79487 ? upperCase.equals("PRA") : !(iHashCode == 81978 ? !upperCase.equals("SEL") : !(iHashCode == 85954 && upperCase.equals("WIT")))) {
                AbstractC18674e.a aVar = new AbstractC18674e.a(db2, sql);
                aVar.f60177d = new int[0];
                aVar.f60178e = new long[0];
                aVar.f60179f = new double[0];
                aVar.f60180g = new String[0];
                aVar.f60181h = new byte[0][];
                return aVar;
            }
        }
        return new AbstractC18674e.b(db2, sql);
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f60164a.close();
    }
}
