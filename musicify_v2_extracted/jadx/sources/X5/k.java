package X5;

import android.graphics.Bitmap;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "coil.RealImageLoader", f = "RealImageLoader.kt", l = {BR.heroArtwork, BR.hideSeparator, BR.highlighted}, m = "executeMain")
public final class k extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n f25819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p178i6.m f25820b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p178i6.g f25821c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f25822d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Bitmap f25823e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f25824f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ n f25825g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f25826h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(n nVar, p150gi.c cVar) {
        super(cVar);
        this.f25825g = nVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f25824f = obj;
        this.f25826h |= Integer.MIN_VALUE;
        return n.c(this.f25825g, null, 0, this);
    }
}
