package p402T4;

import androidx.paging.C9323i0;
import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: T4.k0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.paging.SeparatorState", m24904f = "Separators.kt", m24905l = {C13449BR.isDescriptionEnabled, C13449BR.isDigitalMaster, C13449BR.isDividerVisible}, m24906m = "onEvent")
public final class C6328k0 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C9323i0 f21266a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f21267b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9323i0<Object, Object> f21268c;

    /* JADX INFO: renamed from: d */
    public int f21269d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6328k0(C9323i0 c9323i0, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f21268c = c9323i0;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f21267b = obj;
        this.f21269d |= Integer.MIN_VALUE;
        return this.f21268c.m13209a(null, this);
    }
}
