package p139G9;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: G9.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.medialibrary.playlistedit.anthem.AnthemSessionManagerImpl", m24904f = "AnthemSessionManagerImpl.kt", m24905l = {C13449BR.maxLevelText}, m24906m = "queryLocalLibrary")
public final class C1618m extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C1612g f5226a;

    /* JADX INFO: renamed from: b */
    public List f5227b;

    /* JADX INFO: renamed from: c */
    public List f5228c;

    /* JADX INFO: renamed from: d */
    public Map f5229d;

    /* JADX INFO: renamed from: e */
    public HashSet f5230e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f5231f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C1612g f5232g;

    /* JADX INFO: renamed from: h */
    public int f5233h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1618m(C1612g c1612g, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f5232g = c1612g;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f5231f = obj;
        this.f5233h |= Integer.MIN_VALUE;
        return this.f5232g.m2708h(null, null, null, this);
    }
}
