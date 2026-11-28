package p293O;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.jvm.internal.C19963E;

/* JADX INFO: renamed from: O.h1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.ScrollingLogic", m24904f = "Scrollable.kt", m24905l = {857}, m24906m = "doFlingAnimation-QWom1Mo", m24907v = 1)
public final class C4217h1 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C19963E f14188a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f14189b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C4232m1 f14190c;

    /* JADX INFO: renamed from: d */
    public int f14191d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4217h1(C4232m1 c4232m1, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f14190c = c4232m1;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f14189b = obj;
        this.f14191d |= Integer.MIN_VALUE;
        return this.f14190c.m6386a(0L, this);
    }
}
