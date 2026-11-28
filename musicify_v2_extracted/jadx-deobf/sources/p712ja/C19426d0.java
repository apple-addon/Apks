package p712ja;

import com.apple.android.music.library.model.LibraryState;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: ja.d0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.LibraryPreferencesManager", m24904f = "LibraryPreferencesManager.kt", m24905l = {672, 684}, m24906m = "getDisplayedLibrarySections")
public final class C19426d0 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C19412Y f62360a;

    /* JADX INFO: renamed from: b */
    public LibraryState f62361b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f62362c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C19412Y f62363d;

    /* JADX INFO: renamed from: e */
    public int f62364e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19426d0(C19412Y c19412y, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f62363d = c19412y;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f62362c = obj;
        this.f62364e |= Integer.MIN_VALUE;
        return this.f62363d.m25758i(null, this);
    }
}
