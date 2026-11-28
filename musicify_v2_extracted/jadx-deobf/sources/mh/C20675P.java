package mh;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: mh.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "dev.chrisbanes.haze.RenderScriptBlurEffect", m24904f = "RenderScriptBlurEffect.kt", m24905l = {C13449BR.iconDrawable, C13449BR.imageWidth}, m24906m = "updateSurface")
public final class C20675P extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C20672M f67177a;

    /* JADX INFO: renamed from: b */
    public Object f67178b;

    /* JADX INFO: renamed from: c */
    public Object f67179c;

    /* JADX INFO: renamed from: d */
    public Object f67180d;

    /* JADX INFO: renamed from: e */
    public String f67181e;

    /* JADX INFO: renamed from: f */
    public float f67182f;

    /* JADX INFO: renamed from: g */
    public int f67183g;

    /* JADX INFO: renamed from: h */
    public /* synthetic */ Object f67184h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C20672M f67185j;

    /* JADX INFO: renamed from: k */
    public int f67186k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20675P(C20672M c20672m, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f67185j = c20672m;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f67184h = obj;
        this.f67186k |= Integer.MIN_VALUE;
        return C20672M.m27230c(this.f67185j, null, 0.0f, this);
    }
}
