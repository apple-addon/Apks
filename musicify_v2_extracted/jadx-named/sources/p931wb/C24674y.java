package p931wb;

import bi.C10085x;
import com.apple.android.music.storeapi.model.Account;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.DeviceStoreKeys;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface;
import gi.AbstractC18775c;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import p035Bd.C0354c;
import p067D1.C0767v;
import p149Gj.C1732w;
import p713jb.C19484i;
import p952xb.C25081a;
import p952xb.InterfaceC25084d;

/* JADX INFO: renamed from: wb.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C24674y implements InterfaceC25084d {

    /* JADX INFO: renamed from: a */
    public final String f84139a;

    /* JADX INFO: renamed from: wb.y$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends InterfaceC25084d.b {
        @Override // p952xb.InterfaceC25084d.b
        /* JADX INFO: renamed from: a */
        public final List<InterfaceC25084d> mo19215a(Response response) {
            Pair<? extends String, ? extends Object> next;
            Iterator<Pair<? extends String, ? extends Object>> it = response.getHeaders().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!C1732w.m2980y(next.getFirst(), AppleHeaderName.XSetAppleStoreFront, true));
            Pair<? extends String, ? extends Object> pair = next;
            if (pair != null) {
                Object second = pair.getSecond();
                String str = second instanceof String ? (String) second : null;
                if (str != null) {
                    return C0354c.m568l(new C24674y(str));
                }
            }
            return C10085x.f36819a;
        }
    }

    public C24674y(String str) {
        this.f84139a = str;
    }

    @Override // p952xb.InterfaceC25084d
    /* JADX INFO: renamed from: a */
    public final Object mo19214a(C25081a c25081a, AbstractC18775c abstractC18775c) {
        DeviceStoreInterface deviceStoreInterfaceM26794f = C0767v.m1394e().m26794f();
        String str = this.f84139a;
        deviceStoreInterfaceM26794f.setValueForKey(DeviceStoreKeys.StoreFrontIdentifier, str);
        Account accountActiveAccount = C0767v.m1394e().m26791a().activeAccount();
        if (accountActiveAccount != null) {
            accountActiveAccount.setStoreFront(str);
            C0767v.m1394e().m26791a().addAccount(accountActiveAccount);
        }
        C19484i.f62639a.getClass();
        C19484i.m25839a();
        return InterfaceC25084d.a.Success;
    }

    @Override // p952xb.InterfaceC25084d
    public final InterfaceC25084d.c type() {
        return InterfaceC25084d.c.SetStoreFront;
    }
}
