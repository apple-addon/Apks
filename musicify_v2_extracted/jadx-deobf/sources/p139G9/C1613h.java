package p139G9;

import com.apple.android.music.mediaapi.models.anthem.Revision;
import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: G9.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.medialibrary.playlistedit.anthem.AnthemSessionManagerImpl", m24904f = "AnthemSessionManagerImpl.kt", m24905l = {C13449BR.highlighted}, m24906m = "createAnthemRevisionDataIfExists")
public final class C1613h extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C1612g f5201a;

    /* JADX INFO: renamed from: b */
    public Revision f5202b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f5203c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C1612g f5204d;

    /* JADX INFO: renamed from: e */
    public int f5205e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1613h(C1612g c1612g, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f5204d = c1612g;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f5203c = obj;
        this.f5205e |= Integer.MIN_VALUE;
        return this.f5204d.m2703a(null, this);
    }
}
