package p853rc;

import android.content.Context;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: rc.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.widget.pins.PinsWidget", m24904f = "PinsWidget.kt", m24905l = {51, 78}, m24906m = "provideGlance")
public final class C22943a extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Context f76621a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f76622b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C22946d f76623c;

    /* JADX INFO: renamed from: d */
    public int f76624d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22943a(C22946d c22946d, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f76623c = c22946d;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f76622b = obj;
        this.f76624d |= Integer.MIN_VALUE;
        return this.f76623c.mo10643e(null, null, this);
    }
}
