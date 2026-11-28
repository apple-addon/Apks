package p457wb;

import Bd.c;
import D1.v;
import Gj.w;
import com.apple.android.music.storeapi.model.Account;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.DeviceStoreKeys;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import p042bi.x;
import p203jb.i;
import p476xb.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class y implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82295a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends d.b {
        @Override // xb.d.b
        public final List<d> a(Response response) {
            Pair<? extends String, ? extends Object> next;
            Iterator<Pair<? extends String, ? extends Object>> it = response.getHeaders().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!w.y(next.getFirst(), AppleHeaderName.XSetAppleStoreFront, true));
            Pair<? extends String, ? extends Object> pair = next;
            if (pair != null) {
                Object second = pair.getSecond();
                String str = second instanceof String ? (String) second : null;
                if (str != null) {
                    return c.l(new y(str));
                }
            }
            return x.f36258a;
        }
    }

    public y(String str) {
        this.f82295a = str;
    }

    @Override // p476xb.d
    public final Object a(p476xb.a aVar, p150gi.c cVar) {
        DeviceStoreInterface deviceStoreInterfaceF = v.e().f();
        String str = this.f82295a;
        deviceStoreInterfaceF.setValueForKey(DeviceStoreKeys.StoreFrontIdentifier, str);
        Account accountActiveAccount = v.e().a().activeAccount();
        if (accountActiveAccount != null) {
            accountActiveAccount.setStoreFront(str);
            v.e().a().addAccount(accountActiveAccount);
        }
        i.f61050a.getClass();
        i.a();
        return d.a.Success;
    }

    @Override // p476xb.d
    public final d.c type() {
        return d.c.SetStoreFront;
    }
}
