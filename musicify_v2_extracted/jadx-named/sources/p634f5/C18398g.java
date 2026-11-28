package p634f5;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: f5.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.room.coroutines.Pool", m24904f = "ConnectionPoolImpl.kt", m24905l = {C13449BR.isDarkBG}, m24906m = "acquire")
public final class C18398g extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C18399h f59485a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f59486b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C18399h f59487c;

    /* JADX INFO: renamed from: d */
    public int f59488d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18398g(C18399h c18399h, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f59487c = c18399h;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f59486b = obj;
        this.f59488d |= Integer.MIN_VALUE;
        return this.f59487c.m24560a(this);
    }
}
