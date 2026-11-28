package p457wb;

import Zj.a;
import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: wb.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.storeapi.protocolactions.AnisetteProtocolAction", f = "AnisetteProtocolAction.kt", l = {BR.isPlaying, 91, 93}, m = "execute")
public final class C6710c extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C6709b f82238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f82239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f82240c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C6709b f82241d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f82242e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6710c(C6709b c6709b, c cVar) {
        super(cVar);
        this.f82241d = c6709b;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f82240c = obj;
        this.f82242e |= Integer.MIN_VALUE;
        return this.f82241d.a(null, this);
    }
}
