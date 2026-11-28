package ne;

import android.accounts.Account;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p108F.C1201b;
import p391Se.C6194a;

/* JADX INFO: renamed from: ne.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20838d {

    /* JADX INFO: renamed from: a */
    public final Account f67624a;

    /* JADX INFO: renamed from: b */
    public final Set f67625b;

    /* JADX INFO: renamed from: c */
    public final Set f67626c;

    /* JADX INFO: renamed from: d */
    public final Map f67627d;

    /* JADX INFO: renamed from: e */
    public final String f67628e;

    /* JADX INFO: renamed from: f */
    public final String f67629f;

    /* JADX INFO: renamed from: g */
    public final C6194a f67630g;

    /* JADX INFO: renamed from: h */
    public Integer f67631h;

    /* JADX INFO: renamed from: ne.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public Account f67632a;

        /* JADX INFO: renamed from: b */
        public C1201b f67633b;

        /* JADX INFO: renamed from: c */
        public String f67634c;

        /* JADX INFO: renamed from: d */
        public String f67635d;
    }

    public C20838d(Account account, Set set, String str, String str2) {
        C6194a c6194a = C6194a.f20885a;
        this.f67624a = account;
        Set setUnmodifiableSet = set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
        this.f67625b = setUnmodifiableSet;
        Map map = Collections.EMPTY_MAP;
        this.f67627d = map;
        this.f67628e = str;
        this.f67629f = str2;
        this.f67630g = c6194a;
        HashSet hashSet = new HashSet(setUnmodifiableSet);
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((C20863t) it.next()).getClass();
            hashSet.addAll(null);
        }
        this.f67626c = Collections.unmodifiableSet(hashSet);
    }
}
