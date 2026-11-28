package p139G9;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.List;

/* JADX INFO: renamed from: G9.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.medialibrary.playlistedit.anthem.AnthemSessionManagerImpl", m24904f = "AnthemSessionManagerImpl.kt", m24905l = {C13449BR.secondarySubTitle}, m24906m = "queryIds")
public final class C1617l extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C1612g f5221a;

    /* JADX INFO: renamed from: b */
    public List f5222b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f5223c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C1612g f5224d;

    /* JADX INFO: renamed from: e */
    public int f5225e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1617l(C1612g c1612g, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f5224d = c1612g;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f5223c = obj;
        this.f5225e |= Integer.MIN_VALUE;
        return this.f5224d.m2707g(null, null, this);
    }
}
