package p019ah;

import Zj.a;
import java.util.Iterator;
import java.util.Map;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@e(c = "com.google.firebase.sessions.api.FirebaseSessionsDependencies", f = "FirebaseSessionsDependencies.kt", l = {124}, m = "getRegisteredSubscribers$com_google_firebase_firebase_sessions")
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map f29079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Iterator f29080b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c.a f29081c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f29082d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map f29083e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f29084f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f29085g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ a f29086h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f29087j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(a aVar, c cVar) {
        super(cVar);
        this.f29086h = aVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f29085g = obj;
        this.f29087j |= Integer.MIN_VALUE;
        return this.f29086h.b(this);
    }
}
