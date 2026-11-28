package p031b7;

import com.apple.android.music.playback.BR;
import java.util.List;
import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: b7.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.androidauto.LibraryMediaProvider", f = "LibraryMediaProvider.kt", l = {BR.live, BR.lines, BR.margin}, m = "provideChildrenForLibraryArtists")
public final class C3083v extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f35360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public B f35361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f35362c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ B f35363d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f35364e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3083v(B b10, c cVar) {
        super(cVar);
        this.f35363d = b10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f35362c = obj;
        this.f35364e |= Integer.MIN_VALUE;
        return this.f35363d.m(null, 0, null, false, this);
    }
}
