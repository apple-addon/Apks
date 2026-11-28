package p118F9;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: F9.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.medialibrary.helpers.PinsHelper", m24904f = "PinsHelper.kt", m24905l = {84}, m24906m = "submitPinsChanges")
public final class C1372r extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f4152a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1371q f4153b;

    /* JADX INFO: renamed from: c */
    public int f4154c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1372r(C1371q c1371q, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f4153b = c1371q;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f4152a = obj;
        this.f4154c |= Integer.MIN_VALUE;
        return this.f4153b.m2331b(null, null, this);
    }
}
