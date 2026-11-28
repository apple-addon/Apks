package p031b7;

import com.apple.android.music.playback.BR;
import java.util.List;
import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: b7.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.androidauto.LibraryMediaProvider", f = "LibraryMediaProvider.kt", l = {BR.textColorOverride, BR.textColor}, m = "provideChildrenForLibraryPlaylists")
public final class C3084w extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f35365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public B f35366b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f35367c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ B f35368d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f35369e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3084w(B b10, c cVar) {
        super(cVar);
        this.f35368d = b10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f35367c = obj;
        this.f35369e |= Integer.MIN_VALUE;
        return this.f35368d.n(null, null, false, this);
    }
}
