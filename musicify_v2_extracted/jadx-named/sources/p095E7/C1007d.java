package p095E7;

import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: E7.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.collection2.helper.CollectionArtworkResolver", m24904f = "CollectionArtworkResolver.kt", m24905l = {C13449BR.sharingCharLimit}, m24906m = "populateLibraryArtwork")
public final class C1007d extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public ArtworkVariantType f3216a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f3217b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1006c f3218c;

    /* JADX INFO: renamed from: d */
    public int f3219d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1007d(C1006c c1006c, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f3218c = c1006c;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f3217b = obj;
        this.f3219d |= Integer.MIN_VALUE;
        return this.f3218c.m1731b(null, null, this);
    }
}
