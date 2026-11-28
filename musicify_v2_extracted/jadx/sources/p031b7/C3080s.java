package p031b7;

import com.apple.android.music.playback.BR;
import java.util.List;
import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: b7.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.androidauto.LibraryMediaProvider", f = "LibraryMediaProvider.kt", l = {BR.sidePadding, 401, 402, BR.skipTopPadding}, m = "provideChildrenForDownloadsLink")
public final class C3080s extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public B f35340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f35341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f35342c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f35343d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ B f35344e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f35345f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3080s(B b10, c cVar) {
        super(cVar);
        this.f35344e = b10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f35343d = obj;
        this.f35345f |= Integer.MIN_VALUE;
        return this.f35344e.j(null, 0, null, this);
    }
}
