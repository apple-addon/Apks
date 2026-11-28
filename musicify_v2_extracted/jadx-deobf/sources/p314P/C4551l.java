package p314P;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.jvm.internal.C19961C;
import p170I.C2131n;

/* JADX INFO: renamed from: P.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt", m24904f = "SnapFlingBehavior.kt", m24905l = {C13449BR.numOfItems}, m24906m = "animateDecay", m24907v = 1)
public final class C4551l extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public float f15421a;

    /* JADX INFO: renamed from: b */
    public C2131n f15422b;

    /* JADX INFO: renamed from: c */
    public C19961C f15423c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f15424d;

    /* JADX INFO: renamed from: e */
    public int f15425e;

    public C4551l() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f15424d = obj;
        this.f15425e |= Integer.MIN_VALUE;
        return C4553n.m6856a(null, 0.0f, null, null, null, this);
    }
}
