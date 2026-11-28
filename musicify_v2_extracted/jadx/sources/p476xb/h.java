package p476xb;

import com.apple.android.music.storeapi.modelprivate.Response;
import com.apple.android.music.storeapi.protocolactions.SetCookiesProtocolAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p042bi.o;
import p457wb.A;
import p457wb.C6708a;
import p457wb.C6709b;
import p457wb.i;
import p457wb.j;
import p457wb.k;
import p457wb.l;
import p457wb.u;
import p457wb.y;
import p457wb.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List<d.b> f83749a;

    static {
        C6709b.a aVar = new C6709b.a();
        C6709b.a.C0871a.f82237a.getClass();
        f83749a = o.t(aVar, new C6708a.C0870a(), new j.a(), new y.a(), new wb.o.a(), new z.a(), new SetCookiesProtocolAction.Factory(), new i.a(), new l.a(), new A.a(), new k.a(), new u.a());
    }

    public static ArrayList a(List actionFactories, Response response) {
        kotlin.jvm.internal.l.g(actionFactories, "actionFactories");
        ArrayList arrayList = new ArrayList();
        Iterator it = actionFactories.iterator();
        while (it.hasNext()) {
            try {
                arrayList.addAll(((d.b) it.next()).a(response));
            } catch (Exception unused) {
            }
        }
        return arrayList;
    }
}
