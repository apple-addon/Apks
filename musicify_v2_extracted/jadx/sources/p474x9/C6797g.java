package p474x9;

import E8.g;
import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: x9.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiBrowseImpl", f = "MediaApiBrowseImpl.kt", l = {BR.hasVariation, BR.hideSeparatorItemAtPosition, BR.highlighted, BR.highlighted}, m = "fromPath")
public final class C6797g extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f83423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f83424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f83425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f83426d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f83427e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f83428f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6797g(g gVar, c cVar) {
        super(cVar);
        this.f83427e = gVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f83426d = obj;
        this.f83428f |= Integer.MIN_VALUE;
        return this.f83427e.a(null, null, null, null, null, this);
    }
}
