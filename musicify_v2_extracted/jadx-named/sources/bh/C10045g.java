package bh;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: bh.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "com.google.firebase.sessions.settings.SessionsSettings", m24904f = "SessionsSettings.kt", m24905l = {138, C13449BR.extendGradientColor}, m24906m = "updateSettings")
public final class C10045g extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C10044f f36748a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f36749b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C10044f f36750c;

    /* JADX INFO: renamed from: d */
    public int f36751d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10045g(C10044f c10044f, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f36750c = c10044f;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f36749b = obj;
        this.f36751d |= Integer.MIN_VALUE;
        return this.f36750c.m14311b(this);
    }
}
