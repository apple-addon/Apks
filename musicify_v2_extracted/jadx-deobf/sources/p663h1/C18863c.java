package p663h1;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: h1.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher", m24904f = "NestedScrollModifier.kt", m24905l = {C13449BR.isExplanationVisible, 224}, m24906m = "dispatchPostFling-RZ2iAVY", m24907v = 1)
public final class C18863c extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f60572a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18862b f60573b;

    /* JADX INFO: renamed from: c */
    public int f60574c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18863c(C18862b c18862b, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f60573b = c18862b;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f60572a = obj;
        this.f60574c |= Integer.MIN_VALUE;
        return this.f60573b.m25099a(0L, 0L, this);
    }
}
