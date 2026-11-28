package p474x9;

import E8.g;
import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: x9.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiBrowseImpl", f = "MediaApiBrowseImpl.kt", l = {BR.hasVariation, BR.hideSeparatorItemAtPosition, BR.highlighted, BR.highlighted}, m = "getEditorialGrouping")
public final class C6803i extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f83450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f83451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f83452c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f83453d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f83454e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f83455f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6803i(g gVar, c cVar) {
        super(cVar);
        this.f83454e = gVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f83453d = obj;
        this.f83455f |= Integer.MIN_VALUE;
        return this.f83454e.b(null, null, null, null, null, null, null, this);
    }
}
