package p298O4;

import android.os.Bundle;
import bi.C10075n;
import bi.C10083v;
import bi.C10085x;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p025B3.C0236h;
import p035Bd.C0354c;
import p728k5.C19676b;
import p728k5.C19680f;

/* JADX INFO: renamed from: O4.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4382o extends AbstractC4373f<List<? extends Long>> {
    @Override // p298O4.AbstractC4357N
    /* JADX INFO: renamed from: a */
    public final Object mo6680a(String key, Bundle bundle) {
        C19981l.m26525g(bundle, "bundle");
        C19981l.m26525g(key, "key");
        if (!bundle.containsKey(key) || C19676b.m26256d(key, bundle)) {
            return null;
        }
        long[] longArray = bundle.getLongArray(key);
        if (longArray != null) {
            return C10075n.m14378l0(longArray);
        }
        C0236h.m493n(key);
        throw null;
    }

    @Override // p298O4.AbstractC4357N
    /* JADX INFO: renamed from: b */
    public final String mo6681b() {
        return "List<Long>";
    }

    @Override // p298O4.AbstractC4357N
    /* JADX INFO: renamed from: c */
    public final Object mo6682c(Object obj, String str) {
        List list = (List) obj;
        C4383p c4383p = AbstractC4357N.f14863f;
        if (list == null) {
            return C0354c.m568l(c4383p.mo6688g(str));
        }
        return C10083v.m14465u0(C0354c.m568l(c4383p.mo6688g(str)), list);
    }

    @Override // p298O4.AbstractC4357N
    /* JADX INFO: renamed from: d */
    public final Object mo6688g(String value) {
        C19981l.m26525g(value, "value");
        return C0354c.m568l(AbstractC4357N.f14863f.mo6688g(value));
    }

    @Override // p298O4.AbstractC4357N
    /* JADX INFO: renamed from: e */
    public final void mo6684e(Bundle bundle, String key, Object obj) {
        List list = (List) obj;
        C19981l.m26525g(key, "key");
        if (list != null) {
            bundle.putLongArray(key, C10083v.m14427N0(list));
        } else {
            C19680f.m26264a(key, bundle);
        }
    }

    @Override // p298O4.AbstractC4373f
    /* JADX INFO: renamed from: g */
    public final /* bridge */ /* synthetic */ List<? extends Long> mo6708g() {
        return C10085x.f36819a;
    }
}
