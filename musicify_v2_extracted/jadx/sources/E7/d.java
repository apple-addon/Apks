package E7;

import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection2.helper.CollectionArtworkResolver", f = "CollectionArtworkResolver.kt", l = {BR.sharingCharLimit}, m = "populateLibraryArtwork")
public final class d extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArtworkVariantType f3211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f3212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f3213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3214d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(c cVar, p150gi.c cVar2) {
        super(cVar2);
        this.f3213c = cVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f3212b = obj;
        this.f3214d |= Integer.MIN_VALUE;
        return this.f3213c.b(null, null, this);
    }
}
