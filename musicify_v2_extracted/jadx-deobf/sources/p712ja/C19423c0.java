package p712ja;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: ja.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.LibraryPreferencesManager", m24904f = "LibraryPreferencesManager.kt", m24905l = {912}, m24906m = "getAddToPlaylistsBehavior")
public final class C19423c0 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C19412Y f62350a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f62351b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C19412Y f62352c;

    /* JADX INFO: renamed from: d */
    public int f62353d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19423c0(C19412Y c19412y, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f62352c = c19412y;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f62351b = obj;
        this.f62353d |= Integer.MIN_VALUE;
        return this.f62352c.m25757d(this);
    }
}
