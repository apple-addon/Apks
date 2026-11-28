package p534Zg;

import java.util.Locale;
import java.util.UUID;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1732w;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: Zg.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8307C {

    /* JADX INFO: renamed from: a */
    public final C8316L f28855a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21222a<UUID> f28856b;

    /* JADX INFO: renamed from: c */
    public final String f28857c;

    /* JADX INFO: renamed from: d */
    public int f28858d;

    /* JADX INFO: renamed from: e */
    public C8338v f28859e;

    public C8307C() {
        throw null;
    }

    public C8307C(int i10) {
        C8316L c8316l = C8316L.f28882a;
        C8306B uuidGenerator = C8306B.f28854a;
        C19981l.m26525g(uuidGenerator, "uuidGenerator");
        this.f28855a = c8316l;
        this.f28856b = uuidGenerator;
        this.f28857c = m10859a();
        this.f28858d = -1;
    }

    /* JADX INFO: renamed from: a */
    public final String m10859a() {
        String string = this.f28856b.invoke().toString();
        C19981l.m26524f(string, "uuidGenerator().toString()");
        String lowerCase = C1732w.m2970B(string, "-", "").toLowerCase(Locale.ROOT);
        C19981l.m26524f(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return lowerCase;
    }
}
