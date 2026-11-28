package p031b7;

import M6.d;
import com.apple.android.medialibrary.library.MediaLibrary;
import java.util.Collection;
import java.util.Iterator;
import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: b7.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.androidauto.LibraryMediaProvider", f = "LibraryMediaProvider.kt", l = {478, 484}, m = "getArtworkUrlsFromLibrary")
public final class C3078p extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MediaLibrary f35318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f35319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Collection f35320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Iterator f35321d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d f35322e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Collection f35323f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f35324g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ B f35325h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f35326j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3078p(B b10, c cVar) {
        super(cVar);
        this.f35325h = b10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f35324g = obj;
        this.f35326j |= Integer.MIN_VALUE;
        return this.f35325h.g(null, this);
    }
}
