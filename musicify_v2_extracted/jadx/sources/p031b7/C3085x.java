package p031b7;

import com.apple.android.music.playback.BR;
import java.util.List;
import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: b7.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.androidauto.LibraryMediaProvider", f = "LibraryMediaProvider.kt", l = {BR.isCollaborative, BR.isCloudIdUniversal}, m = "provideChildrenForLibraryRecentlyAdded")
public final class C3085x extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public B f35370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f35371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public B f35372c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f35373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ B f35374e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f35375f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3085x(B b10, c cVar) {
        super(cVar);
        this.f35374e = b10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f35373d = obj;
        this.f35375f |= Integer.MIN_VALUE;
        return this.f35374e.o(null, null, this);
    }
}
