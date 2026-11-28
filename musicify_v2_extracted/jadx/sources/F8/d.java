package F8;

import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.download.v3.producer.DownloadablesFactoryImpl", f = "DownloadablesFactoryImpl.kt", l = {BR.itemChecked, BR.likeCount, BR.navBarHeight, BR.topPadding, 487, 498}, m = "fetchAssetData")
public final class d extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f4064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f4065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f4066c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f4067d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f4068e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p514z8.a f4069f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f4070g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f4071h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f4072j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f4073k;
    public /* synthetic */ Object l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ b f4074x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f4075y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(b bVar, p150gi.c cVar) {
        super(cVar);
        this.f4074x = bVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.f4075y |= Integer.MIN_VALUE;
        return b.a(this.f4074x, null, null, null, null, this);
    }
}
