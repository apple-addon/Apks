package p362rc;

import M6.d;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;
import java.util.Iterator;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.widget.pins.PinsWidgetRepository", f = "PinsWidgetRepository.kt", l = {BR.heroImageUrl}, m = "queryMissingArtworkForItem")
public final class j extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MediaLibrary f74932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Iterator f74933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CollectionItemView f74934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f74935d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f74936e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k f74937f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f74938g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, c cVar) {
        super(cVar);
        this.f74937f = kVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f74936e = obj;
        this.f74938g |= Integer.MIN_VALUE;
        k kVar = k.f74939c;
        return this.f74937f.m(null, this);
    }
}
