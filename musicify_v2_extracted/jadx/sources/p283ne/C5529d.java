package p283ne;

import F.C1094b;
import android.accounts.Account;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: ne.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5529d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Account f65967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f65968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f65969c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f65970d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f65971e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f65972f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Se.a f65973g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Integer f65974h;

    /* JADX INFO: renamed from: ne.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Account f65975a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public C1094b f65976b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f65977c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f65978d;
    }

    public C5529d(Account account, Set set, String str, String str2) {
        Se.a aVar = Se.a.f20623a;
        this.f65967a = account;
        Set setUnmodifiableSet = set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
        this.f65968b = setUnmodifiableSet;
        Map map = Collections.EMPTY_MAP;
        this.f65970d = map;
        this.f65971e = str;
        this.f65972f = str2;
        this.f65973g = aVar;
        HashSet hashSet = new HashSet(setUnmodifiableSet);
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((C5544t) it.next()).getClass();
            hashSet.addAll(null);
        }
        this.f65969c = Collections.unmodifiableSet(hashSet);
    }
}
