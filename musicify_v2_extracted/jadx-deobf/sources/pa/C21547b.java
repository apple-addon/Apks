package pa;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.jvm.internal.C19964F;

/* JADX INFO: renamed from: pa.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.remoteclient.QueueCoordinator", m24904f = "QueueCoordinator.kt", m24905l = {54}, m24906m = "getQueue")
public final class C21547b extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C21549d f69891a;

    /* JADX INFO: renamed from: b */
    public C19964F f69892b;

    /* JADX INFO: renamed from: c */
    public C19964F f69893c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f69894d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C21549d f69895e;

    /* JADX INFO: renamed from: f */
    public int f69896f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21547b(C21549d c21549d, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f69895e = c21549d;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f69894d = obj;
        this.f69896f |= Integer.MIN_VALUE;
        return this.f69895e.m28242d(0, this);
    }
}
