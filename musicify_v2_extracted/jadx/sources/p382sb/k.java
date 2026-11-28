package p382sb;

import D1.v;
import Gj.A;
import com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import jk.l;
import jk.m;
import jk.u;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class k implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f75594a = 0;

    @Override // jk.m
    public final List<l> b(u url) {
        kotlin.jvm.internal.l.g(url, "url");
        long jDsid = v.e().a().dsid();
        CookieStoreInterface cookieStoreInterfaceE = v.e().e();
        try {
            String string = new URL(url.f61460i).toString();
            kotlin.jvm.internal.l.f(string, "toString(...)");
            List<String> listA0 = A.a0(CookieStoreInterface.DefaultImpls.getCookieForHttpHeader$default(cookieStoreInterfaceE, string, jDsid, null, 4, null), new String[]{";"}, 6);
            ArrayList arrayList = new ArrayList();
            for (String str : listA0) {
                Pattern pattern = l.f61412j;
                l lVarB = l.b.b(url, str);
                if (lVarB != null) {
                    arrayList.add(lVarB);
                }
            }
            arrayList.size();
            p042bi.v.j0(arrayList, ">>>, <<<", "<<<", ">>>", null, 56);
            return arrayList;
        } catch (MalformedURLException e10) {
            throw new RuntimeException(e10);
        }
    }

    @Override // jk.m
    public final void c(u url, List<l> list) {
        kotlin.jvm.internal.l.g(url, "url");
    }
}
