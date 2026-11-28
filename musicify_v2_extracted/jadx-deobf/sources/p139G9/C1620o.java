package p139G9;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: G9.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.medialibrary.playlistedit.anthem.AnthemSessionRepository", m24904f = "AnthemSessionRepository.kt", m24905l = {C13449BR.fullName}, m24906m = "fetchAnthemSong")
public final class C1620o extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C1624s f5243a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f5244b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1624s f5245c;

    /* JADX INFO: renamed from: d */
    public int f5246d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1620o(C1624s c1624s, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f5245c = c1624s;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f5244b = obj;
        this.f5246d |= Integer.MIN_VALUE;
        return this.f5245c.m2711a(null, this);
    }
}
