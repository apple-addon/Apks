package bh;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p296O2.AbstractC4310e;

/* JADX INFO: renamed from: bh.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "com.google.firebase.sessions.settings.SettingsCache", m24904f = "SettingsCache.kt", m24905l = {C13449BR.duration}, m24906m = "updateConfigValue")
public final class C10047i<T> extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f36762a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C10046h f36763b;

    /* JADX INFO: renamed from: c */
    public int f36764c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10047i(C10046h c10046h, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f36763b = c10046h;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f36762a = obj;
        this.f36764c |= Integer.MIN_VALUE;
        AbstractC4310e.a<Boolean> aVar = C10046h.f36752c;
        return this.f36763b.m14314c(null, null, this);
    }
}
