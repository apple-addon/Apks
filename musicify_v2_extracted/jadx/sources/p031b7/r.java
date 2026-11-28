package p031b7;

import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.playback.BR;
import java.util.List;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.androidauto.LibraryMediaProvider", f = "LibraryMediaProvider.kt", l = {BR.pointerHeight, BR.popular, 389}, m = "provideChildrenForDownloads")
public final class r extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public B f35332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f35333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MediaLibrary f35334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f35335d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f35336e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f35337f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ B f35338g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f35339h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(B b10, c cVar) {
        super(cVar);
        this.f35338g = b10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f35337f = obj;
        this.f35339h |= Integer.MIN_VALUE;
        return this.f35338g.i(null, 0, null, this);
    }
}
