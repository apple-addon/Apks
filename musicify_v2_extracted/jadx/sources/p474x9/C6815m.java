package p474x9;

import E8.g;
import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: x9.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiBrowseImpl", f = "MediaApiBrowseImpl.kt", l = {BR.hasVariation, BR.hideSeparatorItemAtPosition, BR.highlighted, BR.highlighted}, m = "getMultiplex")
public final class C6815m extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f83502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f83503b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f83504c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f83505d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f83506e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f83507f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6815m(g gVar, c cVar) {
        super(cVar);
        this.f83506e = gVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f83505d = obj;
        this.f83507f |= Integer.MIN_VALUE;
        return this.f83506e.d(null, null, null, null, null, null, this);
    }
}
