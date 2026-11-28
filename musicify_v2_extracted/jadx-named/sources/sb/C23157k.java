package sb;

import bi.C10083v;
import com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p149Gj.C1708A;
import p721jk.C19591l;
import p721jk.C19600u;
import p721jk.InterfaceC19592m;

/* JADX INFO: renamed from: sb.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23157k implements InterfaceC19592m {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f77328a = 0;

    @Override // p721jk.InterfaceC19592m
    /* JADX INFO: renamed from: b */
    public final List<C19591l> mo5745b(C19600u url) {
        C19981l.m26525g(url, "url");
        long jDsid = C0767v.m1394e().m26791a().dsid();
        CookieStoreInterface cookieStoreInterfaceM26793e = C0767v.m1394e().m26793e();
        try {
            String string = new URL(url.f63055i).toString();
            C19981l.m26524f(string, "toString(...)");
            List<String> listM2870a0 = C1708A.m2870a0(CookieStoreInterface.DefaultImpls.getCookieForHttpHeader$default(cookieStoreInterfaceM26793e, string, jDsid, null, 4, null), new String[]{";"}, 6);
            ArrayList arrayList = new ArrayList();
            for (String str : listM2870a0) {
                Pattern pattern = C19591l.f63006j;
                C19591l c19591lM26012b = C19591l.b.m26012b(url, str);
                if (c19591lM26012b != null) {
                    arrayList.add(c19591lM26012b);
                }
            }
            arrayList.size();
            C10083v.m14454j0(arrayList, ">>>, <<<", "<<<", ">>>", null, 56);
            return arrayList;
        } catch (MalformedURLException e10) {
            throw new RuntimeException(e10);
        }
    }

    @Override // p721jk.InterfaceC19592m
    /* JADX INFO: renamed from: c */
    public final void mo5746c(C19600u url, List<C19591l> list) {
        C19981l.m26525g(url, "url");
    }
}
