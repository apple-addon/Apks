package p139G9;

import com.apple.android.music.mediaapi.models.anthem.AnthemResponse;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p222K9.EnumC3244a;

/* JADX INFO: renamed from: G9.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.medialibrary.playlistedit.anthem.AnthemSessionManagerImpl", m24904f = "AnthemSessionManagerImpl.kt", m24905l = {80, 86}, m24906m = "queryAnthem")
public final class C1616k extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C1612g f5213a;

    /* JADX INFO: renamed from: b */
    public EnumC3244a f5214b;

    /* JADX INFO: renamed from: c */
    public AnthemResponse f5215c;

    /* JADX INFO: renamed from: d */
    public C1607b f5216d;

    /* JADX INFO: renamed from: e */
    public C1611f f5217e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f5218f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C1612g f5219g;

    /* JADX INFO: renamed from: h */
    public int f5220h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1616k(C1612g c1612g, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f5219g = c1612g;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f5218f = obj;
        this.f5220h |= Integer.MIN_VALUE;
        return this.f5219g.m2706f(null, null, null, null, null, null, null, null, null, this);
    }
}
