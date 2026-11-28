package Wi;

import Ei.b0;
import java.util.LinkedHashMap;
import java.util.Map;
import p446w0.EnumC6468o4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v implements b0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f25149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f25150c;

    public v(Ri.z packageFragment) {
        this.f25149b = 0;
        kotlin.jvm.internal.l.g(packageFragment, "packageFragment");
        this.f25150c = packageFragment;
    }

    public void b(EnumC6468o4 enumC6468o4, float f10) {
        ((LinkedHashMap) this.f25150c).put(enumC6468o4, Float.valueOf(f10));
    }

    public long c(long j10) {
        p193j1.b bVar = (p193j1.b) this.f25150c;
        bVar.getClass();
        if (O1.s.b(j10) <= 0.0f || O1.s.c(j10) <= 0.0f) {
            p234l1.a.b("maximumVelocity should be a positive value. You specified=" + ((Object) O1.s.g(j10)));
        }
        return Ji.e.b(bVar.f59982a.b(O1.s.b(j10)), bVar.f59983b.b(O1.s.c(j10)));
    }

    public String toString() {
        switch (this.f25149b) {
            case 0:
                StringBuilder sb2 = new StringBuilder();
                Ri.z zVar = (Ri.z) this.f25150c;
                sb2.append(zVar);
                sb2.append(": ");
                zVar.getClass();
                sb2.append(((Map) D1.v.f(zVar.f18451k, Ri.z.f18447H[0])).keySet());
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public v(int i10) {
        this.f25149b = i10;
        switch (i10) {
            case 2:
                this.f25150c = new LinkedHashMap();
                break;
            default:
                this.f25150c = new p193j1.b();
                break;
        }
    }
}
