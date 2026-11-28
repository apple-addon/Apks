package p712ja;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: ja.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.AgeSignalPreferencesManager", m24904f = "AgeSignalPreferencesManager.kt", m24905l = {C13449BR.marginTop, C13449BR.maskCornerRadiusBottom, C13449BR.negativeOptionDrawable, C13449BR.networkBadgeUrl}, m24906m = "migrateLegacyVerificationStatusIfNeeded$app_fuseRelease")
public final class C19416a extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C19419b f62216a;

    /* JADX INFO: renamed from: b */
    public int f62217b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f62218c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C19419b f62219d;

    /* JADX INFO: renamed from: e */
    public int f62220e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19416a(C19419b c19419b, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f62219d = c19419b;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f62218c = obj;
        this.f62220e |= Integer.MIN_VALUE;
        return this.f62219d.m25774b(this);
    }
}
