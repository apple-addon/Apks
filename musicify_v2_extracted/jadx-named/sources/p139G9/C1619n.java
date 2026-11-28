package p139G9;

import com.apple.android.music.mediaapi.models.anthem.Revision;
import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: renamed from: G9.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.medialibrary.playlistedit.anthem.AnthemSessionManagerImpl", m24904f = "AnthemSessionManagerImpl.kt", m24905l = {C13449BR.isTitleEditable, C13449BR.labelColor}, m24906m = "resolveMediaEntitiesForRevisionTracks")
public final class C1619n extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C1612g f5234a;

    /* JADX INFO: renamed from: b */
    public Revision f5235b;

    /* JADX INFO: renamed from: c */
    public List f5236c;

    /* JADX INFO: renamed from: d */
    public Object f5237d;

    /* JADX INFO: renamed from: e */
    public ArrayList f5238e;

    /* JADX INFO: renamed from: f */
    public LinkedHashMap f5239f;

    /* JADX INFO: renamed from: g */
    public /* synthetic */ Object f5240g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C1612g f5241h;

    /* JADX INFO: renamed from: j */
    public int f5242j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1619n(C1612g c1612g, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f5241h = c1612g;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f5240g = obj;
        this.f5242j |= Integer.MIN_VALUE;
        return this.f5241h.m2709i(null, this);
    }
}
