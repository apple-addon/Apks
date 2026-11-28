package p031b7;

import com.apple.android.music.playback.BR;
import java.util.List;
import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: b7.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.androidauto.LibraryMediaProvider", f = "LibraryMediaProvider.kt", l = {BR.normalScale, BR.nonProfileFollowButtonText}, m = "provideChildrenForLibraryAlbums")
public final class C3082u extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f35355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public B f35356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f35357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ B f35358d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f35359e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3082u(B b10, c cVar) {
        super(cVar);
        this.f35358d = b10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f35357c = obj;
        this.f35359e |= Integer.MIN_VALUE;
        return this.f35358d.l(null, null, false, this);
    }
}
