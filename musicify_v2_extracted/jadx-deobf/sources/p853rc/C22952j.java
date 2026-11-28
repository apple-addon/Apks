package p853rc;

import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.Iterator;
import p259M6.C3651d;

/* JADX INFO: renamed from: rc.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.widget.pins.PinsWidgetRepository", m24904f = "PinsWidgetRepository.kt", m24905l = {C13449BR.heroImageUrl}, m24906m = "queryMissingArtworkForItem")
public final class C22952j extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public MediaLibrary f76654a;

    /* JADX INFO: renamed from: b */
    public Iterator f76655b;

    /* JADX INFO: renamed from: c */
    public CollectionItemView f76656c;

    /* JADX INFO: renamed from: d */
    public C3651d f76657d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f76658e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C22953k f76659f;

    /* JADX INFO: renamed from: g */
    public int f76660g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22952j(C22953k c22953k, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f76659f = c22953k;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f76658e = obj;
        this.f76660g |= Integer.MIN_VALUE;
        C22953k c22953k = C22953k.f76661c;
        return this.f76659f.m29270m(null, this);
    }
}
