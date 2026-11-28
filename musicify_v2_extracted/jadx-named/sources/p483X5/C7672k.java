package p483X5;

import android.graphics.Bitmap;
import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p688i6.C19102g;
import p688i6.InterfaceC19108m;

/* JADX INFO: renamed from: X5.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "coil.RealImageLoader", m24904f = "RealImageLoader.kt", m24905l = {C13449BR.heroArtwork, C13449BR.hideSeparator, C13449BR.highlighted}, m24906m = "executeMain")
public final class C7672k extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C7675n f26168a;

    /* JADX INFO: renamed from: b */
    public InterfaceC19108m f26169b;

    /* JADX INFO: renamed from: c */
    public C19102g f26170c;

    /* JADX INFO: renamed from: d */
    public InterfaceC7664c f26171d;

    /* JADX INFO: renamed from: e */
    public Bitmap f26172e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f26173f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C7675n f26174g;

    /* JADX INFO: renamed from: h */
    public int f26175h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7672k(C7675n c7675n, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f26174g = c7675n;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f26173f = obj;
        this.f26175h |= Integer.MIN_VALUE;
        return C7675n.m10208c(this.f26174g, null, 0, this);
    }
}
