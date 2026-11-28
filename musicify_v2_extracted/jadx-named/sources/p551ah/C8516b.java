package p551ah;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.Iterator;
import java.util.Map;
import p537Zj.InterfaceC8346a;

/* JADX INFO: renamed from: ah.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "com.google.firebase.sessions.api.FirebaseSessionsDependencies", m24904f = "FirebaseSessionsDependencies.kt", m24905l = {124}, m24906m = "getRegisteredSubscribers$com_google_firebase_firebase_sessions")
public final class C8516b extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Map f29493a;

    /* JADX INFO: renamed from: b */
    public Iterator f29494b;

    /* JADX INFO: renamed from: c */
    public InterfaceC8517c.a f29495c;

    /* JADX INFO: renamed from: d */
    public InterfaceC8346a f29496d;

    /* JADX INFO: renamed from: e */
    public Map f29497e;

    /* JADX INFO: renamed from: f */
    public Object f29498f;

    /* JADX INFO: renamed from: g */
    public /* synthetic */ Object f29499g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C8515a f29500h;

    /* JADX INFO: renamed from: j */
    public int f29501j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8516b(C8515a c8515a, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f29500h = c8515a;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f29499g = obj;
        this.f29501j |= Integer.MIN_VALUE;
        return this.f29500h.m11025b(this);
    }
}
