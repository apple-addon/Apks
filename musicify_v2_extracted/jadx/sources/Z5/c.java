package Z5;

import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "coil.decode.BitmapFactoryDecoder", f = "BitmapFactoryDecoder.kt", l = {BR.isInitialized, 46}, m = "decode")
public final class c extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f28161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Zj.i f28162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f28163c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f28164d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f28165e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(b bVar, p150gi.c cVar) {
        super(cVar);
        this.f28164d = bVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f28163c = obj;
        this.f28165e |= Integer.MIN_VALUE;
        return this.f28164d.a(this);
    }
}
