package sa;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.Iterator;
import kotlin.Pair;

/* JADX INFO: renamed from: sa.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.remoteclient.transport.ProtoSession", m24904f = "ProtoSession.kt", m24905l = {192}, m24906m = "sendQueueUpMessages")
public final class C23142j extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C23138f f77257a;

    /* JADX INFO: renamed from: b */
    public Iterator f77258b;

    /* JADX INFO: renamed from: c */
    public Pair f77259c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f77260d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C23138f f77261e;

    /* JADX INFO: renamed from: f */
    public int f77262f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23142j(C23138f c23138f, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f77261e = c23138f;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f77260d = obj;
        this.f77262f |= Integer.MIN_VALUE;
        return this.f77261e.m29459d(this);
    }
}
