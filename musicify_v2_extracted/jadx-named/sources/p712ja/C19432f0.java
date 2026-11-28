package p712ja;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: ja.f0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.LibraryPreferencesManager", m24904f = "LibraryPreferencesManager.kt", m24905l = {587}, m24906m = "getUserSelectedSectionsPosition")
public final class C19432f0 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f62397a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19412Y f62398b;

    /* JADX INFO: renamed from: c */
    public int f62399c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19432f0(C19412Y c19412y, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f62398b = c19412y;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f62397a = obj;
        this.f62399c |= Integer.MIN_VALUE;
        return C19412Y.m25734a(this.f62398b, this);
    }
}
