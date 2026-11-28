package p565b7;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: b7.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.androidauto.LibraryMediaProvider", m24904f = "LibraryMediaProvider.kt", m24905l = {545}, m24906m = "checkLibraryForSongs")
public final class C9831l extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f35845a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9797B f35846b;

    /* JADX INFO: renamed from: c */
    public int f35847c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9831l(C9797B c9797b, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f35846b = c9797b;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f35845a = obj;
        this.f35847c |= Integer.MIN_VALUE;
        return this.f35846b.m14114c(null, false, this);
    }
}
