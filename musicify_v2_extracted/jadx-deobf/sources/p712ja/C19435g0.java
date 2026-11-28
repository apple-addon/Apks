package p712ja;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: ja.g0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.LibraryPreferencesManager", m24904f = "LibraryPreferencesManager.kt", m24905l = {483}, m24906m = "isFilterFavoriteLibrarySection")
public final class C19435g0 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f62402a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19412Y f62403b;

    /* JADX INFO: renamed from: c */
    public int f62404c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19435g0(C19412Y c19412y, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f62403b = c19412y;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f62402a = obj;
        this.f62404c |= Integer.MIN_VALUE;
        return this.f62403b.m25759m(null, this);
    }
}
