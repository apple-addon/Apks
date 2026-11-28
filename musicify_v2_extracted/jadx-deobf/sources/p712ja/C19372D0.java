package p712ja;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: ja.D0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.PreferencesManager", m24904f = "PreferencesManager.kt", m24905l = {143}, m24906m = "editPreferences")
public final class C19372D0 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f61985a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19374E0 f61986b;

    /* JADX INFO: renamed from: c */
    public int f61987c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19372D0(C19374E0 c19374e0, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f61986b = c19374e0;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f61985a = obj;
        this.f61987c |= Integer.MIN_VALUE;
        return C19374E0.m25676a(this.f61986b, null, this);
    }
}
