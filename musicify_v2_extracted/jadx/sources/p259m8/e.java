package p259m8;

import D1.v;
import Dh.g;
import J3.C1366x;
import com.apple.android.music.model.Follow;
import com.apple.android.music.model.FollowsResponse;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p224kb.C5253g;
import p522zh.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile e f65166c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile HashSet f65167a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f65168b = new a();

    /* JADX INFO: compiled from: MusicApp */
    public class a implements g<FollowsResponse, m<FollowsResponse>> {
        public a() {
        }

        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public final m<FollowsResponse> mo3apply(FollowsResponse followsResponse) throws Throwable {
            FollowsResponse followsResponse2 = followsResponse;
            if (e.this.f65167a == null) {
                e.this.f65167a = new HashSet();
            }
            List<Follow> follows = followsResponse2.getFollows();
            if (follows.isEmpty()) {
                return m.g(followsResponse2);
            }
            Iterator<Follow> it = follows.iterator();
            while (it.hasNext()) {
                e.this.f65167a.add(it.next().getId());
            }
            e eVar = e.this;
            String id2 = ((Follow) C1366x.b(1, follows)).getId();
            eVar.getClass();
            return e.a(id2).f(this);
        }
    }

    public static Mh.a a(String str) {
        return new Mh.a(new C5253g(String.valueOf(Long.valueOf(v.e().a().dsid())), str));
    }

    public static synchronized e b() {
        try {
            if (f65166c == null) {
                f65166c = new e();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f65166c;
    }
}
