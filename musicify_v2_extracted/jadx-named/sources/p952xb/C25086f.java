package p952xb;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19960B;

/* JADX INFO: renamed from: xb.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.protocolactions.engine.ProtocolActionsExecutor", m24904f = "ProtocolActionsExecutor.kt", m24905l = {17}, m24906m = "execute")
public final class C25086f extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C25087g f85593a;

    /* JADX INFO: renamed from: b */
    public List f85594b;

    /* JADX INFO: renamed from: c */
    public C25081a f85595c;

    /* JADX INFO: renamed from: d */
    public C19960B f85596d;

    /* JADX INFO: renamed from: e */
    public Iterator f85597e;

    /* JADX INFO: renamed from: f */
    public InterfaceC25084d f85598f;

    /* JADX INFO: renamed from: g */
    public /* synthetic */ Object f85599g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C25087g f85600h;

    /* JADX INFO: renamed from: j */
    public int f85601j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25086f(C25087g c25087g, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f85600h = c25087g;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f85599g = obj;
        this.f85601j |= Integer.MIN_VALUE;
        return this.f85600h.m31181a(null, null, this);
    }
}
