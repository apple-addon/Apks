package p726k3;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: k3.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.glance.state.GlanceState", m24904f = "GlanceStateDefinition.kt", m24905l = {C13449BR.duration, C13449BR.duration}, m24906m = "updateValue", m24907v = 1)
public final class C19669e<T> extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public InterfaceC21237p f63460a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f63461b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C19670f f63462c;

    /* JADX INFO: renamed from: d */
    public int f63463d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19669e(C19670f c19670f, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f63462c = c19670f;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f63461b = obj;
        this.f63463d |= Integer.MIN_VALUE;
        return this.f63462c.m26251d(null, null, null, null, this);
    }
}
