package p712ja;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: ja.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.DownloadPreferencesManager", m24904f = "DownloadPreferencesManager.kt", m24905l = {318}, m24906m = "getDownloadStorageLocation")
public final class C19371D extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C19383J f61981a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f61982b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C19383J f61983c;

    /* JADX INFO: renamed from: d */
    public int f61984d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19371D(C19383J c19383j, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f61983c = c19383j;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f61982b = obj;
        this.f61984d |= Integer.MIN_VALUE;
        return this.f61983c.m25695b(this);
    }
}
