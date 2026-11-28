package p320pa;

import kotlin.jvm.internal.F;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.remoteclient.QueueCoordinator", f = "QueueCoordinator.kt", l = {54}, m = "getQueue")
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f68204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public F f68205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public F f68206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f68207d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f68208e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f68209f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar, c cVar) {
        super(cVar);
        this.f68208e = dVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f68207d = obj;
        this.f68209f |= Integer.MIN_VALUE;
        return this.f68208e.d(0, this);
    }
}
