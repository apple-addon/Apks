package p764m8;

import com.apple.android.music.model.Follow;
import com.apple.android.music.model.FollowsResponse;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p067D1.C0767v;
import p083Dh.InterfaceC0875g;
import p1000zh.AbstractC25927m;
import p195J3.C2533x;
import p270Mh.C3747a;
import p734kb.C19893g;

/* JADX INFO: renamed from: m8.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20596e {

    /* JADX INFO: renamed from: c */
    public static volatile C20596e f66818c;

    /* JADX INFO: renamed from: a */
    public volatile HashSet f66819a = new HashSet();

    /* JADX INFO: renamed from: b */
    public final a f66820b = new a();

    /* JADX INFO: renamed from: m8.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC0875g<FollowsResponse, AbstractC25927m<FollowsResponse>> {
        public a() {
        }

        @Override // p083Dh.InterfaceC0875g
        /* JADX INFO: renamed from: apply */
        public final AbstractC25927m<FollowsResponse> mo32311apply(FollowsResponse followsResponse) throws Throwable {
            FollowsResponse followsResponse2 = followsResponse;
            if (C20596e.this.f66819a == null) {
                C20596e.this.f66819a = new HashSet();
            }
            List<Follow> follows = followsResponse2.getFollows();
            if (follows.isEmpty()) {
                return AbstractC25927m.m32287g(followsResponse2);
            }
            Iterator<Follow> it = follows.iterator();
            while (it.hasNext()) {
                C20596e.this.f66819a.add(it.next().getId());
            }
            C20596e c20596e = C20596e.this;
            String id2 = ((Follow) C2533x.m4042b(1, follows)).getId();
            c20596e.getClass();
            return C20596e.m27139a(id2).m32292f(this);
        }
    }

    /* JADX INFO: renamed from: a */
    public static C3747a m27139a(String str) {
        return new C3747a(new C19893g(String.valueOf(Long.valueOf(C0767v.m1394e().m26791a().dsid())), str));
    }

    /* JADX INFO: renamed from: b */
    public static synchronized C20596e m27140b() {
        try {
            if (f66818c == null) {
                f66818c = new C20596e();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f66818c;
    }
}
