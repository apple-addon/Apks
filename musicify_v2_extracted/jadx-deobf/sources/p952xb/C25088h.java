package p952xb;

import bi.C10076o;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.apple.android.music.storeapi.protocolactions.SetCookiesProtocolAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p931wb.C24647A;
import p931wb.C24650a;
import p931wb.C24651b;
import p931wb.C24658i;
import p931wb.C24659j;
import p931wb.C24660k;
import p931wb.C24661l;
import p931wb.C24664o;
import p931wb.C24670u;
import p931wb.C24674y;
import p931wb.C24675z;

/* JADX INFO: renamed from: xb.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C25088h {

    /* JADX INFO: renamed from: a */
    public static final List<InterfaceC25084d.b> f85603a;

    static {
        C24651b.a aVar = new C24651b.a();
        C24651b.a.C26282a.f84081a.getClass();
        f85603a = C10076o.m14390t(aVar, new C24650a.a(), new C24659j.a(), new C24674y.a(), new C24664o.a(), new C24675z.a(), new SetCookiesProtocolAction.Factory(), new C24658i.a(), new C24661l.a(), new C24647A.a(), new C24660k.a(), new C24670u.a());
    }

    /* JADX INFO: renamed from: a */
    public static ArrayList m31182a(List actionFactories, Response response) {
        C19981l.m26525g(actionFactories, "actionFactories");
        ArrayList arrayList = new ArrayList();
        Iterator it = actionFactories.iterator();
        while (it.hasNext()) {
            try {
                arrayList.addAll(((InterfaceC25084d.b) it.next()).mo19215a(response));
            } catch (Exception unused) {
            }
        }
        return arrayList;
    }
}
