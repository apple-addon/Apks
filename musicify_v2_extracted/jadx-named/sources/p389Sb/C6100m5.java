package p389Sb;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.Set;
import p881t8.EnumC23303d;

/* JADX INFO: renamed from: Sb.m5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.ui.component.TrackActionButtonStateHolder", m24904f = "TrackActionButtonStateHolder.kt", m24905l = {558}, m24906m = "queryItemInMediaLibrary")
public final class C6100m5 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f20581a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C6072i5 f20582b;

    /* JADX INFO: renamed from: c */
    public int f20583c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6100m5(C6072i5 c6072i5, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f20582b = c6072i5;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f20581a = obj;
        this.f20583c |= Integer.MIN_VALUE;
        Set<EnumC23303d> set = C6072i5.f20474o;
        return this.f20582b.m8418i(null, 0L, this);
    }
}
