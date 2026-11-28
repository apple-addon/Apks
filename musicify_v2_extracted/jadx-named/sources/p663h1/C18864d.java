package p663h1;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: h1.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher", m24904f = "NestedScrollModifier.kt", m24905l = {C13449BR.invitee_first_name}, m24906m = "dispatchPreFling-QWom1Mo", m24907v = 1)
public final class C18864d extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f60575a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18862b f60576b;

    /* JADX INFO: renamed from: c */
    public int f60577c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18864d(C18862b c18862b, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f60576b = c18862b;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f60575a = obj;
        this.f60577c |= Integer.MIN_VALUE;
        return this.f60576b.m25100b(0L, this);
    }
}
